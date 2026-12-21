package javax.xml.bind;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class ValidationException extends JAXBException {
    public ValidationException(String str) {
        this(str, null, null);
    }

    public ValidationException(String str, String str2) {
        this(str, str2, null);
    }

    public ValidationException(Throwable th) {
        this(null, null, th);
    }

    public ValidationException(String str, Throwable th) {
        this(str, null, th);
    }

    public ValidationException(String str, String str2, Throwable th) {
        super(str, str2, th);
    }
}
