package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010\u001eJO\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u000203H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010=J+\u0010B\u001a\b\u0012\u0004\u0012\u00020A0(2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010@\u001a\u00020,H\u0002¢\u0006\u0004\bB\u0010CJ+\u0010D\u001a\b\u0012\u0004\u0012\u00020A0(2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010@\u001a\u00020,H\u0002¢\u0006\u0004\bD\u0010CJ+\u0010E\u001a\b\u0012\u0004\u0012\u00020A0(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010@\u001a\u00020,H\u0002¢\u0006\u0004\bE\u0010CJ+\u0010H\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010T¨\u0006U"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactory;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "notEligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "configProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "screenContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "name", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "getProductNameViewType", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "message", "getProductDisclaimerViewType", "experienceName", "description", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "selectedGuests", "unSelectedGuests", "notEligibleGuests", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getItems", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)Ljava/util/List;", "", "isSelected", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getSelectAll", "(Z)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "", "selectedGuestsCount", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickySelectedGuestsSectionTitle", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickyUnSelectedGuestsSectionTitle", "getNoSelectedGuests", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStickyNotEligibleGuestsSectionTitle", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLineWithTopMargin", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLine", "getPartySelectionBottomHorizDivider", "usesAdmissionTypeIcons", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getSelectedGuestViewTypes", "(Ljava/util/Set;Z)Ljava/util/List;", "getUnSelectedGuestViewTypes", "getNotEligibleGuestViewTypes", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "guestListProvider", "create", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsChangePartyViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsChangePartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1573#2:323\n1604#2,4:324\n1573#2:328\n1604#2,4:329\n1573#2:333\n1604#2,4:334\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsChangePartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyViewTypeFactory\n*L\n242#1:323\n242#1:324,4\n270#1:328\n270#1:329,4\n299#1:333\n299#1:334,4\n*E\n"})
public final class OrionFlexModsChangePartyViewTypeFactory {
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
    private final OrionPartyAccessibilityNotEligibleGuestHelper notEligibleAccessibilityHelper;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final OrionFlexModsModifyPartyScreenContent screenContent;

    @NotNull
    private final MAStickyHeaderViewTypeFactory stickyHeaderFactory;

    @NotNull
    private final OrionPartyCommonTextReplacementHelper textReplacementHelper;

    public OrionFlexModsChangePartyViewTypeFactory(@NotNull MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, @NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull MAPaddingFactory mAPaddingFactory, @NotNull OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, @NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, @NotNull OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAStickyHeaderViewTypeFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        Intrinsics.checkNotNullParameter(orionPartyCommonTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "eligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityNotEligibleGuestHelper, "notEligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionGuestViewTypeConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(orionFlexModsModifyPartyScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.stickyHeaderFactory = mAStickyHeaderViewTypeFactory;
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
        this.paddingFactory = mAPaddingFactory;
        this.textReplacementHelper = orionPartyCommonTextReplacementHelper;
        this.accessibilityManager = mAAccessibilityManager;
        this.eligibleAccessibilityHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.notEligibleAccessibilityHelper = orionPartyAccessibilityNotEligibleGuestHelper;
        this.configProvider = orionGuestViewTypeConfigProvider;
        this.screenConfig = orionPartyScreenConfig;
        this.screenContent = orionFlexModsModifyPartyScreenContent;
        this.crashHelper = oVar;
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

    private final List<MADiffUtilAdapterItem> getItems(TextWithAccessibility experienceName, TextWithAccessibility description, Set<? extends OrionPartyUIModel> selectedGuests, Set<? extends OrionPartyUIModel> unSelectedGuests, Set<? extends OrionPartyUIModel> notEligibleGuests) {
        ArrayList arrayList = new ArrayList();
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productNameViewType = getProductNameViewType(experienceName);
        if (productNameViewType != null) {
            arrayList.add(productNameViewType);
        }
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productDisclaimerViewType = getProductDisclaimerViewType(description);
        if (productDisclaimerViewType != null) {
            arrayList.add(productDisclaimerViewType);
        }
        arrayList.add(getHorizontalLine());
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
            if (!unSelectedGuests.isEmpty()) {
                arrayList.add(getPartySelectionBottomHorizDivider());
            }
        }
        if (!unSelectedGuests.isEmpty()) {
            MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickyUnSelectedGuestsSectionTitle = getStickyUnSelectedGuestsSectionTitle(selectedGuests.size());
            List<MAPartyMemberDelegateAdapter.Model> unSelectedGuestViewTypes = getUnSelectedGuestViewTypes(unSelectedGuests, this.screenConfig.getUsesAdmissionTypeIcons());
            arrayList.add(stickyUnSelectedGuestsSectionTitle);
            arrayList.addAll(unSelectedGuestViewTypes);
        }
        if (!notEligibleGuests.isEmpty()) {
            MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickyNotEligibleGuestsSectionTitle = getStickyNotEligibleGuestsSectionTitle();
            List<MAPartyMemberDelegateAdapter.Model> notEligibleGuestViewTypes = getNotEligibleGuestViewTypes(notEligibleGuests, this.screenConfig.getUsesAdmissionTypeIcons());
            arrayList.add(stickyNotEligibleGuestsSectionTitle);
            arrayList.addAll(notEligibleGuestViewTypes);
        }
        return arrayList;
    }

    private final TextWithAccessibility getNoSelectedGuests() {
        return this.screenContent.getUnselectedPartySectionTitle();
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
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), MAPartyMemberDelegateAdapter.MAToggledState.Hidden.INSTANCE, MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), MATextStyleConfig.copy$default(this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.notEligibleAccessibilityHelper.createAccessibilityMessage(orionPartyUIModel.getDisplayedText(), orionPartyUIModel.getEligibilityState(), i2, notEligibleGuests.size()))), (TextWithAccessibility) null, Integer.valueOf(R.style.OrionFlexModsModifyPartyMemberNameTextStyle), (MATextStyleConfig.PaddingConfig) null, 5, (Object) null), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getPartySelectionBottomHorizDivider() {
        return this.screenConfig.getUsesAdmissionTypeIcons() ? getHorizontalLineWithTopMargin() : getHorizontalLine();
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getProductDisclaimerViewType(TextWithAccessibility message) {
        if (message.getText().length() <= 0) {
            return null;
        }
        MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory = this.displayMessageFactory;
        int i = R.style.TWDCFont_Light_B3_Hyperion900;
        int i2 = R.dimen.margin_normal;
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(mADisplayMessageViewTypeFactory, message, 14.0f, i, new ViewMargins(i2, R.dimen.no_margin, i2, R.dimen.margin_large), 0, 16, (Object) null);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getProductNameViewType(TextWithAccessibility name) {
        if (name.getText().length() <= 0) {
            return null;
        }
        String text = name.getText();
        Float fValueOf = Float.valueOf(16.0f);
        int i = R.style.TWDCFont_Heavy_B1_Hyperion900;
        int i2 = R.dimen.margin_normal;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fValueOf, i, 2, new ViewMargins(i2, R.dimen.margin_large, i2, R.dimen.margin_5), MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, name.getText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE);
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAll(boolean isSelected) {
        return new MASelectAllDelegateAdapter.MASelectAllViewType(isSelected, new TextWithAccessibility(this.screenContent.getSelectAllCta().getText(), this.eligibleAccessibilityHelper.getSelectAllMessage(this.screenContent.getSelectAllCta(), isSelected)), (Integer) null, Integer.valueOf(R.style.OrionFlexModsModifyPartySelectAllTextStyle), 4, (DefaultConstructorMarker) null);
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
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), MATextStyleConfig.copy$default(this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleAccessibilityHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), true, orionPartyUIModel.getDisplayedText(), i2, selectedGuests.size()))), (TextWithAccessibility) null, Integer.valueOf(R.style.OrionFlexModsModifyPartyMemberNameTextStyle), (MATextStyleConfig.PaddingConfig) null, 5, (Object) null), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyNotEligibleGuestsSectionTitle() {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.screenContent.getIneligibleGuestSectionTitle(), R.style.OrionFlexModsModifyPartyStickyHeaderStyle, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, this.paddingFactory.getDefaultPadding(), (MAAccessibleViewType) null, 764, (Object) null);
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickySelectedGuestsSectionTitle(int selectedGuestsCount) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.textReplacementHelper.getSelectedGuestsSectionTitle(this.screenContent.getSelectedPartySectionTitle(), selectedGuestsCount, this.eligibleAccessibilityHelper), R.style.OrionFlexModsModifyPartyStickyHeaderStyle, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 892, (Object) null);
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyUnSelectedGuestsSectionTitle(int selectedGuestsCount) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, selectedGuestsCount > 0 ? this.screenContent.getUnselectedPartySectionTitle() : getNoSelectedGuests(), R.style.OrionFlexModsModifyPartyStickyHeaderStyle, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_not_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 892, (Object) null);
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
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), MATextStyleConfig.copy$default(this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleAccessibilityHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), false, orionPartyUIModel.getDisplayedText(), i2, unSelectedGuests.size()))), (TextWithAccessibility) null, Integer.valueOf(R.style.OrionFlexModsModifyPartyMemberNameTextStyle), (MATextStyleConfig.PaddingConfig) null, 5, (Object) null), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> create(@NotNull TextWithAccessibility experienceName, @NotNull TextWithAccessibility description, @NotNull OrionPartyGuestListProvider guestListProvider) {
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(guestListProvider, "guestListProvider");
        if (guestListProvider instanceof OrionPartyGuestListProvider.DefaultPartyGuestListProvider) {
            OrionPartyGuestListProvider.DefaultPartyGuestListProvider defaultPartyGuestListProvider = (OrionPartyGuestListProvider.DefaultPartyGuestListProvider) guestListProvider;
            return getItems(experienceName, description, defaultPartyGuestListProvider.getSelectedGuests(), defaultPartyGuestListProvider.getUnSelectedGuests(), defaultPartyGuestListProvider.getNotEligibleGuests());
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Guest List Provider is Not a DefaultPartyGuestListProvider"));
        return CollectionsKt.emptyList();
    }
}
