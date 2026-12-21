package com.disney.wdpro.profile_ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MEPConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/MEPConfig;", "", "", "mepHeaderText", "mepCtaText", "mepLoaderText", "mepEmptySectionText", "mepErrorMessage", "accessibilityHeaderText", "<init>", "(IIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMepHeaderText", "getMepCtaText", "getMepLoaderText", "getMepEmptySectionText", "getMepErrorMessage", "getAccessibilityHeaderText", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MEPConfig)) {
            return false;
        }
        MEPConfig mEPConfig = (MEPConfig) other;
        return this.mepHeaderText == mEPConfig.mepHeaderText && this.mepCtaText == mEPConfig.mepCtaText && this.mepLoaderText == mEPConfig.mepLoaderText && this.mepEmptySectionText == mEPConfig.mepEmptySectionText && this.mepErrorMessage == mEPConfig.mepErrorMessage && this.accessibilityHeaderText == mEPConfig.accessibilityHeaderText;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.mepHeaderText) * 31) + Integer.hashCode(this.mepCtaText)) * 31) + Integer.hashCode(this.mepLoaderText)) * 31) + Integer.hashCode(this.mepEmptySectionText)) * 31) + Integer.hashCode(this.mepErrorMessage)) * 31) + Integer.hashCode(this.accessibilityHeaderText);
    }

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

    public final int getMepHeaderText() {
        return this.mepHeaderText;
    }

    public final int getMepLoaderText() {
        return this.mepLoaderText;
    }

    public final int getMepEmptySectionText() {
        return this.mepEmptySectionText;
    }

    public final int getMepErrorMessage() {
        return this.mepErrorMessage;
    }

    public final int getAccessibilityHeaderText() {
        return this.accessibilityHeaderText;
    }
}
