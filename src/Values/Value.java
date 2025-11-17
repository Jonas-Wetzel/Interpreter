package Values;

public sealed interface Value permits IntValue, StrValue {
    Value add(Value other);
    Value sub(Value other);
    Value mul(Value other);
}
