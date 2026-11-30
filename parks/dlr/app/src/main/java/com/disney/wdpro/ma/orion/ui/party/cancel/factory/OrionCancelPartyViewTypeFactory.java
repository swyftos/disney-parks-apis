package com.disney.wdpro.ma.orion.ui.party.cancel.factory;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel.OrionCancelPartyScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestListProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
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
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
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
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010$J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000203H\u0002¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u000203H\u0002¢\u0006\u0004\b7\u00105J+\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u001c2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u00108\u001a\u00020'H\u0002¢\u0006\u0004\b:\u0010;J+\u0010<\u001a\b\u0012\u0004\u0012\u0002090\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u00108\u001a\u00020'H\u0002¢\u0006\u0004\b<\u0010;J%\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010FR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010HR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010I¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/factory/OrionCancelPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "configProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "screenContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "selectedGuests", "unSelectedGuests", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getItems", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Ljava/util/Set;Ljava/util/Set;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "name", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "getProductNameViewType", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "message", "getProductDisclaimerViewType", "", "isSelected", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getSelectAll", "(Z)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "", "selectedGuestsCount", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickySelectedGuestsSectionTitle", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getStickyUnSelectedGuestsSectionTitle", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLineWithTopMargin", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLine", "getPartySelectionBottomHorizDivider", "usesAdmissionTypeIcons", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getSelectedGuestViewTypes", "(Ljava/util/Set;Z)Ljava/util/List;", "getUnSelectedGuestViewTypes", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;", "guestListProvider", "create", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestListProvider;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCancelPartyViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/factory/OrionCancelPartyViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1573#2:256\n1604#2,4:257\n1573#2:261\n1604#2,4:262\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/factory/OrionCancelPartyViewTypeFactory\n*L\n205#1:256\n205#1:257,4\n232#1:261\n232#1:262,4\n*E\n"})
public final class OrionCancelPartyViewTypeFactory implements OrionPartyViewTypeFactory {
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
    private final OrionPartyAccessibilityEligibleGuestHelper eligibleGuestHelper;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final OrionCancelPartyScreenContent screenContent;

    @NotNull
    private final MAStickyHeaderViewTypeFactory stickyHeaderFactory;

    @NotNull
    private final OrionPartyCommonTextReplacementHelper textReplacementHelper;

