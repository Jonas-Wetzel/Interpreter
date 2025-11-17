package Values;

import Exceptions.TypeError;

public record StrValue(String value) implements Value {
    @Override
    public Value add(Value other) {
        return switch(other){
            case StrValue s2 -> new StrValue(this.value + s2.value());
            default -> throw new TypeError("Can't add String and " + other);
        };
    }
    @Override
    public Value sub(Value other) {
        throw new TypeError("Can't subtract from String");
    }
    @Override
    public Value mul(Value other) {
        throw new TypeError("Can't multiply String");
    }
}
