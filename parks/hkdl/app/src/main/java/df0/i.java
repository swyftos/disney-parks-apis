package df0;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
abstract class i {
    static final Charset a = Charset.forName("UTF-8");

    static long a(long j, TimeUnit timeUnit) {
        return b(timeUnit).toMillis(j);
    }

    static TimeUnit b(TimeUnit timeUnit) {
        return timeUnit == null ? TimeUnit.MILLISECONDS : timeUnit;
    }

    static String c(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            return byteArrayOutputStream.toString(a.name());
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
