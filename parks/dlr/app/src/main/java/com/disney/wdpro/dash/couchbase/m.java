package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import com.couchbase.lite.internal.utils.FileUtils;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class m {
    private final Context context;
    private final Map<String, w> databases = new ConcurrentHashMap();
    private final Map<w, Boolean> replicate = new ConcurrentHashMap();
    private final Provider<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistrationProvider;

    public m(Context context, Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider) {
        this.context = context;
        this.sessionSyncRegistrationProvider = provider;
    }

    public void a(String str, w wVar) {
        b(str, wVar, true);
    }

    public void b(String str, w wVar, boolean z) {
        this.databases.put(str, wVar);
        this.replicate.put(wVar, Boolean.valueOf(z));
    }

    public void c() {
        Iterator<w> it = this.databases.values().iterator();
        while (it.hasNext()) {
            it.next().f0();
        }
    }

    public void d() {
        Iterator<w> it = this.databases.values().iterator();
        while (it.hasNext()) {
            it.next().C();
        }
    }

    public w e(String str) {
        return this.databases.get(str);
    }

    public boolean f() {
        Iterator<w> it = this.databases.values().iterator();
        while (it.hasNext()) {
            if (it.next().T()) {
                return true;
            }
        }
        return false;
    }

    public void g(String str) {
        this.databases.remove(str);
    }

    public void h(String... strArr) {
        Collection<w> collectionValues = this.databases.values();
        if (collectionValues.isEmpty()) {
            return;
        }
        Pattern patternCompile = Pattern.compile("^(?!(" + com.google.common.base.l.k(AnalyticsContextData.PIPELINE_SYMBOL).f(com.google.common.collect.e0.p(collectionValues).k(new com.google.common.base.t() { // from class: com.disney.wdpro.dash.couchbase.k
            public final boolean apply(Object obj) {
                return Objects.nonNull((w) obj);
            }
        }).y(new com.google.common.base.k() { // from class: com.disney.wdpro.dash.couchbase.l
            public final Object apply(Object obj) {
                return ((w) obj).I();
            }
        }).f(strArr)).replace(PriceUtils.RADIX_POINT, "\\.") + ").*\\.cblite2)(?:.*\\.cblite2)");
        File[] fileArrListFiles = this.context.getFilesDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (patternCompile.matcher(file.getName()).find()) {
                    file.getName();
                    FileUtils.eraseFileOrDir(file);
                }
            }
        }
    }

    public void i() {
        Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider = this.sessionSyncRegistrationProvider;
        if (provider != null) {
            ((com.disney.wdpro.dash.couchbase.session_sync.i) provider.get()).b();
        }
        for (w wVar : this.databases.values()) {
            if (Boolean.TRUE.equals(this.replicate.get(wVar))) {
                wVar.k0();
            }
        }
    }

    public void j() {
        Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider = this.sessionSyncRegistrationProvider;
        if (provider != null) {
            ((com.disney.wdpro.dash.couchbase.session_sync.i) provider.get()).a();
        }
        for (w wVar : this.databases.values()) {
            if (Boolean.TRUE.equals(this.replicate.get(wVar))) {
                wVar.l0();
            }
        }
    }
}
