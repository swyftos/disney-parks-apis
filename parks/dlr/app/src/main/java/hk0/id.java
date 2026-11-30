package hk0;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class id {
    public final String a;
    public final z b;
    public final vn c;
    public final List d;

    public id(z zVar, vn vnVar, List list, ob obVar) {
        String string = vm.a().toString();
        this.a = string;
        this.b = zVar;
        this.c = vnVar;
        this.d = list;
        wd.a(string, Long.valueOf(obVar.a()));
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof id) {
            return ((id) obj).a.equals(this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return String.format("Request id: %s, use case: %s, caller: %s, resource: %s", this.a, this.b, this.c, this.d);
    }
}
