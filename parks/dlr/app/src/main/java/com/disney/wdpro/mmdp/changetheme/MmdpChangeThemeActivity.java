package com.disney.wdpro.mmdp.changetheme;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseActivity;
import com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AnimationExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.databinding.MmdpChangeDesignActivityBinding;
import com.disney.wdpro.mmdp.di.MmdpUiSubComponentProvider;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivityComponentProvider;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivitySubComponent;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivitySubComponentsModules;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001(B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0007J\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0007J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/MmdpChangeThemeActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivityComponentProvider;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnStateChangedObserver;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$OnSubmitObserver;", "<init>", "()V", "", "initDependencyInjection", "initBottomSheet", "observeDesignList", "dismissScreen", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;", "visibilityState", "onSateChanged", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$VisibilityState;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;", "designSubmission", "onSubmit", "(Lcom/disney/wdpro/mmdp/changetheme/custom/MmdpChangeThemeBottomSheet$DesignSubmission;)V", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "noHeaderActivitySubComponent", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "getNoHeaderActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "setNoHeaderActivitySubComponent", "(Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;)V", "Lcom/disney/wdpro/mmdp/databinding/MmdpChangeDesignActivityBinding;", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpChangeDesignActivityBinding;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpChangeThemeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpChangeThemeActivity.kt\ncom/disney/wdpro/mmdp/changetheme/MmdpChangeThemeActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,149:1\n67#2,4:150\n37#2,2:154\n55#2:156\n72#2:157\n*S KotlinDebug\n*F\n+ 1 MmdpChangeThemeActivity.kt\ncom/disney/wdpro/mmdp/changetheme/MmdpChangeThemeActivity\n*L\n77#1:150,4\n77#1:154,2\n77#1:156\n77#1:157\n*E\n"})
public final class MmdpChangeThemeActivity extends DaggerOptionalBaseActivity implements ScreenNavigationHelper, NoHeaderActivityComponentProvider, MmdpChangeThemeBottomSheet.OnStateChangedObserver, MmdpChangeThemeBottomSheet.OnSubmitObserver {

    @NotNull
    public static final String CURRENT_DESIGN_ID_KEY = "CURRENT_DESIGN_ID_KEY";

    @NotNull
    public static final String CURRENT_GUEST_KEY = "CURRENT_GUEST_KEY";

    @NotNull
    public static final String CURRENT_PASS_ID_KEY = "CURRENT_PASS_ID_KEY";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DESIGN_ID_SELECTED_KEY = "DESIGN_ID_SELECTED";

    @NotNull
    public static final String FLOW_TYPE_KEY = "FLOW_TYPE_KEY";
    public static final int LAUNCH_CHANGE_THEME_REQUEST_CODE = 500;
    private static final long OVERLAY_FADE_ANIMATION_DURATION = 300;

    @Nullable
    private MmdpChangeDesignActivityBinding binding;
    public NoHeaderActivitySubComponent noHeaderActivitySubComponent;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/MmdpChangeThemeActivity$Companion;", "", "<init>", "()V", "OVERLAY_FADE_ANIMATION_DURATION", "", "LAUNCH_CHANGE_THEME_REQUEST_CODE", "", "DESIGN_ID_SELECTED_KEY", "", MmdpChangeThemeActivity.CURRENT_DESIGN_ID_KEY, MmdpChangeThemeActivity.CURRENT_PASS_ID_KEY, MmdpChangeThemeActivity.CURRENT_GUEST_KEY, MmdpChangeThemeActivity.FLOW_TYPE_KEY, "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "currentDesignId", "currentGuest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "flowType", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "currentPassId", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, @Nullable String currentDesignId, @NotNull MmdpGuest currentGuest, @NotNull FlowType flowType, @Nullable String currentPassId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(currentGuest, "currentGuest");
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intent intent = new Intent(context, (Class<?>) MmdpChangeThemeActivity.class);
            if (currentDesignId != null) {
                intent.putExtra(MmdpChangeThemeActivity.CURRENT_DESIGN_ID_KEY, currentDesignId);
            }
            intent.putExtra(MmdpChangeThemeActivity.CURRENT_GUEST_KEY, currentGuest);
            intent.putExtra(MmdpChangeThemeActivity.FLOW_TYPE_KEY, flowType.ordinal());
            intent.putExtra(MmdpChangeThemeActivity.CURRENT_PASS_ID_KEY, currentPassId);
            return intent;
        }

        private Companion() {
        }
    }

    private final void dismissScreen() {
        MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBinding = this.binding;
        if (mmdpChangeDesignActivityBinding != null) {
            View view = mmdpChangeDesignActivityBinding.changeDesignOverlayBackground;
            Intrinsics.checkNotNullExpressionValue(view, "changeDesignOverlayBackground");
            AnimationExtensionsKt.animateFadeOutAndGoneWithEndAction$default(view, 300L, null, 2, null);
            mmdpChangeDesignActivityBinding.designList.slideOut();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initBottomSheet() {
        MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet;
        String stringExtra = getIntent().getStringExtra(CURRENT_DESIGN_ID_KEY);
        String stringExtra2 = getIntent().getStringExtra(CURRENT_PASS_ID_KEY);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(CURRENT_GUEST_KEY);
        MmdpGuest mmdpGuest = parcelableExtra instanceof MmdpGuest ? (MmdpGuest) parcelableExtra : null;
        FlowType flowType = FlowType.values()[getIntent().getIntExtra(FLOW_TYPE_KEY, 0)];
        if (mmdpGuest == null) {
            setResult(0);
            finish();
            return;
        }
        MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBinding = this.binding;
        if (mmdpChangeDesignActivityBinding == null || (mmdpChangeThemeBottomSheet = mmdpChangeDesignActivityBinding.designList) == null) {
            return;
        }
        mmdpChangeThemeBottomSheet.initWithGuestData(stringExtra, mmdpGuest, flowType, stringExtra2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initDependencyInjection() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.MmdpUiSubComponentProvider");
        setNoHeaderActivitySubComponent(((MmdpUiSubComponentProvider) application).getMmdpUiSubComponent().plus(new NoHeaderActivitySubComponentsModules()));
        getNoHeaderActivitySubComponent().inject(this);
    }

    private final void observeDesignList() {
        MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBinding = this.binding;
        if (mmdpChangeDesignActivityBinding != null) {
            mmdpChangeDesignActivityBinding.designList.setOnStateChangedObserver(this);
            mmdpChangeDesignActivityBinding.designList.setOnSubmitObserver(this);
            View view = mmdpChangeDesignActivityBinding.changeDesignOverlayBackground;
            Intrinsics.checkNotNullExpressionValue(view, "changeDesignOverlayBackground");
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.mmdp.changetheme.a
                public final Object invoke() {
                    return MmdpChangeThemeActivity.observeDesignList$lambda$0$0(this.a);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeDesignList$lambda$0$0(MmdpChangeThemeActivity mmdpChangeThemeActivity) {
        mmdpChangeThemeActivity.dismissScreen();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper
    @Nullable
    public c getNavigator() {
        return ((d) this).navigator;
    }

    @Override // com.disney.wdpro.mmdp.di.noheader.NoHeaderActivityComponentProvider
    @NotNull
    public NoHeaderActivitySubComponent getNoHeaderActivitySubComponent() {
        NoHeaderActivitySubComponent noHeaderActivitySubComponent = this.noHeaderActivitySubComponent;
        if (noHeaderActivitySubComponent != null) {
            return noHeaderActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("noHeaderActivitySubComponent");
        return null;
    }

    public void onBackPressed() {
        dismissScreen();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.d*/.onCreate(savedInstanceState);
        MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBindingInflate = MmdpChangeDesignActivityBinding.inflate(getLayoutInflater());
        this.binding = mmdpChangeDesignActivityBindingInflate;
        setContentView(mmdpChangeDesignActivityBindingInflate != null ? mmdpChangeDesignActivityBindingInflate.getRoot() : null);
        setRequestedOrientation(1);
        initDependencyInjection();
        observeDesignList();
        initBottomSheet();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet.OnStateChangedObserver
    public void onSateChanged(@NotNull MmdpChangeThemeBottomSheet.VisibilityState visibilityState) throws NoWhenBranchMatchedException {
        View view;
        Intrinsics.checkNotNullParameter(visibilityState, "visibilityState");
        if (visibilityState instanceof MmdpChangeThemeBottomSheet.VisibilityState.SlidingOut) {
            MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBinding = this.binding;
            if (mmdpChangeDesignActivityBinding == null || (view = mmdpChangeDesignActivityBinding.changeDesignOverlayBackground) == null) {
                return;
            }
            AnimationExtensionsKt.animateFadeOutAndGoneWithEndAction$default(view, 300L, null, 2, null);
            return;
        }
        if (visibilityState instanceof MmdpChangeThemeBottomSheet.VisibilityState.Hidden) {
            finish();
            overridePendingTransition(0, 0);
        } else if (!Intrinsics.areEqual(visibilityState, MmdpChangeThemeBottomSheet.VisibilityState.Expanded.INSTANCE) && !Intrinsics.areEqual(visibilityState, MmdpChangeThemeBottomSheet.VisibilityState.SlidingIn.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        final MmdpChangeDesignActivityBinding mmdpChangeDesignActivityBinding = this.binding;
        if (mmdpChangeDesignActivityBinding != null) {
            MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet = mmdpChangeDesignActivityBinding.designList;
            Intrinsics.checkNotNullExpressionValue(mmdpChangeThemeBottomSheet, "designList");
            if (!mmdpChangeThemeBottomSheet.isLaidOut() || mmdpChangeThemeBottomSheet.isLayoutRequested()) {
                mmdpChangeThemeBottomSheet.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.mmdp.changetheme.MmdpChangeThemeActivity$onStart$lambda$0$$inlined$doOnLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        view.removeOnLayoutChangeListener(this);
                        View view2 = mmdpChangeDesignActivityBinding.changeDesignOverlayBackground;
                        Intrinsics.checkNotNullExpressionValue(view2, "changeDesignOverlayBackground");
                        AnimationExtensionsKt.animateVisibleAndFadeInWithEndAction$default(view2, 0L, 300L, null, 5, null);
                        mmdpChangeDesignActivityBinding.designList.slideIn();
                    }
                });
                return;
            }
            View view = mmdpChangeDesignActivityBinding.changeDesignOverlayBackground;
            Intrinsics.checkNotNullExpressionValue(view, "changeDesignOverlayBackground");
            AnimationExtensionsKt.animateVisibleAndFadeInWithEndAction$default(view, 0L, 300L, null, 5, null);
            mmdpChangeDesignActivityBinding.designList.slideIn();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mmdp.changetheme.custom.MmdpChangeThemeBottomSheet.OnSubmitObserver
    public void onSubmit(@NotNull MmdpChangeThemeBottomSheet.DesignSubmission designSubmission) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(designSubmission, "designSubmission");
        if (designSubmission instanceof MmdpChangeThemeBottomSheet.DesignSubmission.DesignChanged) {
            Intent intent = new Intent();
            intent.putExtra(DESIGN_ID_SELECTED_KEY, ((MmdpChangeThemeBottomSheet.DesignSubmission.DesignChanged) designSubmission).getDesignId());
            setResult(-1, intent);
        } else {
            if (!(designSubmission instanceof MmdpChangeThemeBottomSheet.DesignSubmission.DesignNotChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            setResult(0);
        }
        dismissScreen();
    }

    @Override // com.disney.wdpro.mmdp.di.noheader.NoHeaderActivityComponentProvider
    public void setNoHeaderActivitySubComponent(@NotNull NoHeaderActivitySubComponent noHeaderActivitySubComponent) {
        Intrinsics.checkNotNullParameter(noHeaderActivitySubComponent, "<set-?>");
        this.noHeaderActivitySubComponent = noHeaderActivitySubComponent;
    }
}
