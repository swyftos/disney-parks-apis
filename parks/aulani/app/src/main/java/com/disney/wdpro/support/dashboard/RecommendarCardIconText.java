package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommendarCardIconText;", "", "icon", "", "iconBackgroundColor", "iconTextColor", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getIconBackgroundColor", "setIconBackgroundColor", "getIconTextColor", "setIconTextColor", "getText", "setText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RecommendarCardIconText {
    private String icon;
    private String iconBackgroundColor;
    private String iconTextColor;
    private String text;

    public RecommendarCardIconText() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RecommendarCardIconText copy$default(RecommendarCardIconText recommendarCardIconText, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendarCardIconText.icon;
        }
        if ((i & 2) != 0) {
            str2 = recommendarCardIconText.iconBackgroundColor;
        }
        if ((i & 4) != 0) {
            str3 = recommendarCardIconText.iconTextColor;
        }
        if ((i & 8) != 0) {
            str4 = recommendarCardIconText.text;
        }
        return recommendarCardIconText.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconTextColor() {
        return this.iconTextColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final RecommendarCardIconText copy(String icon, String iconBackgroundColor, String iconTextColor, String text) {
        return new RecommendarCardIconText(icon, iconBackgroundColor, iconTextColor, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendarCardIconText)) {
            return false;
        }
        RecommendarCardIconText recommendarCardIconText = (RecommendarCardIconText) other;
        return Intrinsics.areEqual(this.icon, recommendarCardIconText.icon) && Intrinsics.areEqual(this.iconBackgroundColor, recommendarCardIconText.iconBackgroundColor) && Intrinsics.areEqual(this.iconTextColor, recommendarCardIconText.iconTextColor) && Intrinsics.areEqual(this.text, recommendarCardIconText.text);
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconBackgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconTextColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "RecommendarCardIconText(icon=" + this.icon + ", iconBackgroundColor=" + this.iconBackgroundColor + ", iconTextColor=" + this.iconTextColor + ", text=" + this.text + ')';
    }

    public RecommendarCardIconText(String str, String str2, String str3, String str4) {
        this.icon = str;
        this.iconBackgroundColor = str2;
        this.iconTextColor = str3;
        this.text = str4;
    }

    public /* synthetic */ RecommendarCardIconText(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final String getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    public final void setIconBackgroundColor(String str) {
        this.iconBackgroundColor = str;
    }

    public final String getIconTextColor() {
        return this.iconTextColor;
    }

    public final void setIconTextColor(String str) {
        this.iconTextColor = str;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
