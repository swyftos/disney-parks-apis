package cucumber.runtime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class NoInstancesException extends CucumberException {
    public NoInstancesException(Class cls) {
        super(createMessage(cls));
    }

    private static String createMessage(Class cls) {
        return String.format("Couldn't find a single implementation of " + cls, new Object[0]);
    }
}
