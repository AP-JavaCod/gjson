package ru.objectcat.jsonstruct.gjson

import groovy.transform.CompileStatic

import ru.objectcat.jsonstruct.JSONObject
import ru.objectcat.jsonstruct.JSONArray

import ru.objectcat.jsonstruct.gjson.builder.JSONObjectBuilder
import ru.objectcat.jsonstruct.gjson.builder.JSONValueBuilder

@CompileStatic
class JSONBuilder {
	
	public JSONArray call(Object... value) {
		def json = new JSONArray();
		for(v : value) {
			json.add type(v)
		}
		return json;
	}
	
	public JSONArray call(List value) {
		def json = new JSONArray();
		for(v : value) {
			json.add type(v)
		}
		return json;
	}
	
	public JSONObject call(Map<String, Object> value) {
		def json = new JSONObject();
		for(k : value.keySet()) {
			json.put k, type(value.get(k))
		}
		return json;
	}
	
	public JSONObject call(Closure cl) {
		def builder = new JSONObjectBuilder()
		cl.delegate = builder
		cl.resolveStrategy = Closure.DELEGATE_FIRST
		cl()
		return builder.toJSON()
	}
	
	public JSONObject call(value, Closure cl) {
		def builder = new JSONValueBuilder(value)
		cl.delegate = builder
		cl.resolveStrategy = Closure.DELEGATE_FIRST
		cl()
		return builder.toJSON()
	}
	
	private Object type(value) {
		if(value instanceof List || value instanceof Map || value instanceof Closure) {
			def json = this.call value
			return json
		}
		return value
	}
	
}
