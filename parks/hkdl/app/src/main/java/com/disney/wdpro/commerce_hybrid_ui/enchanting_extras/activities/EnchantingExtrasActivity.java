package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.fragment.app.Fragment;
import bp.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qn.e;
import zm.a;
import zm.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\tR\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u0010/¨\u00063"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/activities/EnchantingExtrasActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lqn/e$b;", "<init>", "()V", "Landroid/content/Context;", "base", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "l", "r", "j", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "P1", "", "entryPointId", "Ljava/lang/String;", "finishExitAnimation", "I", "finishEnterAnimation", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class EnchantingExtrasActivity extends f implements e.b {
    private String entryPointId;
    public Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private final int finishExitAnimation = a.slide_out_to_right;
    private final int finishEnterAnimation = a.do_nothing;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/enchanting_extras/activities/EnchantingExtrasActivity$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            Fragment fragmentN0 = EnchantingExtrasActivity.this.getSupportFragmentManager().n0(d.fragment_container);
            if (fragmentN0 instanceof e) {
                e eVar = (e) fragmentN0;
                eVar.j();
                String strA2 = eVar.A2();
                if (strA2 != null && StringsKt.contains$default(strA2, "checkout-booking", false, 2, (Object) null)) {
                    eVar.N2();
                }
            }
            return true;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    public final void P1(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        P1(base);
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
    @Override // qn.e.b
    public void j() {
        ProfileConfiguration profileConfiguration = getProfileConfiguration();
        Intrinsics.checkNotNull(profileConfiguration);
        navigate(null, profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new b()).build());
    }

    @Override // qn.e.b
    public void l() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        e eVar = fragmentN0 instanceof e ? (e) fragmentN0 : null;
        if (eVar != null) {
            eVar.onActivityResult(com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.a.INSTANCE.a(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    public void onBackPressed() {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (!(fragmentN0 instanceof e)) {
            super.onBackPressed();
            return;
        }
        e eVar = (e) fragmentN0;
        String strA2 = eVar.A2();
        if (eVar.C2()) {
            eVar.sendBackButtonEvent();
            return;
        }
        if (eVar.B2()) {
            eVar.dismiss();
            return;
        }
        if ((StringsKt.equals("enchanting-Extras-List", this.entryPointId, true) && StringsKt.endsWith$default(strA2, "enchanting-extras-collection", false, 2, (Object) null)) || ((StringsKt.equals("enchanting-Extras-List", this.entryPointId, true) && StringsKt.endsWith$default(strA2, "enchanting-extras-collection/?loader=native", false, 2, (Object) null)) || (StringsKt.equals("enchanting-Extras-Config", this.entryPointId, true) && (StringsKt.endsWith$default(strA2, "&referrer=detail", false, 2, (Object) null) || StringsKt.contains$default(strA2, "enchanting-extras-collection", false, 2, (Object) null))))) {
            super.onBackPressed();
            return;
        }
        if (StringsKt.contains$default(strA2, "enchanting-extras-collection", false, 2, (Object) null)) {
            eVar.E2();
        } else if (eVar.s2()) {
            eVar.N2();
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
            sn.b bVar = sn.b.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            bVar.b(cookieManager);
        }
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (fragmentN0 instanceof e) {
            ((e) fragmentN0).G2(loginDataEvent.isSuccess());
        }
    }

    @Override // qn.e.b
    public void r() {
        onBackPressed();
    }
}
