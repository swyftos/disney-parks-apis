package com.disney.wdpro.photopasslib.extension.manager;

import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.disney.wdpro.photopasscommons.ext.m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "fetchExtensionEligibility", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "processComplimentaryExtension", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ExtensionManager {
    @NotNull
    m<ExtensionEligibility> fetchExtensionEligibility();

    @NotNull
    m<RedemptionResult> processComplimentaryExtension();
}
