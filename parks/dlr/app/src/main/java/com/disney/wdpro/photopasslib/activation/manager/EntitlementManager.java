package com.disney.wdpro.photopasslib.activation.manager;

import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "fetchEntitlements", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "", "entitlementId", "Ljava/util/Date;", "startDate", "Lcom/disney/wdpro/photopass/services/model/Activation;", "activateEntitlement", "(Ljava/lang/String;Ljava/util/Date;)Lcom/disney/wdpro/photopasscommons/ext/m;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EntitlementManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ m fetchEntitlements$default(EntitlementManager entitlementManager, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEntitlements");
        }
        if ((i & 1) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return entitlementManager.fetchEntitlements(photoPassCacheRequestAction);
    }

    @NotNull
    m<Activation> activateEntitlement(@NotNull String entitlementId, @Nullable Date startDate);

    @NotNull
    m<List<EntitlementUI>> fetchEntitlements(@NotNull PhotoPassCacheRequestAction cacheAction);
}
