package com.disney.hkdluilib.view.optionpickerrevamp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogAccessibility;", "", "titleContentDescription", "", "buttonContentDescriptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitleContentDescription", "()Ljava/lang/String;", "getButtonContentDescriptions", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionDialogAccessibility {
    public static final int $stable = 0;
    private final String buttonContentDescriptions;
    private final String titleContentDescription;

    /* JADX WARN: Illegal instructions before constructor call */
    public OptionDialogAccessibility() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ OptionDialogAccessibility copy$default(OptionDialogAccessibility optionDialogAccessibility, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionDialogAccessibility.titleContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = optionDialogAccessibility.buttonContentDescriptions;
        }
        return optionDialogAccessibility.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonContentDescriptions() {
        return this.buttonContentDescriptions;
    }

    public final OptionDialogAccessibility copy(String titleContentDescription, String buttonContentDescriptions) {
        return new OptionDialogAccessibility(titleContentDescription, buttonContentDescriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionDialogAccessibility)) {
            return false;
        }
        OptionDialogAccessibility optionDialogAccessibility = (OptionDialogAccessibility) other;
        return Intrinsics.areEqual(this.titleContentDescription, optionDialogAccessibility.titleContentDescription) && Intrinsics.areEqual(this.buttonContentDescriptions, optionDialogAccessibility.buttonContentDescriptions);
    }

    public final String getButtonContentDescriptions() {
        return this.buttonContentDescriptions;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.titleContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonContentDescriptions;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OptionDialogAccessibility(titleContentDescription=" + this.titleContentDescription + ", buttonContentDescriptions=" + this.buttonContentDescriptions + ")";
    }

    public OptionDialogAccessibility(String str, String str2) {
        this.titleContentDescription = str;
        this.buttonContentDescriptions = str2;
    }

    public /* synthetic */ OptionDialogAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
