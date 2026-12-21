package p311xa;

import Pa.e;
import Pa.f;
import Ua.C1878d;
import Ua.p;
import Ua.s;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4448t;
import p337za.v;

/* JADX INFO: compiled from: StringExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a%\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\r\u0010\u0002\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0002\"\u001b\u0010\u001e\u001a\u00020\u0019*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010 \u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0002\"\u0015\u0010!\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0002\"\u0015\u0010#\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0002\"\u0015\u0010$\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0002¨\u0006%"}, d2 = {"", "i", "(Ljava/lang/String;)Ljava/lang/String;", "", "g", "(Ljava/lang/String;)Z", "h", "", "", "spans", "Landroid/text/SpannableString;", "k", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/text/SpannableString;", "j", "Landroid/net/Uri;", "l", "(Ljava/lang/String;)Landroid/net/Uri;", "LUa/p;", "a", "LUa/p;", "regexHalfOnlyOrFullOnly", "b", "regexWithinLengthLimit", "f", "toTicketNoFormat", "Landroid/text/Spanned;", "d", "(Ljava/lang/String;)Landroid/text/Spanned;", "getToHtmlSpanned$annotations", "(Ljava/lang/String;)V", "toHtmlSpanned", "e", "toPostalCodeWithHyphen", "changeNumHalfToFull", "c", "encodeBase64", "decodeBase64", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f60626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f60627b;

    static {
        String str = String.format("^(?:[^ -~｡-ﾟ\\u00C0-\\u00FF\\u0100-\\u017F\\u0180-\\u024F\\u1E00-\\u1EFF]%s|[ -~｡-ﾟ\\u00C0-\\u00FF\\u0100-\\u017F\\u0180-\\u024F\\u1E00-\\u1EFF]%s)$", Arrays.copyOf(new Object[]{"+", "+"}, 2));
        C4448t.e(str, "format(...)");
        f60626a = new p(str);
        String str2 = String.format("^(?:[^ -~｡-ﾟ\\u00C0-\\u00FF\\u0100-\\u017F\\u0180-\\u024F\\u1E00-\\u1EFF]%s|[ -~｡-ﾟ\\u00C0-\\u00FF\\u0100-\\u017F\\u0180-\\u024F\\u1E00-\\u1EFF]%s)$", Arrays.copyOf(new Object[]{"{1,10}", "{1,32}"}, 2));
        C4448t.e(str2, "format(...)");
        f60627b = new p(str2);
    }

    public static final String a(String str) {
        C4448t.f(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str);
        Iterator<Integer> it = f.k(0, sb2.length()).iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            char cCharAt = sb2.charAt(iA);
            if ('0' <= cCharAt && cCharAt < ':') {
                sb2.setCharAt(iA, (char) (cCharAt + 65248));
            }
        }
        String string = sb2.toString();
        C4448t.e(string, "toString(...)");
        return string;
    }

    public static final String b(String str) {
        C4448t.f(str, "<this>");
        byte[] bArrDecode = Base64.decode(str, 0);
        C4448t.e(bArrDecode, "decode(...)");
        return new String(bArrDecode, C1878d.UTF_8);
    }

    public static final String c(String str) {
        C4448t.f(str, "<this>");
        byte[] bytes = str.getBytes(C1878d.UTF_8);
        C4448t.e(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 0).toString();
    }

    public static final Spanned d(String str) {
        C4448t.f(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        C4448t.c(spannedFromHtml);
        return spannedFromHtml;
    }

    public static final String e(String str) {
        C4448t.f(str, "<this>");
        return s.O0(str, new e(0, 2)) + "-" + s.O0(str, new e(3, 6));
    }

    public static final String f(String str) {
        C4448t.f(str, "<this>");
        if (new p("[0-9]{20}").i(str)) {
            String strO0 = s.O0(str, new e(0, 7));
            String strO1 = s.O0(str, new e(8, 10));
            String strO2 = s.O0(str, new e(11, 18));
            String strSubstring = str.substring(19);
            C4448t.e(strSubstring, "substring(...)");
            str = C4423q.v0(C4423q.n(strO0, strO1, strO2, strSubstring), "-", null, null, 0, null, null, 62, null);
        }
        return s.z0(str, "0");
    }

    public static final boolean g(String str) {
        C4448t.f(str, "<this>");
        String strI = i(str);
        return strI.length() > 0 && !f60626a.i(strI);
    }

    public static final boolean h(String str) {
        C4448t.f(str, "<this>");
        String strI = i(str);
        return strI.length() > 0 && f60626a.i(strI) && !f60627b.i(strI);
    }

    private static final String i(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        C4448t.e(strNormalize, "normalize(...)");
        return strNormalize;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x00c2, please report this as an issue */
    public static final String j(String str) {
        String str2;
        String str3;
        C4448t.f(str, "<this>");
        v vVar = new v("&nbsp;", " ", new p("^&nbsp;"));
        String str4 = (String) vVar.a();
        String str5 = (String) vVar.b();
        p pVar = (p) vVar.c();
        v vVar2 = new v("&emsp;", "\u3000", new p("^&emsp;"));
        String str6 = (String) vVar2.a();
        String str7 = (String) vVar2.b();
        p pVar2 = (p) vVar2.c();
        List<String> listK = new p("<br>|<BR>|<Br>|<bR>").k(str, 0);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : listK) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C4423q.u();
            }
            String str8 = (String) obj;
            String str9 = str7;
            String str10 = str6;
            String strH = s.H(s.H(str8, str4, str5, false, 4, null), str10, str9, false, 4, null);
            if (pVar.b(str8)) {
                String str11 = str5;
                String str12 = str4;
                strH = s.J(strH, str11, str12, false, 4, null);
                str5 = str11;
                str4 = str12;
            } else {
                if (pVar2.b(str8)) {
                    str2 = str9;
                    str3 = str10;
                    strH = s.J(strH, str2, str3, false, 4, null);
                }
                if (i10 != C4423q.m(listK)) {
                    strH = strH + "<br>";
                }
                sb2.append(strH);
                str7 = str2;
                str6 = str3;
                i10 = i11;
            }
            str3 = str10;
            str2 = str9;
            if (i10 != C4423q.m(listK)) {
                strH = strH + "<br>";
            }
            sb2.append(strH);
            str7 = str2;
            str6 = str3;
            i10 = i11;
        }
        return sb2.toString();
    }

    public static final SpannableString k(String str, Object... spans) {
        C4448t.f(str, "<this>");
        C4448t.f(spans, "spans");
        SpannableString spannableString = new SpannableString(str);
        for (Object obj : spans) {
            if (spannableString.length() > 0) {
                spannableString.setSpan(obj, 0, spannableString.length(), 33);
            }
        }
        return spannableString;
    }

    public static final Uri l(String str) {
        String host;
        if (str != null && !s.i0(str)) {
            Uri uri = Uri.parse(str);
            if (uri.getScheme() != null && (host = uri.getHost()) != null && !s.i0(host)) {
                return uri;
            }
        }
        return null;
    }
}
