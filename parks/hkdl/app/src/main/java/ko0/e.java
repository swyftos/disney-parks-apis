package ko0;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public final class e {
    private static final String a = a.class.getSimpleName();
    private static final MessageDigest b = a();

    private static MessageDigest a() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            String str = a;
            if (!Log.isLoggable(str, 3)) {
                return null;
            }
            LogInstrumentation.d(str, "Error while instantiating messageDigest", e);
            return null;
        }
    }

    public static long b(String str) {
        if (b == null || str == null || str.isEmpty()) {
            return 0L;
        }
        return c(str.getBytes(StandardCharsets.UTF_8));
    }

    public static long c(byte[] bArr) {
        MessageDigest messageDigest = b;
        if (messageDigest == null || bArr == null || bArr.length == 0) {
            return 0L;
        }
        return ByteBuffer.wrap(messageDigest.digest(bArr)).getLong();
    }
}
