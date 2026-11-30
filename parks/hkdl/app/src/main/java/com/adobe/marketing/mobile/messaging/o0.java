package com.adobe.marketing.mobile.messaging;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class o0 implements Serializable {
    private String a;

    /* JADX WARN: Illegal instructions before constructor call */
    public o0() {
        String str;
        if (td.m.a(ed.k0.f().e().c())) {
            str = null;
        } else {
            str = "mobileapp://" + ed.k0.f().e().c();
        }
        this(true, str);
    }

    public static o0 a(Map<String, Object> map) {
        if (td.h.a(map) || !map.containsKey("uri")) {
            ed.t.a("Messaging", "Surface", "Cannot create Surface object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        String strQ = td.b.q(map, "uri", null);
        if (!td.m.a(strQ)) {
            return b(strQ);
        }
        ed.t.a("Messaging", "Surface", "Cannot create Surface object, provided data does not contain a valid uri.", new Object[0]);
        return null;
    }

    static o0 b(String str) {
        o0 o0Var = new o0(true, str);
        if (o0Var.d()) {
            return o0Var;
        }
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.a = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.a);
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        try {
            new URI(this.a);
            return this.a.startsWith("mobileapp://");
        } catch (URISyntaxException unused) {
            ed.t.f("Messaging", "Surface", "Invalid surface URI found: %s", this.a);
            return false;
        }
    }

    public Map<String, Object> e() {
        HashMap map = new HashMap();
        map.put("uri", this.a);
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o0) {
            return ((o0) obj).c().equals(this.a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }

    private o0(boolean z, String str) {
        String str2 = "unknown";
        if (z) {
            this.a = td.m.a(str) ? "unknown" : str;
            return;
        }
        String strC = ed.k0.f().e().c();
        if (!td.m.a(strC)) {
            if (td.m.a(str)) {
                str2 = "mobileapp://" + strC;
            } else {
                str2 = "mobileapp://" + strC + File.separator + str;
            }
        }
        this.a = str2;
    }
}
