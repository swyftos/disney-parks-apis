package com.disney.wdpro.profile_ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/MEPConfig;", "", "mepHeaderText", "", "mepCtaText", "mepLoaderText", "mepEmptySectionText", "mepErrorMessage", "accessibilityHeaderText", "<init>", "(IIIIII)V", "getMepHeaderText", "()I", "getMepCtaText", "getMepLoaderText", "getMepEmptySectionText", "getMepErrorMessage", "getAccessibilityHeaderText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MEPConfig {
    private final int accessibilityHeaderText;
    private final int mepCtaText;
    private final int mepEmptySectionText;
    private final int mepErrorMessage;
    private final int mepHeaderText;
    private final int mepLoaderText;

    public MEPConfig() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ MEPConfig copy$default(MEPConfig mEPConfig, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = mEPConfig.mepHeaderText;
        }
        if ((i7 & 2) != 0) {
            i2 = mEPConfig.mepCtaText;
        }
        if ((i7 & 4) != 0) {
            i3 = mEPConfig.mepLoaderText;
        }
        if ((i7 & 8) != 0) {
            i4 = mEPConfig.mepEmptySectionText;
        }
        if ((i7 & 16) != 0) {
            i5 = mEPConfig.mepErrorMessage;
        }
        if ((i7 & 32) != 0) {
            i6 = mEPConfig.accessibilityHeaderText;
        }
        int i8 = i5;
        int i9 = i6;
        return mEPConfig.copy(i, i2, i3, i4, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMepHeaderText() {
        return this.mepHeaderText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMepCtaText() {
        return this.mepCtaText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMepLoaderText() {
        return this.mepLoaderText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMepEmptySectionText() {
        return this.mepEmptySectionText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMepErrorMessage() {
        return this.mepErrorMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAccessibilityHeaderText() {
        return this.accessibilityHeaderText;
    }

    @NotNull
    public final MEPConfig copy(int mepHeaderText, int mepCtaText, int mepLoaderText, int mepEmptySectionText, int mepErrorMessage, int accessibilityHeaderText) {
        return new MEPConfig(mepHeaderText, mepCtaText, mepLoaderText, mepEmptySectionText, mepErrorMessage, accessibilityHeaderText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MEPConfig)) {
            return false;
        }
        MEPConfig mEPConfig = (MEPConfig) other;
        return this.mepHeaderText == mEPConfig.mepHeaderText && this.mepCtaText == mEPConfig.mepCtaText && this.mepLoaderText == mEPConfig.mepLoaderText && this.mepEmptySectionText == mEPConfig.mepEmptySectionText && this.mepErrorMessage == mEPConfig.mepErrorMessage && this.accessibilityHeaderText == mEPConfig.accessibilityHeaderText;
    }

    public final int getAccessibilityHeaderText() {
        return this.accessibilityHeaderText;
    }

    public final int getMepCtaText() {
        return this.mepCtaText;
    }

    public final int getMepEmptySectionText() {
        return this.mepEmptySectionText;
    }

    public final int getMepErrorMessage() {
        return this.mepErrorMessage;
    }

    public final int getMepHeaderText() {
        return this.mepHeaderText;
    }

    public final int getMepLoaderText() {
        return this.mepLoaderText;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.mepHeaderText) * 31) + Integer.hashCode(this.mepCtaText)) * 31) + Integer.hashCode(this.mepLoaderText)) * 31) + Integer.hashCode(this.mepEmptySectionText)) * 31) + Integer.hashCode(this.mepErrorMessage)) * 31) + Integer.hashCode(this.accessibilityHeaderText);
    }

    @NotNull
    public String toString() {
        return "MEPConfig(mepHeaderText=" + this.mepHeaderText + ", mepCtaText=" + this.mepCtaText + ", mepLoaderText=" + this.mepLoaderText + ", mepEmptySectionText=" + this.mepEmptySectionText + ", mepErrorMessage=" + this.mepErrorMessage + ", accessibilityHeaderText=" + this.accessibilityHeaderText + ")";
    }

    public MEPConfig(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mepHeaderText = i;
        this.mepCtaText = i2;
        this.mepLoaderText = i3;
        this.mepEmptySectionText = i4;
        this.mepErrorMessage = i5;
        this.accessibilityHeaderText = i6;
    }

    public /* synthetic */ MEPConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }
}
