package com.disney.wdpro.reservation_mods.activity;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.reservation_mods.R;
import com.disney.wdpro.reservation_mods.di.ReservationModsComponent;
import com.disney.wdpro.reservation_mods.di.ReservationModsComponentProvider;
import com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.y;
import com.disney.wdpro.support.widget.Loader;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import java.net.HttpCookie;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J;\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0014\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020/0.0-2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b8\u0010$J\u001d\u00109\u001a\u00020\u00052\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/disney/wdpro/reservation_mods/activity/CancelReservationActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "<init>", "()V", "", "setUpHybridFragment", "reloadFragment", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getReservationItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "onBackPressed", "onResume", "onPause", "goBackInWebView", "goBack", "showLoading", "hideLoading", "showErrorScreen", "hideErrorScreen", "", "message", "Lcom/disney/wdpro/support/dialog/Banner$b;", "getBannerBuilder", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dialog/Banner$b;", "showSignIn", "phoneNumber", "call", "(Ljava/lang/String;)V", "finalize", "success", "Ljava/lang/Runnable;", "runnable", "runOnMainThread", "(Ljava/lang/Runnable;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "hybridWebConfig", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "", "Ljava/net/HttpCookie;", "cookies", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setupCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/util/List;Ljava/util/List;)Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "cancelWebView", "navigateTo", "updateCoordinatorCookies", "(Ljava/util/List;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter;", "presenter", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter;", "getPresenter", "()Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter;", "setPresenter", "(Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/support/widget/Loader;", "loader", "Lcom/disney/wdpro/support/widget/Loader;", "Landroid/view/View;", "errorScreen", "Landroid/view/View;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelReservationActivity extends f implements CancelReservationPresenter.CancelWebView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HYBRID_FRAGMENT_TAG = "home";

    @NotNull
    public static final String RESERVATION_PARAM = "RESERVATION_PARAM";
    private HybridCoordinator coordinator;
    private View errorScreen;
    private Loader loader;

    @Inject
    public CancelReservationPresenter presenter;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/reservation_mods/activity/CancelReservationActivity$Companion;", "", "<init>", "()V", CancelReservationActivity.RESERVATION_PARAM, "", "HYBRID_FRAGMENT_TAG", "createIntentForCancelRoom", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForCancelRoom(@NotNull Context context, @NotNull ResortItem resortItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(resortItem, "resortItem");
            Intent intentPutExtra = new Intent(context, (Class<?>) CancelReservationActivity.class).putExtra(CancelReservationActivity.RESERVATION_PARAM, (Serializable) resortItem).putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForCancelRoom(@NotNull Context context, @NotNull ResortItem resortItem) {
        return INSTANCE.createIntentForCancelRoom(context, resortItem);
    }

    private final void reloadFragment() {
        n0 n0VarR = getSupportFragmentManager().r();
        Fragment fragmentP0 = getSupportFragmentManager().p0(HYBRID_FRAGMENT_TAG);
        if (fragmentP0 != null) {
            n0VarR.p(fragmentP0).j(fragmentP0);
        } else {
            int i = R.id.hybridfragment;
            HybridCoordinator hybridCoordinator = this.coordinator;
            if (hybridCoordinator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinator");
                hybridCoordinator = null;
            }
            n0VarR.c(i, hybridCoordinator.getHybridFragment(), HYBRID_FRAGMENT_TAG);
        }
        n0VarR.l();
    }

    private final void setUpHybridFragment() {
        n0 n0VarR = getSupportFragmentManager().r();
        int i = R.id.hybridfragment;
        HybridCoordinator hybridCoordinator = this.coordinator;
        HybridCoordinator hybridCoordinator2 = null;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        n0VarR.c(i, hybridCoordinator.getHybridFragment(), HYBRID_FRAGMENT_TAG).k();
        getSupportFragmentManager().u1(new FragmentManager.m() { // from class: com.disney.wdpro.reservation_mods.activity.CancelReservationActivity.setUpHybridFragment.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    HybridCoordinator hybridCoordinator3 = CancelReservationActivity.this.coordinator;
                    if (hybridCoordinator3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
                        hybridCoordinator3 = null;
                    }
                    hybridCoordinator3.load(CancelReservationActivity.HYBRID_FRAGMENT_TAG, MapsKt.emptyMap());
                }
            }
        }, false);
        if (b0.INSTANCE.a()) {
            return;
        }
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        if (hybridCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        } else {
            hybridCoordinator2 = hybridCoordinator3;
        }
        hybridCoordinator2.load(HYBRID_FRAGMENT_TAG, MapsKt.emptyMap());
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void call(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        ((com.disney.wdpro.commons.d) this).navigator.o(new DialogFragmentNavigationEntry.b(new com.disney.wdpro.support.dialog.f.a().e(phoneNumber).f(phoneNumber).d()).f());
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void finalize() {
        finish();
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    @NotNull
    public Banner.b getBannerBuilder(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Banner.b(message, CancelReservationActivity.class.getSimpleName(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    @NotNull
    public Context getContext() {
        Context baseContext = super/*android.content.ContextWrapper*/.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return baseContext;
    }

    @NotNull
    public final CancelReservationPresenter getPresenter() {
        CancelReservationPresenter cancelReservationPresenter = this.presenter;
        if (cancelReservationPresenter != null) {
            return cancelReservationPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    @Nullable
    public ResortItem getReservationItem() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra(RESERVATION_PARAM) : null;
        if (serializableExtra instanceof ResortItem) {
            return (ResortItem) serializableExtra;
        }
        return null;
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void goBack() {
        super.onBackPressed();
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void goBackInWebView() {
        WebView webView;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        HybridFragment hybridFragment = hybridCoordinator.getHybridFragment();
        if (hybridFragment == null || (webView = hybridFragment.webView) == null) {
            super.onBackPressed();
        } else {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void hideErrorScreen() {
        View view = this.errorScreen;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorScreen");
            view = null;
        }
        view.setVisibility(8);
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void hideLoading() {
        Loader loader = this.loader;
        if (loader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            loader = null;
        }
        loader.setVisibility(8);
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void navigateTo(@Nullable String cancelWebView) {
        if (cancelWebView != null) {
            ((com.disney.wdpro.commons.d) this).navigator.t(Uri.parse(cancelWebView)).navigate();
        }
    }

    public void onBackPressed() {
        WebView webView;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        HybridFragment hybridFragment = hybridCoordinator.getHybridFragment();
        if (hybridFragment == null || (webView = hybridFragment.webView) == null) {
            super.onBackPressed();
        } else {
            getPresenter().onBackPressed(webView.canGoBack(), webView.getUrl());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ReservationModsComponent reservationModsComponent;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        ReservationModsComponentProvider reservationModsComponentProvider = application instanceof ReservationModsComponentProvider ? (ReservationModsComponentProvider) application : null;
        if (reservationModsComponentProvider != null && (reservationModsComponent = reservationModsComponentProvider.getReservationModsComponent()) != null) {
            reservationModsComponent.inject(this);
        }
        setContentView(R.layout.activity_webview_base);
        try {
            getStackComponent().getToolbar().hide();
        } catch (UnsupportedOperationException e) {
            e.getMessage();
        }
        Loader loaderFindViewById = findViewById(R.id.loader_info);
        Intrinsics.checkNotNullExpressionValue(loaderFindViewById, "findViewById(...)");
        this.loader = loaderFindViewById;
        View viewFindViewById = findViewById(R.id.error_screen);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.errorScreen = viewFindViewById;
        getPresenter().setView(this);
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        if (!loginEvent.isSuccess()) {
            finish();
        } else {
            reloadFragment();
            getPresenter().refreshToken();
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        CancelReservationPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.d) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.onPause(stickyEventBus);
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        CancelReservationPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.d) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.onResume(stickyEventBus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void runOnMainThread(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runOnUiThread(runnable);
    }

    public final void setPresenter(@NotNull CancelReservationPresenter cancelReservationPresenter) {
        Intrinsics.checkNotNullParameter(cancelReservationPresenter, "<set-?>");
        this.presenter = cancelReservationPresenter;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    @NotNull
    public HybridCoordinator setupCoordinator(@NotNull HybridWebConfig hybridWebConfig, @NotNull List<? extends Class<? extends Plugin>> pluginClasses, @NotNull List<HttpCookie> cookies) {
        Intrinsics.checkNotNullParameter(hybridWebConfig, "hybridWebConfig");
        Intrinsics.checkNotNullParameter(pluginClasses, "pluginClasses");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, hybridWebConfig, pluginClasses, cookies);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        this.coordinator = hybridCoordinatorMakeCoordinator;
        if (hybridCoordinatorMakeCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinatorMakeCoordinator = null;
        }
        hybridCoordinatorMakeCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new y(this, (String) null, getPresenter(), 2, (DefaultConstructorMarker) null));
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        PageEventsPlugin plugin = hybridCoordinator.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin.setPageEventsPluginListener(getPresenter());
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator2 = null;
        }
        AccessControlPlugin accessControlPlugin = hybridCoordinator2.getAccessControlPlugin();
        Intrinsics.checkNotNullExpressionValue(accessControlPlugin, "getAccessControlPlugin(...)");
        accessControlPlugin.setActivity(this);
        accessControlPlugin.setAccessControlPluginListener(getPresenter());
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        if (hybridCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator3 = null;
        }
        hybridCoordinator3.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(getPresenter());
        HybridCoordinator hybridCoordinator4 = this.coordinator;
        if (hybridCoordinator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator4 = null;
        }
        SSOPlugin sSOPlugin = hybridCoordinator4.getSSOPlugin();
        Intrinsics.checkNotNullExpressionValue(sSOPlugin, "getSSOPlugin(...)");
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(getPresenter());
        sSOPlugin.setRequestTokenForSSOListener(getPresenter());
        sSOPlugin.addSSOTokenUpdateListener(getPresenter());
        setUpHybridFragment();
        HybridCoordinator hybridCoordinator5 = this.coordinator;
        if (hybridCoordinator5 != null) {
            return hybridCoordinator5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        return null;
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void showErrorScreen() {
        View view = this.errorScreen;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorScreen");
            view = null;
        }
        view.setVisibility(0);
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void showLoading() {
        Loader loader = this.loader;
        if (loader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            loader = null;
        }
        loader.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void showSignIn() {
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = getProfileConfiguration().getProfileNavEntriesBuilderProvider();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ((com.disney.wdpro.commons.d) this).navigator.o(profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(applicationContext).withAnimations(new SlidingUpAnimation()).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void success() {
        setResult(-1);
    }

    @Override // com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter.CancelWebView
    public void updateCoordinatorCookies(@NotNull List<HttpCookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        hybridCoordinator.getCookiePlugin().setCookies(cookies);
    }
}
