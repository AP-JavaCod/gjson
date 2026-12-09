package ru.objectcat.jsonstruct.gjson.builder

import ru.objectcat.jsonstruct.gjson.JSONBuilder
import ru.objectcat.jsonstruct.JSONObject 

class JSONObjectBuilder extends JSONObject.JSONBuilder{
	
	public methodMissing(String name, args) {
		def builder = new JSONBuilder()
		if(args.length == 1) {
			def val = args[0]
			if(val instanceof List || val instanceof Map || val instanceof Closure) {
				def res = builder val
				put name, res
			}else {
				put name, val
			}
		}else {
			def array = builder args
			put name, array
		}
	}
	
}
