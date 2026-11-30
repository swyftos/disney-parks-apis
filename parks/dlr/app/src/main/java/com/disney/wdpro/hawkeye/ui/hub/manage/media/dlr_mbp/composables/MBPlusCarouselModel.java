package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gw.MagicBandPlusImageModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.b1, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0019RG\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/b1;", "", "", "defaultPosition", "Lkotlin/Function2;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "currentPosition", "totalItems", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bandCount", "", "Lgw/j;", "mbpImageModels", "Lwq/e;", "linkMore", "Lkotlin/Function0;", "", "linkMoreListener", "<init>", "(ILkotlin/jvm/functions/Function2;Ljava/util/List;Lwq/e;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lwq/e;", "getLinkMore", "()Lwq/e;", "Lkotlin/jvm/functions/Function0;", "getLinkMoreListener", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MBPlusCarouselModel {
    public static final int $stable = 8;

    @NotNull
    private final Function2<Integer, Integer, TextWithAccessibility> bandCount;
    private final int defaultPosition;

    @Nullable
    private final wq.e linkMore;

    @Nullable
    private final Function0<Unit> linkMoreListener;

    @NotNull
    private final List<MagicBandPlusImageModel> mbpImageModels;

    /* JADX WARN: Multi-variable type inference failed */
    public MBPlusCarouselModel(int i, @NotNull Function2<? super Integer, ? super Integer, TextWithAccessibility> function2, @NotNull List<MagicBandPlusImageModel> list, @Nullable wq.e eVar, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function2, "bandCount");
        Intrinsics.checkNotNullParameter(list, "mbpImageModels");
        this.defaultPosition = i;
        this.bandCount = function2;
        this.mbpImageModels = list;
        this.linkMore = eVar;
        this.linkMoreListener = function0;
    }

    @NotNull
    public final Function2<Integer, Integer, TextWithAccessibility> a() {
        return this.bandCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDefaultPosition() {
        return this.defaultPosition;
    }

    @NotNull
    public final List<MagicBandPlusImageModel> c() {
        return this.mbpImageModels;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MBPlusCarouselModel)) {
            return false;
        }
        MBPlusCarouselModel mBPlusCarouselModel = (MBPlusCarouselModel) other;
        return this.defaultPosition == mBPlusCarouselModel.defaultPosition && Intrinsics.areEqual(this.bandCount, mBPlusCarouselModel.bandCount) && Intrinsics.areEqual(this.mbpImageModels, mBPlusCarouselModel.mbpImageModels) && Intrinsics.areEqual(this.linkMore, mBPlusCarouselModel.linkMore) && Intrinsics.areEqual(this.linkMoreListener, mBPlusCarouselModel.linkMoreListener);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.defaultPosition) * 31) + this.bandCount.hashCode()) * 31) + this.mbpImageModels.hashCode()) * 31;
        wq.e eVar = this.linkMore;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Function0<Unit> function0 = this.linkMoreListener;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MBPlusCarouselModel(defaultPosition=" + this.defaultPosition + ", bandCount=" + this.bandCount + ", mbpImageModels=" + this.mbpImageModels + ", linkMore=" + this.linkMore + ", linkMoreListener=" + this.linkMoreListener + ")";
    }

    public /* synthetic */ MBPlusCarouselModel(int i, Function2 function2, List list, wq.e eVar, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, function2, list, (i2 & 8) != 0 ? null : eVar, (i2 & 16) != 0 ? null : function0);
    }
}
