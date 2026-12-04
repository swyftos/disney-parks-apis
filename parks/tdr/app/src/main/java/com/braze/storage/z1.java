package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.z1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z1 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FeatureFlagsDataStoreProvider$Companion f15348d = new FeatureFlagsDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15349e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15352c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15350a = str;
        this.f15351b = str2;
        this.f15352c = za.l.a(new Ka.a() { // from class: b3.x3
            public final Object invoke() {
                return z1.a(context, this);
            }
        });
    }

    public static final String a(Context context, z1 z1Var) {
        return StringUtils.getCacheFileSuffix(context, z1Var.f15350a, z1Var.f15351b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        p118y0.a<A0.f> aVarA = p123z0.f.a(getContext(), "com.braze.managers.featureflags.eligibility" + ((String) this.f15352c.getValue()), U.c(DataStoreKey.LAST_REFRESH_IN_SECONDS.getKey()));
        Context context = getContext();
        String str = "com.braze.managers.featureflags.storage" + ((String) this.f15352c.getValue());
        FeatureFlagsDataStoreProvider$Companion featureFlagsDataStoreProvider$Companion = f15348d;
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{aVarA, new p118y0.a(context, str, null, null, new x1(featureFlagsDataStoreProvider$Companion), 12, null), new p118y0.a(getContext(), "com.braze.managers.featureflags.impressions" + ((String) this.f15352c.getValue()), null, null, new y1(featureFlagsDataStoreProvider$Companion), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15349e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.featureflags." + ((String) this.f15352c.getValue());
    }
}
