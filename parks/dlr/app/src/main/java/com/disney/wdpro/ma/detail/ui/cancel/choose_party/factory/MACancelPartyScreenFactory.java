package com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAGuestSelectWithOptionalMsgDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MACancelPartyScreenFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuestUiModel;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "stickyTitleFactory", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;)V", "", "isSelected", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getSelectAll", "(Z)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLine", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "", "selectedGuestsCount", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "getSelectedPartySectionTitle", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "getUnSelectedPartySectionTitle", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "", "selectedGuests", "", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;", "getSelectedGuestViewTypes", "(Ljava/util/Set;)Ljava/util/List;", "unSelectedGuests", "getUnSelectedGuestViewTypes", "Lcom/disney/wdpro/commons/adapter/g;", "create", "(Ljava/util/Set;Ljava/util/Set;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAChoosePartyScreenFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAChoosePartyScreenFactory.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MACancelPartyScreenFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1586#2:134\n1661#2,3:135\n1586#2:138\n1661#2,3:139\n*S KotlinDebug\n*F\n+ 1 MAChoosePartyScreenFactory.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MACancelPartyScreenFactory\n*L\n96#1:134\n96#1:135,3\n117#1:138\n117#1:139,3\n*E\n"})
public final class MACancelPartyScreenFactory implements MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> {

    @NotNull
    private final MAStickySectionTitleViewTypeFactory stickyTitleFactory;

    @Inject
    public MACancelPartyScreenFactory(@NotNull MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory) {
        Intrinsics.checkNotNullParameter(mAStickySectionTitleViewTypeFactory, "stickyTitleFactory");
        this.stickyTitleFactory = mAStickySectionTitleViewTypeFactory;
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLine() {
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.no_margin;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.ma_choose_party_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null);
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAll(boolean isSelected) {
        return new MASelectAllDelegateAdapter.MASelectAllViewType(isSelected, (TextWithAccessibility) null, Integer.valueOf(R.color.ma_select_all_text_color), (Integer) null, 10, (DefaultConstructorMarker) null);
    }

    private final List<MAGuestSelectWithOptionalMsgDelegateAdapter.Model> getSelectedGuestViewTypes(Set<MAEntitlementPartyGuestUiModel> selectedGuests) {
        Set<MAEntitlementPartyGuestUiModel> set = selectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel : set) {
            arrayList.add(new MAGuestSelectWithOptionalMsgDelegateAdapter.Model(mAEntitlementPartyGuestUiModel.getGuestId(), mAEntitlementPartyGuestUiModel.isSelected(), new MAImageConfig(new MAAssetType.MAImageAsset(mAEntitlementPartyGuestUiModel.getAvatar(), MAImageCropStrategy.CIRCULAR), R.dimen.ma_choose_party_avatar_size, 0, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility(mAEntitlementPartyGuestUiModel.getDisplayedText(), (String) null, 2, (DefaultConstructorMarker) null), R.style.b1d, (Integer) null, 4, (DefaultConstructorMarker) null), (MATextStyleConfig) null, false, new MAContainerConfig(new MAContainerConfig.Padding(DpPxHelperExtensionsKt.getDp(16), 0, DpPxHelperExtensionsKt.getDp(12), DpPxHelperExtensionsKt.getDp(16))), 48, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    private final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getSelectedPartySectionTitle(int selectedGuestsCount) {
        return MAStickySectionTitleViewTypeFactory.getStickySectionTitle$default(this.stickyTitleFactory, new TextWithAccessibility("Cancel for these Guests (" + selectedGuestsCount + ")", (String) null, 2, (DefaultConstructorMarker) null), 0.0f, 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 1022, (Object) null);
    }

    private final List<MAGuestSelectWithOptionalMsgDelegateAdapter.Model> getUnSelectedGuestViewTypes(Set<MAEntitlementPartyGuestUiModel> unSelectedGuests) {
        Set<MAEntitlementPartyGuestUiModel> set = unSelectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel : set) {
            arrayList.add(new MAGuestSelectWithOptionalMsgDelegateAdapter.Model(mAEntitlementPartyGuestUiModel.getGuestId(), mAEntitlementPartyGuestUiModel.isSelected(), new MAImageConfig(new MAAssetType.MAImageAsset(mAEntitlementPartyGuestUiModel.getAvatar(), MAImageCropStrategy.CIRCULAR), R.dimen.ma_choose_party_avatar_size, 0, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility(mAEntitlementPartyGuestUiModel.getDisplayedText(), (String) null, 2, (DefaultConstructorMarker) null), R.style.b1d, (Integer) null, 4, (DefaultConstructorMarker) null), (MATextStyleConfig) null, false, new MAContainerConfig(new MAContainerConfig.Padding(DpPxHelperExtensionsKt.getDp(16), 0, DpPxHelperExtensionsKt.getDp(12), DpPxHelperExtensionsKt.getDp(16))), 48, (DefaultConstructorMarker) null));
        }
        return arrayList;
    }

    private final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getUnSelectedPartySectionTitle() {
        return MAStickySectionTitleViewTypeFactory.getStickySectionTitle$default(this.stickyTitleFactory, new TextWithAccessibility("Keep these Guests' Selections", (String) null, 2, (DefaultConstructorMarker) null), 0.0f, 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 1022, (Object) null);
    }

    @Override // com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MAChoosePartyScreenFactory
    @NotNull
    public List<g> create(@NotNull Set<? extends MAEntitlementPartyGuestUiModel> selectedGuests, @NotNull Set<? extends MAEntitlementPartyGuestUiModel> unSelectedGuests) {
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(unSelectedGuests, "unSelectedGuests");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getSelectAll(unSelectedGuests.isEmpty() && !selectedGuests.isEmpty()));
        MAHorzLineDelegateAdapter.MAHorzLineViewType horizontalLine = getHorizontalLine();
        arrayList.add(horizontalLine);
        MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType selectedPartySectionTitle = getSelectedPartySectionTitle(selectedGuests.size());
        List<MAGuestSelectWithOptionalMsgDelegateAdapter.Model> selectedGuestViewTypes = getSelectedGuestViewTypes(selectedGuests);
        if (!selectedGuestViewTypes.isEmpty()) {
            arrayList.add(selectedPartySectionTitle);
            arrayList.addAll(selectedGuestViewTypes);
            arrayList.add(horizontalLine);
        }
        MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType unSelectedPartySectionTitle = getUnSelectedPartySectionTitle();
        List<MAGuestSelectWithOptionalMsgDelegateAdapter.Model> unSelectedGuestViewTypes = getUnSelectedGuestViewTypes(unSelectedGuests);
        if (!unSelectedGuestViewTypes.isEmpty()) {
            arrayList.add(unSelectedPartySectionTitle);
            arrayList.addAll(unSelectedGuestViewTypes);
            arrayList.add(horizontalLine);
        }
        return arrayList;
    }
}
