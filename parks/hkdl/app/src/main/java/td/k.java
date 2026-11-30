package td;

import apptentive.com.android.feedback.utils.StreamSearcher;
import ed.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class k {
    public static String a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[StreamSearcher.MAX_PATTERN_LENGTH];
                    while (true) {
                        int i = inputStream.read(bArr, 0, StreamSearcher.MAX_PATTERN_LENGTH);
                        if (i == -1) {
                            String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                            byteArrayOutputStream.close();
                            try {
                                inputStream.close();
                                return str;
                            } catch (IOException e) {
                                t.e("MobileCore", "StreamUtils", "Unable to close InputStream," + e.getLocalizedMessage(), new Object[0]);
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
                t.e("MobileCore", "StreamUtils", "Unable to convert InputStream to String," + e2.getLocalizedMessage(), new Object[0]);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    t.e("MobileCore", "StreamUtils", "Unable to close InputStream," + e3.getLocalizedMessage(), new Object[0]);
                }
                return null;
            }
        } catch (Throwable th3) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                t.e("MobileCore", "StreamUtils", "Unable to close InputStream," + e4.getLocalizedMessage(), new Object[0]);
            }
            throw th3;
        }
    }
}
