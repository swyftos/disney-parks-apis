package org.bson.types;

import Qb.a;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ObjectId implements Comparable<ObjectId>, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f49796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final short f49797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f49798g = new AtomicInteger(new SecureRandom().nextInt());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char[] f49799h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f49800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f49802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f49803d;

    static {
        try {
            SecureRandom secureRandom = new SecureRandom();
            f49796e = secureRandom.nextInt(16777216);
            f49797f = (short) secureRandom.nextInt(32768);
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public ObjectId() {
        this(new Date());
    }

    private static int b(Date date) {
        return (int) (date.getTime() / 1000);
    }

    private static byte g(int i10) {
        return (byte) i10;
    }

    private static byte i(int i10) {
        return (byte) (i10 >> 8);
    }

    private static byte j(int i10) {
        return (byte) (i10 >> 16);
    }

    private static byte k(int i10) {
        return (byte) (i10 >> 24);
    }

    public static boolean l(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        int length = str.length();
        if (length != 24) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && (cCharAt < 'A' || cCharAt > 'F'))) {
                return false;
            }
        }
        return true;
    }

    private static byte[] m(int i10, int i11, int i12) {
        return new byte[]{k(i10), j(i10), i(i10), g(i10), k(i11), j(i11), i(i11), g(i11), k(i12), j(i12), i(i12), g(i12)};
    }

    private static int n(byte b10, byte b11, byte b12, byte b13) {
        return (b10 << 24) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    private static short o(byte b10, byte b11) {
        return (short) (((b10 & 255) << 8) | (b11 & 255));
    }

    private static byte[] p(String str) {
        if (!l(str)) {
            throw new IllegalArgumentException("invalid hexadecimal representation of an ObjectId: [" + str + "]");
        }
        byte[] bArr = new byte[12];
        for (int i10 = 0; i10 < 12; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) Integer.parseInt(str.substring(i11, i11 + 2), 16);
        }
        return bArr;
    }

    private static byte r(short s10) {
        return (byte) s10;
    }

    private static byte s(short s10) {
        return (byte) (s10 >> 8);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ObjectId objectId) {
        objectId.getClass();
        byte[] bArrT = t();
        byte[] bArrT2 = objectId.t();
        for (int i10 = 0; i10 < 12; i10++) {
            byte b10 = bArrT[i10];
            byte b11 = bArrT2[i10];
            if (b10 != b11) {
                return (b10 & 255) < (b11 & 255) ? -1 : 1;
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
        return this.f49801b == objectId.f49801b && this.f49800a == objectId.f49800a && this.f49802c == objectId.f49802c && this.f49803d == objectId.f49803d;
    }

    public int hashCode() {
        return (((((this.f49800a * 31) + this.f49801b) * 31) + this.f49802c) * 31) + this.f49803d;
    }

    public void q(ByteBuffer byteBuffer) {
        a.c("buffer", byteBuffer);
        a.b("buffer.remaining() >=12", byteBuffer.remaining() >= 12);
        byteBuffer.put(k(this.f49800a));
        byteBuffer.put(j(this.f49800a));
        byteBuffer.put(i(this.f49800a));
        byteBuffer.put(g(this.f49800a));
        byteBuffer.put(j(this.f49802c));
        byteBuffer.put(i(this.f49802c));
        byteBuffer.put(g(this.f49802c));
        byteBuffer.put(s(this.f49803d));
        byteBuffer.put(r(this.f49803d));
        byteBuffer.put(j(this.f49801b));
        byteBuffer.put(i(this.f49801b));
        byteBuffer.put(g(this.f49801b));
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
        int i10 = 0;
        for (byte b10 : t()) {
            int i11 = i10 + 1;
            char[] cArr2 = f49799h;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public ObjectId(Date date) {
        this(b(date), f49798g.getAndIncrement() & 16777215, false);
    }

    public ObjectId(Date date, int i10) {
        this(b(date), i10, true);
    }

    @Deprecated
    public ObjectId(Date date, int i10, short s10, int i11) {
        this(b(date), i10, s10, i11);
    }

    @Deprecated
    public ObjectId(int i10, int i11, short s10, int i12) {
        this(i10, i11, s10, i12, true);
    }

    public ObjectId(int i10, int i11) {
        this(i10, i11, true);
    }

    private ObjectId(int i10, int i11, boolean z10) {
        this(i10, f49796e, f49797f, i11, z10);
    }

    private ObjectId(int i10, int i11, short s10, int i12, boolean z10) {
        if ((i11 & (-16777216)) != 0) {
            throw new IllegalArgumentException("The machine identifier must be between 0 and 16777215 (it must fit in three bytes).");
        }
        if (z10 && (i12 & (-16777216)) != 0) {
            throw new IllegalArgumentException("The counter must be between 0 and 16777215 (it must fit in three bytes).");
        }
        this.f49800a = i10;
        this.f49801b = 16777215 & i12;
        this.f49802c = i11;
        this.f49803d = s10;
    }

    public ObjectId(String str) {
        this(p(str));
    }

    public ObjectId(byte[] bArr) {
        this(ByteBuffer.wrap((byte[]) a.a("bytes has length of 12", bArr, ((byte[]) a.c("bytes", bArr)).length == 12)));
    }

    ObjectId(int i10, int i11, int i12) {
        this(m(i10, i11, i12));
    }

    public ObjectId(ByteBuffer byteBuffer) {
        a.c("buffer", byteBuffer);
        a.b("buffer.remaining() >=12", byteBuffer.remaining() >= 12);
        this.f49800a = n(byteBuffer.get(), byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
        this.f49802c = n((byte) 0, byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
        this.f49803d = o(byteBuffer.get(), byteBuffer.get());
        this.f49801b = n((byte) 0, byteBuffer.get(), byteBuffer.get(), byteBuffer.get());
    }
}
