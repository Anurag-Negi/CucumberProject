/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.test.utils;

import static com.test.utils.DataReadWrite.getProperty;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.testng.Reporter;
import org.yaml.snakeyaml.Yaml;

@SuppressWarnings("unchecked")
public class YamlReader {

	private static String yamlFilePath;
	private static String tier = System.getProperty("tier");
	private static String product = System.getProperty("product");;

	@SuppressWarnings("resource")
	public static String setYamlFilePath() {

		if (tier == null || tier.length() == 0) {
			tier = getProperty("Config.properties", "tier").trim();
		}

		if (product == null || product.length() == 0) {
			product = getProperty("Config.properties", "product").trim();
		}
		if (tier.equalsIgnoreCase("dev")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "DEV_TestData.yml";
		} else if (tier.equalsIgnoreCase("prod") || tier.equalsIgnoreCase("production")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "PROD_TestData.yml";
		} else if (tier.equalsIgnoreCase("BG") || tier.equalsIgnoreCase("BlueGreen")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "BG_TestData.yml";
		} else if (tier.equalsIgnoreCase("stage") || tier.equalsIgnoreCase("STAGE")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "STAGE_TestData.yml";
		} else if (tier.equalsIgnoreCase("test") || tier.equalsIgnoreCase("TEST")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "TEST_TestData.yml";
		} else if (tier.equalsIgnoreCase("qa")) {
			yamlFilePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata"
					+ File.separator + product.toUpperCase() + File.separator + "QA_TestData.yml";
		}

		System.out.println("Yaml file path :: " + yamlFilePath);
		try {
			new FileReader(yamlFilePath);
		} catch (FileNotFoundException e) {
			Reporter.log("Wrong Tier!!!", true);
			System.exit(0);
		}
		return yamlFilePath;
	}

	public static void setTier(String env) {
		tier = env;
	}

	public static String getTier() {
		return tier;
	}

	public static String getTierFromEnv() {
		String value = System.getProperty("tier");
		if (value == null) {
			value = ConfigPropertyReader.getProperty("tier");
		}
		return value.trim();
	}

	public static String getBrowser() {
		String value = System.getProperty("browser");
		if (value == null) {
			value = ConfigPropertyReader.getProperty("browser");
		}
		return value;
	}

	public static String getYamlValue(String token) {
		if (yamlFilePath == null) {
			setYamlFilePath();
		}
		return getValue(token);
	}

	public static int getYamlValueAsInt(String token) {
		if (yamlFilePath == null) {
			setYamlFilePath();
		}
		return Integer.parseInt(getValue(token));
	}

	public static String getYamlValue(String yamlPath, String token) {
		if (yamlFilePath == null) {
			setYamlFilePath();
		}
		return getValue(yamlPath, token);
	}

	@Deprecated
	public static String getData(String token) {
		return getYamlValue(token);
	}

	public static Map<String, Object> getYamlValues(String token) {
		if (yamlFilePath == null) {
			setYamlFilePath();
		}
		Reader doc;
		try {
			doc = new FileReader(yamlFilePath);
		} catch (FileNotFoundException ex) {
			System.out.println("File not valid or missing!!!");
			ex.printStackTrace();
			return null;
		}
		Yaml yaml = new Yaml();
		Map<String, Object> object = (Map<String, Object>) yaml.load(doc);
		return parseMap(object, token + ".");
	}

	private static String getValue(String token) {
		Reader doc = null;
		try {
			doc = new FileReader(yamlFilePath);
		} catch (FileNotFoundException e) {
			Reporter.log("Wrong tier", true);
			return null;
		}
		Yaml yaml = new Yaml();
		Map<String, Object> object = (Map<String, Object>) yaml.load(doc);
		try {
			return getMapValue(object, token);
		} catch (Exception e) {
			return null;
		}

	}

	private static String getValue(String yamlPath, String token) {
		Reader doc = null;
		try {
			doc = new FileReader(yamlPath);
		} catch (FileNotFoundException e) {
			Reporter.log("Wrong tier", true);
			return null;
		}
		Yaml yaml = new Yaml();
		Map<String, Object> object = (Map<String, Object>) yaml.load(doc);
		try {
			return getMapValue(object, token);
		} catch (Exception e) {
			return null;
		}

	}

	private static String getMapValue(Map<String, Object> object, String token) {
		// TODO: check for proper yaml token string based on presence of '.'
		String[] st = token.split("\\.");
		return parseMap(object, token).get(st[st.length - 1]).toString();
	}

	private static Map<String, Object> parseMap(Map<String, Object> object, String token) {
		if (token.contains(".")) {
			String[] st = token.split("\\.");
			object = parseMap((Map<String, Object>) object.get(st[0]), token.replace(st[0] + ".", ""));
		}
		return object;
	}

	public static int generateRandomNumber(int MinRange, int MaxRange) {
		int randomNumber = MinRange + (int) (Math.random() * ((MaxRange - MinRange) + 1));
		return randomNumber;
	}

	/**
	 * The List returned by this method is fixed size list
	 * 
	 * @param token
	 * @return
	 */
	public static List<String> getYamlValuesAsList(String token) {
		return Arrays.asList(getYamlValue(token).split("\\|"));
	}

	public static List<String> getYamlValuesAsSortedList(String token) {
		List<String> list = Arrays.asList(getYamlValue(token).split("\\|"));
		list.sort(Comparator.naturalOrder());
		return list;
	}

	public static String getYamlValueWithReplacement(String token, String replacement) {
		String value = getYamlValue(token);
		value = value.replaceAll("\\$\\{.+?\\}", replacement);
		return value;
	}

	public static String getYamlValueWithReplacement(String token, String replacement1, String replacement2) {
		String value = getYamlValue(token);
		value = value.replaceFirst("\\$\\{.+?\\}", replacement1);
		value = value.replaceFirst("\\$\\{.+?\\}", replacement2);
		return value;
	}

}
