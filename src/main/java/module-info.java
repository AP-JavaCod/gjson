module ru.objectcat.jsonstruct.gjson{
	
	requires java.desktop;
	
	requires org.apache.groovy;
	
	requires transitive ru.objectcat.jsonstruct.base;
	
	exports ru.objectcat.jsonstruct.gjson;
	
	opens ru.objectcat.jsonstruct.gjson.builder to org.apache.groovy;
	
}