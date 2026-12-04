package Eb;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0010¢\u0006\u0004\b!\u0010\"J/\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0003H\u0010¢\u0006\u0004\b*\u0010\u001bJ\u001a\u0010,\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"LEb/x;", "LEb/g;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "J", "()LEb/g;", "", "a", "()Ljava/lang/String;", "o", "z", "algorithm", "g", "(Ljava/lang/String;)LEb/g;", "", "pos", "", "q", "(I)B", "m", "()I", "H", "()[B", "LEb/d;", "buffer", "offset", "byteCount", "Lza/G;", "D", "(LEb/d;II)V", "other", "otherOffset", "", "r", "(ILEb/g;II)Z", "s", "(I[BII)Z", "p", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "f", "[[B", "G", "()[[B", "[I", "E", "()[I", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class x extends g {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final transient byte[][] segments;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(byte[][] segments, int[] directory) {
        super(g.e.getData());
        C1346t.f(segments, "segments");
        C1346t.f(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final g J() {
        return new g(H());
    }

    @Override // Eb.g
    public void D(C0325d buffer, int offset, int byteCount) {
        C1346t.f(buffer, "buffer");
        int i = offset + byteCount;
        int iB = Fb.c.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            int i5 = i4 + (offset - i2);
            v vVar = new v(getSegments()[iB], i5, i5 + iMin, true, false);
            v vVar2 = buffer.head;
            if (vVar2 == null) {
                vVar.prev = vVar;
                vVar.next = vVar;
                buffer.head = vVar;
            } else {
                C1346t.c(vVar2);
                v vVar3 = vVar2.prev;
                C1346t.c(vVar3);
                vVar3.c(vVar);
            }
            offset += iMin;
            iB++;
        }
        buffer.a1(buffer.getSize() + ((long) byteCount));
    }

    /* JADX INFO: renamed from: E, reason: from getter */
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
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory()[length + i];
            int i5 = getDirectory()[i];
            int i6 = i5 - i2;
            C1314j.e(getSegments()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // Eb.g
    public String a() {
        return J().a();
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
        C1346t.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = getDirectory()[length + i];
            int i4 = getDirectory()[i];
            messageDigest.update(getSegments()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digestBytes = messageDigest.digest();
        C1346t.e(digestBytes, "digestBytes");
        return new g(digestBytes);
    }

    @Override // Eb.g
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory()[length + i];
            int i5 = getDirectory()[i];
            byte[] bArr = getSegments()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        t(i2);
        return i2;
    }

    @Override // Eb.g
    public int m() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // Eb.g
    public String o() {
        return J().o();
    }

    @Override // Eb.g
    public byte[] p() {
        return H();
    }

    @Override // Eb.g
    public byte q(int pos) {
        C0323b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iB = Fb.c.b(this, pos);
        return getSegments()[iB][(pos - (iB == 0 ? 0 : getDirectory()[iB - 1])) + getDirectory()[getSegments().length + iB]];
    }

    @Override // Eb.g
    public boolean r(int offset, g other, int otherOffset, int byteCount) {
        C1346t.f(other, "other");
        if (offset < 0 || offset > x() - byteCount) {
            return false;
        }
        int i = byteCount + offset;
        int iB = Fb.c.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            if (!other.s(otherOffset, getSegments()[iB], i4 + (offset - i2), iMin)) {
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
        C1346t.f(other, "other");
        if (offset < 0 || offset > x() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i = byteCount + offset;
        int iB = Fb.c.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            if (!C0323b.a(getSegments()[iB], i4 + (offset - i2), other, otherOffset, iMin)) {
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
        return J().toString();
    }

    @Override // Eb.g
    public g z() {
        return J().z();
    }
}
