package com.disney.wdpro.ma.orion.ui.party.common;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowViewTypesProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aBu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J#\u00100\u001a\b\u0012\u0004\u0012\u00020/0&2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0&H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u0002022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b?\u0010>J\u000f\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020<H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020EH\u0002¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020EH\u0002¢\u0006\u0004\bI\u0010GJ+\u0010L\u001a\b\u0012\u0004\u0012\u00020K0&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010J\u001a\u000205H\u0002¢\u0006\u0004\bL\u0010MJ+\u0010N\u001a\b\u0012\u0004\u0012\u00020K0&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010J\u001a\u000205H\u0002¢\u0006\u0004\bN\u0010MJ+\u0010O\u001a\b\u0012\u0004\u0012\u00020K0&2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010J\u001a\u000205H\u0002¢\u0006\u0004\bO\u0010MJ%\u0010R\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010[R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\\R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010]R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010^R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010_R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010`¨\u0006b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "productFlowViewTypesProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "genieAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "notEligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "configProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "screenContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlin/Function0;", "", "onAddAGuestClicked", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;Lcom/disney/wdpro/analytics/o;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "selectedGuests", "unSelectedGuests", "notEligibleGuests", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getItems", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;", "getNoGuestsMessage", "()Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MANoGuestsMessageDelegateAdapter$Model;", "", "body", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "getEmptyPartySectionMessageConfigs", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;", "getAddAGuest", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;", "", "isSelected", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getSelectAll", "(Z)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "", "selectedGuestsCount", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickySelectedGuestsSectionTitle", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickyUnSelectedGuestsSectionTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNoSelectedGuests", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStickyNotEligibleGuestsSectionTitle", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLineWithTopMargin", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLine", "getPartySelectionBottomHorizDivider", "usesAdmissionTypeIcons", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getSelectedGuestViewTypes", "(Ljava/util/Set;Z)Ljava/util/List;", "getUnSelectedGuestViewTypes", "getNotEligibleGuestViewTypes", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "guestListProvider", "create", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lkotlin/jvm/functions/Function0;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDefaultPartyViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDefaultPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1563#2:335\n1634#2,3:336\n1573#2:339\n1604#2,4:340\n1573#2:344\n1604#2,4:345\n1573#2:349\n1604#2,4:350\n*S KotlinDebug\n*F\n+ 1 OrionDefaultPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyViewTypeFactory\n*L\n170#1:335\n170#1:336,3\n253#1:339\n253#1:340,4\n280#1:344\n280#1:345,4\n308#1:349\n308#1:350,4\n*E\n"})
public final class OrionDefaultPartyViewTypeFactory implements OrionPartyViewTypeFactory {
    private static final float ADDED_LINE_SPACING = 7.0f;

    @NotNull
    private final MAAccessibilityManager accessibilityManager;

    @NotNull
    private final OrionGuestViewTypeConfigProvider configProvider;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper eligibleAccessibilityHelper;

    @NotNull
    private final OrionPartyAccessibilityGenieGuestHelper genieAccessibilityHelper;

    @NotNull
    private final OrionPartyAccessibilityNotEligibleGuestHelper notEligibleAccessibilityHelper;

    @NotNull
    private final Function0<Unit> onAddAGuestClicked;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @NotNull
    private final OrionPartyProductFlowViewTypesProvider productFlowViewTypesProvider;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final OrionPartySelectionScreenContent screenContent;

    @NotNull
    private final MAStickyHeaderViewTypeFactory stickyHeaderFactory;

    @NotNull
    private final OrionPartyCommonTextReplacementHelper textReplacementHelper;
    public static final int $stable = 8;

