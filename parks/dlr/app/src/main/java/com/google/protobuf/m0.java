package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class m0 {
    static final Charset a = Charset.forName("US-ASCII");
    static final Charset b = Charset.forName("UTF-8");
    static final Charset c = Charset.forName("ISO-8859-1");
    public static final byte[] d;
    public static final ByteBuffer e;
    public static final k f;

    public interface a extends j<Boolean> {
    }

    public interface b extends j<Double> {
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

    public interface f extends j<Float> {
    }

    public interface g extends j<Integer> {
        void addInt(int i);

        @Override // com.google.protobuf.m0.j
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        j<Integer> b2(int i);

        int getInt(int i);

        int setInt(int i, int i2);
    }

    public static class h<F, T> extends AbstractList<T> {
        private final List<F> a;
        private final a<F, T> b;

        public interface a<F, T> {
            T convert(F f);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.a = list;
            this.b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return (T) this.b.convert(this.a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public interface i extends j<Long> {
        @Override // com.google.protobuf.m0.j
        /* JADX INFO: renamed from: b */
        j<Long> b2(int i);
    }

    public interface j<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: b */
        j<E> b2(int i);

        boolean isModifiable();

        void n();
    }

    static {
        byte[] bArr = new byte[0];
        d = bArr;
        e = ByteBuffer.wrap(bArr);
        f = k.m(bArr);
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
        int iK = k(i3, bArr, i2, i3);
        if (iK == 0) {
            return 1;
        }
        return iK;
    }

    public static int f(c cVar) {
        return cVar.getNumber();
    }

    public static int g(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int iF = 1;
        while (it.hasNext()) {
            iF = (iF * 31) + f(it.next());
        }
        return iF;
    }

    public static int h(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static boolean i(byte[] bArr) {
        return d3.s(bArr);
    }

    static Object j(Object obj, Object obj2) {
        return ((k1) obj).toBuilder().mergeFrom((k1) obj2).buildPartial();
    }

    static int k(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    public static String l(byte[] bArr) {
        return new String(bArr, b);
    }
}
