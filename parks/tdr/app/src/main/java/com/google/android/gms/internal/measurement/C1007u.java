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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1007u implements Iterable, InterfaceC0980q {
    private final String a;

    public C1007u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Double b() {
        if (this.a.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.a);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q d() {
        return new C1007u(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1007u) {
            return this.a.equals(((C1007u) obj).a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Boolean h() {
        return Boolean.valueOf(!this.a.isEmpty());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1000t(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q j(String str, C1 c1, List list) {
        String str2;
        String str3;
        String str4;
        byte b;
        int i;
        int i2;
        int i3;
        int i4;
        boolean zIsEmpty;
        C1 c2;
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
                b = str.equals(str3) ? (byte) 2 : (byte) -1;
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    b = 14;
                    str3 = r10;
                }
                str3 = r10;
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    b = 12;
                    str3 = r10;
                }
                str3 = r10;
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str3 = r10;
                    b = 0;
                } else {
                    str3 = r10;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str3 = r10;
                    str4 = "charAt";
                    b = 1;
                } else {
                    str3 = "hasOwnProperty";
                    str4 = "charAt";
                }
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b = 13;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -906336856:
                if (str.equals("search")) {
                    b = 7;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    b = 11;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 4;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b = 15;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 3568674:
                if (str.equals(str2)) {
                    b = 16;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 103668165:
                if (str.equals("match")) {
                    b = 5;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 8;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = 9;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 10;
                    str3 = r10;
                    str4 = "charAt";
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b = 6;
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
                    b = 3;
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
        switch (b) {
            case 0:
                C0883d2.j(str4, 1, list);
                int iA2 = !list.isEmpty() ? (int) C0883d2.a(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue()) : 0;
                String str5 = this.a;
                return (iA2 < 0 || iA2 >= str5.length()) ? InterfaceC0980q.U : new C1007u(String.valueOf(str5.charAt(iA2)));
            case 1:
                if (list.isEmpty()) {
                    return this;
                }
                StringBuilder sb = new StringBuilder(this.a);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    sb.append(c1.b((InterfaceC0980q) list.get(i9)).a());
                }
                return new C1007u(sb.toString());
            case 2:
                C0883d2.h(str3, 1, list);
                String str6 = this.a;
                InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
                if ("length".equals(interfaceC0980qB.a())) {
                    return InterfaceC0980q.S;
                }
                double dDoubleValue = interfaceC0980qB.b().doubleValue();
                return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str6.length()) ? InterfaceC0980q.T : InterfaceC0980q.S;
            case 3:
                C0883d2.j("indexOf", 2, list);
                return new C0920i(Double.valueOf(this.a.indexOf(list.size() > 0 ? c1.b((InterfaceC0980q) list.get(0)).a() : "undefined", (int) C0883d2.a(list.size() >= 2 ? c1.b((InterfaceC0980q) list.get(1)).b().doubleValue() : 0.0d))));
            case 4:
                C0883d2.j("lastIndexOf", 2, list);
                String str7 = this.a;
                String strA2 = list.size() > 0 ? c1.b((InterfaceC0980q) list.get(0)).a() : "undefined";
                double dDoubleValue2 = list.size() < 2 ? Double.NaN : c1.b((InterfaceC0980q) list.get(1)).b().doubleValue();
                return new C0920i(Double.valueOf(str7.lastIndexOf(strA2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : C0883d2.a(dDoubleValue2)))));
            case 5:
                C0883d2.j("match", 1, list);
                Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : c1.b((InterfaceC0980q) list.get(0)).a()).matcher(this.a);
                return matcher.find() ? new C0896f(Arrays.asList(new C1007u(matcher.group()))) : InterfaceC0980q.O;
            case 6:
                C0883d2.j("replace", 2, list);
                InterfaceC0980q interfaceC0980qC = InterfaceC0980q.N;
                if (!list.isEmpty()) {
                    strA = c1.b((InterfaceC0980q) list.get(0)).a();
                    if (list.size() > 1) {
                        interfaceC0980qC = c1.b((InterfaceC0980q) list.get(1));
                    }
                }
                String str8 = strA;
                String str9 = this.a;
                int iIndexOf = str9.indexOf(str8);
                if (iIndexOf < 0) {
                    return this;
                }
                if (interfaceC0980qC instanceof AbstractC0928j) {
                    i2 = 0;
                    interfaceC0980qC = ((AbstractC0928j) interfaceC0980qC).c(c1, Arrays.asList(new C1007u(str8), new C0920i(Double.valueOf(iIndexOf)), this));
                } else {
                    i2 = 0;
                }
                return new C1007u(str9.substring(i2, iIndexOf) + interfaceC0980qC.a() + str9.substring(iIndexOf + str8.length()));
            case 7:
                C0883d2.j("search", 1, list);
                Matcher matcher2 = Pattern.compile(list.isEmpty() ? "undefined" : c1.b((InterfaceC0980q) list.get(0)).a()).matcher(this.a);
                return matcher2.find() ? new C0920i(Double.valueOf(matcher2.start())) : new C0920i(Double.valueOf(-1.0d));
            case 8:
                C0883d2.j("slice", 2, list);
                String str10 = this.a;
                double dA = C0883d2.a(!list.isEmpty() ? c1.b((InterfaceC0980q) list.get(0)).b().doubleValue() : 0.0d);
                int iMax = (int) (dA < 0.0d ? Math.max(((double) str10.length()) + dA, 0.0d) : Math.min(dA, str10.length()));
                double dA2 = C0883d2.a(list.size() > 1 ? c1.b((InterfaceC0980q) list.get(1)).b().doubleValue() : str10.length());
                return new C1007u(str10.substring(iMax, Math.max(0, ((int) (dA2 < 0.0d ? Math.max(((double) str10.length()) + dA2, 0.0d) : Math.min(dA2, str10.length()))) - iMax) + iMax));
            case 9:
                C0883d2.j("split", 2, list);
                String str11 = this.a;
                if (str11.length() == 0) {
                    return new C0896f(Arrays.asList(this));
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String strA3 = c1.b((InterfaceC0980q) list.get(0)).a();
                    long jD = list.size() > 1 ? C0883d2.d(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()) : 2147483647L;
                    if (jD == 0) {
                        return new C0896f();
                    }
                    String[] strArrSplit = str11.split(Pattern.quote(strA3), ((int) jD) + 1);
                    int length = strArrSplit.length;
                    if (!strA3.isEmpty() || length <= 0) {
                        i3 = length;
                        i4 = 0;
                    } else {
                        zIsEmpty = strArrSplit[0].isEmpty();
                        i3 = length - 1;
                        if (!strArrSplit[i3].isEmpty()) {
                            i4 = zIsEmpty;
                            i3 = length;
                            i4 = zIsEmpty;
                        }
                    }
                    i4 = zIsEmpty;
                    if (length > jD) {
                        i3--;
                    }
                    while (i4 < i3) {
                        arrayList.add(new C1007u(strArrSplit[i4]));
                        i4++;
                    }
                }
                return new C0896f(arrayList);
            case 10:
                C0883d2.j("substring", 2, list);
                String str12 = this.a;
                if (list.isEmpty()) {
                    c2 = c1;
                    iA = 0;
                } else {
                    c2 = c1;
                    iA = (int) C0883d2.a(c2.b((InterfaceC0980q) list.get(0)).b().doubleValue());
                }
                int iA3 = list.size() > 1 ? (int) C0883d2.a(c2.b((InterfaceC0980q) list.get(1)).b().doubleValue()) : str12.length();
                int iMin = Math.min(Math.max(iA, 0), str12.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str12.length());
                return new C1007u(str12.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 11:
                C0883d2.h("toLocaleUpperCase", 0, list);
                return new C1007u(this.a.toUpperCase());
            case 12:
                C0883d2.h("toLocaleLowerCase", 0, list);
                return new C1007u(this.a.toLowerCase());
            case 13:
                C0883d2.h("toLowerCase", 0, list);
                return new C1007u(this.a.toLowerCase(Locale.ENGLISH));
            case 14:
                C0883d2.h("toString", 0, list);
                return this;
            case 15:
                C0883d2.h("toUpperCase", 0, list);
                return new C1007u(this.a.toUpperCase(Locale.ENGLISH));
            case 16:
                C0883d2.h("toUpperCase", 0, list);
                return new C1007u(this.a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Iterator n() {
        return new C0993s(this);
    }

    public final String toString() {
        return "\"" + this.a + "\"";
    }
}
