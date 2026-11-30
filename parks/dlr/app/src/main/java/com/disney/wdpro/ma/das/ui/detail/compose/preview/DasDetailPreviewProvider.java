package com.disney.wdpro.ma.das.ui.detail.compose.preview;

import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailUiState;
import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/preview/DasDetailPreviewProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDetailPreviewProvider implements a<DasDetailUiState> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<DasDetailUiState> values;

    public DasDetailPreviewProvider() {
        DasDetailItem.Header header = new DasDetailItem.Header(new TextWithAccessibility("Mickey and the Wondrous Book", (String) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.empty(), new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://example.com/mickey.png", (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null, new TextWithAccessibility("Fantasyland", (String) null, 2, (DefaultConstructorMarker) null), 8, null);
        DasDetailItem.LabelValue labelValue = new DasDetailItem.LabelValue("Redeem between:", "2:00 PM - 3:00 PM", null, false, 12, null);
        DasDetailItem.LabelValue labelValue2 = new DasDetailItem.LabelValue("Showtime:", "7:30 PM", null, false, 12, null);
        DasDetailItem.LabelValue labelValue3 = new DasDetailItem.LabelValue("Valid on:", "Today", null, false, 12, null);
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Get Directions", (String) null, 2, (DefaultConstructorMarker) null);
        DasDefaultPeptasiaAssetTypes dasDefaultPeptasiaAssetTypes = DasDefaultPeptasiaAssetTypes.INSTANCE;
        DasDetailItem.ActionButtons actionButtons = new DasDetailItem.ActionButtons(textWithAccessibility, "hkdl://finder/findonmap?facilityId=attBigGrizzlyMountainRunawayMineCars;entityType=Attraction;destination=hkdl", dasDefaultPeptasiaAssetTypes.getMapsIcon(), new TextWithAccessibility("Cancel", (String) null, 2, (DefaultConstructorMarker) null), dasDefaultPeptasiaAssetTypes.getCancelReturnTimeIcon());
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Your DAS Party (2)", "Your DAS Party, 2 in Party");
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://example.com/todd.png", (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        DasGuestModel.AdmissionType admissionType = DasGuestModel.AdmissionType.TICKET;
        this.values = SequencesKt.sequenceOf(new DasDetailUiState[]{DasDetailUiState.Loading.INSTANCE, new DasDetailUiState.Content(CollectionsKt.listOf(new DasDetailItem[]{header, labelValue, labelValue2, labelValue3, actionButtons, new DasDetailItem.PartyList(textWithAccessibility2, CollectionsKt.listOf(new DasDetailItem.PartyList.PartyGuest[]{new DasDetailItem.PartyList.PartyGuest("guest-1", "Todd Smith (Me)", mAImageAsset, admissionType), new DasDetailItem.PartyList.PartyGuest("guest-2", "Christopher Buruchian", dasDefaultPeptasiaAssetTypes.getPlaceHolder(), admissionType)})), new DasDetailItem.LabelValue("Thrill Type", "Thrill Rides", DasDetailItem.LabelValue.ValueStyle.COMPACT, true), new DasDetailItem.LabelValue("Guests Must Be", "40 \" (102 cm)", null, false, 12, null), new DasDetailItem.LabelValue("Ages", "Must be 7+ to ride alone", null, false, 12, null), new DasDetailItem.AccessibilityDropdown("Accessibility & Other Information", CollectionsKt.listOf(new String[]{"Wheelchair accessible", "Service animals welcome"}), "expanded", "collapsed"), new DasDetailItem.Summary("Blast into space aboard a high-speed indoor coaster through the darkness of a galaxy far from Hong Kong Disneyland.")}), "Location Details"), new DasDetailUiState.Content(CollectionsKt.listOf(new DasDetailItem.Header(new TextWithAccessibility("Iron Man Experience", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Disability Access Service", (String) null, 2, (DefaultConstructorMarker) null), dasDefaultPeptasiaAssetTypes.getPlaceHolder(), null, null, 16, null)), "Location Details"), new DasDetailUiState.Error(new DasErrors.General(true, null, 2, null), null, 2, null)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<DasDetailUiState> getValues() {
        return this.values;
    }
}
