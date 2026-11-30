package gq0;

import android.util.Base64;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0007"}, d2 = {"base64Encode", "", "", "iso88591Encode", Constants.resourceMD5Key, "sha256", "toHex", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class f1 {
    public static int a = 71;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<Byte, CharSequence> {
        public static final a a;

        static {
            a aVar = new a();
            int iB = (b() + a()) * b();
            int iD = d();
            int iB2 = ((b() + a()) * b()) % d();
            c();
            int i = iB % iD;
            c();
            a = aVar;
        }

        public a() {
            super(1);
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 15;
        }

        public static int c() {
            return 0;
        }

        public static int d() {
            return 2;
        }

        public final CharSequence e(byte b) {
            String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
            int iB = ((b() + a()) * b()) % d();
            c();
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            return StringsKt.padStart(string, 2, '0');
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
            int iB = ((b() + a()) * b()) % d();
            int iB2 = ((b() + a()) * b()) % d();
            c();
            c();
            return e(b.byteValue());
        }
    }

    public static int a() {
        return 7;
    }

    public static int b() {
        return 2;
    }

    public static final byte[] c(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = a;
        if (((b + i) * i) % c != d) {
            a = 98;
            d = 54;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\").digest(this)");
        int i2 = a;
        if ((i2 * (b + i2)) % b() != 0) {
            a = a();
            d = a();
        }
        return bArrDigest;
    }

    public static final String d(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i = a;
        if ((i * (b + i)) % c != 0) {
            a = a();
            b = 98;
        }
        String strJoinToString$default = ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) a.a, 30, (Object) null);
        int i2 = a;
        if ((i2 * (b + i2)) % c != 0) {
            a = 38;
            b = 87;
        }
        return strJoinToString$default;
    }

    public static final String e(byte[] bArr) {
        int i = a;
        if ((i * (b + i)) % c != 0) {
            a = 16;
            int iA = a();
            b = iA;
            int i2 = a;
            if (((iA + i2) * i2) % c != d) {
                a = a();
                d = a();
            }
        }
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(this, Base64.NO_WRAP)");
        return strEncodeToString;
    }
}
