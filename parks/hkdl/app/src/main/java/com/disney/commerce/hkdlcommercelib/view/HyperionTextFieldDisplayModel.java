package com.disney.commerce.hkdlcommercelib.view;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.components.HyperionTextField;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u001b\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f0\u000eHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0099\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\tHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019¨\u0006:"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldDisplayModel;", C4Constants.LogDomain.DEFAULT, "defaultValue", C4Constants.LogDomain.DEFAULT, "placeHolder", C4Constants.LogDomain.DEFAULT, "isMandatoryField", C4Constants.LogDomain.DEFAULT, "maxInput", C4Constants.LogDomain.DEFAULT, "inputType", "layoutType", "Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", "validationFunctionList", C4Constants.LogDomain.DEFAULT, "Lkotlin/Function1;", "Lcom/disney/commerce/hkdlcommercelib/view/HyperionTextFieldValidationResult;", "containerContentDescription", "textFieldContainerContentDescription", "placeHolderContentDescription", "editTextContentDescription", "errorContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;ZIILcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDefaultValue", "()Ljava/lang/String;", "getPlaceHolder", "()Ljava/lang/CharSequence;", "()Z", "getMaxInput", "()I", "getInputType", "getLayoutType", "()Lcom/disney/hkdlcore/views/components/HyperionTextField$LayoutType;", "getValidationFunctionList", "()Ljava/util/List;", "getContainerContentDescription", "getTextFieldContainerContentDescription", "getPlaceHolderContentDescription", "getEditTextContentDescription", "getErrorContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HyperionTextFieldDisplayModel {
    public static final int $stable = 8;
    private final String containerContentDescription;
    private final String defaultValue;
    private final String editTextContentDescription;
    private final String errorContentDescription;
    private final int inputType;
    private final boolean isMandatoryField;
    private final HyperionTextField.LayoutType layoutType;
    private final int maxInput;
    private final CharSequence placeHolder;
    private final String placeHolderContentDescription;
    private final String textFieldContainerContentDescription;
    private final List<Function1<String, HyperionTextFieldValidationResult>> validationFunctionList;

    public HyperionTextFieldDisplayModel(String str, CharSequence charSequence, boolean z, int i, int i2, HyperionTextField.LayoutType layoutType, List<? extends Function1<? super String, HyperionTextFieldValidationResult>> list, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(list, "validationFunctionList");
        Intrinsics.checkNotNullParameter(str2, "containerContentDescription");
        Intrinsics.checkNotNullParameter(str4, "placeHolderContentDescription");
        Intrinsics.checkNotNullParameter(str5, "editTextContentDescription");
        Intrinsics.checkNotNullParameter(str6, "errorContentDescription");
        this.defaultValue = str;
        this.placeHolder = charSequence;
        this.isMandatoryField = z;
        this.maxInput = i;
        this.inputType = i2;
        this.layoutType = layoutType;
        this.validationFunctionList = list;
        this.containerContentDescription = str2;
        this.textFieldContainerContentDescription = str3;
        this.placeHolderContentDescription = str4;
        this.editTextContentDescription = str5;
        this.errorContentDescription = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HyperionTextFieldDisplayModel copy$default(HyperionTextFieldDisplayModel hyperionTextFieldDisplayModel, String str, CharSequence charSequence, boolean z, int i, int i2, HyperionTextField.LayoutType layoutType, List list, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hyperionTextFieldDisplayModel.defaultValue;
        }
        if ((i3 & 2) != 0) {
            charSequence = hyperionTextFieldDisplayModel.placeHolder;
        }
        if ((i3 & 4) != 0) {
            z = hyperionTextFieldDisplayModel.isMandatoryField;
        }
        if ((i3 & 8) != 0) {
            i = hyperionTextFieldDisplayModel.maxInput;
        }
        if ((i3 & 16) != 0) {
            i2 = hyperionTextFieldDisplayModel.inputType;
        }
        if ((i3 & 32) != 0) {
            layoutType = hyperionTextFieldDisplayModel.layoutType;
        }
        if ((i3 & 64) != 0) {
            list = hyperionTextFieldDisplayModel.validationFunctionList;
        }
        if ((i3 & 128) != 0) {
            str2 = hyperionTextFieldDisplayModel.containerContentDescription;
        }
        if ((i3 & 256) != 0) {
            str3 = hyperionTextFieldDisplayModel.textFieldContainerContentDescription;
        }
        if ((i3 & 512) != 0) {
            str4 = hyperionTextFieldDisplayModel.placeHolderContentDescription;
        }
        if ((i3 & 1024) != 0) {
            str5 = hyperionTextFieldDisplayModel.editTextContentDescription;
        }
        if ((i3 & 2048) != 0) {
            str6 = hyperionTextFieldDisplayModel.errorContentDescription;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        List list2 = list;
        String str11 = str2;
        int i4 = i2;
        HyperionTextField.LayoutType layoutType2 = layoutType;
        return hyperionTextFieldDisplayModel.copy(str, charSequence, z, i, i4, layoutType2, list2, str11, str9, str10, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPlaceHolderContentDescription() {
        return this.placeHolderContentDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEditTextContentDescription() {
        return this.editTextContentDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getErrorContentDescription() {
        return this.errorContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getPlaceHolder() {
        return this.placeHolder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMandatoryField() {
        return this.isMandatoryField;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxInput() {
        return this.maxInput;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final HyperionTextField.LayoutType getLayoutType() {
        return this.layoutType;
    }

    public final List<Function1<String, HyperionTextFieldValidationResult>> component7() {
        return this.validationFunctionList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTextFieldContainerContentDescription() {
        return this.textFieldContainerContentDescription;
    }

    public final HyperionTextFieldDisplayModel copy(String defaultValue, CharSequence placeHolder, boolean isMandatoryField, int maxInput, int inputType, HyperionTextField.LayoutType layoutType, List<? extends Function1<? super String, HyperionTextFieldValidationResult>> validationFunctionList, String containerContentDescription, String textFieldContainerContentDescription, String placeHolderContentDescription, String editTextContentDescription, String errorContentDescription) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(validationFunctionList, "validationFunctionList");
        Intrinsics.checkNotNullParameter(containerContentDescription, "containerContentDescription");
        Intrinsics.checkNotNullParameter(placeHolderContentDescription, "placeHolderContentDescription");
        Intrinsics.checkNotNullParameter(editTextContentDescription, "editTextContentDescription");
        Intrinsics.checkNotNullParameter(errorContentDescription, "errorContentDescription");
        return new HyperionTextFieldDisplayModel(defaultValue, placeHolder, isMandatoryField, maxInput, inputType, layoutType, validationFunctionList, containerContentDescription, textFieldContainerContentDescription, placeHolderContentDescription, editTextContentDescription, errorContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HyperionTextFieldDisplayModel)) {
            return false;
        }
        HyperionTextFieldDisplayModel hyperionTextFieldDisplayModel = (HyperionTextFieldDisplayModel) other;
        return Intrinsics.areEqual(this.defaultValue, hyperionTextFieldDisplayModel.defaultValue) && Intrinsics.areEqual(this.placeHolder, hyperionTextFieldDisplayModel.placeHolder) && this.isMandatoryField == hyperionTextFieldDisplayModel.isMandatoryField && this.maxInput == hyperionTextFieldDisplayModel.maxInput && this.inputType == hyperionTextFieldDisplayModel.inputType && this.layoutType == hyperionTextFieldDisplayModel.layoutType && Intrinsics.areEqual(this.validationFunctionList, hyperionTextFieldDisplayModel.validationFunctionList) && Intrinsics.areEqual(this.containerContentDescription, hyperionTextFieldDisplayModel.containerContentDescription) && Intrinsics.areEqual(this.textFieldContainerContentDescription, hyperionTextFieldDisplayModel.textFieldContainerContentDescription) && Intrinsics.areEqual(this.placeHolderContentDescription, hyperionTextFieldDisplayModel.placeHolderContentDescription) && Intrinsics.areEqual(this.editTextContentDescription, hyperionTextFieldDisplayModel.editTextContentDescription) && Intrinsics.areEqual(this.errorContentDescription, hyperionTextFieldDisplayModel.errorContentDescription);
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final String getEditTextContentDescription() {
        return this.editTextContentDescription;
    }

    public final String getErrorContentDescription() {
        return this.errorContentDescription;
    }

    public final int getInputType() {
        return this.inputType;
    }

    public final HyperionTextField.LayoutType getLayoutType() {
        return this.layoutType;
    }

    public final int getMaxInput() {
        return this.maxInput;
    }

    public final CharSequence getPlaceHolder() {
        return this.placeHolder;
    }

    public final String getPlaceHolderContentDescription() {
        return this.placeHolderContentDescription;
    }

    public final String getTextFieldContainerContentDescription() {
        return this.textFieldContainerContentDescription;
    }

    public final List<Function1<String, HyperionTextFieldValidationResult>> getValidationFunctionList() {
        return this.validationFunctionList;
    }

    public int hashCode() {
        String str = this.defaultValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.placeHolder;
        int iHashCode2 = (((((((((((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Boolean.hashCode(this.isMandatoryField)) * 31) + Integer.hashCode(this.maxInput)) * 31) + Integer.hashCode(this.inputType)) * 31) + this.layoutType.hashCode()) * 31) + this.validationFunctionList.hashCode()) * 31) + this.containerContentDescription.hashCode()) * 31;
        String str2 = this.textFieldContainerContentDescription;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.placeHolderContentDescription.hashCode()) * 31) + this.editTextContentDescription.hashCode()) * 31) + this.errorContentDescription.hashCode();
    }

    public final boolean isMandatoryField() {
        return this.isMandatoryField;
    }

    public String toString() {
        String str = this.defaultValue;
        CharSequence charSequence = this.placeHolder;
        return "HyperionTextFieldDisplayModel(defaultValue=" + str + ", placeHolder=" + ((Object) charSequence) + ", isMandatoryField=" + this.isMandatoryField + ", maxInput=" + this.maxInput + ", inputType=" + this.inputType + ", layoutType=" + this.layoutType + ", validationFunctionList=" + this.validationFunctionList + ", containerContentDescription=" + this.containerContentDescription + ", textFieldContainerContentDescription=" + this.textFieldContainerContentDescription + ", placeHolderContentDescription=" + this.placeHolderContentDescription + ", editTextContentDescription=" + this.editTextContentDescription + ", errorContentDescription=" + this.errorContentDescription + ")";
    }

    public /* synthetic */ HyperionTextFieldDisplayModel(String str, CharSequence charSequence, boolean z, int i, int i2, HyperionTextField.LayoutType layoutType, List list, String str2, String str3, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : charSequence, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 100 : i, (i3 & 16) != 0 ? 1 : i2, (i3 & 32) != 0 ? HyperionTextField.LayoutType.NORMAL : layoutType, list, str2, (i3 & 256) != 0 ? null : str3, str4, str5, str6);
    }
}
