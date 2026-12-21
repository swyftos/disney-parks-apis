package cucumber.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class TooManyInstancesException extends CucumberException {
    public TooManyInstancesException(Collection collection) {
        super(createMessage(collection));
    }

    private static String createMessage(Collection collection) {
        return String.format("Expected only one instance, but found too many: " + collection, new Object[0]);
    }
}
