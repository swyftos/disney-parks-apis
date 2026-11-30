package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class o {
    private final List<String> a;
    private final md.d b = ld.k0.f().b();
    private final String c = l.b();
    private File d;

    o(List<String> list) {
        this.a = list;
        d();
    }

    public static /* synthetic */ void a(o oVar, String str, AdobeCallback adobeCallback, md.c cVar, ld.o oVar2) {
        oVar.getClass();
        if (oVar2 == null) {
            ld.t.f("Messaging", "MessageAssetDownloader", "downloadAsset - connection returned from NetworkService was null. Aborting asset download for: %s", str);
            if (adobeCallback != null) {
                adobeCallback.b(null);
                return;
            }
            return;
        }
        if (oVar2.getResponseCode() == 304) {
            ld.t.a("Messaging", "MessageAssetDownloader", "downloadAsset - Asset was cached previously: %s", str);
            oVar2.close();
            if (adobeCallback != null) {
                adobeCallback.b(cVar);
                return;
            }
            return;
        }
        if (oVar2.getResponseCode() == 200) {
            oVar.b(oVar2, str, adobeCallback);
            oVar2.close();
            return;
        }
        ld.t.a("Messaging", "MessageAssetDownloader", "downloadAsset - Failed to download asset from URL: %s", str);
        oVar2.close();
        if (adobeCallback != null) {
            adobeCallback.b(null);
        }
    }

    private void b(ld.o oVar, String str, AdobeCallback<md.c> adobeCallback) {
        if (ae.m.a(this.c)) {
            ld.t.a("Messaging", "MessageAssetDownloader", "cacheAssetData - Failed to cache asset from %s, the asset cache location is not available.", str);
            return;
        }
        if (!d()) {
            ld.t.a("Messaging", "MessageAssetDownloader", "cacheAssetData - Cannot cache asset, failed to create image cache directory.", new Object[0]);
            return;
        }
        ld.t.a("Messaging", "MessageAssetDownloader", "cacheAssetData - Caching asset %s.", str);
        this.b.b(this.c, str, new md.a(oVar.getInputStream(), md.b.e(), h(oVar)));
        if (adobeCallback != null) {
            ld.t.a("Messaging", "MessageAssetDownloader", "cacheAssetData - Downloaded and cached asset from %s.", str);
            adobeCallback.b(this.b.get(this.c, str));
        }
    }

    private void c(File file, List<String> list) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                c(file2, list);
            }
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!file.getName().equals(com.adobe.marketing.mobile.internal.util.o.a(it.next())) && file.exists()) {
                file.delete();
            }
        }
    }

    private boolean d() {
        if (ae.m.a(this.c)) {
            ld.t.a("Messaging", "MessageAssetDownloader", "createAssetCacheDirectory - Failed to create asset cache directory, the asset cache location is not available.", new Object[0]);
            return false;
        }
        try {
            File file = new File(this.c);
            this.d = file;
            if (file.exists()) {
                return true;
            }
            return this.d.mkdirs();
        } catch (Exception e) {
            ld.t.f("Messaging", "MessageAssetDownloader", "createAssetCacheDirectory - An unexpected error occurred while managing the image cache directory: \n %s", e.getLocalizedMessage());
            return false;
        }
    }

    private Map<String, String> g(md.c cVar) {
        HashMap map = new HashMap();
        if (cVar == null) {
            return map;
        }
        Map<String, String> metadata = cVar.getMetadata();
        String str = metadata == null ? "" : metadata.get("Etag");
        map.put("If-None-Match", str != null ? str : "");
        String str2 = metadata == null ? null : metadata.get("Last-Modified");
        long j = 0;
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
            }
        }
        map.put("If-Modified-Since", ae.n.g(j, TimeZone.getTimeZone("GMT"), Locale.US));
        return map;
    }

    private HashMap<String, String> h(ld.o oVar) {
        HashMap<String, String> map = new HashMap<>();
        Date dateI = ae.n.i(oVar.b("Last-Modified"), TimeZone.getTimeZone("GMT"), Locale.US);
        map.put("Last-Modified", dateI == null ? String.valueOf(new Date(0L).getTime()) : String.valueOf(dateI.getTime()));
        String strB = oVar.b("Etag");
        if (strB == null) {
            strB = "";
        }
        map.put("Etag", strB);
        return map;
    }

    void e(final String str, final AdobeCallback<md.c> adobeCallback) {
        if (ae.m.a(str)) {
            ld.t.a("Messaging", "MessageAssetDownloader", "downloadAsset - Failed to download asset, the asset url is null or empty.", new Object[0]);
            if (adobeCallback != null) {
                adobeCallback.b(null);
                return;
            }
            return;
        }
        final md.c cVar = this.b.get(this.c, str);
        ld.k0.f().h().a(new ld.x(str, ld.r.GET, null, g(cVar), 5, 5), new ld.w() { // from class: com.adobe.marketing.mobile.messaging.n
            @Override // ld.w
            public final void a(ld.o oVar) {
                o.a(this.a, str, adobeCallback, cVar, oVar);
            }
        });
    }

    void f() {
        if (ae.m.a(this.c)) {
            ld.t.a("Messaging", "MessageAssetDownloader", "downloadAssetCollection - Failed to download assets, the asset cache location is not available.", new Object[0]);
            return;
        }
        List<String> list = this.a;
        if (list == null || list.isEmpty()) {
            ld.t.f("Messaging", "MessageAssetDownloader", "downloadAssetCollection - Empty list of assets provided, will not download any assets.", new Object[0]);
            return;
        }
        File file = this.d;
        if (file != null) {
            c(file, this.a);
        }
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            e(it.next(), null);
        }
    }
}
