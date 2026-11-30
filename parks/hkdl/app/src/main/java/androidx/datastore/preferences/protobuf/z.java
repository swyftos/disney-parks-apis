package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f7905a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f7906b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f7907c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f7908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f7909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f7910f;

    public interface a {
        int getNumber();
    }

    public interface b<T extends a> {
        T findValueByNumber(int i6);
    }

    public interface c {
        boolean a(int i6);
    }

    public interface d extends f<Integer> {
    }

    public interface e extends f<Long> {
    }

    public interface f<E> extends List<E>, RandomAccess {
        f<E> b(int i6);

        void k();

        boolean l();
    }

    static {
        byte[] bArr = new byte[0];
        f7908d = bArr;
        f7909e = ByteBuffer.wrap(bArr);
        f7910f = h.i(bArr);
    }

    static <T> T a(T t6) {
        t6.getClass();
        return t6;
    }

    static <T> T b(T t6, String str) {
        if (t6 != null) {
            return t6;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z6) {
        return z6 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i6, int i7) {
        int iH = h(i7, bArr, i6, i7);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    public static int f(long j6) {
        return (int) (j6 ^ (j6 >>> 32));
    }

    static Object g(Object obj, Object obj2) {
        return ((r0) obj).toBuilder().q((r0) obj2).f();
    }

    static int h(int i6, byte[] bArr, int i7, int i8) {
        for (int i9 = i7; i9 < i7 + i8; i9++) {
            i6 = (i6 * 31) + bArr[i9];
        }
        return i6;
    }
}
