package javax.xml.bind;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class PropertyException extends JAXBException {
    public PropertyException(String str) {
        super(str);
    }

    public PropertyException(String str, String str2) {
        super(str, str2);
    }

    public PropertyException(Throwable th) {
        super(th);
    }

    public PropertyException(String str, Throwable th) {
        super(str, th);
    }

    public PropertyException(String str, String str2, Throwable th) {
        super(str, str2, th);
    }

    public PropertyException(String str, Object obj) {
        super(Messages.format("PropertyException.NameValue", str, obj.toString()));
    }
}