    public OrionDefaultPartyViewTypeFactory(@NotNull MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, @NotNull MAPaddingFactory mAPaddingFactory, @NotNull OrionPartyProductFlowViewTypesProvider orionPartyProductFlowViewTypesProvider, @NotNull OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, @NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionPartyAccessibilityGenieGuestHelper orionPartyAccessibilityGenieGuestHelper, @NotNull OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, @NotNull OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull OrionPartySelectionScreenContent orionPartySelectionScreenContent, @NotNull o oVar, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(mAStickyHeaderViewTypeFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        Intrinsics.checkNotNullParameter(orionPartyProductFlowViewTypesProvider, "productFlowViewTypesProvider");
        Intrinsics.checkNotNullParameter(orionPartyCommonTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "eligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityGenieGuestHelper, "genieAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityNotEligibleGuestHelper, "notEligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionGuestViewTypeConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(orionPartySelectionScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(function0, "onAddAGuestClicked");
        this.stickyHeaderFactory = mAStickyHeaderViewTypeFactory;
        this.paddingFactory = mAPaddingFactory;
        this.productFlowViewTypesProvider = orionPartyProductFlowViewTypesProvider;
        this.textReplacementHelper = orionPartyCommonTextReplacementHelper;
        this.accessibilityManager = mAAccessibilityManager;
        this.eligibleAccessibilityHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.genieAccessibilityHelper = orionPartyAccessibilityGenieGuestHelper;
        this.notEligibleAccessibilityHelper = orionPartyAccessibilityNotEligibleGuestHelper;
        this.configProvider = orionGuestViewTypeConfigProvider;
        this.screenConfig = orionPartyScreenConfig;
        this.screenContent = orionPartySelectionScreenContent;
        this.crashHelper = oVar;
        this.onAddAGuestClicked = function0;
    }

    private final MAAddAGuestDelegateAdapter.Model getAddAGuest(Function0<Unit> onAddAGuestClicked) {
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue301", 20.0f, new MAColorType.MAResourceColor(R.color.hyperion_blue_700)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        int i = R.dimen.margin_normal;
        return new MAAddAGuestDelegateAdapter.Model(mAImageAsset, this.screenContent.getAddGuestCTA(), new ViewMargins(i, R.dimen.margin_large, i, R.dimen.margin_xsmall), onAddAGuestClicked);
    }

    private final List<MATextStyleConfig> getEmptyPartySectionMessageConfigs(List<String> body) {
        List<String> list = body;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new MATextStyleConfig(new TextWithAccessibility((String) it.next(), (String) null, 2, (DefaultConstructorMarker) null), R.style.OrionPartySelectionNoGuestsMessage, 2));
        }
        return arrayList;
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLine() {
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.no_margin;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.orion_choose_party_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null);
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLineWithTopMargin() {
        int i = R.dimen.margin_normal;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i, i, R.dimen.no_margin), Integer.valueOf(R.color.orion_choose_party_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null);
    }

