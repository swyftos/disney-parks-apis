package com.disney.hkdluilib.view.selectorrow;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdluilib/view/selectorrow/CircleOptionPickerAccessibility;", "", "itemContentDescription", "", "<init>", "(Ljava/lang/String;)V", "getItemContentDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CircleOptionPickerAccessibility {
    public static final int $stable = 0;
    private final String itemContentDescription;

    public CircleOptionPickerAccessibility(String str) {
        this.itemContentDescription = str;
    }

    public static /* synthetic */ CircleOptionPickerAccessibility copy$default(CircleOptionPickerAccessibility circleOptionPickerAccessibility, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circleOptionPickerAccessibility.itemContentDescription;
        }
        return circleOptionPickerAccessibility.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemContentDescription() {
        return this.itemContentDescription;
    }

    public final CircleOptionPickerAccessibility copy(String itemContentDescription) {
        return new CircleOptionPickerAccessibility(itemContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CircleOptionPickerAccessibility) && Intrinsics.areEqual(this.itemContentDescription, ((CircleOptionPickerAccessibility) other).itemContentDescription);
    }

    public final String getItemContentDescription() {
        return this.itemContentDescription;
    }

    public int hashCode() {
        String str = this.itemContentDescription;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "CircleOptionPickerAccessibility(itemContentDescription=" + this.itemContentDescription + ")";
    }
}
