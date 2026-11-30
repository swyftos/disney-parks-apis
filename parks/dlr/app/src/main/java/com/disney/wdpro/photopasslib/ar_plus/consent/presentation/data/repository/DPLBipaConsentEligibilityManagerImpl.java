package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClient;
import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import com.disney.wdpro.photopasscommons.ext.m;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManagerImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;", "Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "arPlusConsentEntitlementApiClient", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;Lcom/disney/wdpro/commons/n;)V", "", "setUpAppVersion", "()Ljava/lang/String;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "getArEntitlements", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "getDPLConsentAndEntitlements", "Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "Lcom/disney/wdpro/commons/n;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DPLBipaConsentEligibilityManagerImpl implements DPLBipaConsentEligibilityManager {
    public static final int $stable = 8;

    @NotNull
    private final ArPlusConsentEntitlementApiClient arPlusConsentEntitlementApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @Inject
    public DPLBipaConsentEligibilityManagerImpl(@NotNull ArPlusConsentEntitlementApiClient arPlusConsentEntitlementApiClient, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(arPlusConsentEntitlementApiClient, "arPlusConsentEntitlementApiClient");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.arPlusConsentEntitlementApiClient = arPlusConsentEntitlementApiClient;
        this.parkAppConfiguration = nVar;
    }

    private final String setUpAppVersion() {
        String strF = this.parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return strF;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager
    @NotNull
    public m<Boolean> getArEntitlements() {
        try {
            return new m.c(Boolean.valueOf(this.arPlusConsentEntitlementApiClient.getDPLConsentAndEntitlement(setUpAppVersion()).getHasArPlusEntitlement()));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager
    @NotNull
    public m<DPLConsentEntitlements> getDPLConsentAndEntitlements() {
        try {
            return new m.c(this.arPlusConsentEntitlementApiClient.getDPLConsentAndEntitlement(setUpAppVersion()));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
