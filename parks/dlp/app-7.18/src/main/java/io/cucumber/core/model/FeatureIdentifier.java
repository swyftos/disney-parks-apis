package io.cucumber.core.model;

import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class FeatureIdentifier {
    public static URI parse(String str) {
        return parse(FeaturePath.parse(str));
    }

    public static URI parse(URI uri) {
        if (isFeature(uri)) {
            return uri;
        }
        throw new IllegalArgumentException("featureIdentifier does not reference a single feature file: " + uri);
    }

    public static boolean isFeature(URI uri) {
        return uri.getSchemeSpecificPart().endsWith(".feature");
    }
}
