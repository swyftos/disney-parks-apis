package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2796u implements Iterable, InterfaceC2769q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27630a;

    public C2796u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f27630a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        return this.f27630a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        if (this.f27630a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.f27630a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return new C2796u(this.f27630a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2796u) {
            return this.f27630a.equals(((C2796u) obj).f27630a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        return Boolean.valueOf(!this.f27630a.isEmpty());
    }

    public final int hashCode() {
        return this.f27630a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2789t(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        String str2;
        String str3;
        String str4;
        byte b10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean zIsEmpty;
        C1 c11;
        int iA;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        switch (str.hashCode()) {
            case -1789698943:
                str3 = r10;
                str4 = "charAt";
                b10 = str.equals(str3) ? (byte) 2 : (byte) -1;
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    b10 = 14;
                    str3 = r10;
                }
                str3 = r10;
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b10 = 12;
                    str3 = r10;
                }
                str3 = r10;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str3 = r10;
                    b10 = 0;
                } else {
                    str3 = r10;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str3 = r10;
                    str4 = "charAt";
                    b10 = 1;
                } else {
                    str3 = "hasOwnProperty";
                    str4 = "charAt";
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b10 = 13;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -906336856:
                if (str.equals("search")) {
                    b10 = 7;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    b10 = 11;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b10 = 4;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b10 = 15;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 3568674:
                if (str.equals(str2)) {
                    b10 = 16;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 103668165:
                if (str.equals("match")) {
                    b10 = 5;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b10 = 8;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109648666:
                if (str.equals("split")) {
                    b10 = 9;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b10 = 10;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b10 = 6;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str3 = r10;
                    str4 = "charAt";
                    b10 = 3;
                } else {
                    str3 = "hasOwnProperty";
                    str4 = "charAt";
                }
                break;
            default:
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
        }
        String strA = "undefined";
        switch (b10) {
            case 0:
                C2672d2.j(str4, 1, list);
                int iA2 = !list.isEmpty() ? (int) C2672d2.a(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue()) : 0;
                String str5 = this.f27630a;
                return (iA2 < 0 || iA2 >= str5.length()) ? InterfaceC2769q.f27564U : new C2796u(String.valueOf(str5.charAt(iA2)));
            case 1:
                if (list.isEmpty()) {
                    return this;
                }
                StringBuilder sb2 = new StringBuilder(this.f27630a);
                for (int i14 = 0; i14 < list.size(); i14++) {
                    sb2.append(c10.b((InterfaceC2769q) list.get(i14)).a());
                }
                return new C2796u(sb2.toString());
            case 2:
                C2672d2.h(str3, 1, list);
                String str6 = this.f27630a;
                InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
                if ("length".equals(interfaceC2769qB.a())) {
                    return InterfaceC2769q.f27562S;
                }
                double dDoubleValue = interfaceC2769qB.b().doubleValue();
                return (dDoubleValue != Math.floor(dDoubleValue) || (i10 = (int) dDoubleValue) < 0 || i10 >= str6.length()) ? InterfaceC2769q.f27563T : InterfaceC2769q.f27562S;
            case 3:
                C2672d2.j("indexOf", 2, list);
                return new C2709i(Double.valueOf(this.f27630a.indexOf(list.size() > 0 ? c10.b((InterfaceC2769q) list.get(0)).a() : "undefined", (int) C2672d2.a(list.size() >= 2 ? c10.b((InterfaceC2769q) list.get(1)).b().doubleValue() : 0.0d))));
            case 4:
                C2672d2.j("lastIndexOf", 2, list);
                String str7 = this.f27630a;
                String strA2 = list.size() > 0 ? c10.b((InterfaceC2769q) list.get(0)).a() : "undefined";
                double dDoubleValue2 = list.size() < 2 ? Double.NaN : c10.b((InterfaceC2769q) list.get(1)).b().doubleValue();
                return new C2709i(Double.valueOf(str7.lastIndexOf(strA2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : C2672d2.a(dDoubleValue2)))));
            case 5:
                C2672d2.j("match", 1, list);
                Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : c10.b((InterfaceC2769q) list.get(0)).a()).matcher(this.f27630a);
                return matcher.find() ? new C2685f(Arrays.asList(new C2796u(matcher.group()))) : InterfaceC2769q.f27558O;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                C2672d2.j("replace", 2, list);
                InterfaceC2769q interfaceC2769qC = InterfaceC2769q.f27557N;
                if (!list.isEmpty()) {
                    strA = c10.b((InterfaceC2769q) list.get(0)).a();
                    if (list.size() > 1) {
                        interfaceC2769qC = c10.b((InterfaceC2769q) list.get(1));
                    }
                }
                String str8 = strA;
                String str9 = this.f27630a;
                int iIndexOf = str9.indexOf(str8);
                if (iIndexOf < 0) {
                    return this;
                }
                if (interfaceC2769qC instanceof AbstractC2717j) {
                    i11 = 0;
                    interfaceC2769qC = ((AbstractC2717j) interfaceC2769qC).c(c10, Arrays.asList(new C2796u(str8), new C2709i(Double.valueOf(iIndexOf)), this));
                } else {
                    i11 = 0;
                }
                return new C2796u(str9.substring(i11, iIndexOf) + interfaceC2769qC.a() + str9.substring(iIndexOf + str8.length()));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                C2672d2.j("search", 1, list);
                Matcher matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : c10.b((InterfaceC2769q) list.get(0)).a()).matcher(this.f27630a);
                return matcher2.find() ? new C2709i(Double.valueOf(matcher2.start())) : new C2709i(Double.valueOf(-1.0d));
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                C2672d2.j("slice", 2, list);
                String str10 = this.f27630a;
                double dA = C2672d2.a(!list.isEmpty() ? c10.b((InterfaceC2769q) list.get(0)).b().doubleValue() : 0.0d);
                int iMax = (int) (dA < 0.0d ? Math.max(((double) str10.length()) + dA, 0.0d) : Math.min(dA, str10.length()));
                double dA2 = C2672d2.a(list.size() > 1 ? c10.b((InterfaceC2769q) list.get(1)).b().doubleValue() : str10.length());
                return new C2796u(str10.substring(iMax, Math.max(0, ((int) (dA2 < 0.0d ? Math.max(((double) str10.length()) + dA2, 0.0d) : Math.min(dA2, str10.length()))) - iMax) + iMax));
            case 9:
                C2672d2.j("split", 2, list);
                String str11 = this.f27630a;
                if (str11.length() == 0) {
                    return new C2685f(Arrays.asList(this));
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String strA3 = c10.b((InterfaceC2769q) list.get(0)).a();
                    long jD = list.size() > 1 ? C2672d2.d(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()) : 2147483647L;
                    if (jD == 0) {
                        return new C2685f();
                    }
                    String[] strArrSplit = str11.split(Pattern.quote(strA3), ((int) jD) + 1);
                    int length = strArrSplit.length;
                    if (!strA3.isEmpty() || length <= 0) {
                        i12 = length;
                        i13 = 0;
                    } else {
                        zIsEmpty = strArrSplit[0].isEmpty();
                        i12 = length - 1;
                        if (!strArrSplit[i12].isEmpty()) {
                            i13 = zIsEmpty;
                            i12 = length;
                            i13 = zIsEmpty;
                        }
                    }
                    i13 = zIsEmpty;
                    if (length > jD) {
                        i12--;
                    }
                    while (i13 < i12) {
                        arrayList.add(new C2796u(strArrSplit[i13]));
                        i13++;
                    }
                }
                return new C2685f(arrayList);
            case 10:
                C2672d2.j("substring", 2, list);
                String str12 = this.f27630a;
                if (list.isEmpty()) {
                    c11 = c10;
                    iA = 0;
                } else {
                    c11 = c10;
                    iA = (int) C2672d2.a(c11.b((InterfaceC2769q) list.get(0)).b().doubleValue());
                }
                int iA3 = list.size() > 1 ? (int) C2672d2.a(c11.b((InterfaceC2769q) list.get(1)).b().doubleValue()) : str12.length();
                int iMin = Math.min(Math.max(iA, 0), str12.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str12.length());
                return new C2796u(str12.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 11:
                C2672d2.h("toLocaleUpperCase", 0, list);
                return new C2796u(this.f27630a.toUpperCase());
            case 12:
                C2672d2.h("toLocaleLowerCase", 0, list);
                return new C2796u(this.f27630a.toLowerCase());
            case 13:
                C2672d2.h("toLowerCase", 0, list);
                return new C2796u(this.f27630a.toLowerCase(Locale.ENGLISH));
            case 14:
                C2672d2.h("toString", 0, list);
                return this;
            case 15:
                C2672d2.h("toUpperCase", 0, list);
                return new C2796u(this.f27630a.toUpperCase(Locale.ENGLISH));
            case 16:
                C2672d2.h("toUpperCase", 0, list);
                return new C2796u(this.f27630a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return new C2782s(this);
    }

    public final String toString() {
        return "\"" + this.f27630a + "\"";
    }
}
