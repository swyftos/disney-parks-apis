package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p097h4.g;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f26122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f26123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f26124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<p071f4.c> f26125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f26127h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26129b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f26122c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f26123d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f26124e = strA3;
        f26125f = Collections.unmodifiableSet(new HashSet(Arrays.asList(p071f4.c.b("proto"), p071f4.c.b("json"))));
        f26126g = new a(strA, null);
        f26127h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f26128a = str;
        this.f26129b = str2;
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

    @Override // p097h4.g
    public Set<p071f4.c> a() {
        return f26125f;
    }

    public byte[] b() {
        String str = this.f26129b;
        if (str == null && this.f26128a == null) {
            return null;
        }
        String str2 = this.f26128a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f26129b;
    }

    public String e() {
        return this.f26128a;
    }

    @Override // p097h4.f
    public byte[] getExtras() {
        return b();
    }

    @Override // p097h4.f
    public String getName() {
        return "cct";
    }
}
