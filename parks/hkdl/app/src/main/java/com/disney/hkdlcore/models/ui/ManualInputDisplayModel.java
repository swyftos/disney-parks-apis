package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\nHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "content", "textFieldLabel", "textFieldInvalidText", "infoText", "applyButtonText", "inputType", C4Constants.LogDomain.DEFAULT, "accessibility", "Lcom/disney/hkdlcore/models/ui/ManualInputAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/hkdlcore/models/ui/ManualInputAccessibility;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getTextFieldLabel", "getTextFieldInvalidText", "getInfoText", "getApplyButtonText", "getInputType", "()I", "getAccessibility", "()Lcom/disney/hkdlcore/models/ui/ManualInputAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ManualInputDisplayModel {
    public static final int $stable = 0;
    private final ManualInputAccessibility accessibility;
    private final String applyButtonText;
    private final String content;
    private final String infoText;
    private final int inputType;
    private final String textFieldInvalidText;
    private final String textFieldLabel;
    private final String title;

    public ManualInputDisplayModel() {
        this(null, null, null, null, null, null, 0, null, 255, null);
    }

    public static /* synthetic */ ManualInputDisplayModel copy$default(ManualInputDisplayModel manualInputDisplayModel, String str, String str2, String str3, String str4, String str5, String str6, int i, ManualInputAccessibility manualInputAccessibility, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manualInputDisplayModel.title;
        }
        if ((i2 & 2) != 0) {
            str2 = manualInputDisplayModel.content;
        }
        if ((i2 & 4) != 0) {
            str3 = manualInputDisplayModel.textFieldLabel;
        }
        if ((i2 & 8) != 0) {
            str4 = manualInputDisplayModel.textFieldInvalidText;
        }
        if ((i2 & 16) != 0) {
            str5 = manualInputDisplayModel.infoText;
        }
        if ((i2 & 32) != 0) {
            str6 = manualInputDisplayModel.applyButtonText;
        }
        if ((i2 & 64) != 0) {
            i = manualInputDisplayModel.inputType;
        }
        if ((i2 & 128) != 0) {
            manualInputAccessibility = manualInputDisplayModel.accessibility;
        }
        int i3 = i;
        ManualInputAccessibility manualInputAccessibility2 = manualInputAccessibility;
        String str7 = str5;
        String str8 = str6;
        return manualInputDisplayModel.copy(str, str2, str3, str4, str7, str8, i3, manualInputAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextFieldLabel() {
        return this.textFieldLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextFieldInvalidText() {
        return this.textFieldInvalidText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInfoText() {
        return this.infoText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApplyButtonText() {
        return this.applyButtonText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ManualInputAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final ManualInputDisplayModel copy(String title, String content, String textFieldLabel, String textFieldInvalidText, String infoText, String applyButtonText, int inputType, ManualInputAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(textFieldLabel, "textFieldLabel");
        Intrinsics.checkNotNullParameter(textFieldInvalidText, "textFieldInvalidText");
        Intrinsics.checkNotNullParameter(applyButtonText, "applyButtonText");
        return new ManualInputDisplayModel(title, content, textFieldLabel, textFieldInvalidText, infoText, applyButtonText, inputType, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualInputDisplayModel)) {
            return false;
        }
        ManualInputDisplayModel manualInputDisplayModel = (ManualInputDisplayModel) other;
        return Intrinsics.areEqual(this.title, manualInputDisplayModel.title) && Intrinsics.areEqual(this.content, manualInputDisplayModel.content) && Intrinsics.areEqual(this.textFieldLabel, manualInputDisplayModel.textFieldLabel) && Intrinsics.areEqual(this.textFieldInvalidText, manualInputDisplayModel.textFieldInvalidText) && Intrinsics.areEqual(this.infoText, manualInputDisplayModel.infoText) && Intrinsics.areEqual(this.applyButtonText, manualInputDisplayModel.applyButtonText) && this.inputType == manualInputDisplayModel.inputType && Intrinsics.areEqual(this.accessibility, manualInputDisplayModel.accessibility);
    }

    public final ManualInputAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getApplyButtonText() {
        return this.applyButtonText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getInfoText() {
        return this.infoText;
    }

    public final int getInputType() {
        return this.inputType;
    }

    public final String getTextFieldInvalidText() {
        return this.textFieldInvalidText;
    }

    public final String getTextFieldLabel() {
        return this.textFieldLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + this.textFieldLabel.hashCode()) * 31) + this.textFieldInvalidText.hashCode()) * 31;
        String str = this.infoText;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.applyButtonText.hashCode()) * 31) + Integer.hashCode(this.inputType)) * 31;
        ManualInputAccessibility manualInputAccessibility = this.accessibility;
        return iHashCode2 + (manualInputAccessibility != null ? manualInputAccessibility.hashCode() : 0);
    }

    public String toString() {
        return "ManualInputDisplayModel(title=" + this.title + ", content=" + this.content + ", textFieldLabel=" + this.textFieldLabel + ", textFieldInvalidText=" + this.textFieldInvalidText + ", infoText=" + this.infoText + ", applyButtonText=" + this.applyButtonText + ", inputType=" + this.inputType + ", accessibility=" + this.accessibility + ")";
    }

    public ManualInputDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, int i, ManualInputAccessibility manualInputAccessibility) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(str3, "textFieldLabel");
        Intrinsics.checkNotNullParameter(str4, "textFieldInvalidText");
        Intrinsics.checkNotNullParameter(str6, "applyButtonText");
        this.title = str;
        this.content = str2;
        this.textFieldLabel = str3;
        this.textFieldInvalidText = str4;
        this.infoText = str5;
        this.applyButtonText = str6;
        this.inputType = i;
        this.accessibility = manualInputAccessibility;
    }

    public /* synthetic */ ManualInputDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, int i, ManualInputAccessibility manualInputAccessibility, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i2 & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i2 & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str3, (i2 & 8) != 0 ? C4Constants.LogDomain.DEFAULT : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? C4Constants.LogDomain.DEFAULT : str6, (i2 & 64) != 0 ? 1 : i, (i2 & 128) != 0 ? null : manualInputAccessibility);
    }
}
