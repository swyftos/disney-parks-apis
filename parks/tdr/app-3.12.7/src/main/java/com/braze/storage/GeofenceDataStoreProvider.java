package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\tR&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/braze/storage/GeofenceDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", "", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lv0/h;", "Lz0/f;", "getDataStore", "()Lv0/h;", "Ljava/lang/String;", "getApiKey", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "com/braze/storage/a2", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeofenceDataStoreProvider extends DataStoreProvider {
    public static final a2 Companion = new a2();
    private static final ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>> geofenceDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeofenceDataStoreProvider(Context context, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.apiKey = apiKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateGeofencesListToJson(a2 a2Var, p301x0.c sharedPrefs, p327z0.f currentData, Ca.e eVar) {
        a2Var.getClass();
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        return a2Var.a(sharedPrefs, currentData, DataStoreKey.GEOFENCES.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateIndividualReeligibilityMapToJson(a2 a2Var, p301x0.c cVar, p327z0.f fVar, Ca.e eVar) {
        return a2Var.a(cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateRegisteredGeofencesListToJson(a2 a2Var, p301x0.c sharedPrefs, p327z0.f currentData, Ca.e eVar) {
        a2Var.getClass();
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        return a2Var.a(sharedPrefs, currentData, DataStoreKey.REGISTERED_GEOFENCES.getKey());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.braze.storage.DataStoreProvider
    public InterfaceC5348h<p327z0.f> getDataStore() {
        p301x0.a<p327z0.f> aVarA = p314y0.f.a(getContext(), "com.appboy.managers.geofences.eligibility.global." + this.apiKey, U.g(DataStoreKey.GLOBAL_LAST_REPORT.getKey(), DataStoreKey.GLOBAL_LAST_REQUEST.getKey()));
        Context context = getContext();
        String str = "com.appboy.managers.geofences.eligibility.individual." + this.apiKey;
        a2 a2Var = Companion;
        return createOrGetDataStore(C4423q.n(aVarA, new p301x0.a(context, str, null, null, new b2(a2Var), 12, null), new p301x0.a(getContext(), "com.appboy.managers.geofences.storage." + this.apiKey, null, null, new c2(a2Var), 12, null), new p301x0.a(getContext(), "com.appboy.support.geofences", 0 == true ? 1 : 0, null, new d2(a2Var), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, InterfaceC5348h<p327z0.f>> getDataStoreCache() {
        return geofenceDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.geofences." + this.apiKey;
    }
}
