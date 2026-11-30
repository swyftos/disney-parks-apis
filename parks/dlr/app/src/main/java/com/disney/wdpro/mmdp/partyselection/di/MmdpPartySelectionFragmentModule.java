package com.disney.wdpro.mmdp.partyselection.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA;
import com.disney.wdpro.mmdp.common.adapter.PartySelectionMessageDA;
import com.disney.wdpro.mmdp.common.adapter.SectionTitleDA;
import com.disney.wdpro.mmdp.common.adapter.SimpleDelegateAdapter;
import com.disney.wdpro.mmdp.common.adapter.SpacerDA;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.mapper.MmdpUiPassToAnalyticsPassMapper;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.partyselection.GPayNavigationEntryProvider;
import com.disney.wdpro.mmdp.partyselection.GPayNavigationEntryProviderImpl;
import com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment;
import com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA;
import com.disney.wdpro.mmdp.partyselection.adapter.MarginsSectionHeader;
import com.disney.wdpro.mmdp.partyselection.adapter.SimpleGuestNameDelegateAdapter;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionEnrollmentAnalyticsHelper;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionManageAnalyticsHelper;
import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactory;
import com.disney.wdpro.mmdp.partyselection.factory.PartySelectionAdapterModelsFactoryImpl;
import com.disney.wdpro.mmdp.partyselection.manager.MmdpPartySelectionPassManager;
import com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u001f\u0010'\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015H\u0001¢\u0006\u0004\b(\u0010)J\u001f\u0010/\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015H\u0001¢\u0006\u0004\b0\u0010)J\u001f\u00106\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00152\u0006\u00103\u001a\u000202H\u0001¢\u0006\u0004\b4\u00105J\u000f\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b8\u00109J\u000f\u0010>\u001a\u00020;H\u0001¢\u0006\u0004\b<\u0010=J\u000f\u0010B\u001a\u00020?H\u0001¢\u0006\u0004\b@\u0010AJ\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010D\u001a\u00020CH\u0001¢\u0006\u0004\bG\u0010HJ?\u0010U\u001a\u00020R2\b\b\u0001\u0010J\u001a\u00020\b2\u0006\u0010L\u001a\u00020K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020PH\u0001¢\u0006\u0004\bS\u0010TJ\u0017\u0010[\u001a\u00020X2\u0006\u0010W\u001a\u00020VH\u0001¢\u0006\u0004\bY\u0010ZJ\u0017\u0010a\u001a\u00020^2\u0006\u0010]\u001a\u00020\\H\u0001¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010c¨\u0006e"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentModule;", "", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment;", "fragment", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "<init>", "(Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment;Lcom/disney/wdpro/mmdp/common/model/FlowType;)V", "", "kotlin.jvm.PlatformType", "providePartySelectionCallingClass$mmdp_lib_release", "()Ljava/lang/String;", "providePartySelectionCallingClass", "Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactoryImpl;", "impl", "Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;", "providePartySelectionModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactoryImpl;)Lcom/disney/wdpro/mmdp/partyselection/factory/PartySelectionAdapterModelsFactory;", "providePartySelectionModelFactory", "Lcom/disney/wdpro/mmdp/common/adapter/SectionTitleDA;", "sectionTitleDa", "Lcom/disney/wdpro/commons/adapter/c;", "provideSectionTitleDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/SectionTitleDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideSectionTitleDA", "Lcom/disney/wdpro/mmdp/common/adapter/PartySelectionMessageDA;", "partySelectionMessageDa", "providePartySelectionDisclaimerDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/PartySelectionMessageDA;)Lcom/disney/wdpro/commons/adapter/c;", "providePartySelectionDisclaimerDA", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA;", "gPaySaveCtaDa", "provideGPaySaveCtaDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideGPaySaveCtaDA", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA;", "guestSelectionRowDA", "provideGuestSelectionRow$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideGuestSelectionRow", "provideEmptyStateMessageDelegateAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/commons/adapter/c;", "provideEmptyStateMessageDelegateAdapter", "Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter;", "adapter", "provideSimpleGuestNameDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/SimpleGuestNameDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideSimpleGuestNameDelegateAdapter", "provideMarginSectionHeader$mmdp_lib_release", "provideMarginSectionHeader", "Lcom/disney/wdpro/mmdp/common/adapter/SpacerDA;", "spacerDAMmdp", "provideLearnMoreSpacer$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/SpacerDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideLearnMoreSpacer", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "provideGPaySaveCtaDaActionListener$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "provideGPaySaveCtaDaActionListener", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$mmdp_lib_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "dataSource", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "provideBannerCopyDataSource$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;)Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "provideBannerCopyDataSource", "callingClass", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;", "mapAnalyticsAffiliations", "bannerMessagesDataSource", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;", "analyticsPassMapper", "Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;", "provideFlowTypeAnalytics$mmdp_lib_release", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;)Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;", "provideFlowTypeAnalytics", "Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProviderImpl;", "gpayNavigationEntryProviderImpl", "Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProvider;", "provideGPayNavigationEntryProvider$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProviderImpl;)Lcom/disney/wdpro/mmdp/partyselection/GPayNavigationEntryProvider;", "provideGPayNavigationEntryProvider", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPartySelectionPassManager;", "passManager", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "providesMmdpPassManager$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPartySelectionPassManager;)Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "providesMmdpPassManager", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionFragmentModule {

    @NotNull
    public static final String DELEGATE_ADAPTER_MAP = "PARTY_SELECTION_FRAGMENT_ADAPTER_MAP";

    @NotNull
    public static final String PARTY_SELECTION_CALLING_CLASS = "PARTY_SELECTION_CALLING_CLASS";

    @NotNull
    private final FlowType flowType;

    @NotNull
    private final MmdpPartySelectionFragment fragment;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlowType.values().length];
            try {
                iArr[FlowType.ENROLLMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlowType.MANAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MmdpPartySelectionFragmentModule(@NotNull MmdpPartySelectionFragment mmdpPartySelectionFragment, @NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(mmdpPartySelectionFragment, "fragment");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.fragment = mmdpPartySelectionFragment;
        this.flowType = flowType;
    }

    @NotNull
    public final BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(@NotNull MmdpErrorBannerMessagesDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return dataSource;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$mmdp_lib_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$mmdp_lib_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyStateMessageDelegateAdapter$mmdp_lib_release() {
        return new SimpleDelegateAdapter(R.layout.mmdp_item_party_selection_all_guests_provisioned);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MmdpPartySelectionAnalyticsHelper provideFlowTypeAnalytics$mmdp_lib_release(@Named(PARTY_SELECTION_CALLING_CLASS) @NotNull String callingClass, @NotNull MmdpAnalyticsAffiliationsMapper mapAnalyticsAffiliations, @NotNull BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, @NotNull k analyticsHelper, @NotNull MmdpUiPassToAnalyticsPassMapper analyticsPassMapper) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(callingClass, "callingClass");
        Intrinsics.checkNotNullParameter(mapAnalyticsAffiliations, "mapAnalyticsAffiliations");
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(analyticsPassMapper, "analyticsPassMapper");
        int i = WhenMappings.$EnumSwitchMapping$0[this.flowType.ordinal()];
        if (i == 1) {
            return new MmdpPartySelectionEnrollmentAnalyticsHelper(callingClass, mapAnalyticsAffiliations, bannerMessagesDataSource, analyticsHelper, analyticsPassMapper);
        }
        if (i == 2) {
            return new MmdpPartySelectionManageAnalyticsHelper(callingClass, mapAnalyticsAffiliations, bannerMessagesDataSource, analyticsHelper, analyticsPassMapper);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final GPayNavigationEntryProvider provideGPayNavigationEntryProvider$mmdp_lib_release(@NotNull GPayNavigationEntryProviderImpl gpayNavigationEntryProviderImpl) {
        Intrinsics.checkNotNullParameter(gpayNavigationEntryProviderImpl, "gpayNavigationEntryProviderImpl");
        return gpayNavigationEntryProviderImpl;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGPaySaveCtaDA$mmdp_lib_release(@NotNull GPaySaveCtaDA gPaySaveCtaDa) {
        Intrinsics.checkNotNullParameter(gPaySaveCtaDa, "gPaySaveCtaDa");
        return gPaySaveCtaDa;
    }

    @NotNull
    public final GPaySaveCtaDA.ActionListener provideGPaySaveCtaDaActionListener$mmdp_lib_release() {
        return this.fragment;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGuestSelectionRow$mmdp_lib_release(@NotNull GuestSelectionRowDA guestSelectionRowDA) {
        Intrinsics.checkNotNullParameter(guestSelectionRowDA, "guestSelectionRowDA");
        return guestSelectionRowDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLearnMoreSpacer$mmdp_lib_release(@NotNull SpacerDA spacerDAMmdp) {
        Intrinsics.checkNotNullParameter(spacerDAMmdp, "spacerDAMmdp");
        return spacerDAMmdp;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideMarginSectionHeader$mmdp_lib_release() {
        int i = R.dimen.zero_dimen;
        int i2 = R.dimen.margin_xsmall;
        int i3 = R.dimen.margin_normal;
        return new MarginsSectionHeader(i, i2, i3, i3);
    }

    @Named(PARTY_SELECTION_CALLING_CLASS)
    public final String providePartySelectionCallingClass$mmdp_lib_release() {
        return MmdpPartySelectionFragment.class.getSimpleName();
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> providePartySelectionDisclaimerDA$mmdp_lib_release(@NotNull PartySelectionMessageDA partySelectionMessageDa) {
        Intrinsics.checkNotNullParameter(partySelectionMessageDa, "partySelectionMessageDa");
        return partySelectionMessageDa;
    }

    @NotNull
    public final PartySelectionAdapterModelsFactory providePartySelectionModelFactory$mmdp_lib_release(@NotNull PartySelectionAdapterModelsFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSectionTitleDA$mmdp_lib_release(@NotNull SectionTitleDA sectionTitleDa) {
        Intrinsics.checkNotNullParameter(sectionTitleDa, "sectionTitleDa");
        return sectionTitleDa;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSimpleGuestNameDelegateAdapter$mmdp_lib_release(@NotNull SimpleGuestNameDelegateAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @NotNull
    public final MmdpPassManager providesMmdpPassManager$mmdp_lib_release(@NotNull MmdpPartySelectionPassManager passManager) {
        Intrinsics.checkNotNullParameter(passManager, "passManager");
        return passManager;
    }
}
