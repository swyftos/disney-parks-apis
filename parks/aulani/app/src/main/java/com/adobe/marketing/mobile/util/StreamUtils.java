package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class StreamUtils {
    private static final int STREAM_READ_BUFFER_SIZE = 1024;
    private static final String TAG = "StreamUtils";

    private StreamUtils() {
    }

    public static String readAsString(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[STREAM_READ_BUFFER_SIZE];
                    while (true) {
                        int i = inputStream.read(bArr, 0, STREAM_READ_BUFFER_SIZE);
                        if (i == -1) {
                            String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            byteArrayOutputStream.close();
                            try {
                                inputStream.close();
                                return str;
                            } catch (IOException e) {
                                Log.trace(CoreConstants.LOG_TAG, TAG, "Unable to close InputStream," + e.getLocalizedMessage(), new Object[0]);
                                return str;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                Log.trace(CoreConstants.LOG_TAG, TAG, "Unable to convert InputStream to String," + e2.getLocalizedMessage(), new Object[0]);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    Log.trace(CoreConstants.LOG_TAG, TAG, "Unable to close InputStream," + e3.getLocalizedMessage(), new Object[0]);
                }
                return null;
            }
        } catch (Throwable th3) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                Log.trace(CoreConstants.LOG_TAG, TAG, "Unable to close InputStream," + e4.getLocalizedMessage(), new Object[0]);
            }
            throw th3;
        }
    }
}
