package com.disney.wdpro.ma.support.couchbase_styles.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "", "font", "", "size", "color", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextHexColor;", "<init>", "(IILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFont", "()I", "getSize", "getColor-CXQb9Tc", "()Ljava/lang/String;", "Ljava/lang/String;", "component1", "component2", "component3", "component3-CXQb9Tc", "copy", "copy-Ky66d2M", "(IILjava/lang/String;)Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "equals", "", "other", "hashCode", "toString", "", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MATextStyle {

    @NotNull
    private final String color;
    private final int font;
    private final int size;

    public /* synthetic */ MATextStyle(int i, int i2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str);
    }

    /* JADX INFO: renamed from: copy-Ky66d2M$default, reason: not valid java name */
    public static /* synthetic */ MATextStyle m10copyKy66d2M$default(MATextStyle mATextStyle, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mATextStyle.font;
        }
        if ((i3 & 2) != 0) {
            i2 = mATextStyle.size;
        }
        if ((i3 & 4) != 0) {
            str = mATextStyle.color;
        }
        return mATextStyle.m12copyKy66d2M(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    /* JADX INFO: renamed from: component3-CXQb9Tc, reason: not valid java name and from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-Ky66d2M, reason: not valid java name */
    public final MATextStyle m12copyKy66d2M(int font, int size, @NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "$v$c$com-disney-wdpro-ma-support-couchbase_styles-model-MATextHexColor$-color$0");
        return new MATextStyle(font, size, color, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATextStyle)) {
            return false;
        }
        MATextStyle mATextStyle = (MATextStyle) other;
        return this.font == mATextStyle.font && this.size == mATextStyle.size && MATextHexColor.m6equalsimpl0(this.color, mATextStyle.color);
    }

    @NotNull
    /* JADX INFO: renamed from: getColor-CXQb9Tc, reason: not valid java name */
    public final String m13getColorCXQb9Tc() {
        return this.color;
    }

    public final int getFont() {
        return this.font;
    }

    public final int getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.font) * 31) + Integer.hashCode(this.size)) * 31) + MATextHexColor.m7hashCodeimpl(this.color);
    }

    @NotNull
    public String toString() {
        return "MATextStyle(font=" + this.font + ", size=" + this.size + ", color=" + MATextHexColor.m8toStringimpl(this.color) + ")";
    }

    private MATextStyle(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "color");
        this.font = i;
        this.size = i2;
        this.color = str;
    }
}
