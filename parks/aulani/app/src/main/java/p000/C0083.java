package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςςςςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0083 {
    /* JADX INFO: renamed from: Ъ042A042A042AЪ042AЪ, reason: contains not printable characters */
    private static final String m622042A042A042A042A(List<String> list) {
        return CollectionsKt.joinToString$default(list, C0441.m1559040F040F040F("2", (char) (C0419.m1520046D046D046D() ^ 402053415), (char) (C0419.m1520046D046D046D() ^ 402053599)), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: renamed from: Ъ042A042AЪ042A042AЪ, reason: contains not printable characters */
    private static final List<String> m623042A042A042A042A(String str) {
        List listSplit$default = StringsKt.split$default(str, new String[]{C0441.m1559040F040F040F("#", (char) (C0419.m1520046D046D046D() ^ 402053400), (char) (C0420.m1522046D046D() ^ 831682824))}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty()) {
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    return CollectionsKt.take(listSplit$default, listIterator.nextIndex() + 1);
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: Ъ042AЪ042A042A042AЪ, reason: contains not printable characters */
    public static final byte[] m624042A042A042A042A(byte[][] bArr) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("\f\u0007'AupQx4y\u0004*B<T'y@l\u0002\f=e<WX=:\u000b\u001ag7\u0019", (char) (C0420.m1522046D046D() ^ 831683046), (char) (C0419.m1520046D046D046D() ^ 402053549), (char) (C0420.m1522046D046D() ^ 831682819)));
        String strM626042A042A042A042A = m626042A042A042A042A(bArr);
        Charset charset = Charsets.UTF_8;
        if (strM626042A042A042A042A == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("\u001d%\u001d\u001eR\u0017\u0016$%'-Y\u001d!\\! 35a73d466u8@89mCIA7r>6L8\u0006E;IC\u000b1SRJPJ", (char) (C0418.m1516046D046D046D() ^ 1672317475), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        }
        byte[] bytes = strM626042A042A042A042A.getBytes(charset);
        Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("#naaj\u0016Vg\u0013\\RfP\u001cYMYQ\u0017;[XNRJ\u000b\u000fGDR\u001fUO?L\u007f:>6FF7Ex", (char) (C0418.m1516046D046D046D() ^ 1672317625), (char) (C0419.m1520046D046D046D() ^ 402053586), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return bytes;
    }

    /* JADX INFO: renamed from: Ъ042AЪЪ042A042AЪ, reason: contains not printable characters */
    public static final byte[][] m625042A042A042A(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("X(\u001b\u001b$S\u0015 \u001c\u0019l\u000b\u001c\r\\Yj\r\u000f\u0007s\u0019\u0012\u0012\u0002\t", (char) (C0421.m1523046D046D046D046D() ^ (-2116079762)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        return m629042A042A(m623042A042A042A042A(str));
    }

    /* JADX INFO: renamed from: ЪЪ042A042A042A042AЪ, reason: contains not printable characters */
    public static final String m626042A042A042A042A(byte[][] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("+zmmv&uoA_pa1.Lli_c[9[]UBg``PW", (char) (C0419.m1520046D046D046D() ^ 402053564), (char) (C0421.m1523046D046D046D046D() ^ (-2116079672)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return m622042A042A042A042A(m628042A042A042A(bArr));
    }

    /* JADX INFO: renamed from: ЪЪ042AЪ042A042AЪ, reason: contains not printable characters */
    public static final byte[][] m627042A042A042A(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("3\u0003uu~.ozvsGevg74EgiaNsll\\c", (char) (C0421.m1523046D046D046D046D() ^ (-2116079777)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        return m625042A042A042A(new String(bArr, Charsets.UTF_8));
    }

    /* JADX INFO: renamed from: ЪЪЪ042A042A042AЪ, reason: contains not printable characters */
    private static final List<String> m628042A042A042A(byte[][] bArr) {
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.toBase64String(bArr2));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ЪЪЪЪ042A042AЪ, reason: contains not printable characters */
    private static final byte[][] m629042A042A(List<String> list) throws TypeCastException {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Base64.decode((String) it.next()));
        }
        Object[] array = arrayList.toArray(new byte[0][]);
        if (array != null) {
            return (byte[][]) array;
        }
        throw new TypeCastException(C0441.m1559040F040F040F("KQGFx;8DCCGq35n1.??i=7f442o06,+]15+\u001fX#&*!\u001d!_q\"!\u000f&g~g", (char) (C0419.m1520046D046D046D() ^ 402053387), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
    }
}
