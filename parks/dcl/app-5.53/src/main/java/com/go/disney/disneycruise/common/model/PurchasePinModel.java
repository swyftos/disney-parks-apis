package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchasePinViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u008b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b\t\u0010&\"\u0004\b'\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010%\u001a\u0004\b\n\u0010&\"\u0004\b)\u0010(R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u001eR$\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b\r\u0010&\"\u0004\b.\u0010(R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b2\u00101¨\u00063"}, d2 = {"Lcom/go/disney/disneycruise/common/model/PurchasePinModel;", "Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;", "Ljava/io/Serializable;", "", "hintText", "helpText", "pinText", "errorText", "", "isFooterVisible", "isLocalError", "pinEditTextContentDescription", "helpLinkContentDescription", "isUserInput", "", "topMargin", "bottomMargin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHintText", "setHintText", "(Ljava/lang/String;)V", "getHelpText", "setHelpText", "getPinText", "setPinText", "getErrorText", "setErrorText", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setFooterVisible", "(Ljava/lang/Boolean;)V", "setLocalError", "getPinEditTextContentDescription", "setPinEditTextContentDescription", "getHelpLinkContentDescription", "setHelpLinkContentDescription", "setUserInput", "Ljava/lang/Integer;", "getTopMargin", "()Ljava/lang/Integer;", "getBottomMargin", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PurchasePinModel extends PurchasePinViewState implements Serializable {
    private final Integer bottomMargin;
    private String errorText;
    private String helpLinkContentDescription;
    private String helpText;
    private String hintText;
    private Boolean isFooterVisible;
    private Boolean isLocalError;
    private Boolean isUserInput;
    private String pinEditTextContentDescription;
    private String pinText;
    private final Integer topMargin;

    public PurchasePinModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchasePinModel)) {
            return false;
        }
        PurchasePinModel purchasePinModel = (PurchasePinModel) other;
        return Intrinsics.areEqual(this.hintText, purchasePinModel.hintText) && Intrinsics.areEqual(this.helpText, purchasePinModel.helpText) && Intrinsics.areEqual(this.pinText, purchasePinModel.pinText) && Intrinsics.areEqual(this.errorText, purchasePinModel.errorText) && Intrinsics.areEqual(this.isFooterVisible, purchasePinModel.isFooterVisible) && Intrinsics.areEqual(this.isLocalError, purchasePinModel.isLocalError) && Intrinsics.areEqual(this.pinEditTextContentDescription, purchasePinModel.pinEditTextContentDescription) && Intrinsics.areEqual(this.helpLinkContentDescription, purchasePinModel.helpLinkContentDescription) && Intrinsics.areEqual(this.isUserInput, purchasePinModel.isUserInput) && Intrinsics.areEqual(this.topMargin, purchasePinModel.topMargin) && Intrinsics.areEqual(this.bottomMargin, purchasePinModel.bottomMargin);
    }

    public int hashCode() {
        String str = this.hintText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.helpText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pinText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isFooterVisible;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLocalError;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.pinEditTextContentDescription;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.helpLinkContentDescription;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool3 = this.isUserInput;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.topMargin;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bottomMargin;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PurchasePinModel(hintText=" + this.hintText + ", helpText=" + this.helpText + ", pinText=" + this.pinText + ", errorText=" + this.errorText + ", isFooterVisible=" + this.isFooterVisible + ", isLocalError=" + this.isLocalError + ", pinEditTextContentDescription=" + this.pinEditTextContentDescription + ", helpLinkContentDescription=" + this.helpLinkContentDescription + ", isUserInput=" + this.isUserInput + ", topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ')';
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final String getHelpText() {
        return this.helpText;
    }

    public final String getPinText() {
        return this.pinText;
    }

    public final void setPinText(String str) {
        this.pinText = str;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final void setErrorText(String str) {
        this.errorText = str;
    }

    /* JADX INFO: renamed from: isFooterVisible, reason: from getter */
    public final Boolean getIsFooterVisible() {
        return this.isFooterVisible;
    }

    /* JADX INFO: renamed from: isLocalError, reason: from getter */
    public final Boolean getIsLocalError() {
        return this.isLocalError;
    }

    public final void setLocalError(Boolean bool) {
        this.isLocalError = bool;
    }

    public final String getPinEditTextContentDescription() {
        return this.pinEditTextContentDescription;
    }

    public final String getHelpLinkContentDescription() {
        return this.helpLinkContentDescription;
    }

    public /* synthetic */ PurchasePinModel(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, String str6, Boolean bool3, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? Boolean.FALSE : bool3, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : num2);
    }

    /* JADX INFO: renamed from: isUserInput, reason: from getter */
    public final Boolean getIsUserInput() {
        return this.isUserInput;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public PurchasePinModel(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, String str6, Boolean bool3, Integer num, Integer num2) {
        super(null);
        this.hintText = str;
        this.helpText = str2;
        this.pinText = str3;
        this.errorText = str4;
        this.isFooterVisible = bool;
        this.isLocalError = bool2;
        this.pinEditTextContentDescription = str5;
        this.helpLinkContentDescription = str6;
        this.isUserInput = bool3;
        this.topMargin = num;
        this.bottomMargin = num2;
    }
}
