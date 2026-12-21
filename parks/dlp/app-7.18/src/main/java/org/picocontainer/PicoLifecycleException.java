package org.picocontainer;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class PicoLifecycleException extends PicoException {
    private final Object instance;
    private final Method method;

    public PicoLifecycleException(Method method, Object obj, Throwable th) {
        super(th);
        this.method = method;
        this.instance = obj;
    }

    public Method getMethod() {
        return this.method;
    }

    public Object getInstance() {
        return this.instance;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "PicoLifecycleException: method '" + this.method + "', instance '" + this.instance + ", " + super.getMessage();
    }
}
