package com.disney.wdpro.ma.orion.compose.ui.genieintro.preview;

import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateMenuModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroDateSelectionSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroMenuItemInfoModel;
import com.disney.wdpro.ma.orion.compose.ui.genieintro.preview.MAGenieIntroDateSelectionSectionDataProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/preview/MAGenieIntroDateSelectionSectionDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAGenieIntroDateSelectionSectionDataProvider implements a<MAGenieIntroDateSelectionSectionModel> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_values_$lambda$0(MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel) {
        Intrinsics.checkNotNullParameter(mAGenieIntroMenuItemInfoModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_values_$lambda$1(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "it");
        return Unit.INSTANCE;
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAGenieIntroDateSelectionSectionModel> getValues() {
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Select a Date", (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Today, Feb 6", (String) null, 2, (DefaultConstructorMarker) null);
        int year = LocalDateTime.now().getYear();
        Month month = Month.FEBRUARY;
        LocalDate localDateOf = LocalDate.of(year, month, 6);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        MAGenieIntroMenuItemInfoModel mAGenieIntroMenuItemInfoModel = new MAGenieIntroMenuItemInfoModel(textWithAccessibility2, localDateOf, true);
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility("Tomorrow, Feb 7", (String) null, 2, (DefaultConstructorMarker) null);
        LocalDate localDateOf2 = LocalDate.of(LocalDateTime.now().getYear(), month, 7);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        return SequencesKt.sequenceOf(new MAGenieIntroDateSelectionSectionModel(textWithAccessibility, new MAGenieIntroDateMenuModel(CollectionsKt.listOf(new MAGenieIntroMenuItemInfoModel[]{mAGenieIntroMenuItemInfoModel, new MAGenieIntroMenuItemInfoModel(textWithAccessibility3, localDateOf2, true)}), "Date", new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue316", 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_cool_gray_600), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null, 8, null), new Function1() { // from class: uz.a
            public final Object invoke(Object obj) {
                return MAGenieIntroDateSelectionSectionDataProvider._get_values_$lambda$0((MAGenieIntroMenuItemInfoModel) obj);
            }
        }, new TextWithAccessibility("Confirm Date", (String) null, 2, (DefaultConstructorMarker) null), new Function1() { // from class: uz.b
            public final Object invoke(Object obj) {
                return MAGenieIntroDateSelectionSectionDataProvider._get_values_$lambda$1((LocalDate) obj);
            }
        }, null, new TextWithAccessibility("Prices may vary based on date and product", (String) null, 2, (DefaultConstructorMarker) null), 32, null));
    }
}
