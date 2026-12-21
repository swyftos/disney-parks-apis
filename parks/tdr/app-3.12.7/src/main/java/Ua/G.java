package Ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0018\u001a#\u0010\u001c\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001a\u001a#\u0010\u001d\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001a\u001a#\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0018\u001a#\u0010\u001f\u001a\u00020\t*\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u001a\u001a)\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010&\u001a\u00020\t*\u00020\t2\u0006\u0010%\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020\u0000*\u00020\u00002\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\t*\u00020\t2\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b+\u0010'\u001a;\u00100\u001a\u00020\f*\u00020\u00002\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b0\u00101\u001a#\u00103\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b3\u00104\u001a#\u00105\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b5\u00104\u001a#\u00106\u001a\u00020\f*\u00020\u00002\u0006\u0010%\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\f*\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b8\u00107\u001a-\u0010;\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b;\u0010<\u001a-\u0010=\u001a\u00020\u0003*\u00020\u00002\u0006\u0010:\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\b=\u0010<\u001a=\u0010?\u001a\u00020\u0003*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\b\b\u0002\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@\u001aG\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010C*\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0A2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010E\u001a-\u0010F\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bF\u0010G\u001a-\u0010I\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\u0003*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bK\u0010G\u001a-\u0010L\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f¢\u0006\u0004\bL\u0010J\u001a&\u0010M\u001a\u00020\f*\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bM\u00107\u001a&\u0010N\u001a\u00020\f*\u00020\u00002\u0006\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\bN\u00104\u001a?\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u0006\u0010O\u001a\u0002092\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bR\u0010S\u001aG\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000f0Q*\u00020\u00002\u000e\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\u00020W2\u0006\u0010P\u001a\u00020\u0003H\u0000¢\u0006\u0004\bX\u0010Y\u001a?\u0010[\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\u0012\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0T\"\u00020\t2\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b[\u0010\\\u001a7\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\n\u0010O\u001a\u000209\"\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\u0003¢\u0006\u0004\b]\u0010^\u001a1\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\b_\u0010`\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0Q*\u00020\u0000¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0Z*\u00020\u0000¢\u0006\u0004\bc\u0010d\u001a\u0015\u0010e\u001a\u0004\u0018\u00010\f*\u00020\tH\u0007¢\u0006\u0004\be\u0010f\"\u0015\u0010i\u001a\u00020\u000f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bg\u0010h\"\u0015\u0010l\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006m"}, d2 = {"", "d1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "length", "", "padChar", "q0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "", "r0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "i0", "(Ljava/lang/CharSequence;)Z", "LPa/e;", "range", "O0", "(Ljava/lang/String;LPa/e;)Ljava/lang/String;", "N0", "(Ljava/lang/CharSequence;LPa/e;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "X0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "Y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "P0", "Q0", "b1", "T0", "U0", "startIndex", "endIndex", "replacement", "C0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "z0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "A0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "B0", "thisOffset", "other", "otherOffset", "ignoreCase", "y0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "J0", "(Ljava/lang/CharSequence;CZ)Z", "U", "K0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "V", "", "chars", "h0", "(Ljava/lang/CharSequence;[CIZ)I", "n0", "last", "d0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lza/q;", "Y", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lza/q;", "b0", "(Ljava/lang/CharSequence;CIZ)I", "string", "c0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "j0", "k0", "R", "Q", "delimiters", "limit", "LTa/j;", "s0", "(Ljava/lang/CharSequence;[CIZI)LTa/j;", "", "t0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LTa/j;", "Lza/G;", "D0", "(I)V", "", "F0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "E0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "G0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "o0", "(Ljava/lang/CharSequence;)LTa/j;", "p0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "c1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Z", "(Ljava/lang/CharSequence;)LPa/e;", "indices", "a0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class G extends D {

    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ua/G$a", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Ta.j<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f11808a;

        public a(CharSequence charSequence) {
            this.f11808a = charSequence;
        }

        @Override // Ta.j
        public Iterator<String> iterator() {
            return new C1883i(this.f11808a);
        }
    }

    public static CharSequence A0(CharSequence charSequence, CharSequence suffix) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(suffix, "suffix");
        return X(charSequence, suffix, false, 2, null) ? charSequence.subSequence(0, charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static String B0(String str, CharSequence suffix) {
        C4448t.f(str, "<this>");
        C4448t.f(suffix, "suffix");
        if (!X(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final CharSequence C0(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(replacement, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            C4448t.e(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i11, charSequence.length());
            C4448t.e(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    public static final void D0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List<String> E0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return G0(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableU = Ta.m.u(u0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C4423q.v(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(N0(charSequence, (Pa.e) it.next()));
        }
        return arrayList;
    }

    public static final List<String> F0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return G0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableU = Ta.m.u(v0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C4423q.v(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(N0(charSequence, (Pa.e) it.next()));
        }
        return arrayList;
    }

    private static final List<String> G0(CharSequence charSequence, String str, boolean z10, int i10) {
        D0(i10);
        int length = 0;
        int iC0 = c0(charSequence, str, 0, z10);
        if (iC0 == -1 || i10 == 1) {
            return C4423q.e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? Pa.f.e(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iC0).toString());
            length = str.length() + iC0;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iC0 = c0(charSequence, str, length, z10);
        } while (iC0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List H0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return E0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List I0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return F0(charSequence, strArr, z10, i10);
    }

    public static final boolean J0(CharSequence charSequence, char c10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        return charSequence.length() > 0 && C1877c.d(charSequence.charAt(0), c10, z10);
    }

    public static final boolean K0(CharSequence charSequence, CharSequence prefix, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? D.N((String) charSequence, (String) prefix, false, 2, null) : y0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    public static /* synthetic */ boolean L0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return J0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean M0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return K0(charSequence, charSequence2, z10);
    }

    public static final String N0(CharSequence charSequence, Pa.e range) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(range, "range");
        return charSequence.subSequence(range.a().intValue(), range.g().intValue() + 1).toString();
    }

    public static String O0(String str, Pa.e range) {
        C4448t.f(str, "<this>");
        C4448t.f(range, "range");
        String strSubstring = str.substring(range.a().intValue(), range.g().intValue() + 1);
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String P0(String str, char c10, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = f0(str, c10, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iF0 + 1, str.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean Q(CharSequence charSequence, char c10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        return f0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static String Q0(String str, String delimiter, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(delimiter, "delimiter");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iG0 = g0(str, delimiter, 0, false, 6, null);
        if (iG0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iG0 + delimiter.length(), str.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean R(CharSequence charSequence, CharSequence other, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(other, "other");
        if (other instanceof String) {
            return g0(charSequence, (String) other, 0, z10, 2, null) >= 0;
        }
        return e0(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    public static /* synthetic */ String R0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return P0(str, c10, str2);
    }

    public static /* synthetic */ boolean S(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Q(charSequence, c10, z10);
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Q0(str, str2, str3);
    }

    public static /* synthetic */ boolean T(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return R(charSequence, charSequence2, z10);
    }

    public static String T0(String str, char c10, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iL0 = l0(str, c10, 0, false, 6, null);
        if (iL0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iL0 + 1, str.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean U(CharSequence charSequence, char c10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        return charSequence.length() > 0 && C1877c.d(charSequence.charAt(a0(charSequence)), c10, z10);
    }

    public static final String U0(String str, String delimiter, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(delimiter, "delimiter");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iM0 = m0(str, delimiter, 0, false, 6, null);
        if (iM0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM0 + delimiter.length(), str.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean V(CharSequence charSequence, CharSequence suffix, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? D.y((String) charSequence, (String) suffix, false, 2, null) : y0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    public static /* synthetic */ String V0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return T0(str, c10, str2);
    }

    public static /* synthetic */ boolean W(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return U(charSequence, c10, z10);
    }

    public static /* synthetic */ String W0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return U0(str, str2, str3);
    }

    public static /* synthetic */ boolean X(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return V(charSequence, charSequence2, z10);
    }

    public static final String X0(String str, char c10, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = f0(str, c10, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iF0);
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final p337za.q<Integer, String> Y(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) C4423q.N0(collection);
            int iG0 = !z11 ? g0(charSequence, str, i10, false, 4, null) : m0(charSequence, str, i10, false, 4, null);
            if (iG0 < 0) {
                return null;
            }
            return p337za.w.a(Integer.valueOf(iG0), str);
        }
        CharSequence charSequence3 = charSequence;
        Pa.c eVar = !z11 ? new Pa.e(Pa.f.c(i10, 0), charSequence3.length()) : Pa.f.i(Pa.f.e(i10, a0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iH = eVar.getFirst();
            int i11 = eVar.getLast();
            int iJ = eVar.getStep();
            if ((iJ > 0 && iH <= i11) || (iJ < 0 && i11 <= iH)) {
                int i12 = iH;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (D.B(str2, 0, (String) charSequence3, i12, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return p337za.w.a(Integer.valueOf(i12), str3);
                    }
                    if (i12 != i11) {
                        i12 += iJ;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iH2 = eVar.getFirst();
            int i13 = eVar.getLast();
            int iJ2 = eVar.getStep();
            if ((iJ2 > 0 && iH2 <= i13) || (iJ2 < 0 && i13 <= iH2)) {
                int i14 = iH2;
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
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (y0(str4, 0, charSequence2, i14, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return p337za.w.a(Integer.valueOf(i14), str5);
                    }
                    if (i14 != i13) {
                        i14 += iJ2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    public static final String Y0(String str, String delimiter, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(delimiter, "delimiter");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iG0 = g0(str, delimiter, 0, false, 6, null);
        if (iG0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iG0);
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Pa.e Z(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        return new Pa.e(0, charSequence.length() - 1);
    }

    public static /* synthetic */ String Z0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return X0(str, c10, str2);
    }

    public static int a0(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static /* synthetic */ String a1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Y0(str, str2, str3);
    }

    public static final int b0(CharSequence charSequence, char c10, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? h0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static String b1(String str, String delimiter, String missingDelimiterValue) {
        C4448t.f(str, "<this>");
        C4448t.f(delimiter, "delimiter");
        C4448t.f(missingDelimiterValue, "missingDelimiterValue");
        int iM0 = m0(str, delimiter, 0, false, 6, null);
        if (iM0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM0);
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int c0(CharSequence charSequence, String string, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(string, "string");
        return (z10 || !(charSequence instanceof String)) ? e0(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    public static Boolean c1(String str) {
        C4448t.f(str, "<this>");
        if (C4448t.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (C4448t.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    private static final int d0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        Pa.c eVar = !z11 ? new Pa.e(Pa.f.c(i10, 0), Pa.f.e(i11, charSequence.length())) : Pa.f.i(Pa.f.e(i10, a0(charSequence)), Pa.f.c(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iH = eVar.getFirst();
            int i12 = eVar.getLast();
            int iJ = eVar.getStep();
            if ((iJ <= 0 || iH > i12) && (iJ >= 0 || i12 > iH)) {
                return -1;
            }
            int i13 = iH;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (D.B(str, 0, (String) charSequence, i13, str.length(), z12)) {
                    return i13;
                }
                if (i13 == i12) {
                    return -1;
                }
                i13 += iJ;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iH2 = eVar.getFirst();
            int i14 = eVar.getLast();
            int iJ2 = eVar.getStep();
            if ((iJ2 <= 0 || iH2 > i14) && (iJ2 >= 0 || i14 > iH2)) {
                return -1;
            }
            int i15 = iH2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (y0(charSequence4, 0, charSequence3, i15, charSequence2.length(), z14)) {
                    return i15;
                }
                if (i15 == i14) {
                    return -1;
                }
                i15 += iJ2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static CharSequence d1(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zC = C1876b.c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    static /* synthetic */ int e0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return d0(charSequence, charSequence2, i10, i11, z10, z11);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return b0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return c0(charSequence, str, i10, z10);
    }

    public static final int h0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C4416j.Y(chars), i10);
        }
        int iC = Pa.f.c(i10, 0);
        int iA0 = a0(charSequence);
        if (iC > iA0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iC);
            for (char c10 : chars) {
                if (C1877c.d(c10, cCharAt, z10)) {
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
        C4448t.f(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!C1876b.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int j0(CharSequence charSequence, char c10, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? n0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int k0(CharSequence charSequence, String string, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(string, "string");
        return (z10 || !(charSequence instanceof String)) ? d0(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    public static /* synthetic */ int l0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = a0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return j0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int m0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = a0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return k0(charSequence, str, i10, z10);
    }

    public static final int n0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C4416j.Y(chars), i10);
        }
        for (int iE = Pa.f.e(i10, a0(charSequence)); -1 < iE; iE--) {
            char cCharAt = charSequence.charAt(iE);
            for (char c10 : chars) {
                if (C1877c.d(c10, cCharAt, z10)) {
                    return iE;
                }
            }
        }
        return -1;
    }

    public static final Ta.j<String> o0(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List<String> p0(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        return Ta.m.Q(o0(charSequence));
    }

    public static final CharSequence q0(CharSequence charSequence, int i10, char c10) {
        C4448t.f(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String r0(String str, int i10, char c10) {
        C4448t.f(str, "<this>");
        return q0(str, i10, c10).toString();
    }

    private static final Ta.j<Pa.e> s0(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        D0(i11);
        return new C1879e(charSequence, i10, i11, new Ka.p() { // from class: Ua.E
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return G.w0(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    private static final Ta.j<Pa.e> t0(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        D0(i11);
        final List listD = C4416j.d(strArr);
        return new C1879e(charSequence, i10, i11, new Ka.p() { // from class: Ua.F
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return G.x0(listD, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    static /* synthetic */ Ta.j u0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return s0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ Ta.j v0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return t0(charSequence, strArr, i10, z10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.q w0(char[] cArr, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        C4448t.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iH0 = h0(DelimitedRangesSequence, cArr, i10, z10);
        if (iH0 < 0) {
            return null;
        }
        return p337za.w.a(Integer.valueOf(iH0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.q x0(List list, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        C4448t.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        p337za.q<Integer, String> qVarY = Y(DelimitedRangesSequence, list, i10, z10, false);
        if (qVarY != null) {
            return p337za.w.a(qVarY.c(), Integer.valueOf(qVarY.d().length()));
        }
        return null;
    }

    public static final boolean y0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C1877c.d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String z0(String str, CharSequence prefix) {
        C4448t.f(str, "<this>");
        C4448t.f(prefix, "prefix");
        if (!M0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        C4448t.e(strSubstring, "substring(...)");
        return strSubstring;
    }
}
