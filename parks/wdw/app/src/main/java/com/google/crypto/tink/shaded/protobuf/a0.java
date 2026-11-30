package com.google.crypto.tink.shaded.protobuf;

import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes35.dex */
public final class a0 {
    static final Charset a = Charset.forName("US-ASCII");
    static final Charset b = Charset.forName(ViewAndSignAgreementFragment.UTF_8);
    static final Charset c = Charset.forName("ISO-8859-1");
    public static final byte[] d;
    public static final ByteBuffer e;
    public static final com.google.crypto.tink.shaded.protobuf.i f;

    public interface a extends i<Boolean> {
    }

    public interface b extends i<Double> {
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T findValueByNumber(int i);
    }

    public interface e {
        boolean a(int i);
    }

    public interface f extends i<Float> {
    }

    public interface g extends i<Integer> {
    }

    public interface h extends i<Long> {
    }

    public interface i<E> extends List<E>, RandomAccess {
        i<E> b(int i);

        boolean isModifiable();

        void n();
    }

    static {
        byte[] bArr = new byte[0];
        d = bArr;
        e = ByteBuffer.wrap(bArr);
        f = com.google.crypto.tink.shaded.protobuf.i.i(bArr);
    }

    static <T> T a(T t) {
        t.getClass();
        return t;
    }

    static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i2, int i3) {
        int iH = h(i3, bArr, i2, i3);
        if (iH == 0) {
            return 1;
        }
        return iH;
    }

    public static int f(long j) {
        return (int) (j ^ (j >>> 32));
    }

    static Object g(Object obj, Object obj2) {
        return ((s0) obj).toBuilder().J1((s0) obj2).buildPartial();
    }

    static int h(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }
}
