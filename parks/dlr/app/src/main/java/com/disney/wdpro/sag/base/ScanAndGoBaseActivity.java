package com.disney.wdpro.sag.base;

import android.content.ComponentCallbacks2;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.core.view.r0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.NavigationProvider;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.di.ScanAndGoComponent;
import com.disney.wdpro.sag.di.ScanAndGoComponentProvider;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\f\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b \u0010\u0013J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0017\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0014H\u0014¢\u0006\u0004\b3\u0010\u0017J#\u00106\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0002\u00105\u001a\u000204¢\u0006\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR#\u0010Y\u001a\n T*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010]R\u0016\u0010_\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006a"}, d2 = {"Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/sag/common/header/HeaderManager;", "Lcom/disney/wdpro/sag/common/NavigationProvider;", "<init>", "()V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "signInAndNavigate", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "installSnowballHeaderTitleAccessibilityPatch", "applySnowballTitleAccessibilityPatch", "Landroid/widget/TextSwitcher;", "textSwitcher", "(Landroid/widget/TextSwitcher;)V", "Landroid/view/View;", "child", "applySnowballTitleAccessibilityPatchToTextView", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "showActionBarHeader", "showActionBarHeaderNoAnimation", "hideActionBarHeaderNoAnimation", "", "title", "updateTitle", "(Ljava/lang/String;)V", "rightView", "modifyHeaderRightView", "view", "addViewToAppBar", "removeViewFromAppBar", "showDismissNavigation", "hideDismissNavigation", "Landroid/graphics/drawable/Drawable;", "drawable", "setNavigationIcon", "(Landroid/graphics/drawable/Drawable;)V", "Lkotlin/Function0;", "behavior", "setNavigationBehavior", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "onBackPressed", "outState", "onSaveInstanceState", "", "requireHighTrust", "navigate", "(Lcom/disney/wdpro/aligator/NavigationEntry;Z)V", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "featureToggles", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "getFeatureToggles", "()Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "setFeatureToggles", "(Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;)V", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "scanAndGoSession", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "getScanAndGoSession", "()Lcom/disney/wdpro/sag/ScanAndGoSession;", "setScanAndGoSession", "(Lcom/disney/wdpro/sag/ScanAndGoSession;)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "getIdentityManager", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "setIdentityManager", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "getProfileEnvironment", "()Lcom/disney/wdpro/service/model/ProfileEnvironment;", "setProfileEnvironment", "(Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "kotlin.jvm.PlatformType", "toolbarContainer$delegate", "Lkotlin/Lazy;", "getToolbarContainer", "()Landroid/view/View;", "toolbarContainer", "Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "scanAndGoComponent$delegate", "getScanAndGoComponent", "()Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "scanAndGoComponent", "snowballHeaderTitleAccessibilityPatchInstalled", "Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoBaseActivity.kt\ncom/disney/wdpro/sag/base/ScanAndGoBaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
public abstract class ScanAndGoBaseActivity extends com.disney.wdpro.support.activities.f implements HeaderManager, NavigationProvider {
    public static final int $stable = 8;

    @Inject
    public ScanAndGoFeatureToggles featureToggles;

    @Inject
    public IdentityManager identityManager;

    @Inject
    public ProfileEnvironment profileEnvironment;

    @Inject
    public ScanAndGoSession scanAndGoSession;
    private boolean snowballHeaderTitleAccessibilityPatchInstalled;

