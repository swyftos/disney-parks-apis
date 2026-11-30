package com.disney.wdpro.commerce_hybrid_ui.dine.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.u;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import go.a;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nn.h;
import zm.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J)\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lnn/h$b;", "<init>", "()V", "", "completionDeepLink", "", "T1", "(Ljava/lang/String;)V", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/net/Uri;", "uri", "S1", "(Landroid/net/Uri;)V", "onBackPressed", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "finish", "l", "r", "j", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "U1", "Ljava/lang/String;", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "P1", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDineHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,527:1\n29#2:528\n29#2:529\n*S KotlinDebug\n*F\n+ 1 DineHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity\n*L\n169#1:528\n174#1:529\n*E\n"})
public final class DineHybridActivity extends f implements h.b {
    private String completionDeepLink;
    public Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            Fragment fragmentN0 = DineHybridActivity.this.getSupportFragmentManager().n0(d.fragment_container);
            if (fragmentN0 instanceof h) {
                h hVar = (h) fragmentN0;
                String strD2 = hVar.D2();
                if (strD2 != null && StringsKt.contains$default(strD2, "checkout-booking", false, 2, (Object) null)) {
                    hVar.Q2();
                }
                hVar.j();
                hVar.w2();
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void T1(String completionDeepLink) {
        this.navigator.o(new DeepLinkNavigationEntry.b(completionDeepLink).l().build2());
    }

    public final a P1() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S1(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    public final void U1(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        U1(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(zm.a.do_nothing, zm.a.pull_down_to_bottom);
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
    @Override // nn.h.b
    public void j() {
        navigate(null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new b()).build());
    }

    @Override // nn.h.b
    public void l() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        h hVar = fragmentN0 instanceof h ? (h) fragmentN0 : null;
        if (hVar != null) {
            hVar.onActivityResult(com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.a.INSTANCE.a(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        setResult(resultCode);
    }

    public void onBackPressed() {
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (!(fragmentN0 instanceof h)) {
            super.onBackPressed();
            return;
        }
        h hVar = (h) fragmentN0;
        if (hVar.F2()) {
            hVar.sendBackButtonEvent();
            return;
        }
        if (!hVar.E2()) {
            if (hVar.v2()) {
                hVar.Q2();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        String str = this.completionDeepLink;
        if (str != null) {
            if (StringsKt.isBlank(str) || !mn.b.c(str) || !StringsKt.contains$default(str, u.MY_GENIE_DAY.getLink(), false, 2, (Object) null)) {
                str = null;
            }
            if (str != null) {
                T1(str);
            }
        }
        hVar.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        P1();
        throw null;
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        Fragment fragmentN0 = getSupportFragmentManager().n0(d.fragment_container);
        if (fragmentN0 instanceof h) {
            ((h) fragmentN0).K2(loginDataEvent.isSuccess());
        }
    }

    @Override // nn.h.b
    public void r() {
        onBackPressed();
    }
}
