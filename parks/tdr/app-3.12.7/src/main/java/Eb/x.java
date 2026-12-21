package Eb;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0010¢\u0006\u0004\b!\u0010\"J/\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0003H\u0010¢\u0006\u0004\b*\u0010\u001bJ\u001a\u0010,\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"LEb/x;", "LEb/g;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "I", "()LEb/g;", "", "a", "()Ljava/lang/String;", "o", "B", "algorithm", "g", "(Ljava/lang/String;)LEb/g;", "", "pos", "", "q", "(I)B", "m", "()I", "H", "()[B", "LEb/d;", "buffer", "offset", "byteCount", "Lza/G;", "D", "(LEb/d;II)V", "other", "otherOffset", "", "r", "(ILEb/g;II)Z", "s", "(I[BII)Z", "p", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "f", "[[B", "G", "()[[B", "[I", "F", "()[I", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class x extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final transient byte[][] segments;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(byte[][] segments, int[] directory) {
        super(g.f1911e.getData());
        C4448t.f(segments, "segments");
        C4448t.f(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final g I() {
        return new g(H());
    }

    @Override // Eb.g
    public g B() {
        return I().B();
    }

    @Override // Eb.g
    public void D(C0797d buffer, int offset, int byteCount) {
        C4448t.f(buffer, "buffer");
        int i10 = offset + byteCount;
        int iB = Fb.c.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            int i14 = i13 + (offset - i11);
            v vVar = new v(getSegments()[iB], i14, i14 + iMin, true, false);
            v vVar2 = buffer.head;
            if (vVar2 == null) {
                vVar.prev = vVar;
                vVar.next = vVar;
                buffer.head = vVar;
            } else {
                C4448t.c(vVar2);
                v vVar3 = vVar2.prev;
                C4448t.c(vVar3);
                vVar3.c(vVar);
            }
            offset += iMin;
            iB++;
        }
        buffer.a1(buffer.getSize() + ((long) byteCount));
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    public byte[] H() {
        byte[] bArr = new byte[x()];
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            int i15 = i14 - i11;
            C4416j.e(getSegments()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // Eb.g
    public String a() {
        return I().a();
    }

    @Override // Eb.g
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof g) {
            g gVar = (g) other;
            if (gVar.x() == x() && r(0, gVar, 0, x())) {
                return true;
            }
        }
        return false;
    }

    @Override // Eb.g
    public g g(String algorithm) throws NoSuchAlgorithmException {
        C4448t.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = getDirectory()[length + i10];
            int i13 = getDirectory()[i10];
            messageDigest.update(getSegments()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        C4448t.c(bArrDigest);
        return new g(bArrDigest);
    }

    @Override // Eb.g
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            byte[] bArr = getSegments()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        t(i11);
        return i11;
    }

    @Override // Eb.g
    public int m() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // Eb.g
    public String o() {
        return I().o();
    }

    @Override // Eb.g
    public byte[] p() {
        return H();
    }

    @Override // Eb.g
    public byte q(int pos) {
        C0795b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iB = Fb.c.b(this, pos);
        return getSegments()[iB][(pos - (iB == 0 ? 0 : getDirectory()[iB - 1])) + getDirectory()[getSegments().length + iB]];
    }

    @Override // Eb.g
    public boolean r(int offset, g other, int otherOffset, int byteCount) {
        C4448t.f(other, "other");
        if (offset < 0 || offset > x() - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iB = Fb.c.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!other.s(otherOffset, getSegments()[iB], i13 + (offset - i11), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // Eb.g
    public boolean s(int offset, byte[] other, int otherOffset, int byteCount) {
        C4448t.f(other, "other");
        if (offset < 0 || offset > x() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iB = Fb.c.b(this, offset);
        while (offset < i10) {
            int i11 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i12 = getDirectory()[iB] - i11;
            int i13 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!C0795b.a(getSegments()[iB], i13 + (offset - i11), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // Eb.g
    public String toString() {
        return I().toString();
    }
}
