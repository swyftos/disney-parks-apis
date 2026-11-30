package com.disney.wdpro.mmdp.changetheme.model;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpImageHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "", "themeId", "", "imageHolder", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "placeholderDrawable", "Landroid/graphics/drawable/Drawable;", "selected", "", "selectedContentDescription", "unselectedContentDescription", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;Landroid/graphics/drawable/Drawable;ZLjava/lang/String;Ljava/lang/String;)V", "getThemeId", "()Ljava/lang/String;", "getImageHolder", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "getPlaceholderDrawable", "()Landroid/graphics/drawable/Drawable;", "getSelected", "()Z", "setSelected", "(Z)V", "getSelectedContentDescription", "getUnselectedContentDescription", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ThemeCardModel {

    @NotNull
    private final MmdpImageHolder imageHolder;

    @NotNull
    private final Drawable placeholderDrawable;
    private boolean selected;

    @NotNull
    private final String selectedContentDescription;

    @NotNull
    private final String themeId;

    @NotNull
    private final String unselectedContentDescription;

    public ThemeCardModel(@NotNull String str, @NotNull MmdpImageHolder mmdpImageHolder, @NotNull Drawable drawable, boolean z, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "themeId");
        Intrinsics.checkNotNullParameter(mmdpImageHolder, "imageHolder");
        Intrinsics.checkNotNullParameter(drawable, "placeholderDrawable");
        Intrinsics.checkNotNullParameter(str2, "selectedContentDescription");
        Intrinsics.checkNotNullParameter(str3, "unselectedContentDescription");
        this.themeId = str;
        this.imageHolder = mmdpImageHolder;
        this.placeholderDrawable = drawable;
        this.selected = z;
        this.selectedContentDescription = str2;
        this.unselectedContentDescription = str3;
    }

    @NotNull
    public final MmdpImageHolder getImageHolder() {
        return this.imageHolder;
    }

    @NotNull
    public final Drawable getPlaceholderDrawable() {
        return this.placeholderDrawable;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSelectedContentDescription() {
        return this.selectedContentDescription;
    }

    @NotNull
    public final String getThemeId() {
        return this.themeId;
    }

    @NotNull
    public final String getUnselectedContentDescription() {
        return this.unselectedContentDescription;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public /* synthetic */ ThemeCardModel(String str, MmdpImageHolder mmdpImageHolder, Drawable drawable, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mmdpImageHolder, drawable, (i & 8) != 0 ? false : z, str2, str3);
    }
}
