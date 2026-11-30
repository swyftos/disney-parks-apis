package com.disney.wdpro.ma.support.couchbase_styles.model.raw;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawTextStyle;", "", "size", "", "color", "", "typeface", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/String;", "getTypeface", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawTextStyle;", "equals", "", "other", "hashCode", "toString", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MARawTextStyle {

    @Nullable
    private final String color;

    @Nullable
    private final Integer size;

    @Nullable
    private final String typeface;

    public MARawTextStyle(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
        this.size = num;
        this.color = str;
        this.typeface = str2;
    }

    public static /* synthetic */ MARawTextStyle copy$default(MARawTextStyle mARawTextStyle, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = mARawTextStyle.size;
        }
        if ((i & 2) != 0) {
            str = mARawTextStyle.color;
        }
        if ((i & 4) != 0) {
            str2 = mARawTextStyle.typeface;
        }
        return mARawTextStyle.copy(num, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTypeface() {
        return this.typeface;
    }

    @NotNull
    public final MARawTextStyle copy(@Nullable Integer size, @Nullable String color, @Nullable String typeface) {
        return new MARawTextStyle(size, color, typeface);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MARawTextStyle)) {
            return false;
        }
        MARawTextStyle mARawTextStyle = (MARawTextStyle) other;
        return Intrinsics.areEqual(this.size, mARawTextStyle.size) && Intrinsics.areEqual(this.color, mARawTextStyle.color) && Intrinsics.areEqual(this.typeface, mARawTextStyle.typeface);
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final Integer getSize() {
        return this.size;
    }

    @Nullable
    public final String getTypeface() {
        return this.typeface;
    }

    public int hashCode() {
        Integer num = this.size;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.typeface;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MARawTextStyle(size=" + this.size + ", color=" + this.color + ", typeface=" + this.typeface + ")";
    }
}
