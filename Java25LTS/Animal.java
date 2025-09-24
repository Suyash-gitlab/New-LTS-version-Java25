class Animal{
    Animal(){
        IO.println("Parent Class Constructor :  Animal Constructor");
    }
}
class Dog extends Animal{
    Dog(){
        //prologue statement
        IO.println("Child Class Constructor : Dog Constructor");
        //Now you can see we can write the super method after any statement not at the first line/top
        super();
        //epilogue statement
        IO.println("Child Class Constructor : Dog Constructor Epilogue");
    }
}
void main(){
    Dog d = new Dog();
}