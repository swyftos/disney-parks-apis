package com.disney.wdpro.mmdp.data.model.common;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/common/MmdpPeptasiaFontHolder;", "", "peptasiaText", "", "drawableSizeInSP", "", "colorResId", "<init>", "(Ljava/lang/String;II)V", "getPeptasiaText", "()Ljava/lang/String;", "getDrawableSizeInSP", "()I", "getColorResId", "component1", "component2", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpPeptasiaFontHolder {
    private final int colorResId;
    private final int drawableSizeInSP;

    @NotNull
    private final String peptasiaText;

    public MmdpPeptasiaFontHolder(@NotNull String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "peptasiaText");
        this.peptasiaText = str;
        this.drawableSizeInSP = i;
        this.colorResId = i2;
    }

    public static /* synthetic */ MmdpPeptasiaFontHolder copy$default(MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mmdpPeptasiaFontHolder.peptasiaText;
        }
        if ((i3 & 2) != 0) {
            i = mmdpPeptasiaFontHolder.drawableSizeInSP;
        }
        if ((i3 & 4) != 0) {
            i2 = mmdpPeptasiaFontHolder.colorResId;
        }
        return mmdpPeptasiaFontHolder.copy(str, i, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeptasiaText() {
        return this.peptasiaText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDrawableSizeInSP() {
        return this.drawableSizeInSP;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getColorResId() {
        return this.colorResId;
    }

    @NotNull
    public final MmdpPeptasiaFontHolder copy(@NotNull String peptasiaText, int drawableSizeInSP, int colorResId) {
        Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
        return new MmdpPeptasiaFontHolder(peptasiaText, drawableSizeInSP, colorResId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpPeptasiaFontHolder)) {
            return false;
        }
        MmdpPeptasiaFontHolder mmdpPeptasiaFontHolder = (MmdpPeptasiaFontHolder) other;
        return Intrinsics.areEqual(this.peptasiaText, mmdpPeptasiaFontHolder.peptasiaText) && this.drawableSizeInSP == mmdpPeptasiaFontHolder.drawableSizeInSP && this.colorResId == mmdpPeptasiaFontHolder.colorResId;
    }

    public final int getColorResId() {
        return this.colorResId;
    }

    public final int getDrawableSizeInSP() {
        return this.drawableSizeInSP;
    }

    @NotNull
    public final String getPeptasiaText() {
        return this.peptasiaText;
    }

    public int hashCode() {
        return (((this.peptasiaText.hashCode() * 31) + Integer.hashCode(this.drawableSizeInSP)) * 31) + Integer.hashCode(this.colorResId);
    }

    @NotNull
    public String toString() {
        return "MmdpPeptasiaFontHolder(peptasiaText=" + this.peptasiaText + ", drawableSizeInSP=" + this.drawableSizeInSP + ", colorResId=" + this.colorResId + ")";
    }
}
