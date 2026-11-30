package com.disney.wdpro.ma.support.core.common;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MANavigationIcon;", OppStringUtils.EMPTY_STRING, "icon", "Landroid/graphics/drawable/Drawable;", "iconSize", OppStringUtils.EMPTY_STRING, "iconColorRes", OppStringUtils.EMPTY_STRING, "contentDescription", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/graphics/drawable/Drawable;FILjava/lang/String;)V", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getIconSize", "()F", "getIconColorRes", "()I", "getContentDescription", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", "toString", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MANavigationIcon {

    @NotNull
    private final String contentDescription;

    @NotNull
    private final Drawable icon;
    private final int iconColorRes;
    private final float iconSize;

    public MANavigationIcon(@NotNull Drawable drawable, float f, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(drawable, "icon");
        Intrinsics.checkNotNullParameter(str, "contentDescription");
        this.icon = drawable;
        this.iconSize = f;
        this.iconColorRes = i;
        this.contentDescription = str;
    }

    public static /* synthetic */ MANavigationIcon copy$default(MANavigationIcon mANavigationIcon, Drawable drawable, float f, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            drawable = mANavigationIcon.icon;
        }
        if ((i2 & 2) != 0) {
            f = mANavigationIcon.iconSize;
        }
        if ((i2 & 4) != 0) {
            i = mANavigationIcon.iconColorRes;
        }
        if ((i2 & 8) != 0) {
            str = mANavigationIcon.contentDescription;
        }
        return mANavigationIcon.copy(drawable, f, i, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIconColorRes() {
        return this.iconColorRes;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final MANavigationIcon copy(@NotNull Drawable icon, float iconSize, int iconColorRes, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new MANavigationIcon(icon, iconSize, iconColorRes, contentDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MANavigationIcon)) {
            return false;
        }
        MANavigationIcon mANavigationIcon = (MANavigationIcon) other;
        return Intrinsics.areEqual(this.icon, mANavigationIcon.icon) && Float.compare(this.iconSize, mANavigationIcon.iconSize) == 0 && this.iconColorRes == mANavigationIcon.iconColorRes && Intrinsics.areEqual(this.contentDescription, mANavigationIcon.contentDescription);
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getIconColorRes() {
        return this.iconColorRes;
    }

    public final float getIconSize() {
        return this.iconSize;
    }

    public int hashCode() {
        return (((((this.icon.hashCode() * 31) + Float.hashCode(this.iconSize)) * 31) + Integer.hashCode(this.iconColorRes)) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "MANavigationIcon(icon=" + this.icon + ", iconSize=" + this.iconSize + ", iconColorRes=" + this.iconColorRes + ", contentDescription=" + this.contentDescription + ")";
    }
}
