package ru.objectcat.jsonstruct.gjson.builder

import ru.objectcat.jsonstruct.JSONObject
import ru.objectcat.jsonstruct.gjson.JSONBuilder

class JSONValueBuilder extends JSONObject.JSONBuilder {
	
	private def value;
	
	public JSONValueBuilder(value) {
		this.value = value;
	}
	
	public methodMissing(String name, args) {
		put name, type(value.invokeMethod(name, args))
	}
	
	public propertyMissing(String name) {
		put name, type(value."$name")
	}
	
	private Object type(value) {
		if(value instanceof List || value instanceof Map || value instanceof Closure) {
			def builder = new JSONBuilder()
			def json = builder value
			return json
		}
		return value
	}
	
}
