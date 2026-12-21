package V;

import java.text.DecimalFormat;
import java.util.ArrayList;

/* JADX INFO: compiled from: KeyCycleOscillator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f11889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11891c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11892d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11893e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<b> f11894f = new ArrayList<>();

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class a {
        public double a(float f10) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f11896b;
    }

    public float a(float f10) {
        return (float) this.f11889a.a(f10);
    }

    public String toString() {
        String str = this.f11890b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (b bVar : this.f11894f) {
            str = str + "[" + bVar.f11895a + " , " + decimalFormat.format(bVar.f11896b) + "] ";
        }
        return str;
    }
}
