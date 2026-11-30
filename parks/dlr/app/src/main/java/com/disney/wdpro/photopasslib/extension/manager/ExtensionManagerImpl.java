package com.disney.wdpro.photopasslib.extension.manager;

import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClient;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.disney.wdpro.photopasscommons.ext.m;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManagerImpl;", "Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;", "extensionApiClient", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "fetchExtensionEligibility", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "processComplimentaryExtension", "Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionManagerImpl implements ExtensionManager {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionApiClient extensionApiClient;

    @Inject
    public ExtensionManagerImpl(@NotNull ExtensionApiClient extensionApiClient) {
        Intrinsics.checkNotNullParameter(extensionApiClient, "extensionApiClient");
        this.extensionApiClient = extensionApiClient;
    }

    @Override // com.disney.wdpro.photopasslib.extension.manager.ExtensionManager
    @NotNull
    public m<ExtensionEligibility> fetchExtensionEligibility() {
        try {
            return new m.c(this.extensionApiClient.fetchExtensionEligibility());
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.extension.manager.ExtensionManager
    @NotNull
    public m<RedemptionResult> processComplimentaryExtension() {
        try {
            return new m.c(this.extensionApiClient.processComplimentaryExtension());
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
