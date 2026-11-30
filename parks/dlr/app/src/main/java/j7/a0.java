package j7;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a0 implements r {
    private final r a;

    public a0(r rVar) {
        this.a = rVar;
    }

    @Override // j7.r
    public boolean advancePeekPosition(int i, boolean z) throws IOException {
        return this.a.advancePeekPosition(i, z);
    }

    @Override // j7.r
    public long getLength() {
        return this.a.getLength();
    }

    @Override // j7.r
    public long getPeekPosition() {
        return this.a.getPeekPosition();
    }

    @Override // j7.r
    public long getPosition() {
        return this.a.getPosition();
    }

    @Override // j7.r
    public int peek(byte[] bArr, int i, int i2) throws IOException {
        return this.a.peek(bArr, i, i2);
    }

    @Override // j7.r
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.a.peekFully(bArr, i, i2, z);
    }

    @Override // j7.r, e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.a.read(bArr, i, i2);
    }

    @Override // j7.r
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.a.readFully(bArr, i, i2, z);
    }

    @Override // j7.r
    public void resetPeekPosition() {
        this.a.resetPeekPosition();
    }

    @Override // j7.r
    public int skip(int i) throws IOException {
        return this.a.skip(i);
    }

    @Override // j7.r
    public boolean skipFully(int i, boolean z) throws IOException {
        return this.a.skipFully(i, z);
    }

    @Override // j7.r
    public void advancePeekPosition(int i) throws IOException {
        this.a.advancePeekPosition(i);
    }

    @Override // j7.r
    public void peekFully(byte[] bArr, int i, int i2) throws IOException {
        this.a.peekFully(bArr, i, i2);
    }

    @Override // j7.r
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.a.readFully(bArr, i, i2);
    }

    @Override // j7.r
    public void skipFully(int i) throws IOException {
        this.a.skipFully(i);
    }
}
