package V;

import java.text.DecimalFormat;
import java.util.ArrayList;

/* JADX INFO: compiled from: KeyCycleOscillator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4510c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4511d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4512e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<b> f4513f = new ArrayList<>();

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class a {
        public double a(float f5) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f4515b;
    }

    public float a(float f5) {
        return (float) this.f4508a.a(f5);
    }

    public String toString() {
        String str = this.f4509b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (b bVar : this.f4513f) {
            str = str + "[" + bVar.f4514a + " , " + decimalFormat.format(bVar.f4515b) + "] ";
        }
        return str;
    }
}
