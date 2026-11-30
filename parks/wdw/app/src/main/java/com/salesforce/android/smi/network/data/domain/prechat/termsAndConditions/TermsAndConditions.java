package com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions;

import android.text.SpannableString;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020\u0019H\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J0\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010 ¨\u00061"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "isTermsAndConditionsEnabled", "", "isTermsAndConditionsRequired", "label", "", "<init>", "(ZLjava/lang/Boolean;Ljava/lang/String;)V", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLabel", "()Ljava/lang/String;", "spannableString", "Landroid/text/SpannableString;", "getSpannableString", "()Landroid/text/SpannableString;", "setSpannableString", "(Landroid/text/SpannableString;)V", "userInput", "getUserInput", "setUserInput", "(Ljava/lang/String;)V", "errorType", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "getErrorType", "()Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "setErrorType", "(Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;)V", "isHidden", "setHidden", "(Z)V", "value", "isChecked", "setChecked", "isValid", "validate", "component1", "component2", "component3", "copy", "(ZLjava/lang/Boolean;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "equals", "other", "", "hashCode", "", "toString", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsAndConditions implements FormField {
    private transient boolean isHidden;
    private final boolean isTermsAndConditionsEnabled;

    @Nullable
    private final Boolean isTermsAndConditionsRequired;

    @Nullable
    private final String label;

    @Nullable
    private transient SpannableString spannableString = TermsAndConditionsUtilKt.createSpannableString(this);

    @NotNull
    private transient String userInput = "";

    @NotNull
    private transient PreChatErrorType errorType = PreChatErrorType.None;

    public TermsAndConditions(boolean z, @Nullable Boolean bool, @Nullable String str) {
        this.isTermsAndConditionsEnabled = z;
        this.isTermsAndConditionsRequired = bool;
        this.label = str;
    }

    public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, boolean z, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = termsAndConditions.isTermsAndConditionsEnabled;
        }
        if ((i & 2) != 0) {
            bool = termsAndConditions.isTermsAndConditionsRequired;
        }
        if ((i & 4) != 0) {
            str = termsAndConditions.label;
        }
        return termsAndConditions.copy(z, bool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTermsAndConditionsEnabled() {
        return this.isTermsAndConditionsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsTermsAndConditionsRequired() {
        return this.isTermsAndConditionsRequired;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final TermsAndConditions copy(boolean isTermsAndConditionsEnabled, @Nullable Boolean isTermsAndConditionsRequired, @Nullable String label) {
        return new TermsAndConditions(isTermsAndConditionsEnabled, isTermsAndConditionsRequired, label);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditions)) {
            return false;
        }
        TermsAndConditions termsAndConditions = (TermsAndConditions) other;
        return this.isTermsAndConditionsEnabled == termsAndConditions.isTermsAndConditionsEnabled && Intrinsics.areEqual(this.isTermsAndConditionsRequired, termsAndConditions.isTermsAndConditionsRequired) && Intrinsics.areEqual(this.label, termsAndConditions.label);
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public PreChatErrorType getErrorType() {
        return this.errorType;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final SpannableString getSpannableString() {
        return this.spannableString;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public String getUserInput() {
        return this.userInput;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isTermsAndConditionsEnabled) * 31;
        Boolean bool = this.isTermsAndConditionsRequired;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.label;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isChecked() {
        return Boolean.parseBoolean(getUserInput());
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    /* JADX INFO: renamed from: isHidden, reason: from getter */
    public boolean getIsHidden() {
        return this.isHidden;
    }

    public final boolean isTermsAndConditionsEnabled() {
        return this.isTermsAndConditionsEnabled;
    }

    @Nullable
    public final Boolean isTermsAndConditionsRequired() {
        return this.isTermsAndConditionsRequired;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    public boolean isValid() {
        return validate() == PreChatErrorType.None;
    }

    public final void setChecked(boolean z) {
        setUserInput(String.valueOf(z));
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setErrorType(@NotNull PreChatErrorType preChatErrorType) {
        Intrinsics.checkNotNullParameter(preChatErrorType, "<set-?>");
        this.errorType = preChatErrorType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    public final void setSpannableString(@Nullable SpannableString spannableString) {
        this.spannableString = spannableString;
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    public void setUserInput(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userInput = str;
    }

    @NotNull
    public String toString() {
        return "TermsAndConditions(isTermsAndConditionsEnabled=" + this.isTermsAndConditionsEnabled + ", isTermsAndConditionsRequired=" + this.isTermsAndConditionsRequired + ", label=" + this.label + ")";
    }

    @Override // com.salesforce.android.smi.network.data.domain.prechat.FormField
    @NotNull
    public PreChatErrorType validate() {
        return (this.isTermsAndConditionsEnabled && Intrinsics.areEqual(this.isTermsAndConditionsRequired, Boolean.TRUE) && !Intrinsics.areEqual(getUserInput(), "true")) ? PreChatErrorType.RequiresTermsAccepted : PreChatErrorType.None;
    }
}
