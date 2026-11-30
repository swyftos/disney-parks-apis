package com.assaabloy.mobilekeys.common.tools;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.jar.Manifest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ManifestReader {
    private Manifest manifest;

    public enum Attribute {
        BUILD_NUMBER("Implementation-Build"),
        BUILD_VERSION("Implementation-Version");

        private String key;

        Attribute(String str) {
            this.key = str;
        }

        final String key() {
            return this.key;
        }
    }

    public ManifestReader(Class cls) {
        this.manifest = getManifest(cls);
        for (Attribute attribute : Attribute.values()) {
            if (StringUtils.isEmpty(getAttribute(attribute))) {
                throw new ManifestAttributeMissingException(attribute);
            }
        }
    }

    private Manifest getManifest(Class cls) {
        StringBuilder sb = new StringBuilder();
        sb.append('/');
        sb.append(cls.getCanonicalName().replace('.', '/'));
        sb.append(".class");
        String string = sb.toString();
        String string2 = cls.getResource(string).toString();
        if (string2 == null || !string2.endsWith(string)) {
            return new Manifest();
        }
        String strSubstring = string2.substring(0, string2.lastIndexOf(string));
        if (strSubstring.endsWith("/WEB-INF/classes")) {
            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf("/WEB-INF/classes"));
        }
        String strConcat = strSubstring.concat("/META-INF/MANIFEST.MF");
        InputStream inputStreamOpenStream = null;
        try {
            try {
                inputStreamOpenStream = new URL(strConcat).openStream();
                Manifest manifest = new Manifest(inputStreamOpenStream);
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
                    } catch (IOException unused) {
                    }
                }
                return manifest;
            } catch (IOException e) {
                throw new IllegalStateException("Failed to read manifest file from: ".concat(String.valueOf(strConcat)), e);
            }
        } catch (Throwable th2) {
            if (inputStreamOpenStream != null) {
                try {
                    inputStreamOpenStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th2;
        }
    }

    public final String getAttribute(Attribute attribute) {
        return this.manifest.getMainAttributes().getValue(attribute.key());
    }

    public ManifestVersionInfo readVersionInfo() {
        return new ManifestVersionInfo(getAttribute(Attribute.BUILD_VERSION), getAttribute(Attribute.BUILD_NUMBER));
    }
}
