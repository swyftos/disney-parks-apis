package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.fragment.app.Fragment;
import bp.b0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.e;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import yn.g;
import zm.a;
import zm.d;
import zn.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0011R\u0014\u00100\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u00101R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/activities/TicketSalesHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lyn/g$b;", "<init>", "()V", "Landroid/os/Bundle;", "S1", "()Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "finish", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "l", "j", "p1", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "", "entryPointId", "Ljava/lang/String;", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "W1", "finishExitAnimation", "I", "finishEnterAnimation", "Lin/d;", "ticketSalesAndroidHybridEnvironment", "Lin/d;", "U1", "()Lin/d;", "setTicketSalesAndroidHybridEnvironment", "(Lin/d;)V", "Lxn/a;", "T1", "()Lxn/a;", "ticketSalesAnalyticsConfiguration", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridActivity extends f implements g.b {
    public Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private String entryPointId = "ticket-sales-entry-point";
    private final int finishExitAnimation = a.slide_out_to_right;
    private final int finishEnterAnimation = a.do_nothing;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/ticket_sales/activities/TicketSalesHybridActivity$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            Fragment fragmentN0 = TicketSalesHybridActivity.this.getSupportFragmentManager().n0(d.fragment_container);
            if (fragmentN0 instanceof g) {
                g gVar = (g) fragmentN0;
                gVar.J2();
                gVar.j();
                String strF2 = gVar.F2();
                if (strF2 != null && StringsKt.contains$default(strF2, "checkout-booking", false, 2, (Object) null)) {
                    gVar.V2();
                }
                if (StringsKt.equals("ticket-mods-entry-point", TicketSalesHybridActivity.this.entryPointId, true)) {
                    TicketSalesHybridActivity.this.finish();
                }
            }
            return true;
        }

        public boolean onError() {
            Fragment fragmentN0 = TicketSalesHybridActivity.this.getSupportFragmentManager().n0(d.fragment_container);
            if (!(fragmentN0 instanceof g)) {
                return false;
            }
            ((g) fragmentN0).J2();
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    private final Bundle S1() {
        Bundle bundle = new Bundle();
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (fragmentN0 != null) {
            g gVar = (g) fragmentN0;
            if (gVar.getSalesChatErrorInformation() != null) {
                String str = T1().getTrackStateStem() + gVar.x2();
                Error salesChatErrorInformation = gVar.getSalesChatErrorInformation();
                Intrinsics.checkNotNull(salesChatErrorInformation);
                bundle.putString("SDE", zn.f.d(str, salesChatErrorInformation));
            } else {
                bundle.putString("SDE", zn.f.c(T1().getTrackStateStem() + gVar.x2()));
            }
        }
        bundle.putBoolean("permissionsExtension", true);
        bundle.putBoolean("LiveChatTileExtension", true);
        U1();
        Intrinsics.checkNotNull((Object) null);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xn.a T1() {
        String string = getString(zm.f.ticket_sales_link_category);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(zm.f.ticket_sales_analytics_stem);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new xn.a(string, string2, false);
    }

    public final in.d U1() {
        Intrinsics.throwUninitializedPropertyAccessException("ticketSalesAndroidHybridEnvironment");
        return null;
    }

    public final void W1(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        W1(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yn.g.b
    public void j() {
        ProfileConfiguration profileConfiguration = getProfileConfiguration();
        Intrinsics.checkNotNull(profileConfiguration);
        navigate(null, profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new b()).build());
    }

    @Override // yn.g.b
    public void l() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        g gVar = fragmentN0 instanceof g ? (g) fragmentN0 : null;
        if (gVar != null) {
            gVar.onActivityResult(com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.a.INSTANCE.a(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    public void onBackPressed() {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (!(fragmentN0 instanceof g)) {
            super.onBackPressed();
            return;
        }
        g gVar = (g) fragmentN0;
        String strF2 = gVar.F2();
        if (gVar.H2()) {
            gVar.sendBackButtonEvent();
            return;
        }
        if (gVar.G2()) {
            gVar.dismiss();
            return;
        }
        if (!gVar.v2()) {
            super.onBackPressed();
            return;
        }
        if (StringsKt.contains$default(strF2, "checkout-booking", false, 2, (Object) null) || StringsKt.contains$default(strF2, "change-tickets", false, 2, (Object) null)) {
            gVar.V2();
        } else if (StringsKt.contains$default(strF2, "admission/tickets/dates", false, 2, (Object) null) || StringsKt.contains$default(strF2, "admission/tickets/addons", false, 2, (Object) null)) {
            gVar.R2();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    protected void onDestroy() {
        if (b0.INSTANCE.a()) {
            c cVar = c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.b(cookieManager);
        }
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (fragmentN0 instanceof g) {
            ((g) fragmentN0).M2(loginDataEvent.isSuccess());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yn.g.b
    public void p1() {
        try {
            this.navigator.o(new DeepLinkNavigationEntry.b().j(e.ASYNC_MESSAGING.getLink()).o(S1()).build2());
        } catch (ActivityNotFoundException unused) {
        }
    }
}
