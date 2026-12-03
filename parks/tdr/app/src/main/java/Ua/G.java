package Ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0018\u001a#\u0010\u001c\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001a\u001a#\u0010\u001d\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001a\u001a#\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0018\u001a#\u0010\u001f\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u001a\u001a)\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010&\u001a\u00020\t*\u00020\t2\u0006\u0010%\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020\u0000*\u00020\u00002\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\t*\u00020\t2\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b+\u0010'\u001a;\u00100\u001a\u00020\f*\u00020\u00002\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b0\u00101\u001a#\u00103\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b3\u00104\u001a#\u00105\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b5\u00104\u001a#\u00106\u001a\u00020\f*\u00020\u00002\u0006\u0010%\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\f*\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b8\u00107\u001a-\u0010;\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b;\u0010<\u001a-\u0010=\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b=\u0010<\u001a=\u0010?\u001a\u00020\u0003*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\b\b\u0002\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@\u001aG\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010C*\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0A2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010E\u001a-\u0010F\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bF\u0010G\u001a-\u0010I\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bK\u0010G\u001a-\u0010L\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bL\u0010J\u001a&\u0010M\u001a\u00020\f*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bM\u00107\u001a&\u0010N\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bN\u00104\u001a?\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u0006\u0010O\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bR\u0010S\u001aG\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u000e\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\u00020W2\u0006\u0010P\u001a\u00020\u0003H\u0000¢\u0006\u0004\bX\u0010Y\u001a?\u0010[\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\u0012\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T\"\u00020\t2\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b[\u0010\\\u001a7\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\n\u0010O\u001a\u000209\"\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b]\u0010^\u001a1\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\b_\u0010`\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0Q*\u00020\u0000¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u0000¢\u0006\u0004\bc\u0010d\u001a\u0015\u0010e\u001a\u0004\u0018\u00010\f*\u00020\tH\u0007¢\u0006\u0004\be\u0010f\"\u0015\u0010i\u001a\u00020\u000f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bg\u0010h\"\u0015\u0010l\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006m"}, d2 = {"", "d1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "length", "", "padChar", "q0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "", "r0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "i0", "(Ljava/lang/CharSequence;)Z", "LPa/e;", "range", "O0", "(Ljava/lang/String;LPa/e;)Ljava/lang/String;", "N0", "(Ljava/lang/CharSequence;LPa/e;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "X0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "Y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "P0", "Q0", "b1", "T0", "U0", "startIndex", "endIndex", "replacement", "C0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "z0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "A0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "B0", "thisOffset", "other", "otherOffset", "ignoreCase", "y0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "J0", "(Ljava/lang/CharSequence;CZ)Z", "U", "K0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "V", "", "chars", "h0", "(Ljava/lang/CharSequence;[CIZ)I", "n0", "last", "d0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lza/q;", "Y", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lza/q;", "b0", "(Ljava/lang/CharSequence;CIZ)I", "string", "c0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "j0", "k0", "R", "Q", "delimiters", "limit", "LTa/j;", "s0", "(Ljava/lang/CharSequence;[CIZI)LTa/j;", "", "t0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LTa/j;", "Lza/G;", "D0", "(I)V", "", "F0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "E0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "G0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "o0", "(Ljava/lang/CharSequence;)LTa/j;", "p0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "c1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Z", "(Ljava/lang/CharSequence;)LPa/e;", "indices", "a0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/text/StringsKt")
public class G extends D {

    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ua/G$a", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Ta.j<String> {
        final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // Ta.j
        public Iterator<String> iterator() {
            return new C0467i(this.a);
        }
    }

    public static CharSequence A0(CharSequence charSequence, CharSequence suffix) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(suffix, "suffix");
        return X(charSequence, suffix, false, 2, null) ? charSequence.subSequence(0, charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static String B0(String str, CharSequence suffix) {
        C1346t.f(str, "<this>");
        C1346t.f(suffix, "suffix");
        if (!X(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final CharSequence C0(CharSequence charSequence, int i, int i2, CharSequence replacement) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(replacement, "replacement");
        if (i2 >= i) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i);
            C1346t.e(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i2, charSequence.length());
            C1346t.e(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    public static final void D0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List<String> E0(CharSequence charSequence, char[] delimiters, boolean z, int i) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return G0(charSequence, String.valueOf(delimiters[0]), z, i);
        }
        Iterable iterableU = Ta.m.u(u0(charSequence, delimiters, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(C1321q.v(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(N0(charSequence, (Pa.e) it.next()));
        }
        return arrayList;
    }

    public static final List<String> F0(CharSequence charSequence, String[] delimiters, boolean z, int i) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return G0(charSequence, str, z, i);
            }
        }
        Iterable iterableU = Ta.m.u(v0(charSequence, delimiters, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(C1321q.v(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(N0(charSequence, (Pa.e) it.next()));
        }
        return arrayList;
    }

    private static final List<String> G0(CharSequence charSequence, String str, boolean z, int i) {
        D0(i);
        int length = 0;
        int iC0 = c0(charSequence, str, 0, z);
        if (iC0 == -1 || i == 1) {
            return C1321q.e(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? Pa.f.e(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iC0).toString());
            length = str.length() + iC0;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iC0 = c0(charSequence, str, length, z);
        } while (iC0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List H0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return E0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List I0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return F0(charSequence, strArr, z, i);
    }

    public static final boolean J0(CharSequence charSequence, char c, boolean z) {
        C1346t.f(charSequence, "<this>");
        return charSequence.length() > 0 && C0461c.d(charSequence.charAt(0), c, z);
    }

    public static final boolean K0(CharSequence charSequence, CharSequence prefix, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(prefix, "prefix");
        return (!z && (charSequence instanceof String) && (prefix instanceof String)) ? D.N((String) charSequence, (String) prefix, false, 2, null) : y0(charSequence, 0, prefix, 0, prefix.length(), z);
    }

    public static /* synthetic */ boolean L0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return J0(charSequence, c, z);
    }

    public static /* synthetic */ boolean M0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return K0(charSequence, charSequence2, z);
    }

    public static final String N0(CharSequence charSequence, Pa.e range) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(range, "range");
        return charSequence.subSequence(range.a().intValue(), range.g().intValue() + 1).toString();
    }

    public static String O0(String str, Pa.e range) {
        C1346t.f(str, "<this>");
        C1346t.f(range, "range");
        String strSubstring = str.substring(range.a().intValue(), range.g().intValue() + 1);
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String P0(String str, char c, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = f0(str, c, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iF0 + 1, str.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean Q(CharSequence charSequence, char c, boolean z) {
        C1346t.f(charSequence, "<this>");
        return f0(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static String Q0(String str, String delimiter, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(delimiter, "delimiter");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iG0 = g0(str, delimiter, 0, false, 6, null);
        if (iG0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iG0 + delimiter.length(), str.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean R(CharSequence charSequence, CharSequence other, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(other, "other");
        if (other instanceof String) {
            return g0(charSequence, (String) other, 0, z, 2, null) >= 0;
        }
        return e0(charSequence, other, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static /* synthetic */ String R0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return P0(str, c, str2);
    }

    public static /* synthetic */ boolean S(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return Q(charSequence, c, z);
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return Q0(str, str2, str3);
    }

    public static /* synthetic */ boolean T(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return R(charSequence, charSequence2, z);
    }

    public static String T0(String str, char c, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iL0 = l0(str, c, 0, false, 6, null);
        if (iL0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iL0 + 1, str.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean U(CharSequence charSequence, char c, boolean z) {
        C1346t.f(charSequence, "<this>");
        return charSequence.length() > 0 && C0461c.d(charSequence.charAt(a0(charSequence)), c, z);
    }

    public static final String U0(String str, String delimiter, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(delimiter, "delimiter");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iM0 = m0(str, delimiter, 0, false, 6, null);
        if (iM0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM0 + delimiter.length(), str.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean V(CharSequence charSequence, CharSequence suffix, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(suffix, "suffix");
        return (!z && (charSequence instanceof String) && (suffix instanceof String)) ? D.y((String) charSequence, (String) suffix, false, 2, null) : y0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z);
    }

    public static /* synthetic */ String V0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return T0(str, c, str2);
    }

    public static /* synthetic */ boolean W(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return U(charSequence, c, z);
    }

    public static /* synthetic */ String W0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return U0(str, str2, str3);
    }

    public static /* synthetic */ boolean X(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return V(charSequence, charSequence2, z);
    }

    public static final String X0(String str, char c, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = f0(str, c, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iF0);
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final p079za.q<Integer, String> Y(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        CharSequence charSequence2;
        Object next;
        boolean z3;
        Object next2;
        if (!z && collection.size() == 1) {
            String str = (String) C1321q.N0(collection);
            int iG0 = !z2 ? g0(charSequence, str, i, false, 4, null) : m0(charSequence, str, i, false, 4, null);
            if (iG0 < 0) {
                return null;
            }
            return p079za.w.a(Integer.valueOf(iG0), str);
        }
        CharSequence charSequence3 = charSequence;
        Pa.c eVar = !z2 ? new Pa.e(Pa.f.c(i, 0), charSequence3.length()) : Pa.f.i(Pa.f.e(i, a0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iH = eVar.getFirst();
            int i2 = eVar.getLast();
            int iK = eVar.getStep();
            if ((iK > 0 && iH <= i2) || (iK < 0 && i2 <= iH)) {
                int i3 = iH;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = z;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z3 = z;
                        if (D.B(str2, 0, (String) charSequence3, i3, str2.length(), z3)) {
                            break;
                        }
                        z = z3;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return p079za.w.a(Integer.valueOf(i3), str3);
                    }
                    if (i3 != i2) {
                        i3 += iK;
                        z = z3;
                    }
                }
            }
        } else {
            boolean z4 = z;
            int iH2 = eVar.getFirst();
            int i4 = eVar.getLast();
            int iK2 = eVar.getStep();
            if ((iK2 > 0 && iH2 <= i4) || (iK2 < 0 && i4 <= iH2)) {
                int i5 = iH2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z5 = z4;
                        charSequence2 = charSequence3;
                        z4 = z5;
                        if (y0(str4, 0, charSequence2, i5, str4.length(), z5)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return p079za.w.a(Integer.valueOf(i5), str5);
                    }
                    if (i5 != i4) {
                        i5 += iK2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    public static final String Y0(String str, String delimiter, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(delimiter, "delimiter");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iG0 = g0(str, delimiter, 0, false, 6, null);
        if (iG0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iG0);
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Pa.e Z(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        return new Pa.e(0, charSequence.length() - 1);
    }

    public static /* synthetic */ String Z0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return X0(str, c, str2);
    }

    public static int a0(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static /* synthetic */ String a1(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return Y0(str, str2, str3);
    }

    public static final int b0(CharSequence charSequence, char c, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? h0(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static String b1(String str, String delimiter, String missingDelimiterValue) {
        C1346t.f(str, "<this>");
        C1346t.f(delimiter, "delimiter");
        C1346t.f(missingDelimiterValue, "missingDelimiterValue");
        int iM0 = m0(str, delimiter, 0, false, 6, null);
        if (iM0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM0);
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int c0(CharSequence charSequence, String string, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(string, "string");
        return (z || !(charSequence instanceof String)) ? e0(charSequence, string, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(string, i);
    }

    public static Boolean c1(String str) {
        C1346t.f(str, "<this>");
        if (C1346t.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (C1346t.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    private static final int d0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        Pa.c eVar = !z2 ? new Pa.e(Pa.f.c(i, 0), Pa.f.e(i2, charSequence.length())) : Pa.f.i(Pa.f.e(i, a0(charSequence)), Pa.f.c(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iH = eVar.getFirst();
            int i3 = eVar.getLast();
            int iK = eVar.getStep();
            if ((iK <= 0 || iH > i3) && (iK >= 0 || i3 > iH)) {
                return -1;
            }
            int i4 = iH;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (D.B(str, 0, (String) charSequence, i4, str.length(), z3)) {
                    return i4;
                }
                if (i4 == i3) {
                    return -1;
                }
                i4 += iK;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int iH2 = eVar.getFirst();
            int i5 = eVar.getLast();
            int iK2 = eVar.getStep();
            if ((iK2 <= 0 || iH2 > i5) && (iK2 >= 0 || i5 > iH2)) {
                return -1;
            }
            int i6 = iH2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (y0(charSequence4, 0, charSequence3, i6, charSequence2.length(), z5)) {
                    return i6;
                }
                if (i6 == i5) {
                    return -1;
                }
                i6 += iK2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static CharSequence d1(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = C0460b.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    static /* synthetic */ int e0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return d0(charSequence, charSequence2, i, i2, z, z2);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return b0(charSequence, c, i, z);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return c0(charSequence, str, i, z);
    }

    public static final int h0(CharSequence charSequence, char[] chars, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(chars, "chars");
        if (!z && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C1314j.Y(chars), i);
        }
        int iC = Pa.f.c(i, 0);
        int iA0 = a0(charSequence);
        if (iC > iA0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iC);
            for (char c : chars) {
                if (C0461c.d(c, cCharAt, z)) {
                    return iC;
                }
            }
            if (iC == iA0) {
                return -1;
            }
            iC++;
        }
    }

    public static boolean i0(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!C0460b.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int j0(CharSequence charSequence, char c, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? n0(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int k0(CharSequence charSequence, String string, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(string, "string");
        return (z || !(charSequence instanceof String)) ? d0(charSequence, string, i, 0, z, true) : ((String) charSequence).lastIndexOf(string, i);
    }

    public static /* synthetic */ int l0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = a0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return j0(charSequence, c, i, z);
    }

    public static /* synthetic */ int m0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = a0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return k0(charSequence, str, i, z);
    }

    public static final int n0(CharSequence charSequence, char[] chars, int i, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(chars, "chars");
        if (!z && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C1314j.Y(chars), i);
        }
        for (int iE = Pa.f.e(i, a0(charSequence)); -1 < iE; iE--) {
            char cCharAt = charSequence.charAt(iE);
            for (char c : chars) {
                if (C0461c.d(c, cCharAt, z)) {
                    return iE;
                }
            }
        }
        return -1;
    }

    public static final Ta.j<String> o0(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List<String> p0(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        return Ta.m.Q(o0(charSequence));
    }

    public static final CharSequence q0(CharSequence charSequence, int i, char c) {
        C1346t.f(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String r0(String str, int i, char c) {
        C1346t.f(str, "<this>");
        return q0(str, i, c).toString();
    }

    private static final Ta.j<Pa.e> s0(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        D0(i2);
        return new C0463e(charSequence, i, i2, new Ka.p() { // from class: Ua.E
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return G.w0(cArr, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    private static final Ta.j<Pa.e> t0(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        D0(i2);
        final List listD = C1314j.d(strArr);
        return new C0463e(charSequence, i, i2, new Ka.p() { // from class: Ua.F
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return G.x0(listD, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    static /* synthetic */ Ta.j u0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return s0(charSequence, cArr, i, z, i2);
    }

    static /* synthetic */ Ta.j v0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return t0(charSequence, strArr, i, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q w0(char[] cArr, boolean z, CharSequence DelimitedRangesSequence, int i) {
        C1346t.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iH0 = h0(DelimitedRangesSequence, cArr, i, z);
        if (iH0 < 0) {
            return null;
        }
        return p079za.w.a(Integer.valueOf(iH0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q x0(List list, boolean z, CharSequence DelimitedRangesSequence, int i) {
        C1346t.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        p079za.q<Integer, String> qVarY = Y(DelimitedRangesSequence, list, i, z, false);
        if (qVarY != null) {
            return p079za.w.a(qVarY.c(), Integer.valueOf(qVarY.d().length()));
        }
        return null;
    }

    public static final boolean y0(CharSequence charSequence, int i, CharSequence other, int i2, int i3, boolean z) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(other, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > other.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C0461c.d(charSequence.charAt(i + i4), other.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String z0(String str, CharSequence prefix) {
        C1346t.f(str, "<this>");
        C1346t.f(prefix, "prefix");
        if (!M0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        C1346t.e(strSubstring, "substring(...)");
        return strSubstring;
    }
}
