package com.disney.wdpro.mmdp.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ActivityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.navigation.MmdpInFragmentCloseListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.di.header.HeaderActivitySubComponent;
import com.disney.wdpro.support.widget.SnowballHeader;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"R(\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001b\u00103\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u00105\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/mmdp/common/MmdpStackActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpInFragmentCloseListener;", "<init>", "()V", "", "overrideToolbarNavigationClickListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "onStop", "onBackPressed", "onInFragmentCloseClicked", "", "isToolBarOverlapped", "()Z", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "getHeaderActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderViewModel;", "headerViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "getHeaderViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setHeaderViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "Lcom/disney/wdpro/mmdp/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory$mmdp_lib_release", "setCommonActivityViewModelFactory$mmdp_lib_release", "commonActivityViewModel$delegate", "Lkotlin/Lazy;", "getCommonActivityViewModel", "()Lcom/disney/wdpro/mmdp/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "navigationNotifier", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "getNavigationNotifier$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "setNavigationNotifier$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;)V", "headerActivitySubComponent", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "toolbar", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpStackActivity.kt\ncom/disney/wdpro/mmdp/common/MmdpStackActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,117:1\n1#2:118\n19#3,3:119\n22#3:123\n19#4:122\n*S KotlinDebug\n*F\n+ 1 MmdpStackActivity.kt\ncom/disney/wdpro/mmdp/common/MmdpStackActivity\n*L\n42#1:119,3\n42#1:123\n42#1:122\n*E\n"})
public abstract class MmdpStackActivity extends DaggerOptionalFoundationStackActivity implements ScreenNavigationHelper, MmdpInFragmentCloseListener {

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.common.d
        public final Object invoke() {
            return MmdpStackActivity.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ViewModelFactory<CommonActivityViewModel> commonActivityViewModelFactory;
    private HeaderActivitySubComponent headerActivitySubComponent;

    @Inject
    public ViewModelFactory<HeaderViewModel> headerViewModelFactory;

    @Inject
    public MmdpBackNavigationNotifier navigationNotifier;
    private SnowballHeader snowballHeader;

    @Nullable
    private SnowballHeader toolbar;

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(MmdpStackActivity mmdpStackActivity) {
        return (CommonActivityViewModel) v1.f(mmdpStackActivity, mmdpStackActivity.getCommonActivityViewModelFactory$mmdp_lib_release()).a(CommonActivityViewModel.class);
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    private final void overrideToolbarNavigationClickListener() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            ActivityExtensionsKt.setNavigationOnClickListener(snowballHeader, new Function1() { // from class: com.disney.wdpro.mmdp.common.c
                public final Object invoke(Object obj) {
                    return MmdpStackActivity.overrideToolbarNavigationClickListener$lambda$0(this.a, (View) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit overrideToolbarNavigationClickListener$lambda$0(MmdpStackActivity mmdpStackActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        MmdpBackNavigationNotifier navigationNotifier$mmdp_lib_release = mmdpStackActivity.getNavigationNotifier$mmdp_lib_release();
        FragmentManager supportFragmentManager = mmdpStackActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (!navigationNotifier$mmdp_lib_release.onToolbarBackNavigationClicked(supportFragmentManager)) {
            super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final ViewModelFactory<CommonActivityViewModel> getCommonActivityViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<CommonActivityViewModel> viewModelFactory = this.commonActivityViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    protected final HeaderActivitySubComponent getHeaderActivitySubComponent() {
        HeaderActivitySubComponent headerActivitySubComponent = this.headerActivitySubComponent;
        if (headerActivitySubComponent != null) {
            return headerActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActivitySubComponent");
        return null;
    }

    @NotNull
    public final ViewModelFactory<HeaderViewModel> getHeaderViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<HeaderViewModel> viewModelFactory = this.headerViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerViewModelFactory");
        return null;
    }

    @NotNull
    public final MmdpBackNavigationNotifier getNavigationNotifier$mmdp_lib_release() {
        MmdpBackNavigationNotifier mmdpBackNavigationNotifier = this.navigationNotifier;
        if (mmdpBackNavigationNotifier != null) {
            return mmdpBackNavigationNotifier;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationNotifier");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
    }

    public final boolean isToolBarOverlapped() {
        return overlapToolbar();
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Integer num = com.disney.wdpro.commons.d.REQUEST_SIGNIN;
        if (num != null && requestCode == num.intValue()) {
            getCommonActivityViewModel().onLoginResult(resultCode);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    public void onBackPressed() {
        MmdpBackNavigationNotifier navigationNotifier$mmdp_lib_release = getNavigationNotifier$mmdp_lib_release();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (navigationNotifier$mmdp_lib_release.onDeviceBackClicked(supportFragmentManager)) {
            return;
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        HeaderActivitySubComponent headerActivitySubComponentBuildHeaderActivitySubComponent = ActivityExtensionsKt.buildHeaderActivitySubComponent(this);
        this.headerActivitySubComponent = headerActivitySubComponentBuildHeaderActivitySubComponent;
        SnowballHeader snowballHeader = null;
        if (headerActivitySubComponentBuildHeaderActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerActivitySubComponent");
            headerActivitySubComponentBuildHeaderActivitySubComponent = null;
        }
        headerActivitySubComponentBuildHeaderActivitySubComponent.inject(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        SnowballHeader toolbar = getStackComponent().getToolbar();
        View dividerView = toolbar.getDividerView();
        Intrinsics.checkNotNullExpressionValue(dividerView, "getDividerView(...)");
        ViewExtensionsKt.setAsVisible(dividerView);
        this.snowballHeader = toolbar;
        ViewModelFactory<HeaderViewModel> headerViewModelFactory$mmdp_lib_release = getHeaderViewModelFactory$mmdp_lib_release();
        SnowballHeader snowballHeader2 = this.snowballHeader;
        if (snowballHeader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        } else {
            snowballHeader = snowballHeader2;
        }
        ActivityExtensionsKt.linkHeaderViewModel(this, headerViewModelFactory$mmdp_lib_release, snowballHeader);
        findViewById(R.id.fragment_container).setBackgroundColor(getResources().getColor(R.color.white));
        this.toolbar = findViewById(R.id.toolbar);
        getCommonActivityViewModel().initFlow();
        overrideToolbarNavigationClickListener();
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpInFragmentCloseListener
    public void onInFragmentCloseClicked() {
        MmdpBackNavigationNotifier navigationNotifier$mmdp_lib_release = getNavigationNotifier$mmdp_lib_release();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (navigationNotifier$mmdp_lib_release.onToolbarBackNavigationClicked(supportFragmentManager)) {
            return;
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    protected void onResume() {
        overrideToolbarNavigationClickListener();
        super/*com.disney.wdpro.commons.d*/.onResume();
    }

    protected void onStop() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            ActivityExtensionsKt.setNavigationOnClickListener(snowballHeader, null);
        }
        super/*com.disney.wdpro.commons.d*/.onStop();
    }

    public final void setCommonActivityViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<CommonActivityViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.commonActivityViewModelFactory = viewModelFactory;
    }

    public final void setHeaderViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<HeaderViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.headerViewModelFactory = viewModelFactory;
    }

    public final void setNavigationNotifier$mmdp_lib_release(@NotNull MmdpBackNavigationNotifier mmdpBackNavigationNotifier) {
        Intrinsics.checkNotNullParameter(mmdpBackNavigationNotifier, "<set-?>");
        this.navigationNotifier = mmdpBackNavigationNotifier;
    }
}
