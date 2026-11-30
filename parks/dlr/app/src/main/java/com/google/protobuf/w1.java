package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class w1 extends j.i {
    private final ByteBuffer e;

    w1(ByteBuffer byteBuffer) {
        m0.b(byteBuffer, "buffer");
        this.e = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private ByteBuffer Z(int i, int i2) {
        if (i < this.e.position() || i2 > this.e.limit() || i > i2) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        ByteBuffer byteBufferSlice = this.e.slice();
        p0.b(byteBufferSlice, i - this.e.position());
        p0.a(byteBufferSlice, i2 - this.e.position());
        return byteBufferSlice;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private Object writeReplace() {
        return j.l(this.e.slice());
    }

    @Override // com.google.protobuf.j
    public k B() {
        return k.l(this.e, true);
    }

    @Override // com.google.protobuf.j
    protected int C(int i, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + this.e.get(i4);
        }
        return i;
    }

    @Override // com.google.protobuf.j
    protected int D(int i, int i2, int i3) {
        return d3.u(i, this.e, i2, i3 + i2);
    }

    @Override // com.google.protobuf.j
    public j G(int i, int i2) {
        try {
            return new w1(Z(i, i2));
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.google.protobuf.j
    protected String L(Charset charset) {
        byte[] bArrH;
        int length;
        int iArrayOffset;
        if (this.e.hasArray()) {
            bArrH = this.e.array();
            iArrayOffset = this.e.arrayOffset() + this.e.position();
            length = this.e.remaining();
        } else {
            bArrH = H();
            length = bArrH.length;
            iArrayOffset = 0;
        }
        return new String(bArrH, iArrayOffset, length, charset);
    }

    @Override // com.google.protobuf.j
    void U(i iVar) throws IOException {
        iVar.a(this.e.slice());
    }

    @Override // com.google.protobuf.j.i
    boolean X(j jVar, int i, int i2) {
        return G(0, i2).equals(jVar.G(i, i2 + i));
    }

    @Override // com.google.protobuf.j
    public ByteBuffer d() {
        return this.e.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (size() != jVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof w1) {
            return this.e.equals(((w1) obj).e);
        }
        return obj instanceof h2 ? obj.equals(this) : this.e.equals(jVar.d());
    }

    @Override // com.google.protobuf.j
    public byte f(int i) {
        try {
            return this.e.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.google.protobuf.j
    protected void s(byte[] bArr, int i, int i2, int i3) {
        ByteBuffer byteBufferSlice = this.e.slice();
        p0.b(byteBufferSlice, i);
        byteBufferSlice.get(bArr, i2, i3);
    }

    @Override // com.google.protobuf.j
    public int size() {
        return this.e.remaining();
    }

    @Override // com.google.protobuf.j
    public byte v(int i) {
        return f(i);
    }

    @Override // com.google.protobuf.j
    public boolean y() {
        return d3.r(this.e);
    }
}
