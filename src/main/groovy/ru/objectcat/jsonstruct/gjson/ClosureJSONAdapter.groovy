package ru.objectcat.jsonstruct.gjson

import groovy.transform.CompileStatic
import ru.objectcat.jsonstruct.JSONAdapter
import ru.objectcat.jsonstruct.JSONObject;

@CompileStatic
abstract class ClosureJSONAdapter implements JSONAdapter {
	
	@Override
	public JSONObject toJSON() {
		def builder = new JSONBuilder()
		def json = builder this, fillIn()
		return json
	}
	
	protected abstract Closure fillIn();
	
}