    public OrionCancelPartyViewTypeFactory(@NotNull MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, @NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, @NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionCancelPartyScreenContent orionCancelPartyScreenContent, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAStickyHeaderViewTypeFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(orionGuestViewTypeConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(orionPartyCommonTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "eligibleGuestHelper");
        Intrinsics.checkNotNullParameter(orionCancelPartyScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.stickyHeaderFactory = mAStickyHeaderViewTypeFactory;
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
        this.configProvider = orionGuestViewTypeConfigProvider;
        this.screenConfig = orionPartyScreenConfig;
        this.textReplacementHelper = orionPartyCommonTextReplacementHelper;
        this.accessibilityManager = mAAccessibilityManager;
        this.eligibleGuestHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.screenContent = orionCancelPartyScreenContent;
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

    private final List<MADiffUtilAdapterItem> getItems(OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, Set<? extends OrionPartyUIModel> selectedGuests, Set<? extends OrionPartyUIModel> unSelectedGuests) {
        ArrayList arrayList = new ArrayList();
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productNameViewType = getProductNameViewType(productFlow.toProductName());
        if (productNameViewType != null) {
            arrayList.add(productNameViewType);
        }
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productDisclaimerViewType = getProductDisclaimerViewType(this.screenContent.getProductCancellationCallOut());
        if (productDisclaimerViewType != null) {
            arrayList.add(productDisclaimerViewType);
        }
        arrayList.add(getHorizontalLine());
        Set<? extends OrionPartyUIModel> set = selectedGuests;
        if (!set.isEmpty() || !unSelectedGuests.isEmpty()) {
            arrayList.add(getSelectAll(unSelectedGuests.isEmpty() && !set.isEmpty()));
        }
        arrayList.add(getHorizontalLine());
        if (!set.isEmpty()) {
            MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickySelectedGuestsSectionTitle = getStickySelectedGuestsSectionTitle(selectedGuests.size());
            List<MAPartyMemberDelegateAdapter.Model> selectedGuestViewTypes = getSelectedGuestViewTypes(selectedGuests, this.screenConfig.getUsesAdmissionTypeIcons());
            arrayList.add(stickySelectedGuestsSectionTitle);
            arrayList.addAll(selectedGuestViewTypes);
            arrayList.add(getPartySelectionBottomHorizDivider());
        }
        if (!unSelectedGuests.isEmpty()) {
            MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType stickyUnSelectedGuestsSectionTitle = getStickyUnSelectedGuestsSectionTitle();
            List<MAPartyMemberDelegateAdapter.Model> unSelectedGuestViewTypes = getUnSelectedGuestViewTypes(unSelectedGuests, this.screenConfig.getUsesAdmissionTypeIcons());
            arrayList.add(stickyUnSelectedGuestsSectionTitle);
            arrayList.addAll(unSelectedGuestViewTypes);
            arrayList.add(getPartySelectionBottomHorizDivider());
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
        int i = R.style.OrionProductDisclaimer;
        int i2 = R.dimen.margin_normal;
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(mADisplayMessageViewTypeFactory, message, 12.0f, i, new ViewMargins(i2, R.dimen.margin_xsmall, i2, i2), 0, 16, (Object) null);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getProductNameViewType(TextWithAccessibility name) {
        if (name.getText().length() > 0) {
            return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(name.getText(), Float.valueOf(18.0f), R.style.TWDCFont_Heavy_B1_D, 2, (ViewMargins) null, MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, name.getText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE);
        }
        return null;
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAll(boolean isSelected) {
        return new MASelectAllDelegateAdapter.MASelectAllViewType(isSelected, new TextWithAccessibility(this.screenContent.getSelectAllCta().getText(), this.eligibleGuestHelper.getSelectAllMessage(this.screenContent.getSelectAllCta(), isSelected)), Integer.valueOf(R.color.orion_select_all_text_color), (Integer) null, 8, (DefaultConstructorMarker) null);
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
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleGuestHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), true, orionPartyUIModel.getDisplayedText(), i2, selectedGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickySelectedGuestsSectionTitle(int selectedGuestsCount) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.textReplacementHelper.getSelectedGuestsSectionTitle(this.screenContent.getSelectedPartySectionTitle(), selectedGuestsCount, this.eligibleGuestHelper), 0, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 894, (Object) null);
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getStickyUnSelectedGuestsSectionTitle() {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, this.screenContent.getUnSelectedPartySectionTitle(), 0, false, false, 0, (Drawable) null, (MACtaConfig) null, R.id.orion_accessibility_not_selected_title_id, (MAPadding) null, (MAAccessibleViewType) null, 894, (Object) null);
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
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(orionPartyUIModel.isSelected()), MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), this.screenConfig.getUsesAdmissionTypeIcons(), new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.eligibleGuestHelper.getGuestFocusedMessage(this.screenContent.getSelectGuestActionAccessibility(), false, orionPartyUIModel.getDisplayedText(), i2, unSelectedGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactory
    @NotNull
    public List<MADiffUtilAdapterItem> create(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull OrionPartyGuestListProvider guestListProvider) {
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        Intrinsics.checkNotNullParameter(guestListProvider, "guestListProvider");
        if (guestListProvider instanceof OrionPartyGuestListProvider.CancelPartyGuestListProvider) {
            OrionPartyGuestListProvider.CancelPartyGuestListProvider cancelPartyGuestListProvider = (OrionPartyGuestListProvider.CancelPartyGuestListProvider) guestListProvider;
            return getItems(productFlow, cancelPartyGuestListProvider.getSelectedGuests(), cancelPartyGuestListProvider.getUnSelectedGuests());
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Guest List Provider is Not a CancelPartyGuestListProvider"));
        return CollectionsKt.emptyList();
    }
}
