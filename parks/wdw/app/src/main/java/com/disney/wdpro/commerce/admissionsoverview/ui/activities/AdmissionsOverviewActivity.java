package com.disney.wdpro.commerce.admissionsoverview.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponentProvider;
import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000eH\u0017¢\u0006\u0004\b\"\u0010\u0016J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0016R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/activities/AdmissionsOverviewActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment$NavigationListener;", "Lcom/disney/wdpro/support/accessibility/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "", "affiliation", "productTypeId", "navigateToThemeParkTickets", "(Ljava/lang/String;Ljava/lang/String;)V", "navigateToAnnualPasses", "productType", "navigateToSpecialEvents", "(Ljava/lang/String;)V", "link", "", "dismiss", "navigateToBrowser", "(Ljava/lang/String;Z)V", "deeplink", "navigateToDeeplink", "navigateToMarket", "finish", CheckoutCouchbaseConstants.TITLE, "setScreenTitleContentDescription", "setScreenTitleContentDescriptionWithoutHeading", "msg", "announceScreenName", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "admissionOverviewConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "getAdmissionOverviewConfiguration", "()Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "setAdmissionOverviewConfiguration", "(Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/commons/h;", "ticketSalesAvailability", "Lcom/disney/wdpro/commons/h;", "getTicketSalesAvailability", "()Lcom/disney/wdpro/commons/h;", "setTicketSalesAvailability", "(Lcom/disney/wdpro/commons/h;)V", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewActivity extends f implements AdmissionsOverviewFragment.NavigationListener, a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TKS_NAVIGATION_ENTRY = "TKS_NAVIGATION_ENTRY";

    @Inject
    public AdmissionOverviewConfiguration admissionOverviewConfiguration;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public h ticketSalesAvailability;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/activities/AdmissionsOverviewActivity$Companion;", "", "<init>", "()V", AdmissionsOverviewActivity.TKS_NAVIGATION_ENTRY, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "ticketSalesIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable IntentNavigationEntry ticketSalesIntentNavigationEntry) {
            Intent intent = new Intent(context, (Class<?>) AdmissionsOverviewActivity.class);
            intent.putExtra(AdmissionsOverviewActivity.TKS_NAVIGATION_ENTRY, (Parcelable) ticketSalesIntentNavigationEntry);
            return intent;
        }

        private Companion() {
        }
    }

    public void announceScreenName(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        getStackComponent().getToolbar().announceTitleContentDescription();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final AdmissionOverviewConfiguration getAdmissionOverviewConfiguration() {
        AdmissionOverviewConfiguration admissionOverviewConfiguration = this.admissionOverviewConfiguration;
        if (admissionOverviewConfiguration != null) {
            return admissionOverviewConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("admissionOverviewConfiguration");
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_admissions_overview;
    }

    @NotNull
    public final n getParkAppConfiguration() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final h getTicketSalesAvailability() {
        h hVar = this.ticketSalesAvailability;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ticketSalesAvailability");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToAnnualPasses() {
        this.navigator.o(getAdmissionOverviewConfiguration().getAPSalesNavigationEntry());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToBrowser(@Nullable String link, boolean dismiss) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(link));
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (ActivityNotFoundException unused) {
            }
        }
        if (dismiss) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToDeeplink(@Nullable String deeplink) {
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(Uri.parse(deeplink));
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", d.STACK);
        bVar.o(bundle);
        try {
            this.navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
            navigateToMarket();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToMarket() {
        String str;
        String str2;
        String str3 = getAdmissionOverviewConfiguration().getThemePark() == DisneyThemePark.DLR ? "com.disney.wdpro.dlr" : "com.disney.wdw.android";
        try {
            if (y.b(str3)) {
                str2 = "market://search?q=Disney&c=apps";
            } else {
                str2 = "market://details?id=" + str3;
            }
            this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str2))).m());
        } catch (ActivityNotFoundException unused) {
            c cVar = this.navigator;
            if (y.b(str3)) {
                str = "https://play.google.com/store/search?q=Disney&c=apps";
            } else {
                str = "https://play.google.com/store/apps/details?id=" + str3;
            }
            cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToSpecialEvents(@Nullable String productType) {
        this.navigator.w(SpecialEventTicketsActivity.createIntent(this, productType)).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.NavigationListener
    public void navigateToThemeParkTickets(@Nullable String affiliation, @Nullable String productTypeId) {
        this.navigator.o(getAdmissionOverviewConfiguration().getTicketSalesNavigationEntry(productTypeId, affiliation));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponentProvider");
        ((AdmissionsOverviewComponentProvider) application).getAdmissionsOverviewComponent().inject(this);
        getSupportFragmentManager().o1((String) null, 1);
        if (getAdmissionOverviewConfiguration().getThemePark() != DisneyThemePark.WDW || getTicketSalesAvailability().isTicketSalesAvailable()) {
            this.navigator.v(AdmissionsOverviewFragment.INSTANCE.newInstance()).m().navigate();
        } else {
            navigateToBrowser(AdmissionOverviewConstants.DISNEY_WORLD_EVENT_TOURS, true);
        }
    }

    public final void setAdmissionOverviewConfiguration(@NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration) {
        Intrinsics.checkNotNullParameter(admissionOverviewConfiguration, "<set-?>");
        this.admissionOverviewConfiguration = admissionOverviewConfiguration;
    }

    public final void setParkAppConfiguration(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public void setScreenTitleContentDescription(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, CheckoutCouchbaseConstants.TITLE);
        getStackComponent().setTitleAndContentDescription(title, title);
    }

    @Deprecated(message = "This was done for compatibility with SwipeToDismiss, and should be removed when deprecated")
    public void setScreenTitleContentDescriptionWithoutHeading(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, CheckoutCouchbaseConstants.TITLE);
    }

    public final void setTicketSalesAvailability(@NotNull h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.ticketSalesAvailability = hVar;
    }
}
