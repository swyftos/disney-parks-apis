package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data;

import android.content.SharedPreferences;
import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManagerImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;", "gson", "Lcom/google/gson/Gson;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/google/gson/Gson;Landroid/content/SharedPreferences;)V", "saveAREntitlement", "", "consentEntitlement", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "getAREntitlement", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ARDataCacheManagerImpl implements ARDataCacheManager {
    private static final long VALID_TIME_FOR_CACHE_IN_HOUR = 24;

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public ARDataCacheManagerImpl(@NotNull Gson gson, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.gson = gson;
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager
    @Nullable
    public DPLConsentEntitlements getAREntitlement() {
        String string = this.sharedPreferences.getString(PhotoPassExtensionsUtils.ARPLUS_ENTITLEMENT_CACHE, "");
        if (string != null && string.length() != 0) {
            Gson gson = this.gson;
            DPLConsentEntitlementsCache dPLConsentEntitlementsCache = (DPLConsentEntitlementsCache) (gson == null ? gson.fromJson(string, DPLConsentEntitlementsCache.class) : GsonInstrumentation.fromJson(gson, string, DPLConsentEntitlementsCache.class));
            if (Instant.now().getEpochSecond() - dPLConsentEntitlementsCache.getSavedDateTimestamp() < TimeUnit.HOURS.toMillis(VALID_TIME_FOR_CACHE_IN_HOUR)) {
                return dPLConsentEntitlementsCache.mapToDPLConsentEntitlement();
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager
    public void saveAREntitlement(@NotNull DPLConsentEntitlements consentEntitlement) {
        Intrinsics.checkNotNullParameter(consentEntitlement, "consentEntitlement");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        DPLConsentEntitlementsCache dPLConsentEntitlementsCache = new DPLConsentEntitlementsCache(consentEntitlement.getHasArPlusEntitlement(), consentEntitlement.getHasArPlusConsent(), consentEntitlement.getArAffiliations(), Instant.now().getEpochSecond());
        Gson gson = this.gson;
        editorEdit.putString(PhotoPassExtensionsUtils.ARPLUS_ENTITLEMENT_CACHE, gson == null ? gson.toJson(dPLConsentEntitlementsCache) : GsonInstrumentation.toJson(gson, dPLConsentEntitlementsCache));
        editorEdit.apply();
    }
}
