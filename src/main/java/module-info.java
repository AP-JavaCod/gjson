module ru.objectcat.jsonstruct.gjson{
	
	requires transitive org.apache.groovy;
	
	requires transitive ru.objectcat.jsonstruct.base;
	
	exports ru.objectcat.jsonstruct.gjson;
	
	opens ru.objectcat.jsonstruct.gjson.builder to org.apache.groovy;
	
}