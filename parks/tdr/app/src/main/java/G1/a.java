package G1;

import B1.e;
import B1.r;
import N0.C0574a;
import N0.InterfaceC0580g;
import N0.m;
import N0.v;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u5.d;
import v5.t;

/* JADX INFO: compiled from: SubripParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1096d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f1097e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f1098a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f1099b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f1100c = new v();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private M0.a a(Spanned spanned, String str) {
        byte b5;
        byte b6;
        M0.a.b bVarO = new M0.a.b().o(spanned);
        if (str == null) {
            return bVarO.a();
        }
        switch (str) {
            case "{\an1}":
                b5 = 0;
                break;
            case "{\an2}":
                b5 = 6;
                break;
            case "{\an3}":
                b5 = 3;
                break;
            case "{\an4}":
                b5 = 1;
                break;
            case "{\an5}":
                b5 = 7;
                break;
            case "{\an6}":
                b5 = 4;
                break;
            case "{\an7}":
                b5 = 2;
                break;
            case "{\an8}":
                b5 = 8;
                break;
            case "{\an9}":
                b5 = 5;
                break;
            default:
                b5 = -1;
                break;
        }
        if (b5 == 0 || b5 == 1 || b5 == 2) {
            bVarO.l(0);
        } else if (b5 == 3 || b5 == 4 || b5 == 5) {
            bVarO.l(2);
        } else {
            bVarO.l(1);
        }
        switch (str) {
            case "{\an1}":
                b6 = 0;
                break;
            case "{\an2}":
                b6 = 1;
                break;
            case "{\an3}":
                b6 = 2;
                break;
            case "{\an4}":
                b6 = 6;
                break;
            case "{\an5}":
                b6 = 7;
                break;
            case "{\an6}":
                b6 = 8;
                break;
            case "{\an7}":
                b6 = 3;
                break;
            case "{\an8}":
                b6 = 4;
                break;
            case "{\an9}":
                b6 = 5;
                break;
            default:
                b6 = -1;
                break;
        }
        if (b6 == 0 || b6 == 1 || b6 == 2) {
            bVarO.i(2);
        } else if (b6 == 3 || b6 == 4 || b6 == 5) {
            bVarO.i(0);
        } else {
            bVarO.i(1);
        }
        return bVarO.k(h(bVarO.d())).h(h(bVarO.c()), 0).a();
    }

    private Charset b(v vVar) {
        Charset charsetP = vVar.P();
        return charsetP != null ? charsetP : d.c;
    }

    public static float h(int i5) {
        if (i5 == 0) {
            return 0.08f;
        }
        if (i5 == 1) {
            return 0.5f;
        }
        if (i5 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long i(Matcher matcher, int i5) {
        String strGroup = matcher.group(i5 + 1);
        long j5 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) C0574a.e(matcher.group(i5 + 2))) * 60000) + (Long.parseLong((String) C0574a.e(matcher.group(i5 + 3))) * 1000);
        String strGroup2 = matcher.group(i5 + 4);
        if (strGroup2 != null) {
            j5 += Long.parseLong(strGroup2);
        }
        return j5 * 1000;
    }

    private String j(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f1097e.matcher(strTrim);
        int i5 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i5;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i5 += length;
        }
        return sb.toString();
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<e> interfaceC0580g) {
        long j5;
        String str;
        this.f1100c.S(bArr, i5 + i6);
        this.f1100c.U(i5);
        Charset charsetB = b(this.f1100c);
        long j6 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f189a == -9223372036854775807L || !bVar.f190b) ? null : new ArrayList();
        while (true) {
            String strT = this.f1100c.t(charsetB);
            if (strT == null) {
                break;
            }
            if (strT.length() != 0) {
                try {
                    Integer.parseInt(strT);
                    String strT2 = this.f1100c.t(charsetB);
                    if (strT2 == null) {
                        m.h("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f1096d.matcher(strT2);
                    if (matcher.matches()) {
                        long jI = i(matcher, 1);
                        long jI2 = i(matcher, 6);
                        int i7 = 0;
                        this.f1098a.setLength(0);
                        this.f1099b.clear();
                        String strT3 = this.f1100c.t(charsetB);
                        while (!TextUtils.isEmpty(strT3)) {
                            if (this.f1098a.length() > 0) {
                                this.f1098a.append("<br>");
                            }
                            this.f1098a.append(j(strT3, this.f1099b));
                            strT3 = this.f1100c.t(charsetB);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f1098a.toString());
                        while (true) {
                            if (i7 >= this.f1099b.size()) {
                                str = null;
                                break;
                            }
                            str = this.f1099b.get(i7);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        j5 = j6;
                        long j7 = bVar.f189a;
                        if (j7 == j5 || jI >= j7) {
                            interfaceC0580g.accept(new e(t.C(a(spannedFromHtml, str)), jI, jI2 - jI));
                        } else if (arrayList != null) {
                            arrayList.add(new e(t.C(a(spannedFromHtml, str)), jI, jI2 - jI));
                        }
                    } else {
                        j5 = j6;
                        m.h("SubripParser", "Skipping invalid timing: " + strT2);
                    }
                    j6 = j5;
                } catch (NumberFormatException unused) {
                    j5 = j6;
                    m.h("SubripParser", "Skipping invalid index: " + strT);
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0580g.accept((e) it.next());
            }
        }
    }

    @Override // B1.r
    public int g() {
        return 1;
    }
}
