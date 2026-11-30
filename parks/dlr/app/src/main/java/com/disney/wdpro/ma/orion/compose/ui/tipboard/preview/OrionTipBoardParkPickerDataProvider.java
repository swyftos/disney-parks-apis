package com.disney.wdpro.ma.orion.compose.ui.tipboard.preview;

import android.R;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/preview/OrionTipBoardParkPickerDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardParkPickerDataProvider implements a<OrionTipBoardParkPickerModel> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<OrionTipBoardParkPickerModel> values = SequencesKt.sequenceOf(new OrionTipBoardParkPickerModel(null, R.color.white, new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(com.disney.wdpro.ma.orion.compose.ui.R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Magic Kingdom Park", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Today, April 24", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Change Park", (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: p00.h
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    }, new Function0() { // from class: p00.i
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    }));

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionTipBoardParkPickerModel> getValues() {
        return this.values;
    }
}
