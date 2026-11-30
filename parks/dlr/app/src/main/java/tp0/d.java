package tp0;

import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d {
    private long a;

    private d(long j) {
        this.a = j;
    }

    public static d a(long j) {
        return b(j / 1000);
    }

    public static d b(long j) {
        return new d(j);
    }

    public static d f() {
        return a(System.currentTimeMillis());
    }

    public long c() {
        return this.a;
    }

    public long d() {
        return c() * 1000;
    }

    public boolean e(d dVar) {
        return this.a < dVar.c();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d) && this.a == ((d) obj).a;
        }
        return true;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 1);
        StringBuilder sb = new StringBuilder();
        Date date = new Date(d());
        sb.append("NumericDate");
        sb.append("{");
        sb.append(c());
        sb.append(" -> ");
        sb.append(dateTimeInstance.format(date));
        sb.append('}');
        return sb.toString();
    }
}
