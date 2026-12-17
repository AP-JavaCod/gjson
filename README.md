Groovy JSON

|  | Compilation<br>version |
| :--- | :--- |
| Java | 17 |
| Groovy  | 5.0.0 |

# Examples

## Array

```
def builder = new JSONBuilder()
def json = builder 1, 5, 7
println json.toString()
```

result:

```
[1,5,7]
```

## Object

1:

```
def builder = new JSONBulder()
def json = builder {
	name 'Tom'
	age 12
	isMen true
}
println json.toString()
```
2:

```
def builder = new JSONBulder()
def json = builder (
	name: 'Tom',
	age: 12,
	isMen: true
)
println json.toString()
```

3:

```
class User{
	
	def name
	def age
	def isMen
	
	public User(name, age, isMen){
		this.name = name
		this.age = age
		this.isMen = isMen
	}
	
}

def user = new User('Tom', 12, true)
def builder = new JSONBuilder()
def json = builder user, {
	name
	age
	isMen
}
println json.toJSON()
```

result:

```
{"isMen":true,"name":"Tom","age":12}
```

## ClosureJSONAdapter

```
class User extends ClosuereJSONAdapter{
	
	def name
	def age
	def isMen
	
	public User(name, age, isMen){
		this.name = name
		this.age = age
		this.isMen = isMen
	}
	
	@Override
	public Closure fillIn(){
		return {
			name
			age
			isMen
		}
	}
	
}

def user = new User('Tom', 12, true)
println user.toJSON().toString(()

```

result:

```
{"isMen":true,"name":"Tom","age":12}
```

# Connect

maven:

```
<dependency>
	<groupId>ru.object-cat.jsonstruct</groupId>
	<artifactId>gjson</artifactId>
	<version>1.1.0</version>
</dependency>
```

module java:

```
requires ru.objectcat.jsonstruct.gjson
```
