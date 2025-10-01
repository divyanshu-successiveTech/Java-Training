Primitive Datatypes 
-byte
-short
-int
-long
-float
-double
-char
-boolean

All other than char and boolean are numeric data types that are used according to the needs like range ,precesion,size etc


Type casting 

Implicit typecasting 
Goes from smaller datatyoe to larger data type like:
byte->short->int->long->float->double


Explicit typecasting 
Goes from larger data type to smaller one like :
double->float->long->int>short->byte


Explicit typecasting can be dangerous as it can lead to loss in data because of the size limitaion of each data type
It can lead to problems like overflow(value that goes beyond the limit)




Literals

These are fixed values that are assigned directly to variables and it can be of 6 types
-Integer ex-int a = 10; if long then long a = 10L;
-Floating-point ex-float f = 3.14f; if double than double d = 3.14;
-Character ex-char c = 'A';
-String ex-String name = "ABCD";
-Boolean ex-boolean isPresent = true;
-Null ex-String str = null;



Final key word

It restricts the user to take some actions like:

Final variable: Value cannot be changed once assigned

Final method: Cannot be overridden by subclasses

Final class: Cannot be extended



Final variables -once value is assignned ,it can not be changed

value of final variable must be initialised with declaration or in constructor if in a class

final int value = 100;

OR

class Demo{
    final int x;
     Demo(){
        x=10;
    }
}


Final methods -these can not be overridden in subclass or child class

class A {
    final void show() {
        System.out.println("Parent's show method");
    }
}

class B extends A {
    void show() {
        //It can not be over ridden here i.e can not be changed
    }
}



Final class

A class that is declared as final can not be extended or can not have any child class

final class parent{
    public void show(){
        System.out.println("In final class")
    }
}

class child extend parent{  //This is not possible as parent is a final class

}