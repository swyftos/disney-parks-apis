package cucumber.runtime.io;

import cucumber.runtime.CucumberException;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
abstract class Helpers {
    static boolean hasSuffix(String str, String str2) {
        return str == null || str2.endsWith(str);
    }

    static URI jarFilePath(URI uri) {
        String rawSchemeSpecificPart = uri.getRawSchemeSpecificPart();
        int iIndexOf = rawSchemeSpecificPart.indexOf("!/");
        if (iIndexOf == -1) {
            throw new CucumberException("Expected a jar URL: " + uri);
        }
        return URI.create(rawSchemeSpecificPart.substring(0, iIndexOf));
    }
}
