package javax.xml.bind;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface ValidationEvent {
    public static final int ERROR = 1;
    public static final int FATAL_ERROR = 2;
    public static final int WARNING = 0;

    Throwable getLinkedException();

    ValidationEventLocator getLocator();

    String getMessage();

    int getSeverity();
}
