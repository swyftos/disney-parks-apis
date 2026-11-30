package com.disney.wdpro.ma.accessibility.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/model/MAAccessibilityData;", "", "text", "", "isChecked", "", "position", "", "totalCount", "setCustomPositionalText", "<init>", "(Ljava/lang/String;ZIIZ)V", "getText", "()Ljava/lang/String;", "()Z", "getPosition", "()I", "getTotalCount", "getSetCustomPositionalText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MAAccessibilityData {
    private final boolean isChecked;
    private final int position;
    private final boolean setCustomPositionalText;

    @NotNull
    private final String text;
    private final int totalCount;

    public MAAccessibilityData(@NotNull String str, boolean z, int i, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.isChecked = z;
        this.position = i;
        this.totalCount = i2;
        this.setCustomPositionalText = z2;
    }

    public static /* synthetic */ MAAccessibilityData copy$default(MAAccessibilityData mAAccessibilityData, String str, boolean z, int i, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mAAccessibilityData.text;
        }
        if ((i3 & 2) != 0) {
            z = mAAccessibilityData.isChecked;
        }
        if ((i3 & 4) != 0) {
            i = mAAccessibilityData.position;
        }
        if ((i3 & 8) != 0) {
            i2 = mAAccessibilityData.totalCount;
        }
        if ((i3 & 16) != 0) {
            z2 = mAAccessibilityData.setCustomPositionalText;
        }
        boolean z3 = z2;
        int i4 = i;
        return mAAccessibilityData.copy(str, z, i4, i2, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSetCustomPositionalText() {
        return this.setCustomPositionalText;
    }

    @NotNull
    public final MAAccessibilityData copy(@NotNull String text, boolean isChecked, int position, int totalCount, boolean setCustomPositionalText) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new MAAccessibilityData(text, isChecked, position, totalCount, setCustomPositionalText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAccessibilityData)) {
            return false;
        }
        MAAccessibilityData mAAccessibilityData = (MAAccessibilityData) other;
        return Intrinsics.areEqual(this.text, mAAccessibilityData.text) && this.isChecked == mAAccessibilityData.isChecked && this.position == mAAccessibilityData.position && this.totalCount == mAAccessibilityData.totalCount && this.setCustomPositionalText == mAAccessibilityData.setCustomPositionalText;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getSetCustomPositionalText() {
        return this.setCustomPositionalText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + Boolean.hashCode(this.isChecked)) * 31) + Integer.hashCode(this.position)) * 31) + Integer.hashCode(this.totalCount)) * 31) + Boolean.hashCode(this.setCustomPositionalText);
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    @NotNull
    public String toString() {
        return "MAAccessibilityData(text=" + this.text + ", isChecked=" + this.isChecked + ", position=" + this.position + ", totalCount=" + this.totalCount + ", setCustomPositionalText=" + this.setCustomPositionalText + ")";
    }
}
