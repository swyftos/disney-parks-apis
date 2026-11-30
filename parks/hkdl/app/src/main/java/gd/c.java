package gd;

import ed.t;
import fd.d;
import java.io.File;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c implements d {
    private final a a = new a("aepsdkcache");

    private fd.b c(String str) {
        try {
            return str == null ? fd.b.e() : fd.b.b(new Date(Long.parseLong(str)));
        } catch (NumberFormatException unused) {
            t.a("Services", "FileCacheService", "Failed to parse expiry from stored metadata. Marking as expired", new Object[0]);
            return fd.b.b(new Date(0L));
        }
    }

    @Override // fd.d
    public boolean a(String str, String str2) {
        return this.a.e(str, str2);
    }

    @Override // fd.d
    public boolean b(String str, String str2, fd.a aVar) {
        if (this.a.b(str) != null) {
            return this.a.c(str, str2, aVar);
        }
        t.a("Services", "FileCacheService", "Could not set value for key: [%s] in cache: [%s].Cache creation failed.", new Object[0]);
        return false;
    }

    @Override // fd.d
    public fd.c get(String str, String str2) {
        File fileF = this.a.f(str, str2);
        if (fileF == null) {
            return null;
        }
        Map<String, String> mapH = this.a.h(str, str2);
        if (mapH == null) {
            t.a("Services", "FileCacheService", "Could not find metadata for key: [%s] in cache: [%s].", new Object[0]);
            a(str, str2);
            return null;
        }
        fd.b bVarC = c(mapH.get("expiryInMillis"));
        if (!bVarC.d()) {
            return new b(fileF, bVarC, mapH);
        }
        t.a("Services", "FileCacheService", "Cache entry for key: [%s] in cache: [%s] has expired.", new Object[0]);
        a(str, str2);
        return null;
    }
}
