package ch.qos.logback.core.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class IncompatibleClassException extends Exception {
    private static final long serialVersionUID = -5823372159561159549L;
    Class obtainedClass;
    Class requestedClass;

    IncompatibleClassException(Class cls, Class cls2) {
        this.requestedClass = cls;
        this.obtainedClass = cls2;
    }
}
