package com.disney.wdpro.mmdp.di.header;

import android.net.ConnectivityManager;
import androidx.appcompat.app.d;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.connectivity.di.NetworkConnectivityStatusNotifierLifecycle;
import com.disney.wdpro.ma.support.core.AppCoroutineScope;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpInMemoryNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.di.annotations.MmdpAppCoroutineScope;
import com.disney.wdpro.mmdp.di.annotations.MmdpDispatcherIO;
import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.nfc.MmdpNfcCharacteristicsAdapter;
import com.disney.wdpro.mmdp.partyselection.mapper.MmdpScreenVariationMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0019\u0010\u0011J#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010.\u001a\u00020+H\u0001¢\u0006\u0004\b,\u0010-J\u000f\u00102\u001a\u00020/H\u0001¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/mmdp/di/header/MmdpActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/aligator/c;)V", "provideNavigator$mmdp_lib_release", "()Lcom/disney/wdpro/aligator/c;", "provideNavigator", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "providesNavigationProvider$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "providesNavigationProvider", "Landroidx/lifecycle/u;", "provideConnectionStatusNotifierLifecycle", "()Landroidx/lifecycle/u;", "Landroid/net/ConnectivityManager;", "provideConnectivityManager", "()Landroid/net/ConnectivityManager;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "provideBannerLifecycleOwner$mmdp_lib_release", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/mmdp/partyselection/mapper/MmdpScreenVariationMapper;", "screenVariationMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "provideScreenVariationMapper$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/mapper/MmdpScreenVariationMapper;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "provideScreenVariationMapper", "Lkotlinx/coroutines/l0;", "provideDispatcherIO$mmdp_lib_release", "()Lkotlinx/coroutines/l0;", "provideDispatcherIO", "Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;", "provideAppCoroutineScope$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;", "provideAppCoroutineScope", "Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "provideNfcDeviceCharacteristics$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "provideNfcDeviceCharacteristics", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "provideNfcDialogEligibility$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "provideNfcDialogEligibility", "Landroidx/appcompat/app/d;", "Lcom/disney/wdpro/aligator/c;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpActivityModule {

    @NotNull
    private final d activity;

    @NotNull
    private final c navigator;

    public MmdpActivityModule(@NotNull d dVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.activity = dVar;
        this.navigator = cVar;
    }

    @MmdpAppCoroutineScope
    @NotNull
    public final AppCoroutineScope provideAppCoroutineScope$mmdp_lib_release() {
        return AppCoroutineScope.INSTANCE;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$mmdp_lib_release() {
        return this.activity.getLifecycle();
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$mmdp_lib_release() {
        return this.activity;
    }

    @NetworkConnectivityStatusNotifierLifecycle
    @NotNull
    public final u provideConnectionStatusNotifierLifecycle() {
        return this.activity.getLifecycle();
    }

    @NotNull
    public final ConnectivityManager provideConnectivityManager() {
        Object systemService = this.activity.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    @MmdpDispatcherIO
    @NotNull
    public final l0 provideDispatcherIO$mmdp_lib_release() {
        return g1.b();
    }

    @NotNull
    /* JADX INFO: renamed from: provideNavigator$mmdp_lib_release, reason: from getter */
    public final c getNavigator() {
        return this.navigator;
    }

    @NotNull
    public final MmdpDeviceNfcCharacteristics provideNfcDeviceCharacteristics$mmdp_lib_release() {
        return new MmdpNfcCharacteristicsAdapter(this.activity);
    }

    @NotNull
    public final MmdpNfcDisabledAlertEligibilityRepository provideNfcDialogEligibility$mmdp_lib_release() {
        return new MmdpInMemoryNfcDisabledAlertEligibilityRepository();
    }

    @NotNull
    public final ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> provideScreenVariationMapper$mmdp_lib_release(@NotNull MmdpScreenVariationMapper screenVariationMapper) {
        Intrinsics.checkNotNullParameter(screenVariationMapper, "screenVariationMapper");
        return screenVariationMapper;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$mmdp_lib_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
