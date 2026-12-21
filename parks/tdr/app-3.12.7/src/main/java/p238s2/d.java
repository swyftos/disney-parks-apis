package p238s2;

import java.util.List;
import p264u2.n;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n> f51317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f51318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f51319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f51320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f51321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f51322f;

    public d(List<n> list, char c10, double d10, double d11, String str, String str2) {
        this.f51317a = list;
        this.f51318b = c10;
        this.f51319c = d10;
        this.f51320d = d11;
        this.f51321e = str;
        this.f51322f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<n> a() {
        return this.f51317a;
    }

    public double b() {
        return this.f51320d;
    }

    public int hashCode() {
        return c(this.f51318b, this.f51322f, this.f51321e);
    }
}
