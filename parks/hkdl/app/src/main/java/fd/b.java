package fd;

import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b {
    private final Date a;

    private b(Date date) {
        this.a = date;
    }

    public static b a(long j) {
        return new b(new Date(System.currentTimeMillis() + j));
    }

    public static b b(Date date) {
        return new b(date);
    }

    public static b e() {
        return new b(null);
    }

    public final Date c() {
        return this.a;
    }

    public boolean d() {
        return this.a != null && System.currentTimeMillis() >= this.a.getTime();
    }
}
