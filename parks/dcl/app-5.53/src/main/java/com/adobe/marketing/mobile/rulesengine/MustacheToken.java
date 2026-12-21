package com.adobe.marketing.mobile.rulesengine;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MustacheToken {
    private String functionName;
    private MustacheToken innerVariable;
    private final String tokenString;
    private final Type tokenType;

    private enum Type {
        FUNCTION,
        VARIABLE
    }

    MustacheToken(String str) {
        Matcher matcher = Pattern.compile("\\(([^)]+)\\)").matcher(str);
        this.tokenString = str;
        if (matcher.find()) {
            this.innerVariable = new MustacheToken(matcher.group(1));
            this.functionName = str.substring(0, matcher.start());
            this.tokenType = Type.FUNCTION;
            return;
        }
        this.tokenType = Type.VARIABLE;
    }

    protected Object resolve(TokenFinder tokenFinder, Transforming transforming) {
        if (this.tokenType == Type.FUNCTION) {
            return transforming.transform(this.functionName, this.innerVariable.resolve(tokenFinder, transforming));
        }
        return tokenFinder.get(this.tokenString);
    }
}
