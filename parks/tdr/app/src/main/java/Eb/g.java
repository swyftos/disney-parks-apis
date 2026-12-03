package Eb;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0016\u0018\u0000 D2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0013H\u0087\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0010¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J/\u0010*\u001a\u00020'2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0000¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010/H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u0010\u001bJ\u0018\u00103\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\u001dR\"\u00102\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00108\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010;R$\u0010A\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\t\"\u0004\b?\u0010@R\u0011\u0010C\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\bB\u0010\u001b¨\u0006E"}, d2 = {"LEb/g;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "C", "()Ljava/lang/String;", "a", "v", "()LEb/g;", "w", "algorithm", "g", "(Ljava/lang/String;)LEb/g;", "o", "z", "", "pos", "", "q", "(I)B", "index", "j", "m", "()I", "p", "()[B", "LEb/d;", "buffer", "offset", "byteCount", "Lza/G;", "D", "(LEb/d;II)V", "other", "otherOffset", "", "r", "(ILEb/g;II)Z", "s", "(I[BII)Z", "prefix", "y", "(LEb/g;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "b", "(LEb/g;)I", "toString", "[B", "k", "I", "l", "t", "(I)V", "c", "Ljava/lang/String;", "n", "u", "(Ljava/lang/String;)V", "utf8", "x", "size", "d", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class g implements Serializable, Comparable<g> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final g e = new g(new byte[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private transient int hashCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private transient String utf8;

    /* JADX INFO: renamed from: Eb.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\b*\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\b*\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LEb/g$a;", "", "<init>", "()V", "", "", "offset", "byteCount", "LEb/g;", "d", "([BII)LEb/g;", "", "c", "(Ljava/lang/String;)LEb/g;", "Ljava/nio/charset/Charset;", "charset", "b", "(Ljava/lang/String;Ljava/nio/charset/Charset;)LEb/g;", "a", "EMPTY", "LEb/g;", "", "serialVersionUID", "J", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ g e(Companion companion, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = C0323b.c();
            }
            return companion.d(bArr, i, i2);
        }

        public final g a(String str) {
            C1346t.f(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((Fb.b.e(str.charAt(i2)) << 4) + Fb.b.e(str.charAt(i2 + 1)));
            }
            return new g(bArr);
        }

        public final g b(String str, Charset charset) {
            C1346t.f(str, "<this>");
            C1346t.f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C1346t.e(bytes, "this as java.lang.String).getBytes(charset)");
            return new g(bytes);
        }

        public final g c(String str) {
            C1346t.f(str, "<this>");
            g gVar = new g(D.a(str));
            gVar.u(str);
            return gVar;
        }

        public final g d(byte[] bArr, int i, int i2) {
            C1346t.f(bArr, "<this>");
            int iE = C0323b.e(bArr, i2);
            C0323b.b(bArr.length, i, iE);
            return new g(C1314j.l(bArr, i, iE + i));
        }

        private Companion() {
        }
    }

    public g(byte[] data) {
        C1346t.f(data, "data");
        this.data = data;
    }

    public static final g i(String str) {
        return INSTANCE.c(str);
    }

    public String C() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strB = D.b(p());
        u(strB);
        return strB;
    }

    public void D(C0325d buffer, int offset, int byteCount) {
        C1346t.f(buffer, "buffer");
        Fb.b.d(this, buffer, offset, byteCount);
    }

    public String a() {
        return C0322a.b(getData(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(g other) {
        C1346t.f(other, "other");
        int iX = x();
        int iX2 = other.x();
        int iMin = Math.min(iX, iX2);
        for (int i = 0; i < iMin; i++) {
            int iJ = j(i) & 255;
            int iJ2 = other.j(i) & 255;
            if (iJ != iJ2) {
                return iJ < iJ2 ? -1 : 1;
            }
        }
        if (iX == iX2) {
            return 0;
        }
        return iX < iX2 ? -1 : 1;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof g) {
            g gVar = (g) other;
            if (gVar.x() == getData().length && gVar.s(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    public g g(String algorithm) throws NoSuchAlgorithmException {
        C1346t.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, x());
        byte[] digestBytes = messageDigest.digest();
        C1346t.e(digestBytes, "digestBytes");
        return new g(digestBytes);
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        t(iHashCode);
        return iHashCode;
    }

    public final byte j(int index) {
        return q(index);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    public int m() {
        return getData().length;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    public String o() {
        char[] cArr = new char[getData().length * 2];
        int i = 0;
        for (byte b : getData()) {
            int i2 = i + 1;
            cArr[i] = Fb.b.f()[(b >> 4) & 15];
            i += 2;
            cArr[i2] = Fb.b.f()[b & 15];
        }
        return Ua.s.u(cArr);
    }

    public byte[] p() {
        return getData();
    }

    public byte q(int pos) {
        return getData()[pos];
    }

    public boolean r(int offset, g other, int otherOffset, int byteCount) {
        C1346t.f(other, "other");
        return other.s(otherOffset, getData(), offset, byteCount);
    }

    public boolean s(int offset, byte[] other, int otherOffset, int byteCount) {
        C1346t.f(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && C0323b.a(getData(), offset, other, otherOffset, byteCount);
    }

    public final void t(int i) {
        this.hashCode = i;
    }

    public String toString() {
        if (getData().length == 0) {
            return "[size=0]";
        }
        int iC = Fb.b.c(getData(), 64);
        if (iC != -1) {
            String strC = C();
            String strSubstring = strC.substring(0, iC);
            C1346t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strH = Ua.s.H(Ua.s.H(Ua.s.H(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strC.length()) {
                return "[text=" + strH + ']';
            }
            return "[size=" + getData().length + " text=" + strH + "…]";
        }
        if (getData().length <= 64) {
            return "[hex=" + o() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(getData().length);
        sb2.append(" hex=");
        g gVar = this;
        int iD = C0323b.d(gVar, 64);
        if (iD > gVar.getData().length) {
            throw new IllegalArgumentException(("endIndex > length(" + gVar.getData().length + ')').toString());
        }
        if (iD < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iD != gVar.getData().length) {
            gVar = new g(C1314j.l(gVar.getData(), 0, iD));
        }
        sb2.append(gVar.o());
        sb2.append("…]");
        return sb2.toString();
    }

    public final void u(String str) {
        this.utf8 = str;
    }

    public final g v() {
        return g("SHA-1");
    }

    public final g w() {
        return g("SHA-256");
    }

    public final int x() {
        return m();
    }

    public final boolean y(g prefix) {
        C1346t.f(prefix, "prefix");
        return r(0, prefix, 0, prefix.x());
    }

    public g z() {
        for (int i = 0; i < getData().length; i++) {
            byte b = getData()[i];
            if (b >= 65 && b <= 90) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                C1346t.e(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new g(bArrCopyOf);
            }
        }
        return this;
    }
}
