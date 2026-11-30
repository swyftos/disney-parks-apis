package com.disney.wdpro.locationservices.location_regions.data.storage;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.EncryptedSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.android.gms.maps.model.PinConfig;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B/\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0006\u0010\u0015\u001a\u00020\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/EncryptedSharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UserSavedRegions;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "cryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;Lcom/google/gson/Gson;)V", "getUserEnteredRegions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEnteredRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "deleteSavedData", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsersEnteredRegionsSavedPrefs extends EncryptedSharedPrefs<UserSavedRegions> {

    @NotNull
    private static final String USER_ENTERED_REGIONS = "USER_ENTERED_REGIONS";

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs$getUserEnteredRegions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs", f = "UsersEnteredRegionsSavedPrefs.kt", i = {}, l = {PinConfig.BITMAP_WIDTH_DP}, m = "getUserEnteredRegions", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersEnteredRegionsSavedPrefs.this.getUserEnteredRegions(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UsersEnteredRegionsSavedPrefs(@NotNull WeakReference<Context> weakReference, @NotNull KeyStoreManager keyStoreManager, @NotNull AESCryptoWorker aESCryptoWorker, @NotNull Gson gson) {
        super(weakReference, keyStoreManager, aESCryptoWorker, gson);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(aESCryptoWorker, "cryptoWorker");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    public final void deleteSavedData() {
        delete(USER_ENTERED_REGIONS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getUserEnteredRegions(@NotNull Continuation<? super UserSavedRegions> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoad = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLoad);
            anonymousClass1.label = 1;
            objLoad = load(USER_ENTERED_REGIONS, null, UserSavedRegions.class, anonymousClass1);
            if (objLoad == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLoad);
        }
        UserSavedRegions userSavedRegions = (UserSavedRegions) objLoad;
        return userSavedRegions == null ? new UserSavedRegions(SetsKt.emptySet(), 0L, 2, null) : userSavedRegions;
    }

    public final synchronized void saveEnteredRegions(@NotNull Set<RegionDTO> regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        save(USER_ENTERED_REGIONS, new UserSavedRegions(regions, System.currentTimeMillis()));
    }
}
