package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.e;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BannersDataStoreProvider$Companion f15146d = new BannersDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15147e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15150c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15148a = str;
        this.f15149b = str2;
        this.f15150c = za.l.a(new Ka.a() { // from class: b3.l1
            public final Object invoke() {
                return e.a(context, this);
            }
        });
    }

    public static final String a(Context context, e eVar) {
        return StringUtils.getCacheFileSuffix(context, eVar.f15148a, eVar.f15149b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        p118y0.a<A0.f> aVarA = p123z0.f.a(getContext(), "com.braze.managers.banners.eligibility" + ((String) this.f15150c.getValue()), U.c(DataStoreKey.LAST_REFRESH_IN_SECONDS.getKey()));
        Context context = getContext();
        String str = "com.braze.managers.banners.storage" + ((String) this.f15150c.getValue());
        BannersDataStoreProvider$Companion bannersDataStoreProvider$Companion = f15146d;
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{aVarA, new p118y0.a(context, str, null, null, new c(bannersDataStoreProvider$Companion), 12, null), new p118y0.a(getContext(), "com.braze.managers.banners.impressions" + ((String) this.f15150c.getValue()), null, null, new d(bannersDataStoreProvider$Companion), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15147e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.banners" + ((String) this.f15150c.getValue());
    }
}
