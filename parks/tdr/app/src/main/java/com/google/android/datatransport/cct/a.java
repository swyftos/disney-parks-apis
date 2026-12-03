package com.google.android.datatransport.cct;

import i4.g;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f16644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f16645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<g4.c> f16647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f16648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f16649h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16651b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f16644c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f16645d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f16646e = strA3;
        f16647f = Collections.unmodifiableSet(new HashSet(Arrays.asList(g4.c.b("proto"), g4.c.b("json"))));
        f16648g = new a(strA, null);
        f16649h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f16650a = str;
        this.f16651b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // i4.g
    public Set<g4.c> a() {
        return f16647f;
    }

    public byte[] b() {
        String str = this.f16651b;
        if (str == null && this.f16650a == null) {
            return null;
        }
        String str2 = this.f16650a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f16651b;
    }

    public String e() {
        return this.f16650a;
    }

    @Override // i4.f
    public byte[] getExtras() {
        return b();
    }

    @Override // i4.f
    public String getName() {
        return "cct";
    }
}
