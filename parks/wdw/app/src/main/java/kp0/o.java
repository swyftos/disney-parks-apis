package kp0;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import okhttp3.internal.url._UrlKt;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: classes7.dex */
public class o {
    private static final o g = new o();
    private static final SimpleDateFormat h = new SimpleDateFormat("HH:mm:ss.SSS");
    private ArrayList<a> a;
    private long b = 0;
    private boolean c;
    private boolean d;
    private boolean e;
    private a f;

    public static class a {
        public long a = 0;
        public long b;
        public Date c;
        public Date d;
        public Date e;
        public Date f;
    }

    private o() {
        a();
    }

    private String b(Date date) {
        String str;
        if (date == null) {
            return _UrlKt.FRAGMENT_ENCODE_SET;
        }
        SimpleDateFormat simpleDateFormat = h;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(date);
        }
        return str;
    }

    public static o c() {
        return g;
    }

    private void f(a aVar, boolean z) {
        if (z) {
            ip0.e.a("Stats", "sample start time, sample stop time, first detection time, last detection time, max millis between detections, detection count", new Object[0]);
        }
        ip0.e.a("Stats", "%s, %s, %s, %s, %s, %s", b(aVar.e), b(aVar.f), b(aVar.c), b(aVar.d), Long.valueOf(aVar.b), Long.valueOf(aVar.a));
    }

    private void g() {
        ip0.e.a("Stats", "--- Stats for %s samples", Integer.valueOf(this.a.size()));
        Iterator<a> it = this.a.iterator();
        boolean z = true;
        while (it.hasNext()) {
            f(it.next(), z);
            z = false;
        }
    }

    private void i() {
        if (this.f == null || (this.b > 0 && new Date().getTime() - this.f.e.getTime() >= this.b)) {
            h();
        }
    }

    public void a() {
        this.a = new ArrayList<>();
        h();
    }

    public boolean d() {
        return this.e;
    }

    public void e(Beacon beacon) {
        i();
        a aVar = this.f;
        aVar.a++;
        if (aVar.c == null) {
            aVar.c = new Date();
        }
        if (this.f.d != null) {
            long time = new Date().getTime() - this.f.d.getTime();
            a aVar2 = this.f;
            if (time > aVar2.b) {
                aVar2.b = time;
            }
        }
        this.f.d = new Date();
    }

    public void h() {
        Date date = new Date();
        if (this.f != null) {
            date = new Date(this.f.e.getTime() + this.b);
            a aVar = this.f;
            aVar.f = date;
            if (!this.d && this.c) {
                f(aVar, true);
            }
        }
        a aVar2 = new a();
        this.f = aVar2;
        aVar2.e = date;
        this.a.add(aVar2);
        if (this.d) {
            g();
        }
    }
}
