package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.party.cancel.factory.OrionCancelPartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowViewTypesProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "productFlowViewTypesProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "genieAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "notEligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "configProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;", OrionDeepLinkConstants.SCREEN_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "getPartyScreenFactory", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider$MAPartyScreenType;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultPartyViewTypeFactoryProvider implements OrionPartyViewTypeFactoryProvider {
    public static final int $stable = 8;

    @NotNull
    private final MAAccessibilityManager accessibilityManager;

    @NotNull
    private final OrionGuestViewTypeConfigProvider configProvider;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADisplayMessageViewTypeFactory displayMessageFactory;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper eligibleAccessibilityHelper;

    @NotNull
    private final OrionPartyAccessibilityGenieGuestHelper genieAccessibilityHelper;

    @NotNull
    private final OrionPartyAccessibilityNotEligibleGuestHelper notEligibleAccessibilityHelper;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @NotNull
    private final OrionPartyProductFlowViewTypesProvider productFlowViewTypesProvider;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final MAStickyHeaderViewTypeFactory stickyHeaderFactory;

    @NotNull
    private final OrionPartyCommonTextReplacementHelper textReplacementHelper;

    @Inject
    public OrionDefaultPartyViewTypeFactoryProvider(@NotNull MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, @NotNull MAPaddingFactory mAPaddingFactory, @NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull OrionPartyProductFlowViewTypesProvider orionPartyProductFlowViewTypesProvider, @NotNull OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, @NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionPartyAccessibilityGenieGuestHelper orionPartyAccessibilityGenieGuestHelper, @NotNull OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, @NotNull OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAStickyHeaderViewTypeFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(orionPartyProductFlowViewTypesProvider, "productFlowViewTypesProvider");
        Intrinsics.checkNotNullParameter(orionPartyCommonTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "eligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityGenieGuestHelper, "genieAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityNotEligibleGuestHelper, "notEligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionGuestViewTypeConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.stickyHeaderFactory = mAStickyHeaderViewTypeFactory;
        this.paddingFactory = mAPaddingFactory;
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
        this.productFlowViewTypesProvider = orionPartyProductFlowViewTypesProvider;
        this.textReplacementHelper = orionPartyCommonTextReplacementHelper;
        this.accessibilityManager = mAAccessibilityManager;
        this.eligibleAccessibilityHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.genieAccessibilityHelper = orionPartyAccessibilityGenieGuestHelper;
        this.notEligibleAccessibilityHelper = orionPartyAccessibilityNotEligibleGuestHelper;
        this.configProvider = orionGuestViewTypeConfigProvider;
        this.screenConfig = orionPartyScreenConfig;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider
    @NotNull
    public OrionPartyViewTypeFactory getPartyScreenFactory(@NotNull OrionPartyViewTypeFactoryProvider.MAPartyScreenType screenType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenType, OrionDeepLinkConstants.SCREEN_TYPE_KEY);
        if (screenType instanceof OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CreateParty) {
            OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CreateParty createParty = (OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CreateParty) screenType;
            return new OrionDefaultPartyViewTypeFactory(this.stickyHeaderFactory, this.paddingFactory, this.productFlowViewTypesProvider, this.textReplacementHelper, this.accessibilityManager, this.eligibleAccessibilityHelper, this.genieAccessibilityHelper, this.notEligibleAccessibilityHelper, this.configProvider, this.screenConfig, createParty.getScreenContent(), this.crashHelper, createParty.getOnAddAGuestClicked());
        }
        if (screenType instanceof OrionPartyViewTypeFactoryProvider.MAPartyScreenType.ChangeParty) {
            OrionPartyViewTypeFactoryProvider.MAPartyScreenType.ChangeParty changeParty = (OrionPartyViewTypeFactoryProvider.MAPartyScreenType.ChangeParty) screenType;
            return new OrionDefaultPartyViewTypeFactory(this.stickyHeaderFactory, this.paddingFactory, this.productFlowViewTypesProvider, this.textReplacementHelper, this.accessibilityManager, this.eligibleAccessibilityHelper, this.genieAccessibilityHelper, this.notEligibleAccessibilityHelper, this.configProvider, this.screenConfig, changeParty.getScreenContent(), this.crashHelper, changeParty.getOnAddAGuestClicked());
        }
        if (screenType instanceof OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CancelParty) {
            return new OrionCancelPartyViewTypeFactory(this.stickyHeaderFactory, this.displayMessageFactory, this.configProvider, this.screenConfig, this.textReplacementHelper, this.accessibilityManager, this.eligibleAccessibilityHelper, ((OrionPartyViewTypeFactoryProvider.MAPartyScreenType.CancelParty) screenType).getScreenContent(), this.crashHelper);
        }
        throw new NoWhenBranchMatchedException();
    }
}
