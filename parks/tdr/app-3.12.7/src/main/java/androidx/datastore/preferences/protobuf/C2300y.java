package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2300y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f18359a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f18360b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f18361c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f18362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f18363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC2284h f18364f;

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
        T findValueByNumber(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$e */
    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean a(int i10);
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
        boolean A();

        i<E> F(int i10);

        void o();
    }

    static {
        byte[] bArr = new byte[0];
        f18362d = bArr;
        f18363e = ByteBuffer.wrap(bArr);
        f18364f = AbstractC2284h.i(bArr);
    }

    static <T> T a(T t10) {
        t10.getClass();
        return t10;
    }

    static <T> T b(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i10, int i11) {
        int iH = h(i11, bArr, i10, i11);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    public static int f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    static Object g(Object obj, Object obj2) {
        return ((P) obj).toBuilder().a((P) obj2).H();
    }

    static int h(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
