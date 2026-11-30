package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.service.business.UserApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoaderImpl;", "Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader;", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader$CommerceCheckoutAvatarLoadEvent;", "getAvatarEntries", "()Lcom/disney/wdpro/commercecheckout/util/CommerceCheckoutAvatarLoader$CommerceCheckoutAvatarLoadEvent;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/commons/n;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceCheckoutAvatarLoaderImpl implements CommerceCheckoutAvatarLoader {

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final UserApiClient userApiClient;

    @Inject
    public CommerceCheckoutAvatarLoaderImpl(@NotNull UserApiClient userApiClient, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.userApiClient = userApiClient;
        this.parkAppConfiguration = nVar;
    }

    @Override // com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoader
    @NotNull
    public CommerceCheckoutAvatarLoader.CommerceCheckoutAvatarLoadEvent getAvatarEntries() {
        CommerceCheckoutAvatarLoader.CommerceCheckoutAvatarLoadEvent commerceCheckoutAvatarLoadEvent = new CommerceCheckoutAvatarLoader.CommerceCheckoutAvatarLoadEvent();
        try {
            commerceCheckoutAvatarLoadEvent.setResult(this.userApiClient.getAllAvatars(this.parkAppConfiguration.i() + ";entityType=destination"));
            return commerceCheckoutAvatarLoadEvent;
        } catch (Exception e) {
            commerceCheckoutAvatarLoadEvent.setException(e);
            return commerceCheckoutAvatarLoadEvent;
        }
    }
}
