package org.picocontainer.injectors;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class InjectInto implements Type {
    private Object intoKey;
    private Type intoType;

    public InjectInto(Type type, Object obj) {
        this.intoType = type;
        this.intoKey = obj;
    }

    public Type getIntoType() {
        return this.intoType;
    }

    public Class getIntoClass() {
        return (Class) getIntoType();
    }

    public Object getIntoKey() {
        return this.intoKey;
    }
}
