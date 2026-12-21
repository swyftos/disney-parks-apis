package cucumber.runtime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class NoInstancesException extends CucumberException {
    public NoInstancesException(Class cls) {
        super(createMessage(cls));
    }

    private static String createMessage(Class cls) {
        return String.format("Couldn't find a single implementation of " + cls, new Object[0]);
    }
}
