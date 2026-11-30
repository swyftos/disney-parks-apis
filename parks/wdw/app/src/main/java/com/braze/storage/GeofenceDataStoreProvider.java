package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\tR&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/braze/storage/GeofenceDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lg5/i;", "Lk5/f;", "getDataStore", "()Lg5/i;", "Ljava/lang/String;", "getApiKey", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "com/braze/storage/a1", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeofenceDataStoreProvider extends DataStoreProvider {
    public static final a1 Companion = new a1();
    private static final ConcurrentHashMap<String, g5.i<k5.f>> geofenceDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeofenceDataStoreProvider(Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        this.apiKey = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateGeofencesListToJson(a1 a1Var, i5.c cVar, k5.f fVar, Continuation continuation) {
        a1Var.getClass();
        Intrinsics.checkNotNullParameter(cVar, "sharedPrefs");
        Intrinsics.checkNotNullParameter(fVar, "currentData");
        return a1Var.a(cVar, fVar, DataStoreKey.GEOFENCES.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateIndividualReeligibilityMapToJson(a1 a1Var, i5.c cVar, k5.f fVar, Continuation continuation) {
        return a1Var.a(cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateRegisteredGeofencesListToJson(a1 a1Var, i5.c cVar, k5.f fVar, Continuation continuation) {
        a1Var.getClass();
        Intrinsics.checkNotNullParameter(cVar, "sharedPrefs");
        Intrinsics.checkNotNullParameter(fVar, "currentData");
        return a1Var.a(cVar, fVar, DataStoreKey.REGISTERED_GEOFENCES.getKey());
    }

    @Override // com.braze.storage.DataStoreProvider
    public g5.i<k5.f> getDataStore() {
        i5.a aVarA = j5.i.a(getContext(), "com.appboy.managers.geofences.eligibility.global." + this.apiKey, SetsKt.setOf(new String[]{DataStoreKey.GLOBAL_LAST_REPORT.getKey(), DataStoreKey.GLOBAL_LAST_REQUEST.getKey()}));
        Context context = getContext();
        String str = "com.appboy.managers.geofences.eligibility.individual." + this.apiKey;
        a1 a1Var = Companion;
        return createOrGetDataStore(CollectionsKt.listOf(new i5.a[]{aVarA, new i5.a(context, str, (Set) null, (Function2) null, new b1(a1Var), 12, (DefaultConstructorMarker) null), new i5.a(getContext(), "com.appboy.managers.geofences.storage." + this.apiKey, (Set) null, (Function2) null, new c1(a1Var), 12, (DefaultConstructorMarker) null), new i5.a(getContext(), "com.appboy.support.geofences", (Set) null, (Function2) null, new d1(a1Var), 12, (DefaultConstructorMarker) null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, g5.i<k5.f>> getDataStoreCache() {
        return geofenceDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return "com.braze.geofences." + this.apiKey;
    }
}
