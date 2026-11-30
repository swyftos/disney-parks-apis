package com.disney.wdpro.ma.support.list_ui.adapter.config;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Replaced with MAContainerConfig in the view-commons lib", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.view_commons.configs.MAContainerConfig", imports = {}))
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "", "padding", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig$Padding;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig$Padding;)V", "getPadding", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig$Padding;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Padding", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAContainerConfig {

    @NotNull
    private final Padding padding;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig$Padding;", "", "leftPx", "", "topPx", "rightPx", "bottomPx", "<init>", "(IIII)V", "getLeftPx", "()I", "getTopPx", "getRightPx", "getBottomPx", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Padding {
        private final int bottomPx;
        private final int leftPx;
        private final int rightPx;
        private final int topPx;

        public Padding() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ Padding copy$default(Padding padding, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = padding.leftPx;
            }
            if ((i5 & 2) != 0) {
                i2 = padding.topPx;
            }
            if ((i5 & 4) != 0) {
                i3 = padding.rightPx;
            }
            if ((i5 & 8) != 0) {
                i4 = padding.bottomPx;
            }
            return padding.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLeftPx() {
            return this.leftPx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTopPx() {
            return this.topPx;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRightPx() {
            return this.rightPx;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBottomPx() {
            return this.bottomPx;
        }

        @NotNull
        public final Padding copy(int leftPx, int topPx, int rightPx, int bottomPx) {
            return new Padding(leftPx, topPx, rightPx, bottomPx);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Padding)) {
                return false;
            }
            Padding padding = (Padding) other;
            return this.leftPx == padding.leftPx && this.topPx == padding.topPx && this.rightPx == padding.rightPx && this.bottomPx == padding.bottomPx;
        }

        public final int getBottomPx() {
            return this.bottomPx;
        }

        public final int getLeftPx() {
            return this.leftPx;
        }

        public final int getRightPx() {
            return this.rightPx;
        }

        public final int getTopPx() {
            return this.topPx;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.leftPx) * 31) + Integer.hashCode(this.topPx)) * 31) + Integer.hashCode(this.rightPx)) * 31) + Integer.hashCode(this.bottomPx);
        }

        @NotNull
        public String toString() {
            return "Padding(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", rightPx=" + this.rightPx + ", bottomPx=" + this.bottomPx + ")";
        }

        public Padding(int i, int i2, int i3, int i4) {
            this.leftPx = i;
            this.topPx = i2;
            this.rightPx = i3;
            this.bottomPx = i4;
        }

        public /* synthetic */ Padding(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }
    }

    public MAContainerConfig(@NotNull Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.padding = padding;
    }

    public static /* synthetic */ MAContainerConfig copy$default(MAContainerConfig mAContainerConfig, Padding padding, int i, Object obj) {
        if ((i & 1) != 0) {
            padding = mAContainerConfig.padding;
        }
        return mAContainerConfig.copy(padding);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final MAContainerConfig copy(@NotNull Padding padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        return new MAContainerConfig(padding);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAContainerConfig) && Intrinsics.areEqual(this.padding, ((MAContainerConfig) other).padding);
    }

    @NotNull
    public final Padding getPadding() {
        return this.padding;
    }

    public int hashCode() {
        return this.padding.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAContainerConfig(padding=" + this.padding + ")";
    }
}
