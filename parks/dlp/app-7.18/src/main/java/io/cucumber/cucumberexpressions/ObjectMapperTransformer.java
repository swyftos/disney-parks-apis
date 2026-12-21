package io.cucumber.cucumberexpressions;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class ObjectMapperTransformer implements Transformer {
    private final Type toValueType;
    private final ParameterByTypeTransformer transformer;

    ObjectMapperTransformer(ParameterByTypeTransformer parameterByTypeTransformer, Type type) {
        this.transformer = parameterByTypeTransformer;
        this.toValueType = type;
    }

    @Override // io.cucumber.cucumberexpressions.Transformer
    public Object transform(String str) {
        return this.transformer.transform(str, this.toValueType);
    }
}
