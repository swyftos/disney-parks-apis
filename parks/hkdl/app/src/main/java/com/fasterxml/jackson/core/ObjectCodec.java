package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ObjectCodec extends TreeCodec {
    protected ObjectCodec() {
    }

    public abstract <T extends TreeNode> T readTree(JsonParser jsonParser) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException;

    public abstract void writeValue(JsonGenerator jsonGenerator, Object obj) throws IOException;
}
