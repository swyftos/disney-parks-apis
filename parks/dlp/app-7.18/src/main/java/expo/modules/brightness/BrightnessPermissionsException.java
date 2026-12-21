package expo.modules.brightness;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/brightness/BrightnessPermissionsException;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo-brightness_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrightnessPermissionsException extends CodedException {
    public BrightnessPermissionsException() {
        super("WRITE_SETTINGS permission has not been granted", null, 2, null);
    }
}
