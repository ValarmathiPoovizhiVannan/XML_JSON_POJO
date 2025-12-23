package com.org.XML_JSON;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class XML_JSON_POJO {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws IOException {
		XmlMapper xmlmapper = new XmlMapper();
		File xmlFile = new File("src/main/java/com/org/XML_JSON/limit-api.xml");

		User_Service userservice = xmlmapper.readValue(xmlFile, User_Service.class);
		ObjectMapper objectmapper = new ObjectMapper();
		ObjectNode rootnode = objectmapper.createObjectNode();
		rootnode.put("UserCRN", userservice.getUserCRN());
		rootnode.put("corpCRN", userservice.getCorpCRN());

		ObjectNode Productconfignode = objectmapper.createObjectNode();
		ObjectNode pytmnode = objectmapper.createObjectNode();
		ObjectNode pltnode = objectmapper.createObjectNode();

		for (Limit limit : userservice.getLimits()) {
			ObjectNode limitNode = objectmapper.createObjectNode();
			ObjectNode Config = objectmapper.createObjectNode();
			ObjectNode definedLimits = objectmapper.createObjectNode();
			ObjectNode authoriser = objectmapper.createObjectNode();

			ObjectNode amountconfignode = objectmapper.createObjectNode();
			amountconfignode.put("userDailyLimit", limit.getAmountConfiguration().getUserDailyLimit());
			amountconfignode.put("userPerTxnLimit", limit.getAmountConfiguration().getUserPerTxnLimit());

			ObjectNode velocityconfignode = objectmapper.createObjectNode();
			velocityconfignode.put("userDailyCount", limit.getVelocityConfiguration().getUserDailyCount());

			authoriser.set("amountConfiguration", amountconfignode);
			authoriser.set("velocityConfiguration", velocityconfignode);

			definedLimits.put("authoriser", authoriser);
			Config.put("definedLimits", definedLimits);
			limitNode.put("configs", Config);
			pltnode.put(limit.getType(), limitNode);
			pytmnode.put("PLT", pltnode);
			Productconfignode.put("PYMT", pytmnode);
			rootnode.set("productsConfigs", Productconfignode);
		}
		String json = objectmapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootnode);
		System.out.println(json);

	}

}
