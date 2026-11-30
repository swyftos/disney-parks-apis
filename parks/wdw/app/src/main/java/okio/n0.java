package okio;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001aH\u0010¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0010¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J'\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0010¢\u0006\u0004\b,\u0010-J/\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J/\u00103\u001a\u0002002\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u00107J!\u00108\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u0003H\u0010¢\u0006\u0004\b9\u0010&J\u001a\u0010;\u001a\u0002002\b\u0010.\u001a\u0004\u0018\u00010:H\u0096\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010$J\u000f\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lokio/n0;", "Lokio/g;", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "segments", _UrlKt.FRAGMENT_ENCODE_SET, "directory", "<init>", "([[B[I)V", "Q", "()Lokio/g;", "Ljava/lang/Object;", "writeReplace", "()Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "charset", _UrlKt.FRAGMENT_ENCODE_SET, "G", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "a", "()Ljava/lang/String;", "o", "J", "algorithm", "e", "(Ljava/lang/String;)Lokio/g;", _UrlKt.FRAGMENT_ENCODE_SET, "beginIndex", "endIndex", "H", "(II)Lokio/g;", "pos", _UrlKt.FRAGMENT_ENCODE_SET, "t", "(I)B", "k", "()I", "K", "()[B", "Lokio/e;", "buffer", "offset", "byteCount", _UrlKt.FRAGMENT_ENCODE_SET, "N", "(Lokio/e;II)V", "other", "otherOffset", _UrlKt.FRAGMENT_ENCODE_SET, "z", "(ILokio/g;II)Z", "A", "(I[BII)Z", "fromIndex", "q", "([BI)I", "v", "s", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "f", "[[B", "P", "()[[B", "g", "[I", "O", "()[I", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"})
public final class n0 extends g {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final transient byte[][] segments;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull byte[][] bArr, @NotNull int[] iArr) {
        super(g.e.getData());
        Intrinsics.checkNotNullParameter(bArr, "segments");
        Intrinsics.checkNotNullParameter(iArr, "directory");
        this.segments = bArr;
        this.directory = iArr;
    }

    private final g Q() {
        return new g(K());
    }

    private final Object writeReplace() {
        g gVarQ = Q();
        Intrinsics.checkNotNull(gVarQ, "null cannot be cast to non-null type java.lang.Object");
        return gVarQ;
    }

    @Override // okio.g
    public boolean A(int offset, @NotNull byte[] other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (offset < 0 || offset > size() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i = byteCount + offset;
        int iB = ep0.g.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            if (!b.a(getSegments()[iB], i4 + (offset - i2), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // okio.g
    @NotNull
    public String G(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return Q().G(charset);
    }

    @Override // okio.g
    @NotNull
    public g H(int beginIndex, int endIndex) {
        int iE = b.e(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (iE > size()) {
            throw new IllegalArgumentException(("endIndex=" + iE + " > length(" + size() + ')').toString());
        }
        int i = iE - beginIndex;
        if (i < 0) {
            throw new IllegalArgumentException(("endIndex=" + iE + " < beginIndex=" + beginIndex).toString());
        }
        if (beginIndex == 0 && iE == size()) {
            return this;
        }
        if (beginIndex == iE) {
            return g.e;
        }
        int iB = ep0.g.b(this, beginIndex);
        int iB2 = ep0.g.b(this, iE - 1);
        byte[][] bArr = (byte[][]) ArraysKt.copyOfRange(getSegments(), iB, iB2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iB <= iB2) {
            int i2 = iB;
            int i3 = 0;
            while (true) {
                iArr[i3] = Math.min(getDirectory()[i2] - beginIndex, i);
                int i4 = i3 + 1;
                iArr[i3 + bArr.length] = getDirectory()[getSegments().length + i2];
                if (i2 == iB2) {
                    break;
                }
                i2++;
                i3 = i4;
            }
        }
        int i5 = iB != 0 ? getDirectory()[iB - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (beginIndex - i5);
        return new n0(bArr, iArr);
    }

    @Override // okio.g
    @NotNull
    public g J() {
        return Q().J();
    }

    @Override // okio.g
    @NotNull
    public byte[] K() {
        byte[] bArr = new byte[size()];
        int length = getSegments().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = getDirectory()[length + i];
            int i5 = getDirectory()[i];
            int i6 = i5 - i2;
            ArraysKt.copyInto(getSegments()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // okio.g
    public void N(@NotNull e buffer, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i = offset + byteCount;
        int iB = ep0.g.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            int i5 = i4 + (offset - i2);
            l0 l0Var = new l0(getSegments()[iB], i5, i5 + iMin, true, false);
            l0 l0Var2 = buffer.head;
            if (l0Var2 == null) {
                l0Var.prev = l0Var;
                l0Var.next = l0Var;
                buffer.head = l0Var;
            } else {
                Intrinsics.checkNotNull(l0Var2);
                l0 l0Var3 = l0Var2.prev;
                Intrinsics.checkNotNull(l0Var3);
                l0Var3.c(l0Var);
            }
            offset += iMin;
            iB++;
        }
        buffer.q0(buffer.getSize() + ((long) byteCount));
    }

    @NotNull
    /* JADX INFO: renamed from: O, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    @NotNull
    /* JADX INFO: renamed from: P, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    @Override // okio.g
    @NotNull
    public String a() {
        return Q().a();
    }

    @Override // okio.g
    @NotNull
    public g e(@NotNull String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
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
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new g(bArrDigest);
    }

    @Override // okio.g
    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof g) {
            g gVar = (g) other;
            if (gVar.size() == size() && z(0, gVar, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.g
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
        B(i2);
        return i2;
    }

    @Override // okio.g
    public int k() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // okio.g
    @NotNull
    public String o() {
        return Q().o();
    }

    @Override // okio.g
    public int q(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Q().q(other, fromIndex);
    }

    @Override // okio.g
    @NotNull
    public byte[] s() {
        return K();
    }

    @Override // okio.g
    public byte t(int pos) {
        b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iB = ep0.g.b(this, pos);
        return getSegments()[iB][(pos - (iB == 0 ? 0 : getDirectory()[iB - 1])) + getDirectory()[getSegments().length + iB]];
    }

    @Override // okio.g
    @NotNull
    public String toString() {
        return Q().toString();
    }

    @Override // okio.g
    public int v(@NotNull byte[] other, int fromIndex) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Q().v(other, fromIndex);
    }

    @Override // okio.g
    public boolean z(int offset, @NotNull g other, int otherOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (offset < 0 || offset > size() - byteCount) {
            return false;
        }
        int i = byteCount + offset;
        int iB = ep0.g.b(this, offset);
        while (offset < i) {
            int i2 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i3 = getDirectory()[iB] - i2;
            int i4 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i, i3 + i2) - offset;
            if (!other.A(otherOffset, getSegments()[iB], i4 + (offset - i2), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }
}
