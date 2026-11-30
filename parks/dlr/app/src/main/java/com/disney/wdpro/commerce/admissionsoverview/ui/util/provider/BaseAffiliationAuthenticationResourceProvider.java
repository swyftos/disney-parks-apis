package com.disney.wdpro.commerce.admissionsoverview.ui.util.provider;

import android.content.Context;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobal;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/util/provider/BaseAffiliationAuthenticationResourceProvider;", "Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "context", "Landroid/content/Context;", "resourceManager", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;)V", "getContext$admissions_overview_commerce_ui_release", "()Landroid/content/Context;", "setContext$admissions_overview_commerce_ui_release", "(Landroid/content/Context;)V", "provideAffiliationIcon", "", "specialEventCommerceConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "provideAffiliation", "", "provideAffiliationCTA", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BaseAffiliationAuthenticationResourceProvider implements AffiliationAuthenticationResourceProvider {

    @NotNull
    private Context context;

    @NotNull
    private final AdmissionsOverviewResourceManager resourceManager;

    public BaseAffiliationAuthenticationResourceProvider(@NotNull Context context, @NotNull AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(admissionsOverviewResourceManager, "resourceManager");
        this.context = context;
        this.resourceManager = admissionsOverviewResourceManager;
    }

    @NotNull
    /* JADX INFO: renamed from: getContext$admissions_overview_commerce_ui_release, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider
    @NotNull
    public String provideAffiliation(@NotNull AdmissionOverviewConfiguration specialEventCommerceConfiguration) {
        Intrinsics.checkNotNullParameter(specialEventCommerceConfiguration, "specialEventCommerceConfiguration");
        AdmissionsOverviewGlobal.SignIn signIn = this.resourceManager.getSignIn();
        String description = signIn != null ? signIn.getDescription() : null;
        return (description == null || description.length() == 0) ? "" : description;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider
    @NotNull
    public String provideAffiliationCTA() {
        AdmissionsOverviewGlobal.SignIn signIn = this.resourceManager.getSignIn();
        String linkText = signIn != null ? signIn.getLinkText() : null;
        return (linkText == null || linkText.length() == 0) ? "" : linkText;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider
    public int provideAffiliationIcon(@NotNull AdmissionOverviewConfiguration specialEventCommerceConfiguration) {
        Intrinsics.checkNotNullParameter(specialEventCommerceConfiguration, "specialEventCommerceConfiguration");
        return specialEventCommerceConfiguration.getThemePark() == DisneyThemePark.WDW ? R.drawable.icon_florida : R.drawable.icon_socal;
    }

    public final void setContext$admissions_overview_commerce_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
