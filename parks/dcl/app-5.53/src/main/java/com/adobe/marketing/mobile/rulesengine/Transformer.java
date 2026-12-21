package com.adobe.marketing.mobile.rulesengine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Transformer implements Transforming {
    Map<String, TransformerBlock<?>> transformations = new HashMap();

    public void register(String str, TransformerBlock<?> transformerBlock) {
        this.transformations.put(str, transformerBlock);
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Transforming
    public Object transform(String str, Object obj) {
        TransformerBlock<?> transformerBlock = this.transformations.get(str);
        return transformerBlock == null ? obj : transformerBlock.transform(obj);
    }
}
