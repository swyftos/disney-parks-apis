package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n14 extends wy0 {
    public long d;
    public long e;
    public final ByteBuffer a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
    public final int b = 16;
    public final int c = 16;
    public int f = 0;

    public n14(int i) {
        long j = i;
        this.d = j;
        this.e = j;
    }

    @Override // com.snap.camerakit.internal.w23
    public final w23 a(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN);
        if (byteBufferOrder.remaining() <= this.a.remaining()) {
            this.a.put(byteBufferOrder);
            if (this.a.remaining() < 8) {
                this.a.flip();
                while (this.a.remaining() >= this.c) {
                    e(this.a);
                }
                this.a.compact();
            }
            return this;
        }
        int iPosition = this.b - this.a.position();
        for (int i3 = 0; i3 < iPosition; i3++) {
            this.a.put(byteBufferOrder.get());
        }
        this.a.flip();
        while (this.a.remaining() >= this.c) {
            e(this.a);
        }
        this.a.compact();
        while (byteBufferOrder.remaining() >= this.c) {
            e(byteBufferOrder);
        }
        this.a.put(byteBufferOrder);
        return this;
    }

    @Override // com.snap.camerakit.internal.w23
    public final w23 b(byte b) {
        this.a.put(b);
        if (this.a.remaining() < 8) {
            this.a.flip();
            while (this.a.remaining() >= this.c) {
                e(this.a);
            }
            this.a.compact();
        }
        return this;
    }

    public final void e(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
        this.d = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.e;
        this.d = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
        this.e = jRotateLeft3;
        this.e = ((Long.rotateLeft(jRotateLeft3, 31) + this.d) * 5) + 944331445;
        this.f += 16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.snap.camerakit.internal.w23
    public final oi2 a() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        this.a.flip();
        while (this.a.remaining() >= this.c) {
            e(this.a);
        }
        this.a.compact();
        this.a.flip();
        if (this.a.remaining() > 0) {
            ByteBuffer byteBuffer = this.a;
            this.f = byteBuffer.remaining() + this.f;
            long j8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j = 0;
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer2 = this.a;
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 2:
                    j2 = 0;
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer3 = this.a;
                    byteBuffer3.position(byteBuffer3.limit());
                    break;
                case 3:
                    j3 = 0;
                    j2 = j3 ^ (((long) (byteBuffer.get(2) & UByte.MAX_VALUE)) << 16);
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer4 = this.a;
                    byteBuffer4.position(byteBuffer4.limit());
                    break;
                case 4:
                    j4 = 0;
                    j3 = (((long) (byteBuffer.get(3) & UByte.MAX_VALUE)) << 24) ^ j4;
                    j2 = j3 ^ (((long) (byteBuffer.get(2) & UByte.MAX_VALUE)) << 16);
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer5 = this.a;
                    byteBuffer5.position(byteBuffer5.limit());
                    break;
                case 5:
                    j5 = 0;
                    j4 = j5 ^ (((long) (byteBuffer.get(4) & UByte.MAX_VALUE)) << 32);
                    j3 = (((long) (byteBuffer.get(3) & UByte.MAX_VALUE)) << 24) ^ j4;
                    j2 = j3 ^ (((long) (byteBuffer.get(2) & UByte.MAX_VALUE)) << 16);
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer6 = this.a;
                    byteBuffer6.position(byteBuffer6.limit());
                    break;
                case 6:
                    j6 = 0;
                    j5 = (((long) (byteBuffer.get(5) & UByte.MAX_VALUE)) << 40) ^ j6;
                    j4 = j5 ^ (((long) (byteBuffer.get(4) & UByte.MAX_VALUE)) << 32);
                    j3 = (((long) (byteBuffer.get(3) & UByte.MAX_VALUE)) << 24) ^ j4;
                    j2 = j3 ^ (((long) (byteBuffer.get(2) & UByte.MAX_VALUE)) << 16);
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer7 = this.a;
                    byteBuffer7.position(byteBuffer7.limit());
                    break;
                case 7:
                    j6 = ((long) (byteBuffer.get(6) & UByte.MAX_VALUE)) << 48;
                    j5 = (((long) (byteBuffer.get(5) & UByte.MAX_VALUE)) << 40) ^ j6;
                    j4 = j5 ^ (((long) (byteBuffer.get(4) & UByte.MAX_VALUE)) << 32);
                    j3 = (((long) (byteBuffer.get(3) & UByte.MAX_VALUE)) << 24) ^ j4;
                    j2 = j3 ^ (((long) (byteBuffer.get(2) & UByte.MAX_VALUE)) << 16);
                    j = j2 ^ (((long) (byteBuffer.get(1) & UByte.MAX_VALUE)) << 8);
                    j7 = j ^ ((long) (byteBuffer.get(0) & UByte.MAX_VALUE));
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer8 = this.a;
                    byteBuffer8.position(byteBuffer8.limit());
                    break;
                case 8:
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer9 = this.a;
                    byteBuffer9.position(byteBuffer9.limit());
                    break;
                case 9:
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer10 = this.a;
                    byteBuffer10.position(byteBuffer10.limit());
                    break;
                case 10:
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer11 = this.a;
                    byteBuffer11.position(byteBuffer11.limit());
                    break;
                case 11:
                    j8 ^= ((long) (byteBuffer.get(10) & UByte.MAX_VALUE)) << 16;
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer12 = this.a;
                    byteBuffer12.position(byteBuffer12.limit());
                    break;
                case 12:
                    j8 ^= ((long) (byteBuffer.get(11) & UByte.MAX_VALUE)) << 24;
                    j8 ^= ((long) (byteBuffer.get(10) & UByte.MAX_VALUE)) << 16;
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer13 = this.a;
                    byteBuffer13.position(byteBuffer13.limit());
                    break;
                case 13:
                    j8 ^= ((long) (byteBuffer.get(12) & UByte.MAX_VALUE)) << 32;
                    j8 ^= ((long) (byteBuffer.get(11) & UByte.MAX_VALUE)) << 24;
                    j8 ^= ((long) (byteBuffer.get(10) & UByte.MAX_VALUE)) << 16;
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer14 = this.a;
                    byteBuffer14.position(byteBuffer14.limit());
                    break;
                case 14:
                    j8 ^= ((long) (byteBuffer.get(13) & UByte.MAX_VALUE)) << 40;
                    j8 ^= ((long) (byteBuffer.get(12) & UByte.MAX_VALUE)) << 32;
                    j8 ^= ((long) (byteBuffer.get(11) & UByte.MAX_VALUE)) << 24;
                    j8 ^= ((long) (byteBuffer.get(10) & UByte.MAX_VALUE)) << 16;
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer15 = this.a;
                    byteBuffer15.position(byteBuffer15.limit());
                    break;
                case 15:
                    j8 = ((long) (byteBuffer.get(14) & UByte.MAX_VALUE)) << 48;
                    j8 ^= ((long) (byteBuffer.get(13) & UByte.MAX_VALUE)) << 40;
                    j8 ^= ((long) (byteBuffer.get(12) & UByte.MAX_VALUE)) << 32;
                    j8 ^= ((long) (byteBuffer.get(11) & UByte.MAX_VALUE)) << 24;
                    j8 ^= ((long) (byteBuffer.get(10) & UByte.MAX_VALUE)) << 16;
                    j8 ^= ((long) (byteBuffer.get(9) & UByte.MAX_VALUE)) << 8;
                    j8 ^= (long) (byteBuffer.get(8) & UByte.MAX_VALUE);
                    j7 = byteBuffer.getLong();
                    this.d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.d;
                    this.e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    ByteBuffer byteBuffer16 = this.a;
                    byteBuffer16.position(byteBuffer16.limit());
                    break;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
        long j9 = this.d;
        long j10 = this.f;
        long j11 = j9 ^ j10;
        long j12 = j10 ^ this.e;
        long j13 = j11 + j12;
        long j14 = j12 + j13;
        long j15 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
        long j16 = (j15 ^ (j15 >>> 33)) * (-4265267296055464877L);
        long j17 = (j14 ^ (j14 >>> 33)) * (-49064778989728563L);
        long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
        long j19 = j18 ^ (j18 >>> 33);
        long j20 = (j16 ^ (j16 >>> 33)) + j19;
        this.d = j20;
        this.e = j19 + j20;
        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array();
        char[] cArr = zs2.a;
        return new oi2(bArrArray);
    }
}