    /* JADX INFO: renamed from: toolbarContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy toolbarContainer = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.base.g
        public final Object invoke() {
            return ScanAndGoBaseActivity.toolbarContainer_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: scanAndGoComponent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy scanAndGoComponent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.base.h
        public final Object invoke() {
            return ScanAndGoBaseActivity.scanAndGoComponent_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySnowballTitleAccessibilityPatch() {
        Object obj;
        TextSwitcher headerViewTitle;
        if (!this.snowballHeaderTitleAccessibilityPatchInstalled) {
            installSnowballHeaderTitleAccessibilityPatch();
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(getStackComponent().getToolbar());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        SnowballHeader snowballHeader = (SnowballHeader) obj;
        if (snowballHeader == null || (headerViewTitle = snowballHeader.getHeaderViewTitle()) == null) {
            return;
        }
        applySnowballTitleAccessibilityPatch(headerViewTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySnowballTitleAccessibilityPatchToTextView(View child) {
        if (child instanceof TextView) {
            TextView textView = (TextView) child;
            textView.setFocusable(true);
            textView.setImportantForAccessibility(1);
            r0.o0(child, true);
        }
    }

    private final View getToolbarContainer() {
        return (View) this.toolbarContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installSnowballHeaderTitleAccessibilityPatch() {
        Object obj;
        if (this.snowballHeaderTitleAccessibilityPatchInstalled) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(getStackComponent().getToolbar());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        SnowballHeader snowballHeader = (SnowballHeader) obj;
        if (snowballHeader == null) {
            return;
        }
        snowballHeader.setImportantForAccessibility(1);
        TextSwitcher headerViewTitle = snowballHeader.getHeaderViewTitle();
        if (headerViewTitle == null) {
            return;
        }
        headerViewTitle.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.disney.wdpro.sag.base.ScanAndGoBaseActivity.installSnowballHeaderTitleAccessibilityPatch.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View parent, View child) {
                ScanAndGoBaseActivity.this.applySnowballTitleAccessibilityPatchToTextView(child);
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View parent, View child) {
            }
        });
        applySnowballTitleAccessibilityPatch(headerViewTitle);
        this.snowballHeaderTitleAccessibilityPatchInstalled = true;
    }

    public static /* synthetic */ void navigate$default(ScanAndGoBaseActivity scanAndGoBaseActivity, NavigationEntry navigationEntry, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        scanAndGoBaseActivity.navigate(navigationEntry, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ScanAndGoComponent scanAndGoComponent_delegate$lambda$0(ScanAndGoBaseActivity scanAndGoBaseActivity) {
        ComponentCallbacks2 application = scanAndGoBaseActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.sag.di.ScanAndGoComponentProvider");
        return ((ScanAndGoComponentProvider) application).getScanAndGoComponent();
    }

    private final void signInAndNavigate(final NavigationEntry<?> navigationEntry) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.wdpro.sag.base.ScanAndGoBaseActivity.signInAndNavigate.1
            public boolean onCancel() {
                return true;
            }

            public boolean onError() {
                return true;
            }

            public boolean onSuccess() {
                ((com.disney.wdpro.commons.d) ScanAndGoBaseActivity.this).navigator.o(navigationEntry);
                return true;
            }
        });
        ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b("//" + g0.LOGIN.getLink()).m(ScanAndGoUtilsKt.getSiteOrEmpty(getProfileEnvironment())).o(bundle).k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View toolbarContainer_delegate$lambda$0(ScanAndGoBaseActivity scanAndGoBaseActivity) {
        return scanAndGoBaseActivity.findViewById(R.id.toolbar_container);
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void addViewToAppBar(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AppBarLayout parent = getStackComponent().getToolbar().getParent();
        AppBarLayout appBarLayout = parent instanceof AppBarLayout ? parent : null;
        if (appBarLayout != null) {
            appBarLayout.addView(view);
        }
    }

    @NotNull
    public final ScanAndGoFeatureToggles getFeatureToggles() {
        ScanAndGoFeatureToggles scanAndGoFeatureToggles = this.featureToggles;
        if (scanAndGoFeatureToggles != null) {
            return scanAndGoFeatureToggles;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureToggles");
        return null;
    }

    @NotNull
    public final IdentityManager getIdentityManager() {
        IdentityManager identityManager = this.identityManager;
        if (identityManager != null) {
            return identityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityManager");
        return null;
    }

    @Override // com.disney.wdpro.sag.common.NavigationProvider
    @NotNull
    public com.disney.wdpro.aligator.c getNavigator() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @NotNull
    public final ProfileEnvironment getProfileEnvironment() {
        ProfileEnvironment profileEnvironment = this.profileEnvironment;
        if (profileEnvironment != null) {
            return profileEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileEnvironment");
        return null;
    }

    @NotNull
    public final ScanAndGoComponent getScanAndGoComponent() {
        return (ScanAndGoComponent) this.scanAndGoComponent.getValue();
    }

    @NotNull
    public final ScanAndGoSession getScanAndGoSession() {
        ScanAndGoSession scanAndGoSession = this.scanAndGoSession;
        if (scanAndGoSession != null) {
            return scanAndGoSession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanAndGoSession");
        return null;
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void hideActionBarHeaderNoAnimation() {
        View toolbarContainer = getToolbarContainer();
        if (toolbarContainer == null || toolbarContainer.getVisibility() != 0) {
            return;
        }
        getStackComponent().hideHeaderNoAnimation();
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void hideDismissNavigation() {
        getStackComponent().hideDismissNavigation();
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void modifyHeaderRightView(@Nullable View rightView) {
        if (rightView != null) {
            getStackComponent().l(rightView);
        }
    }

    public final void navigate(@NotNull NavigationEntry<?> navigationEntry, boolean requireHighTrust) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        if (getIdentityManager().getTrustLevel().isNotHigh() && requireHighTrust) {
            signInAndNavigate(navigationEntry);
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }

    public void onBackPressed() {
        OnBackButtonPressedListener topFragment = ViewExtensionsKt.getTopFragment(this);
        if (topFragment instanceof OnBackButtonPressedListener) {
            topFragment.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!getFeatureToggles().isGlobalFeatureEnabled()) {
            finish();
        }
        if (savedInstanceState != null) {
            getScanAndGoSession().restoreFromBundle(savedInstanceState);
        }
        View toolbarContainer = getToolbarContainer();
        if (toolbarContainer != null) {
            toolbarContainer.post(new Runnable() { // from class: com.disney.wdpro.sag.base.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.installSnowballHeaderTitleAccessibilityPatch();
                }
            });
        }
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        getScanAndGoSession().saveInstanceState(outState);
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void removeViewFromAppBar(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AppBarLayout parent = getStackComponent().getToolbar().getParent();
        AppBarLayout appBarLayout = parent instanceof AppBarLayout ? parent : null;
        if (appBarLayout != null) {
            appBarLayout.removeView(view);
        }
    }

    public final void setFeatureToggles(@NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "<set-?>");
        this.featureToggles = scanAndGoFeatureToggles;
    }

    public final void setIdentityManager(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "<set-?>");
        this.identityManager = identityManager;
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void setNavigationBehavior(@NotNull final Function0<Unit> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        getStackComponent().getToolbar().getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.base.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                behavior.invoke();
            }
        });
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void setNavigationIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        getStackComponent().setNavigationDrawable(drawable);
    }

    public final void setProfileEnvironment(@NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "<set-?>");
        this.profileEnvironment = profileEnvironment;
    }

    public final void setScanAndGoSession(@NotNull ScanAndGoSession scanAndGoSession) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "<set-?>");
        this.scanAndGoSession = scanAndGoSession;
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void showActionBarHeader() {
        getStackComponent().showHeader();
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void showActionBarHeaderNoAnimation() {
        View toolbarContainer = getToolbarContainer();
        if (toolbarContainer == null || toolbarContainer.getVisibility() != 0) {
            com.disney.wdpro.support.activities.n.o(getStackComponent(), false, 1, (Object) null);
        }
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void showDismissNavigation() {
        getStackComponent().showDismissNavigation();
    }

    @Override // com.disney.wdpro.sag.common.header.HeaderManager
    public void updateTitle(@Nullable String title) {
        if (title != null) {
            getStackComponent().c(title);
        }
        View toolbarContainer = getToolbarContainer();
        if (toolbarContainer != null) {
            toolbarContainer.post(new Runnable() { // from class: com.disney.wdpro.sag.base.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.applySnowballTitleAccessibilityPatch();
                }
            });
        }
    }

    private final void applySnowballTitleAccessibilityPatch(TextSwitcher textSwitcher) {
        int childCount = textSwitcher.getChildCount();
        for (int i = 0; i < childCount; i++) {
            applySnowballTitleAccessibilityPatchToTextView(textSwitcher.getChildAt(i));
        }
    }
}
