package com.disney.commerce.hkdlcommercelib.view;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldValidationResult;", C4Constants.LogDomain.DEFAULT, "isValid", C4Constants.LogDomain.DEFAULT, "errorMessage", C4Constants.LogDomain.DEFAULT, "errorColor", C4Constants.LogDomain.DEFAULT, "validColor", "<init>", "(ZLjava/lang/CharSequence;II)V", "()Z", "getErrorMessage", "()Ljava/lang/CharSequence;", "getErrorColor", "()I", "getValidColor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HyperionTextFieldValidationResult {
    public static final int $stable = 8;
    private final int errorColor;
    private final CharSequence errorMessage;
    private final boolean isValid;
    private final int validColor;

    public HyperionTextFieldValidationResult(boolean z, CharSequence charSequence, int i, int i2) {
        this.isValid = z;
        this.errorMessage = charSequence;
        this.errorColor = i;
        this.validColor = i2;
    }

    public static /* synthetic */ HyperionTextFieldValidationResult copy$default(HyperionTextFieldValidationResult hyperionTextFieldValidationResult, boolean z, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = hyperionTextFieldValidationResult.isValid;
        }
        if ((i3 & 2) != 0) {
            charSequence = hyperionTextFieldValidationResult.errorMessage;
        }
        if ((i3 & 4) != 0) {
            i = hyperionTextFieldValidationResult.errorColor;
        }
        if ((i3 & 8) != 0) {
            i2 = hyperionTextFieldValidationResult.validColor;
        }
        return hyperionTextFieldValidationResult.copy(z, charSequence, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getErrorColor() {
        return this.errorColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getValidColor() {
        return this.validColor;
    }

    public final HyperionTextFieldValidationResult copy(boolean isValid, CharSequence errorMessage, int errorColor, int validColor) {
        return new HyperionTextFieldValidationResult(isValid, errorMessage, errorColor, validColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HyperionTextFieldValidationResult)) {
            return false;
        }
        HyperionTextFieldValidationResult hyperionTextFieldValidationResult = (HyperionTextFieldValidationResult) other;
        return this.isValid == hyperionTextFieldValidationResult.isValid && Intrinsics.areEqual(this.errorMessage, hyperionTextFieldValidationResult.errorMessage) && this.errorColor == hyperionTextFieldValidationResult.errorColor && this.validColor == hyperionTextFieldValidationResult.validColor;
    }

    public final int getErrorColor() {
        return this.errorColor;
    }

    public final CharSequence getErrorMessage() {
        return this.errorMessage;
    }

    public final int getValidColor() {
        return this.validColor;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isValid) * 31;
        CharSequence charSequence = this.errorMessage;
        return ((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.errorColor)) * 31) + Integer.hashCode(this.validColor);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        boolean z = this.isValid;
        CharSequence charSequence = this.errorMessage;
        return "HyperionTextFieldValidationResult(isValid=" + z + ", errorMessage=" + ((Object) charSequence) + ", errorColor=" + this.errorColor + ", validColor=" + this.validColor + ")";
    }

    public /* synthetic */ HyperionTextFieldValidationResult(boolean z, CharSequence charSequence, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i3 & 2) != 0 ? null : charSequence, (i3 & 4) != 0 ? R.color.hyperion_orange_700 : i, (i3 & 8) != 0 ? R.color.hyperion_blue_700 : i2);
    }
}
