// Same interface as the object being decorated.
// This is essential for the Decorator pattern.
interface Component {
  double operation();

  String description();
}

// Base Decorator.
// Holds a reference to the object being decorated and delegates to it by
// default.
abstract class Decorator implements Component {

  protected final Component wrapped;

  protected Decorator(Component wrapped) {
    this.wrapped = wrapped;
  }

  @Override
  public double operation() {
    return wrapped.operation();
  }

  @Override
  public String description() {
    return wrapped.description();
  }
}

// Concrete Decorator.
// Adds some additional behavior to the wrapped object.
class ConcreteDecoratorA extends Decorator {

  public ConcreteDecoratorA(Component wrapped) {
    super(wrapped);
  }

  @Override
  public double operation() {
    return wrapped.operation() + 10;
  }

  @Override
  public String description() {
    return wrapped.description() + " + Feature A";
  }
}

// Another Concrete Decorator.
class ConcreteDecoratorB extends Decorator {

  public ConcreteDecoratorB(Component wrapped) {
    super(wrapped);
  }

  @Override
  public double operation() {
    return wrapped.operation() + 20;
  }

  @Override
  public String description() {
    return wrapped.description() + " + Feature B";
  }
}
