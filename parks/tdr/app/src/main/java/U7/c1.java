package U7;

import Pa.e;
import Pa.f;
import Ua.C0462d;
import Ua.p;
import Ua.s;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1346t;
import p079za.v;

/* JADX INFO: compiled from: StringExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0015\u0010\r\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\b\"\u001b\u0010\u0013\u001a\u00020\u000e*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0015\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b\"\u0015\u0010\u0019\u001a\u00020\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001b\u001a\u00020\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018\"\u0015\u0010\u001d\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\b\"\u0015\u0010\u001f\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\b\"\u0015\u0010!\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b \u0010\b¨\u0006\""}, d2 = {"", "", "", "spans", "Landroid/text/SpannableString;", "j", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/text/SpannableString;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "k", "(Ljava/lang/String;)Landroid/net/Uri;", "f", "toTicketNoFormat", "Landroid/text/Spanned;", "d", "(Ljava/lang/String;)Landroid/text/Spanned;", "getToHtmlSpanned$annotations", "(Ljava/lang/String;)V", "toHtmlSpanned", "e", "toPostalCodeWithHyphen", "", "h", "(Ljava/lang/String;)Z", "isContainSingleByteCharacter", "g", "isContainMultiByteCharacter", "a", "changeNumHalfToFull", "c", "encodeBase64", "b", "decodeBase64", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c1 {
    public static final String a(String str) {
        C1346t.f(str, "<this>");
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
        C1346t.e(string, "toString(...)");
        return string;
    }

    public static final String b(String str) {
        C1346t.f(str, "<this>");
        byte[] bArrDecode = Base64.decode(str, 0);
        C1346t.e(bArrDecode, "decode(...)");
        return new String(bArrDecode, C0462d.UTF_8);
    }

    public static final String c(String str) {
        C1346t.f(str, "<this>");
        byte[] bytes = str.getBytes(C0462d.UTF_8);
        C1346t.e(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 0).toString();
    }

    public static final Spanned d(String str) {
        C1346t.f(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        C1346t.c(spannedFromHtml);
        return spannedFromHtml;
    }

    public static final String e(String str) {
        C1346t.f(str, "<this>");
        return s.O0(str, new e(0, 2)) + "-" + s.O0(str, new e(3, 6));
    }

    public static final String f(String str) {
        C1346t.f(str, "<this>");
        if (new p("[0-9]{20}").i(str)) {
            String strO0 = s.O0(str, new e(0, 7));
            String strO1 = s.O0(str, new e(8, 10));
            String strO2 = s.O0(str, new e(11, 18));
            String strSubstring = str.substring(19);
            C1346t.e(strSubstring, "substring(...)");
            str = C1321q.v0(C1321q.n(strO0, strO1, strO2, strSubstring), "-", null, null, 0, null, null, 62, null);
        }
        return s.z0(str, "0");
    }

    public static final boolean g(String str) {
        C1346t.f(str, "<this>");
        return new p("[\\u3040-\\u309F\\u30A0-\\u30FF\\u30FC\\u3000\\u4E00-\\u9FFF]").b(str);
    }

    public static final boolean h(String str) {
        C1346t.f(str, "<this>");
        return new p("[\\uFF65-\\uFF9F\\u0020-\\u007E]").b(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x00c2, please report this as an issue */
    public static final String i(String str) {
        String str2;
        String str3;
        C1346t.f(str, "<this>");
        v vVar = new v("&nbsp;", " ", new p("^&nbsp;"));
        String str4 = (String) vVar.a();
        String str5 = (String) vVar.b();
        p pVar = (p) vVar.c();
        v vVar2 = new v("&emsp;", "\u3000", new p("^&emsp;"));
        String str6 = (String) vVar2.a();
        String str7 = (String) vVar2.b();
        p pVar2 = (p) vVar2.c();
        List<String> listL = new p("<br>|<BR>|<Br>|<bR>").l(str, 0);
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (Object obj : listL) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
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
                if (i != C1321q.m(listL)) {
                    strH = strH + "<br>";
                }
                sb2.append(strH);
                str7 = str2;
                str6 = str3;
                i = i2;
            }
            str3 = str10;
            str2 = str9;
            if (i != C1321q.m(listL)) {
                strH = strH + "<br>";
            }
            sb2.append(strH);
            str7 = str2;
            str6 = str3;
            i = i2;
        }
        return sb2.toString();
    }

    public static final SpannableString j(String str, Object... spans) {
        C1346t.f(str, "<this>");
        C1346t.f(spans, "spans");
        SpannableString spannableString = new SpannableString(str);
        for (Object obj : spans) {
            if (spannableString.length() > 0) {
                spannableString.setSpan(obj, 0, spannableString.length(), 33);
            }
        }
        return spannableString;
    }

    public static final Uri k(String str) {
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
