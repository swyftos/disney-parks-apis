package ed;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class d {
    private final String a;
    private final Date b;
    private final String c;

    public d(String str) {
        this(UUID.randomUUID().toString(), new Date(), str);
    }

    public String a() {
        return this.c;
    }

    public Date b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        return "DataEntity{uniqueIdentifier='" + this.a + "', timeStamp=" + this.b + ", data=" + this.c + '}';
    }

    public d(String str, Date date, String str2) {
        this.a = str;
        this.b = date;
        this.c = str2;
    }
}
