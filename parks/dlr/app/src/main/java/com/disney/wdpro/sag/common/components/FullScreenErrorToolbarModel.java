package com.disney.wdpro.sag.common.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarModel;", "", "title", "", "accessibility", "Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarAccessibility;", "icon", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarAccessibility;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getAccessibility", "()Lcom/disney/wdpro/sag/common/components/FullScreenErrorToolbarAccessibility;", "getIcon", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class FullScreenErrorToolbarModel {
    public static final int $stable = 0;

    @Nullable
    private final FullScreenErrorToolbarAccessibility accessibility;

    @NotNull
    private final String icon;

    @NotNull
    private final String title;

    public FullScreenErrorToolbarModel(@NotNull String str, @Nullable FullScreenErrorToolbarAccessibility fullScreenErrorToolbarAccessibility, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "icon");
        this.title = str;
        this.accessibility = fullScreenErrorToolbarAccessibility;
        this.icon = str2;
    }

    public static /* synthetic */ FullScreenErrorToolbarModel copy$default(FullScreenErrorToolbarModel fullScreenErrorToolbarModel, String str, FullScreenErrorToolbarAccessibility fullScreenErrorToolbarAccessibility, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fullScreenErrorToolbarModel.title;
        }
        if ((i & 2) != 0) {
            fullScreenErrorToolbarAccessibility = fullScreenErrorToolbarModel.accessibility;
        }
        if ((i & 4) != 0) {
            str2 = fullScreenErrorToolbarModel.icon;
        }
        return fullScreenErrorToolbarModel.copy(str, fullScreenErrorToolbarAccessibility, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FullScreenErrorToolbarAccessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final FullScreenErrorToolbarModel copy(@NotNull String title, @Nullable FullScreenErrorToolbarAccessibility accessibility, @NotNull String icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new FullScreenErrorToolbarModel(title, accessibility, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenErrorToolbarModel)) {
            return false;
        }
        FullScreenErrorToolbarModel fullScreenErrorToolbarModel = (FullScreenErrorToolbarModel) other;
        return Intrinsics.areEqual(this.title, fullScreenErrorToolbarModel.title) && Intrinsics.areEqual(this.accessibility, fullScreenErrorToolbarModel.accessibility) && Intrinsics.areEqual(this.icon, fullScreenErrorToolbarModel.icon);
    }

    @Nullable
    public final FullScreenErrorToolbarAccessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        FullScreenErrorToolbarAccessibility fullScreenErrorToolbarAccessibility = this.accessibility;
        return ((iHashCode + (fullScreenErrorToolbarAccessibility == null ? 0 : fullScreenErrorToolbarAccessibility.hashCode())) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "FullScreenErrorToolbarModel(title=" + this.title + ", accessibility=" + this.accessibility + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ FullScreenErrorToolbarModel(String str, FullScreenErrorToolbarAccessibility fullScreenErrorToolbarAccessibility, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : fullScreenErrorToolbarAccessibility, (i & 4) != 0 ? PeptasiaIconsKt.CONFIRMATION_DIALOG_CLOSE_ICON : str2);
    }
}