    private final List<MADiffUtilAdapterItem> getItems(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, Set<? extends OrionPartyUIModel> selectedGuests, Set<? extends OrionPartyUIModel> unSelectedGuests, Set<? extends OrionPartyUIModel> notEligibleGuests) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.productFlowViewTypesProvider.getProductFlowViewTypes(productFlow));
        arrayList.add(getHorizontalLine());
        if (this.screenConfig.getShowEmptyPassesScreen() && selectedGuests.isEmpty() && unSelectedGuests.isEmpty() && notEligibleGuests.isEmpty()) {
            arrayList.add(getNoGuestsMessage());
            arrayList.add(getHorizontalLine());
        } else {
            Set<? extends OrionPartyUIModel> set = selectedGuests;
            if (!set.isEmpty() || !unSelectedGuests.isEmpty()) {
                arrayList.add(getSelectAll(unSelectedGuests.isEmpty() && !set.isEmpty()));
                arrayList.add(getHorizontalLine());
            }
            if (!set.isEmpty()) {
                MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickySelectedGuestsSectionTitle = getStickySelectedGuestsSectionTitle(selectedGuests.size());
                List<MAPartyMemberDelegateAdapter.Model> selectedGuestViewTypes = getSelectedGuestViewTypes(selectedGuests, this.screenConfig.getUsesAdmissionTypeIcons());
                arrayList.add(stickySelectedGuestsSectionTitle);
                arrayList.addAll(selectedGuestViewTypes);
                arrayList.add(getPartySelectionBottomHorizDivider());
            }
            if (!unSelectedGuests.isEmpty()) {
                MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickyUnSelectedGuestsSectionTitle = getStickyUnSelectedGuestsSectionTitle(selectedGuests.size());
                List<MAPartyMemberDelegateAdapter.Model> unSelectedGuestViewTypes = getUnSelectedGuestViewTypes(unSelectedGuests, this.screenConfig.getUsesAdmissionTypeIcons());
                arrayList.add(stickyUnSelectedGuestsSectionTitle);
                arrayList.addAll(unSelectedGuestViewTypes);
                if (!this.screenConfig.getShowLinkGuestCTA()) {
                    int i = R.dimen.margin_normal;
                    arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, R.dimen.no_margin, i, R.dimen.margin_xsmall), Integer.valueOf(R.color.orion_choose_party_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
                }
            }
        }
        if (this.screenConfig.getShowLinkGuestCTA()) {
            arrayList.add(getAddAGuest(this.onAddAGuestClicked));
            if (!notEligibleGuests.isEmpty()) {
                arrayList.add(getHorizontalLineWithTopMargin());
            }
        }
        if (!notEligibleGuests.isEmpty()) {
            MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickyNotEligibleGuestsSectionTitle = getStickyNotEligibleGuestsSectionTitle();
            List<MAPartyMemberDelegateAdapter.Model> notEligibleGuestViewTypes = getNotEligibleGuestViewTypes(notEligibleGuests, this.screenConfig.getUsesAdmissionTypeIcons());
            arrayList.add(stickyNotEligibleGuestsSectionTitle);
            arrayList.addAll(notEligibleGuestViewTypes);
        }
        return arrayList;
    }

    private final MANoGuestsMessageDelegateAdapter.Model getNoGuestsMessage() {
        return new MANoGuestsMessageDelegateAdapter.Model(new MATextStyleConfig(new TextWithAccessibility(this.screenContent.getEmptyPartySection().getTitle(), (String) null, 2, (DefaultConstructorMarker) null), R.style.OrionPartySelectionNoGuestsTitle, 2), getEmptyPartySectionMessageConfigs(this.screenContent.getEmptyPartySection().getBody()), 0, 4, (DefaultConstructorMarker) null);
    }

    private final TextWithAccessibility getNoSelectedGuests() {
        return this.screenContent.getEmptySelectedPartyTitle();
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getNotEligibleGuestViewTypes(Set<? extends OrionPartyUIModel> notEligibleGuests, boolean usesAdmissionTypeIcons) {
        Set<? extends OrionPartyUIModel> set = notEligibleGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionPartyUIModel orionPartyUIModel = (OrionPartyUIModel) obj;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), MAPartyMemberDelegateAdapter.MAToggledState.Hidden.INSTANCE, MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.notEligibleAccessibilityHelper.createAccessibilityMessage(orionPartyUIModel.getDisplayedText(), orionPartyUIModel.getEligibilityState(), i2, notEligibleGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getPartySelectionBottomHorizDivider() {
        return this.screenConfig.getUsesAdmissionTypeIcons() ? getHorizontalLineWithTopMargin() : getHorizontalLine();
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAll(boolean isSelected) {
        return new MASelectAllDelegateAdapter.MASelectAllViewType(isSelected, new TextWithAccessibility(this.screenContent.getSelectAllCta().getText(), this.eligibleAccessibilityHelper.getSelectAllMessage(this.screenContent.getSelectAllCta(), isSelected)), Integer.valueOf(R.color.orion_select_all_text_color), (Integer) null, 8, (DefaultConstructorMarker) null);
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getSelectedGuestViewTypes(Set<? extends OrionPartyUIModel> selectedGuests, boolean usesAdmissionTypeIcons) {
        Set<? extends OrionPartyUIModel> set = selectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionPartyUIModel orionPartyUIModel = (OrionPartyUIModel) obj;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleAccessibilityHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), true, orionPartyUIModel.getDisplayedText(), i2, selectedGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyNotEligibleGuestsSectionTitle() {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.screenContent.getIneligibleGuestSectionTitle(), 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, this.paddingFactory.getDefaultPadding(), (MAAccessibleViewType) null, 766, (Object) null);
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickySelectedGuestsSectionTitle(int selectedGuestsCount) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.textReplacementHelper.getSelectedGuestsSectionTitle(this.screenContent.getSelectedPartySectionTitle(), selectedGuestsCount, this.eligibleAccessibilityHelper), 0, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 894, (Object) null);
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyUnSelectedGuestsSectionTitle(int selectedGuestsCount) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, selectedGuestsCount > 0 ? this.screenContent.getUnselectedPartySectionTitle() : getNoSelectedGuests(), 0, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_not_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 894, (Object) null);
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getUnSelectedGuestViewTypes(Set<? extends OrionPartyUIModel> unSelectedGuests, boolean usesAdmissionTypeIcons) {
        Set<? extends OrionPartyUIModel> set = unSelectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionPartyUIModel orionPartyUIModel = (OrionPartyUIModel) obj;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleAccessibilityHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), false, orionPartyUIModel.getDisplayedText(), i2, unSelectedGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory
    @NotNull
    public List<MADiffUtilAdapterItem> create(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull OrionPartyGuestListProvider guestListProvider) {
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        Intrinsics.checkNotNullParameter(guestListProvider, "guestListProvider");
        if (guestListProvider instanceof OrionPartyGuestListProvider.DefaultPartyGuestListProvider) {
            OrionPartyGuestListProvider.DefaultPartyGuestListProvider defaultPartyGuestListProvider = (OrionPartyGuestListProvider.DefaultPartyGuestListProvider) guestListProvider;
            return getItems(productFlow, defaultPartyGuestListProvider.getSelectedGuests(), defaultPartyGuestListProvider.getUnSelectedGuests(), defaultPartyGuestListProvider.getNotEligibleGuests());
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Guest List Provider is Not a DefaultPartyGuestListProvider"));
        return CollectionsKt.emptyList();
    }
}
