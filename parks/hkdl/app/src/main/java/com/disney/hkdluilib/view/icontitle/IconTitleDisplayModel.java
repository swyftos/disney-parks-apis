package com.disney.hkdluilib.view.icontitle;

import j70.c;
import j70.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JZ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "", "title", "", "titleColorRes", "", "titleFontFamily", "iconResId", "iconColorResId", "titleContentDescription", "iconContentDescription", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleColorRes", "()I", "getTitleFontFamily", "getIconResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconColorResId", "getTitleContentDescription", "getIconContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;IILjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IconTitleDisplayModel {
    public static final int $stable = 0;
    private final int iconColorResId;
    private final String iconContentDescription;
    private final Integer iconResId;
    private final String title;
    private final int titleColorRes;
    private final String titleContentDescription;
    private final int titleFontFamily;

    public IconTitleDisplayModel(String str, int i, int i2, Integer num, int i3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.titleColorRes = i;
        this.titleFontFamily = i2;
        this.iconResId = num;
        this.iconColorResId = i3;
        this.titleContentDescription = str2;
        this.iconContentDescription = str3;
    }

    public static /* synthetic */ IconTitleDisplayModel copy$default(IconTitleDisplayModel iconTitleDisplayModel, String str, int i, int i2, Integer num, int i3, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = iconTitleDisplayModel.title;
        }
        if ((i4 & 2) != 0) {
            i = iconTitleDisplayModel.titleColorRes;
        }
        if ((i4 & 4) != 0) {
            i2 = iconTitleDisplayModel.titleFontFamily;
        }
        if ((i4 & 8) != 0) {
            num = iconTitleDisplayModel.iconResId;
        }
        if ((i4 & 16) != 0) {
            i3 = iconTitleDisplayModel.iconColorResId;
        }
        if ((i4 & 32) != 0) {
            str2 = iconTitleDisplayModel.titleContentDescription;
        }
        if ((i4 & 64) != 0) {
            str3 = iconTitleDisplayModel.iconContentDescription;
        }
        String str4 = str2;
        String str5 = str3;
        int i5 = i3;
        int i6 = i2;
        return iconTitleDisplayModel.copy(str, i, i6, num, i5, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTitleColorRes() {
        return this.titleColorRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTitleFontFamily() {
        return this.titleFontFamily;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIconResId() {
        return this.iconResId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIconColorResId() {
        return this.iconColorResId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public final IconTitleDisplayModel copy(String title, int titleColorRes, int titleFontFamily, Integer iconResId, int iconColorResId, String titleContentDescription, String iconContentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new IconTitleDisplayModel(title, titleColorRes, titleFontFamily, iconResId, iconColorResId, titleContentDescription, iconContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconTitleDisplayModel)) {
            return false;
        }
        IconTitleDisplayModel iconTitleDisplayModel = (IconTitleDisplayModel) other;
        return Intrinsics.areEqual(this.title, iconTitleDisplayModel.title) && this.titleColorRes == iconTitleDisplayModel.titleColorRes && this.titleFontFamily == iconTitleDisplayModel.titleFontFamily && Intrinsics.areEqual(this.iconResId, iconTitleDisplayModel.iconResId) && this.iconColorResId == iconTitleDisplayModel.iconColorResId && Intrinsics.areEqual(this.titleContentDescription, iconTitleDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.iconContentDescription, iconTitleDisplayModel.iconContentDescription);
    }

    public final int getIconColorResId() {
        return this.iconColorResId;
    }

    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public final Integer getIconResId() {
        return this.iconResId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleColorRes() {
        return this.titleColorRes;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public final int getTitleFontFamily() {
        return this.titleFontFamily;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + Integer.hashCode(this.titleColorRes)) * 31) + Integer.hashCode(this.titleFontFamily)) * 31;
        Integer num = this.iconResId;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.iconColorResId)) * 31;
        String str = this.titleContentDescription;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconContentDescription;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "IconTitleDisplayModel(title=" + this.title + ", titleColorRes=" + this.titleColorRes + ", titleFontFamily=" + this.titleFontFamily + ", iconResId=" + this.iconResId + ", iconColorResId=" + this.iconColorResId + ", titleContentDescription=" + this.titleContentDescription + ", iconContentDescription=" + this.iconContentDescription + ")";
    }

    public /* synthetic */ IconTitleDisplayModel(String str, int i, int i2, Integer num, int i3, String str2, String str3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? c.hyperion_slate_900 : i, (i4 & 4) != 0 ? f.inspiretwdc_black : i2, num, (i4 & 16) != 0 ? c.hyperion_slate_900 : i3, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : str3);
    }
}
