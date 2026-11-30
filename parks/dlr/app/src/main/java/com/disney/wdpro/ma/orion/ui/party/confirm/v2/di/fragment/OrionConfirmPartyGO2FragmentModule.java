package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2.OrionGeniePlusV2PartySelectionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForComposeImpl;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2Fragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b%\u0010&J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020$0)2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/di/fragment/OrionConfirmPartyGO2FragmentModule;", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment;", "fragment", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment;)V", "", "provideCallingClass$orion_ui_release", "()Ljava/lang/String;", "provideCallingClass", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory;", "impl", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "provideOrionChangePartyUIStateFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory;)Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "provideOrionChangePartyUIStateFactory", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "providePartyManager$orion_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "providePartyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;)Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "providePartyManagerAccessibility", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContentMapper;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent;", "provideGateErrorsMapperV2", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContentMapper;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "provideScreenContentRepository$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContentRepository;)Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "provideScreenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2Fragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionConfirmPartyGO2FragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final OrionConfirmPartyGO2Fragment fragment;

    public OrionConfirmPartyGO2FragmentModule(@NotNull OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment) {
        Intrinsics.checkNotNullParameter(orionConfirmPartyGO2Fragment, "fragment");
        this.fragment = orionConfirmPartyGO2Fragment;
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$orion_ui_release() {
        String simpleName = this.fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent> provideGateErrorsMapperV2(@NotNull OrionGeniePlusV2PartySelectionScreenContentMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> provideOrionChangePartyUIStateFactory$orion_ui_release(@NotNull OrionConfirmPartyUIStateFactory impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrionPartyManagerForCompose providePartyManager$orion_ui_release(@NotNull MAGuestPriorityMapSortingProvider sortingProvider, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new OrionPartyManagerForComposeImpl(sortingProvider, crashHelper);
    }

    @NotNull
    public final OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(@NotNull OrionPartyManager partyManager) {
        Intrinsics.checkNotNullParameter(partyManager, "partyManager");
        return partyManager;
    }

    @NotNull
    public final MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> provideScreenContentRepository$orion_ui_release(@NotNull OrionGeniePlusV2PartySelectionScreenContentRepository screenContentRepository) {
        Intrinsics.checkNotNullParameter(screenContentRepository, "screenContentRepository");
        return screenContentRepository;
    }
}
