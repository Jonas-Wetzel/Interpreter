package Values;

import Exceptions.TypeError;

public record IntValue(int value) implements Value {
    @Override
    public Value add(Value other) {
        return switch (other){
            case IntValue i2 -> new  IntValue(this.value + i2.value());
            default ->  throw new TypeError("Can't add Int and " + other);
        };
    }
    @Override
    public Value sub(Value other) {
        return switch (other){
            case IntValue i2 -> new  IntValue(this.value - i2.value());
            default ->  throw new TypeError("Can't sub Int and " + other);
        };
    }
    @Override
    public Value mul(Value other) {
        return switch (other){
            case IntValue i2 -> new  IntValue(this.value * i2.value());
            default ->  throw new TypeError("Can't multiply Int and " + other);
        };
    }
}
