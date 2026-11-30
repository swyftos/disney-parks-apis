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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001b\u0010/\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00101\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/mmdp/common/MmdpFoundationActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpInFragmentCloseListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onInFragmentCloseClicked", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "getHeaderActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderViewModel;", "headerViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "getHeaderViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setHeaderViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "Lcom/disney/wdpro/mmdp/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory$mmdp_lib_release", "setCommonActivityViewModelFactory$mmdp_lib_release", "commonActivityViewModel$delegate", "Lkotlin/Lazy;", "getCommonActivityViewModel", "()Lcom/disney/wdpro/mmdp/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "navigationNotifier", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "getNavigationNotifier$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "setNavigationNotifier$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;)V", "headerActivitySubComponent", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpFoundationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpFoundationActivity.kt\ncom/disney/wdpro/mmdp/common/MmdpFoundationActivity\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,100:1\n19#2,3:101\n22#2:105\n19#3:104\n*S KotlinDebug\n*F\n+ 1 MmdpFoundationActivity.kt\ncom/disney/wdpro/mmdp/common/MmdpFoundationActivity\n*L\n41#1:101,3\n41#1:105\n41#1:104\n*E\n"})
public abstract class MmdpFoundationActivity extends DaggerOptionalFoundationStackActivity implements ScreenNavigationHelper, MmdpInFragmentCloseListener {

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.common.b
        public final Object invoke() {
            return MmdpFoundationActivity.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ViewModelFactory<CommonActivityViewModel> commonActivityViewModelFactory;
    private HeaderActivitySubComponent headerActivitySubComponent;

    @Inject
    public ViewModelFactory<HeaderViewModel> headerViewModelFactory;

    @Inject
    public MmdpBackNavigationNotifier navigationNotifier;
    protected SnowballHeader snowballHeader;

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(MmdpFoundationActivity mmdpFoundationActivity) {
        return (CommonActivityViewModel) v1.f(mmdpFoundationActivity, mmdpFoundationActivity.getCommonActivityViewModelFactory$mmdp_lib_release()).a(CommonActivityViewModel.class);
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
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

    public int getLayoutResourceId() {
        return R.layout.mmdp_activity_foundation;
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
    protected final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.FOUNDATION;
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
        getCommonActivityViewModel().onBackPressed();
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        HeaderActivitySubComponent headerActivitySubComponentBuildHeaderActivitySubComponent = ActivityExtensionsKt.buildHeaderActivitySubComponent(this);
        this.headerActivitySubComponent = headerActivitySubComponentBuildHeaderActivitySubComponent;
        if (headerActivitySubComponentBuildHeaderActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerActivitySubComponent");
            headerActivitySubComponentBuildHeaderActivitySubComponent = null;
        }
        headerActivitySubComponentBuildHeaderActivitySubComponent.inject(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setSnowballHeader((SnowballHeader) viewFindViewById);
        ActivityExtensionsKt.linkHeaderViewModel(this, getHeaderViewModelFactory$mmdp_lib_release(), getSnowballHeader());
        ActivityExtensionsKt.overridePendingTransitionEnterNextAnimation(this);
        getCommonActivityViewModel().initFlow();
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

    protected final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }
}
