package com.assaabloy.seos.access.util;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class Version {
    private static final String UNKNOWN_VERSION = "unknown";
    private static final String VERSION_FILE_NAME = "/version.txt";

    private Version() {
    }

    public static String getVersion() {
        InputStream inputStream = null;
        try {
            InputStream resourceAsStream = Version.class.getResourceAsStream(VERSION_FILE_NAME);
            if (resourceAsStream == null) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused) {
                    }
                }
                return UNKNOWN_VERSION;
            }
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = resourceAsStream.read();
                if (i == -1) {
                    break;
                }
                sb.append((char) i);
            }
            String string = sb.toString();
            try {
                resourceAsStream.close();
            } catch (IOException unused2) {
            }
            return string;
        } catch (IOException unused3) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
            return UNKNOWN_VERSION;
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused5) {
                }
            }
            throw th2;
        }
    }
}
