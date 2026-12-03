package p097t2;

import java.util.List;
import p106v2.n;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n> f19876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f19877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f19878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f19879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f19881f;

    public d(List<n> list, char c5, double d5, double d6, String str, String str2) {
        this.f19876a = list;
        this.f19877b = c5;
        this.f19878c = d5;
        this.f19879d = d6;
        this.f19880e = str;
        this.f19881f = str2;
    }

    public static int c(char c5, String str, String str2) {
        return (((c5 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<n> a() {
        return this.f19876a;
    }

    public double b() {
        return this.f19879d;
    }

    public int hashCode() {
        return c(this.f19877b, this.f19881f, this.f19880e);
    }
}
