package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tw.MagicBandPlusImageModel;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.c1, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/c1;", "", "", "currentPage", "totalPages", "Ltw/j;", MMEConstants.ML_MODEL, "<init>", "(IILtw/j;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "a", "getTotalPages", "Ltw/j;", "getModel", "()Ltw/j;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MBPlusCarouselPageChangeModel {
    public static final int $stable = 8;
    private final int currentPage;

    @NotNull
    private final MagicBandPlusImageModel model;
    private final int totalPages;

    public MBPlusCarouselPageChangeModel(int i, int i2, @NotNull MagicBandPlusImageModel magicBandPlusImageModel) {
        Intrinsics.checkNotNullParameter(magicBandPlusImageModel, MMEConstants.ML_MODEL);
        this.currentPage = i;
        this.totalPages = i2;
        this.model = magicBandPlusImageModel;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MBPlusCarouselPageChangeModel)) {
            return false;
        }
        MBPlusCarouselPageChangeModel mBPlusCarouselPageChangeModel = (MBPlusCarouselPageChangeModel) other;
        return this.currentPage == mBPlusCarouselPageChangeModel.currentPage && this.totalPages == mBPlusCarouselPageChangeModel.totalPages && Intrinsics.areEqual(this.model, mBPlusCarouselPageChangeModel.model);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.currentPage) * 31) + Integer.hashCode(this.totalPages)) * 31) + this.model.hashCode();
    }

    @NotNull
    public String toString() {
        return "MBPlusCarouselPageChangeModel(currentPage=" + this.currentPage + ", totalPages=" + this.totalPages + ", model=" + this.model + ")";
    }
}
