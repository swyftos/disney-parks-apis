package ch.qos.logback.core.joran.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class MethodDescriptor {
    private Method method;
    private String name;

    public MethodDescriptor(String str, Method method) {
        this.name = str;
        this.method = method;
    }

    public Method getMethod() {
        return this.method;
    }

    public String getName() {
        return this.name;
    }
}
