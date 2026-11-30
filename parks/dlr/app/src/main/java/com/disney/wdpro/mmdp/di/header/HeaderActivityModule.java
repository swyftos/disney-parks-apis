package com.disney.wdpro.mmdp.di.header;

import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifierImpl;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.di.scope.ActivityCommonScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/di/header/HeaderActivityModule;", "", "Landroidx/fragment/app/r;", "activity", "<init>", "(Landroidx/fragment/app/r;)V", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderViewModel;", "factory", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "provideHeaderActions$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "provideHeaderActions", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifierImpl;", "navigationNotifier", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "provideNavigationNotifier$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifierImpl;)Lcom/disney/wdpro/mmdp/common/navigation/MmdpBackNavigationNotifier;", "provideNavigationNotifier", "Landroidx/fragment/app/r;", "getActivity", "()Landroidx/fragment/app/r;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderActivityModule.kt\ncom/disney/wdpro/mmdp/di/header/HeaderActivityModule\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,34:1\n19#2,3:35\n22#2:39\n19#3:38\n*S KotlinDebug\n*F\n+ 1 HeaderActivityModule.kt\ncom/disney/wdpro/mmdp/di/header/HeaderActivityModule\n*L\n27#1:35,3\n27#1:39\n27#1:38\n*E\n"})
public final class HeaderActivityModule {

    @NotNull
    private final r activity;

    public HeaderActivityModule(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        this.activity = rVar;
    }

    @NotNull
    public final r getActivity() {
        return this.activity;
    }

    @ActivityCommonScope
    @NotNull
    public final HeaderActions provideHeaderActions$mmdp_lib_release(@NotNull ViewModelFactory<HeaderViewModel> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return v1.f(this.activity, factory).a(HeaderViewModel.class);
    }

    @ActivityCommonScope
    @NotNull
    public final MmdpBackNavigationNotifier provideNavigationNotifier$mmdp_lib_release(@NotNull MmdpBackNavigationNotifierImpl navigationNotifier) {
        Intrinsics.checkNotNullParameter(navigationNotifier, "navigationNotifier");
        return navigationNotifier;
    }
}
