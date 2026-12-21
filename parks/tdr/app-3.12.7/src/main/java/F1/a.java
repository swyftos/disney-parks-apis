package F1;

import A1.e;
import A1.r;
import M0.C1466a;
import M0.InterfaceC1472g;
import M0.m;
import M0.v;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p254t5.d;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: SubripParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f1976d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f1977e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f1978a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f1979b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f1980c = new v();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private L0.a a(Spanned spanned, String str) {
        byte b10;
        byte b11;
        L0.a.b bVarO = new L0.a.b().o(spanned);
        if (str == null) {
            return bVarO.a();
        }
        switch (str) {
            case "{\an1}":
                b10 = 0;
                break;
            case "{\an2}":
                b10 = 6;
                break;
            case "{\an3}":
                b10 = 3;
                break;
            case "{\an4}":
                b10 = 1;
                break;
            case "{\an5}":
                b10 = 7;
                break;
            case "{\an6}":
                b10 = 4;
                break;
            case "{\an7}":
                b10 = 2;
                break;
            case "{\an8}":
                b10 = 8;
                break;
            case "{\an9}":
                b10 = 5;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            bVarO.l(0);
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            bVarO.l(2);
        } else {
            bVarO.l(1);
        }
        switch (str) {
            case "{\an1}":
                b11 = 0;
                break;
            case "{\an2}":
                b11 = 1;
                break;
            case "{\an3}":
                b11 = 2;
                break;
            case "{\an4}":
                b11 = 6;
                break;
            case "{\an5}":
                b11 = 7;
                break;
            case "{\an6}":
                b11 = 8;
                break;
            case "{\an7}":
                b11 = 3;
                break;
            case "{\an8}":
                b11 = 4;
                break;
            case "{\an9}":
                b11 = 5;
                break;
            default:
                b11 = -1;
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            bVarO.i(2);
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            bVarO.i(0);
        } else {
            bVarO.i(1);
        }
        return bVarO.k(h(bVarO.d())).h(h(bVarO.c()), 0).a();
    }

    private Charset g(v vVar) {
        Charset charsetP = vVar.P();
        return charsetP != null ? charsetP : d.f51847c;
    }

    public static float h(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long i(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) C1466a.e(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) C1466a.e(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    private String j(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f1977e.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<e> interfaceC1472g) {
        long j10;
        String str;
        this.f1980c.S(bArr, i10 + i11);
        this.f1980c.U(i10);
        Charset charsetG = g(this.f1980c);
        long j11 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f83a == -9223372036854775807L || !bVar.f84b) ? null : new ArrayList();
        while (true) {
            String strT = this.f1980c.t(charsetG);
            if (strT == null) {
                break;
            }
            if (strT.length() != 0) {
                try {
                    Integer.parseInt(strT);
                    String strT2 = this.f1980c.t(charsetG);
                    if (strT2 == null) {
                        m.h("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f1976d.matcher(strT2);
                    if (matcher.matches()) {
                        long jI = i(matcher, 1);
                        long jI2 = i(matcher, 6);
                        int i12 = 0;
                        this.f1978a.setLength(0);
                        this.f1979b.clear();
                        String strT3 = this.f1980c.t(charsetG);
                        while (!TextUtils.isEmpty(strT3)) {
                            if (this.f1978a.length() > 0) {
                                this.f1978a.append("<br>");
                            }
                            this.f1978a.append(j(strT3, this.f1979b));
                            strT3 = this.f1980c.t(charsetG);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f1978a.toString());
                        while (true) {
                            if (i12 >= this.f1979b.size()) {
                                str = null;
                                break;
                            }
                            str = this.f1979b.get(i12);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        j10 = j11;
                        long j12 = bVar.f83a;
                        if (j12 == j10 || jI >= j12) {
                            interfaceC1472g.accept(new e(AbstractC5173t.C(a(spannedFromHtml, str)), jI, jI2 - jI));
                        } else if (arrayList != null) {
                            arrayList.add(new e(AbstractC5173t.C(a(spannedFromHtml, str)), jI, jI2 - jI));
                        }
                    } else {
                        j10 = j11;
                        m.h("SubripParser", "Skipping invalid timing: " + strT2);
                    }
                    j11 = j10;
                } catch (NumberFormatException unused) {
                    j10 = j11;
                    m.h("SubripParser", "Skipping invalid index: " + strT);
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC1472g.accept((e) it.next());
            }
        }
    }

    @Override // A1.r
    public int f() {
        return 1;
    }
}
