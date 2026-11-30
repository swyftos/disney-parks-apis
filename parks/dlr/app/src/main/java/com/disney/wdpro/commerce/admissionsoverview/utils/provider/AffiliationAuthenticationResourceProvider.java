package com.disney.wdpro.commerce.admissionsoverview.utils.provider;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "", "provideAffiliationIcon", "", "admissionOverviewConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "provideAffiliation", "", "provideAffiliationCTA", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AffiliationAuthenticationResourceProvider {
    @NotNull
    String provideAffiliation(@NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration);

    @NotNull
    String provideAffiliationCTA();

    int provideAffiliationIcon(@NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration);
}
