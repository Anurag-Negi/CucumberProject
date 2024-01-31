package com.test.utils;

import static com.test.utils.DataReadWrite.getProperty;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

import org.testng.Reporter;
import org.yaml.snakeyaml.Yaml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

public class YamlReader {

	private static String yamlFilePath;
	private static String tier = System.getProperty("tier");
	private static String product = System.getProperty("product");;
	static private final Supplier<String> setPath = () -> yamlFilePath == null ? setYamlFilePath() : yamlFilePath;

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

	public static <T> T convertYamlTOJsonAndGetValue(String jsonPath) {
		T t = null;
		try {
			JsonNode jsonNode = new ObjectMapper().valueToTree(new Yaml().load(new FileReader(setPath.get())));
			t = JsonPath.read(jsonNode.toString(), jsonPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return t;
	}

	public static Function<String, Map<String, String>> getMapFromYaml = YamlReader::convertYamlTOJsonAndGetValue;
	public static Function<String, Map<String, ?>> getObjectFromYaml = YamlReader::convertYamlTOJsonAndGetValue;
	public static Function<String, String> getValFromYaml = YamlReader::convertYamlTOJsonAndGetValue;
	public static Function<String, List<String>> getListFromYaml = YamlReader::convertYamlTOJsonAndGetValue;
	public static Function<String, List<Integer>> getListIntFromYaml = YamlReader::convertYamlTOJsonAndGetValue;

}
