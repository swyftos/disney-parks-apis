package org.bson.types;

import Qb.a;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ObjectId implements Comparable<ObjectId>, Serializable {
    private static final int e;
    private static final short f;
    private static final AtomicInteger g = new AtomicInteger(new SecureRandom().nextInt());
    private static final char[] h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private final int a;
    private final int b;
    private final int c;
    private final short d;

    static {
        try {
            SecureRandom secureRandom = new SecureRandom();
            e = secureRandom.nextInt(16777216);
            f = (short) secureRandom.nextInt(32768);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public ObjectId() {
        this(new Date());
    }

    private static int b(Date date) {
        return (int) (date.getTime() / 1000);
    }

    private static byte g(int i) {
        return (byte) i;
    }

    private static byte i(int i) {
        return (byte) (i >> 8);
    }

    private static byte j(int i) {
        return (byte) (i >> 16);
    }

    private static byte k(int i) {
        return (byte) (i >> 24);
    }

    public static boolean l(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        int length = str.length();
        if (length != 24) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && (cCharAt < 'A' || cCharAt > 'F'))) {
                return false;
            }
        }
        return true;
    }

    private static byte[] m(int i, int i2, int i3) {
        return new byte[]{k(i), j(i), i(i), g(i), k(i2), j(i2), i(i2), g(i2), k(i3), j(i3), i(i3), g(i3)};
    }

    private static int n(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    private static short o(byte b, byte b2) {
        return (short) (((b & 255) << 8) | (b2 & 255));
    }

    private static byte[] p(String str) {
        if (!l(str)) {
            throw new IllegalArgumentException("invalid hexadecimal representation of an ObjectId: [" + str + "]");
        }
        byte[] bArr = new byte[12];
        for (int i = 0; i < 12; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    private static byte r(short s) {
        return (byte) s;
    }

    private static byte s(short s) {
        return (byte) (s >> 8);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ObjectId objectId) {
        objectId.getClass();
        byte[] bArrT = t();
        byte[] bArrT2 = objectId.t();
        for (int i = 0; i < 12; i++) {
            byte b = bArrT[i];
            byte b2 = bArrT2[i];
            if (b != b2) {
                return (b & 255) < (b2 & 255) ? -1 : 1;
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ObjectId.class != obj.getClass()) {
            return false;
        }
        ObjectId objectId = (ObjectId) obj;
        return this.b == objectId.b && this.a == objectId.a && this.c == objectId.c && this.d == objectId.d;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public void q(ByteBuffer byteBuffer) {
        a.c("buffer", byteBuffer);
        a.b("buffer.remaining() >=12", byteBuffer.remaining() >= 12);
        byteBuffer.put(k(this.a));
        byteBuffer.put(j(this.a));
        byteBuffer.put(i(this.a));
        byteBuffer.put(g(this.a));
        byteBuffer.put(j(this.c));
        byteBuffer.put(i(this.c));
        byteBuffer.put(g(this.c));
        byteBuffer.put(s(this.d));
        byteBuffer.put(r(this.d));
        byteBuffer.put(j(this.b));
        byteBuffer.put(i(this.b));
        byteBuffer.put(g(this.b));
    }

    public byte[] t() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        q(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public String toString() {
        return u();
    }

    public String u() {
        char[] cArr = new char[24];
        int i = 0;
        for (byte b : t()) {
            int i2 = i + 1;
            char[] cArr2 = h;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public ObjectId(Date date) {
        this(b(date), g.getAndIncrement() & 16777215, false);
    }

    public ObjectId(Date date, int i) {
        this(b(date), i, true);
    }

    @Deprecated
    public ObjectId(Date date, int i, short s, int i2) {
        this(b(date), i, s, i2);
    }

    @Deprecated
    public ObjectId(int i, int i2, short s, int i3) {
        this(i, i2, s, i3, true);
    }

    public ObjectId(int i, int i2) {
        this(i, i2, true);
    }

    private ObjectId(int i, int i2, boolean z) {
        this(i, e, f, i2, z);
    }

    private ObjectId(int i, int i2, short s, int i3, boolean z) {
        if ((i2 & (-16777216)) != 0) {
            throw new IllegalArgumentException("The machine identifier must be between 0 and 16777215 (it must fit in three bytes).");
        }
        if (z && (i3 & (-16777216)) != 0) {
            throw new IllegalArgumentException("The counter must be between 0 and 16777215 (it must fit in three bytes).");
        }
        this.a = i;
        this.b = 16777215 & i3;
        this.c = i2;
        this.d = s;
    }

    public ObjectId(String str) {
        this(p(str));
    }

    public ObjectId(byte[] bArr) {
        this(ByteBuffer.wrap((byte[]) a.a("bytes has length of 12", bArr, ((byte[]) a.c("bytes", bArr)).length == 12)));
    }

    ObjectId(int i, int i2, int i3) {
        this(m(i, i2, i3));
    }

    public ObjectId(ByteBuffer byteBuffer) {
        a.c("buffer", byteBuffer);
        a.b("buffer.remaining() >=12", byteBuffer.remaining() >= 12);
        this.a = n(byteBuffer.get(), byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
        this.c = n((byte) 0, byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
        this.d = o(byteBuffer.get(), byteBuffer.get());
        this.b = n((byte) 0, byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
    }
}
