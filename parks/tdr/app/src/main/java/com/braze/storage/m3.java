package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.m3;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m3 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TriggerDataStoreProvider$Companion f15222d = new TriggerDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15223e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15226c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15224a = str;
        this.f15225b = str2;
        this.f15226c = za.l.a(new Ka.a() { // from class: b3.R1
            public final Object invoke() {
                return m3.a(context, this);
            }
        });
    }

    public static final String a(Context context, m3 m3Var) {
        return StringUtils.getCacheFileSuffix(context, m3Var.f15224a, m3Var.f15225b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.triggers.actions" + ((String) this.f15226c.getValue());
        TriggerDataStoreProvider$Companion triggerDataStoreProvider$Companion = f15222d;
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{new p118y0.a(context, str, null, null, new k3(triggerDataStoreProvider$Companion), 12, null), new p118y0.a(getContext(), "com.appboy.storage.triggers.re_eligibility" + ((String) this.f15226c.getValue()), null, null, new l3(triggerDataStoreProvider$Companion), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15223e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.triggers." + ((String) this.f15226c.getValue());
    }
}
