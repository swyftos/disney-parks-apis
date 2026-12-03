package Ua;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.AbstractC1308d;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u0000*\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001c\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0005\u001a+\u0010\u001d\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u0005\u001a#\u0010!\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"\u001a;\u0010&\u001a\u00020\u0002*\u00020\u00002\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010*\u001a\u00020\u0000*\u00020(2\u0006\u0010)\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"", "other", "", "ignoreCase", "z", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "E", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "F", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "I", "", "u", "([C)Ljava/lang/String;", "", "startIndex", "endIndex", "v", "([CII)Ljava/lang/String;", "", "w", "([B)Ljava/lang/String;", "prefix", "L", "K", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "x", "t", "(Ljava/lang/String;Ljava/lang/String;Z)I", "thisOffset", "otherOffset", "length", "B", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "", "n", "D", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/text/StringsKt")
public class D extends C {
    public static /* synthetic */ boolean A(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z(str, str2, z);
    }

    public static boolean B(String str, int i, String other, int i2, int i3, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(other, "other");
        return !z ? str.regionMatches(i, other, i2, i3) : str.regionMatches(z, i, other, i2, i3);
    }

    public static /* synthetic */ boolean C(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        return B(str, i, str2, i2, i3, z);
    }

    public static String D(CharSequence charSequence, int i) {
        C1346t.f(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i);
        if (1 <= i) {
            while (true) {
                sb2.append(charSequence);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb2.toString();
        C1346t.c(string);
        return string;
    }

    public static final String E(String str, char c, char c2, boolean z) {
        C1346t.f(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            C1346t.e(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (C0461c.d(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static final String F(String str, String oldValue, String newValue, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(oldValue, "oldValue");
        C1346t.f(newValue, "newValue");
        int i = 0;
        int iC0 = G.c0(str, oldValue, 0, z);
        if (iC0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int iC = Pa.f.c(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i, iC0);
            sb2.append(newValue);
            i = iC0 + length;
            if (iC0 >= str.length()) {
                break;
            }
            iC0 = G.c0(str, oldValue, iC0 + iC, z);
        } while (iC0 > 0);
        sb2.append((CharSequence) str, i, str.length());
        String string = sb2.toString();
        C1346t.e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String G(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return E(str, c, c2, z);
    }

    public static /* synthetic */ String H(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return F(str, str2, str3, z);
    }

    public static final String I(String str, String oldValue, String newValue, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(oldValue, "oldValue");
        C1346t.f(newValue, "newValue");
        int iG0 = G.g0(str, oldValue, 0, z, 2, null);
        return iG0 < 0 ? str : G.C0(str, iG0, oldValue.length() + iG0, newValue).toString();
    }

    public static /* synthetic */ String J(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return I(str, str2, str3, z);
    }

    public static boolean K(String str, String prefix, int i, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(prefix, "prefix");
        return !z ? str.startsWith(prefix, i) : B(str, i, prefix, 0, prefix.length(), z);
    }

    public static boolean L(String str, String prefix, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(prefix, "prefix");
        return !z ? str.startsWith(prefix) : B(str, 0, prefix, 0, prefix.length(), z);
    }

    public static /* synthetic */ boolean M(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return K(str, str2, i, z);
    }

    public static /* synthetic */ boolean N(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return L(str, str2, z);
    }

    public static int t(String str, String other, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(other, "other");
        return z ? str.compareToIgnoreCase(other) : str.compareTo(other);
    }

    public static String u(char[] cArr) {
        C1346t.f(cArr, "<this>");
        return new String(cArr);
    }

    public static String v(char[] cArr, int i, int i2) {
        C1346t.f(cArr, "<this>");
        AbstractC1308d.INSTANCE.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static String w(byte[] bArr) {
        C1346t.f(bArr, "<this>");
        return new String(bArr, C0462d.UTF_8);
    }

    public static final boolean x(String str, String suffix, boolean z) {
        C1346t.f(str, "<this>");
        C1346t.f(suffix, "suffix");
        return !z ? str.endsWith(suffix) : B(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean y(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return x(str, str2, z);
    }

    public static boolean z(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }
}
