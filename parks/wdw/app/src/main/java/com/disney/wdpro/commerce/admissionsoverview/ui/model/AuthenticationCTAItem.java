package com.disney.wdpro.commerce.admissionsoverview.ui.model;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "", "getViewType", "()I", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "specialEventCommerceConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "affiliationAuthenticationResourceProvider", "", "setValues", "(Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;)V", "affiliationIcon", "I", "getAffiliationIcon", "setAffiliationIcon", "(I)V", "", "affiliationResidence", "Ljava/lang/String;", "getAffiliationResidence", "()Ljava/lang/String;", "setAffiliationResidence", "(Ljava/lang/String;)V", "authenticationCTA", "getAuthenticationCTA", "setAuthenticationCTA", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticationCTAItem implements g {
    private int affiliationIcon;

    @Nullable
    private String affiliationResidence;

    @Nullable
    private String authenticationCTA;

    public final int getAffiliationIcon() {
        return this.affiliationIcon;
    }

    @Nullable
    public final String getAffiliationResidence() {
        return this.affiliationResidence;
    }

    @Nullable
    public final String getAuthenticationCTA() {
        return this.authenticationCTA;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 16;
    }

    public final void setAffiliationIcon(int i) {
        this.affiliationIcon = i;
    }

    public final void setAffiliationResidence(@Nullable String str) {
        this.affiliationResidence = str;
    }

    public final void setAuthenticationCTA(@Nullable String str) {
        this.authenticationCTA = str;
    }

    public final void setValues(@NotNull AdmissionOverviewConfiguration specialEventCommerceConfiguration, @NotNull AffiliationAuthenticationResourceProvider affiliationAuthenticationResourceProvider) {
        Intrinsics.checkNotNullParameter(specialEventCommerceConfiguration, "specialEventCommerceConfiguration");
        Intrinsics.checkNotNullParameter(affiliationAuthenticationResourceProvider, "affiliationAuthenticationResourceProvider");
        this.affiliationIcon = affiliationAuthenticationResourceProvider.provideAffiliationIcon(specialEventCommerceConfiguration);
        this.affiliationResidence = affiliationAuthenticationResourceProvider.provideAffiliation(specialEventCommerceConfiguration);
        this.authenticationCTA = affiliationAuthenticationResourceProvider.provideAffiliationCTA();
    }
}
