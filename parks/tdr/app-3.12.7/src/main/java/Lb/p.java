package Lb;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: Stats.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p f7376g = new p();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SimpleDateFormat f7377h = new SimpleDateFormat("HH:mm:ss.SSS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<a> f7378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7379b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f7383f;

    /* JADX INFO: compiled from: Stats.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f7384a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f7385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Date f7386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Date f7387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Date f7388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Date f7389f;
    }

    private p() {
        a();
    }

    private String b(Date date) {
        String str;
        if (date == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = f7377h;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(date);
        }
        return str;
    }

    public static p c() {
        return f7376g;
    }

    private void f(a aVar, boolean z10) {
        if (z10) {
            Jb.d.a("Stats", "sample start time, sample stop time, first detection time, last detection time, max millis between detections, detection count", new Object[0]);
        }
        Jb.d.a("Stats", "%s, %s, %s, %s, %s, %s", b(aVar.f7388e), b(aVar.f7389f), b(aVar.f7386c), b(aVar.f7387d), Long.valueOf(aVar.f7385b), Long.valueOf(aVar.f7384a));
    }

    private void g() {
        Jb.d.a("Stats", "--- Stats for %s samples", Integer.valueOf(this.f7378a.size()));
        Iterator<a> it = this.f7378a.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            f(it.next(), z10);
            z10 = false;
        }
    }

    private void i() {
        if (this.f7383f == null || (this.f7379b > 0 && new Date().getTime() - this.f7383f.f7388e.getTime() >= this.f7379b)) {
            h();
        }
    }

    public void a() {
        this.f7378a = new ArrayList<>();
        h();
    }

    public boolean d() {
        return this.f7382e;
    }

    public void e(org.altbeacon.beacon.c cVar) {
        i();
        a aVar = this.f7383f;
        aVar.f7384a++;
        if (aVar.f7386c == null) {
            aVar.f7386c = new Date();
        }
        if (this.f7383f.f7387d != null) {
            long time = new Date().getTime() - this.f7383f.f7387d.getTime();
            a aVar2 = this.f7383f;
            if (time > aVar2.f7385b) {
                aVar2.f7385b = time;
            }
        }
        this.f7383f.f7387d = new Date();
    }

    public void h() {
        Date date = new Date();
        if (this.f7383f != null) {
            date = new Date(this.f7383f.f7388e.getTime() + this.f7379b);
            a aVar = this.f7383f;
            aVar.f7389f = date;
            if (!this.f7381d && this.f7380c) {
                f(aVar, true);
            }
        }
        a aVar2 = new a();
        this.f7383f = aVar2;
        aVar2.f7388e = date;
        this.f7378a.add(aVar2);
        if (this.f7381d) {
            g();
        }
    }
}
