package com.disney.wdpro.support.views;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.views.f0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/views/f0;", "", "", "iconId", "", "textColor", "backgroundId", "backgroundColor", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "c", "b", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IconStyle {
    public static final int $stable = 0;

    @Nullable
    private final String accessibility;

    @Nullable
    private final Integer backgroundColor;

    @Nullable
    private final String backgroundId;

    @NotNull
    private final String iconId;

    @Nullable
    private final Integer textColor;

    public IconStyle(@NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "iconId");
        this.iconId = str;
        this.textColor = num;
        this.backgroundId = str2;
        this.backgroundColor = num2;
        this.accessibility = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundId() {
        return this.backgroundId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconStyle)) {
            return false;
        }
        IconStyle iconStyle = (IconStyle) other;
        return Intrinsics.areEqual(this.iconId, iconStyle.iconId) && Intrinsics.areEqual(this.textColor, iconStyle.textColor) && Intrinsics.areEqual(this.backgroundId, iconStyle.backgroundId) && Intrinsics.areEqual(this.backgroundColor, iconStyle.backgroundColor) && Intrinsics.areEqual(this.accessibility, iconStyle.accessibility);
    }

    public int hashCode() {
        int iHashCode = this.iconId.hashCode() * 31;
        Integer num = this.textColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.backgroundId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.backgroundColor;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.accessibility;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IconStyle(iconId=" + this.iconId + ", textColor=" + this.textColor + ", backgroundId=" + this.backgroundId + ", backgroundColor=" + this.backgroundColor + ", accessibility=" + this.accessibility + ")";
    }
}
