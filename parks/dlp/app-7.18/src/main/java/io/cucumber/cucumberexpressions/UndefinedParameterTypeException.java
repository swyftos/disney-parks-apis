package io.cucumber.cucumberexpressions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class UndefinedParameterTypeException extends CucumberExpressionException {
    UndefinedParameterTypeException(String str) {
        super(String.format("Undefined parameter type {%s}. Please register a ParameterType for {%s}.", str, str));
    }
}
