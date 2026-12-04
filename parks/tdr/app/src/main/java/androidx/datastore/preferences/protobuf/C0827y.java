package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0827y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f9007a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f9008b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f9009c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f9010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f9011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC0811h f9012f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$a */
    /* JADX INFO: compiled from: Internal.java */
    public interface a extends i<Boolean> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$b */
    /* JADX INFO: compiled from: Internal.java */
    public interface b extends i<Double> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$c */
    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$d */
    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        T findValueByNumber(int i5);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$e */
    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean a(int i5);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$f */
    /* JADX INFO: compiled from: Internal.java */
    public interface f extends i<Float> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$g */
    /* JADX INFO: compiled from: Internal.java */
    public interface g extends i<Integer> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$h */
    /* JADX INFO: compiled from: Internal.java */
    public interface h extends i<Long> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$i */
    /* JADX INFO: compiled from: Internal.java */
    public interface i<E> extends List<E>, RandomAccess {
        boolean B();

        i<E> H(int i5);

        void o();
    }

    static {
        byte[] bArr = new byte[0];
        f9010d = bArr;
        f9011e = ByteBuffer.wrap(bArr);
        f9012f = AbstractC0811h.i(bArr);
    }

    static <T> T a(T t5) {
        t5.getClass();
        return t5;
    }

    static <T> T b(T t5, String str) {
        if (t5 != null) {
            return t5;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z4) {
        return z4 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i5, int i6) {
        int iH = h(i6, bArr, i5, i6);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    public static int f(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }

    static Object g(Object obj, Object obj2) {
        return ((P) obj).toBuilder().a((P) obj2).G();
    }

    static int h(int i5, byte[] bArr, int i6, int i7) {
        for (int i8 = i6; i8 < i6 + i7; i8++) {
            i5 = (i5 * 31) + bArr[i8];
        }
        return i5;
    }
}
