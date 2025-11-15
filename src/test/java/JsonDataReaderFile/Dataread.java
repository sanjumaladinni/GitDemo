package JsonDataReaderFile;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Dataread {

	public List<HashMap<String, String>> GetJsonDataToMap(String filePath) throws IOException {
		// read json to string
		String JsonContant = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);

//	String to HashMap  Jackson databind add dependency into POM <!-- https://mvnrepository.com/artifact/tools.jackson.core/jackson-databind -->

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(JsonContant,new TypeReference<List<HashMap<String, String>>>() {});
		return data;
		
		
	}
}
