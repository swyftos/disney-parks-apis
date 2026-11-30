package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/models/ui/ValidateTextResult;", C4Constants.LogDomain.DEFAULT, "isValid", C4Constants.LogDomain.DEFAULT, "validatedText", C4Constants.LogDomain.DEFAULT, "<init>", "(ZLjava/lang/String;)V", "()Z", "getValidatedText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ValidateTextResult {
    public static final int $stable = 0;
    private final boolean isValid;
    private final String validatedText;

    /* JADX WARN: Illegal instructions before constructor call */
    public ValidateTextResult() {
        String str = null;
        this(false, str, 3, str);
    }

    public static /* synthetic */ ValidateTextResult copy$default(ValidateTextResult validateTextResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = validateTextResult.isValid;
        }
        if ((i & 2) != 0) {
            str = validateTextResult.validatedText;
        }
        return validateTextResult.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValidatedText() {
        return this.validatedText;
    }

    public final ValidateTextResult copy(boolean isValid, String validatedText) {
        Intrinsics.checkNotNullParameter(validatedText, "validatedText");
        return new ValidateTextResult(isValid, validatedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateTextResult)) {
            return false;
        }
        ValidateTextResult validateTextResult = (ValidateTextResult) other;
        return this.isValid == validateTextResult.isValid && Intrinsics.areEqual(this.validatedText, validateTextResult.validatedText);
    }

    public final String getValidatedText() {
        return this.validatedText;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isValid) * 31) + this.validatedText.hashCode();
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        return "ValidateTextResult(isValid=" + this.isValid + ", validatedText=" + this.validatedText + ")";
    }

    public ValidateTextResult(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "validatedText");
        this.isValid = z;
        this.validatedText = str;
    }

    public /* synthetic */ ValidateTextResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str);
    }
}
