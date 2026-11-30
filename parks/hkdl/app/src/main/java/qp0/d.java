package qp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.text.DateFormat;
import java.util.Date;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
        sb.append(Constants.URL_TOKEN_CHARACTER_START);
        sb.append(c());
        sb.append(" -> ");
        sb.append(dateTimeInstance.format(date));
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
