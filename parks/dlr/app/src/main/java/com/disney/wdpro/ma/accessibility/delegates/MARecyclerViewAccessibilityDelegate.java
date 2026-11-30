package com.disney.wdpro.ma.accessibility.delegates;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/delegates/MARecyclerViewAccessibilityDelegate;", "Landroidx/recyclerview/widget/w;", "Lcom/disney/wdpro/ma/accessibility/delegates/MARecyclerViewAccessibilityDelegate$Config;", "config", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Lcom/disney/wdpro/ma/accessibility/delegates/MARecyclerViewAccessibilityDelegate$Config;Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/View;", "host", "", "action", "Landroid/os/Bundle;", "args", "", "performAccessibilityAction", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "Ly4/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "Landroidx/core/view/a;", "getItemDelegate", "()Landroidx/core/view/a;", "Lcom/disney/wdpro/ma/accessibility/delegates/MARecyclerViewAccessibilityDelegate$Config;", "Config", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MARecyclerViewAccessibilityDelegate extends w {

    @NotNull
    private final Config config;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/delegates/MARecyclerViewAccessibilityDelegate$Config;", "", "onlyAllowScrollActions", "", "hideDefaultCollectionInfo", "<init>", "(ZZ)V", "getOnlyAllowScrollActions", "()Z", "getHideDefaultCollectionInfo", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* data */ class Config {
        private final boolean hideDefaultCollectionInfo;
        private final boolean onlyAllowScrollActions;

        public Config(boolean z, boolean z2) {
            this.onlyAllowScrollActions = z;
            this.hideDefaultCollectionInfo = z2;
        }

        public static /* synthetic */ Config copy$default(Config config, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = config.onlyAllowScrollActions;
            }
            if ((i & 2) != 0) {
                z2 = config.hideDefaultCollectionInfo;
            }
            return config.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOnlyAllowScrollActions() {
            return this.onlyAllowScrollActions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHideDefaultCollectionInfo() {
            return this.hideDefaultCollectionInfo;
        }

        @NotNull
        public final Config copy(boolean onlyAllowScrollActions, boolean hideDefaultCollectionInfo) {
            return new Config(onlyAllowScrollActions, hideDefaultCollectionInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.onlyAllowScrollActions == config.onlyAllowScrollActions && this.hideDefaultCollectionInfo == config.hideDefaultCollectionInfo;
        }

        public final boolean getHideDefaultCollectionInfo() {
            return this.hideDefaultCollectionInfo;
        }

        public final boolean getOnlyAllowScrollActions() {
            return this.onlyAllowScrollActions;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.onlyAllowScrollActions) * 31) + Boolean.hashCode(this.hideDefaultCollectionInfo);
        }

        @NotNull
        public String toString() {
            return "Config(onlyAllowScrollActions=" + this.onlyAllowScrollActions + ", hideDefaultCollectionInfo=" + this.hideDefaultCollectionInfo + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MARecyclerViewAccessibilityDelegate(@NotNull Config config, @NotNull RecyclerView recyclerView) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.config = config;
    }

    @NotNull
    public a getItemDelegate() {
        return new w.a() { // from class: com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate.getItemDelegate.1
            {
                super(MARecyclerViewAccessibilityDelegate.this);
            }

            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (MARecyclerViewAccessibilityDelegate.this.config.getHideDefaultCollectionInfo()) {
                    info.s0((Object) null);
                    info.t0((Object) null);
                }
            }
        };
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull j info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (this.config.getHideDefaultCollectionInfo()) {
            info.s0((Object) null);
            info.t0((Object) null);
        }
    }

    public boolean performAccessibilityAction(@NotNull View host, int action, @Nullable Bundle args) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!this.config.getOnlyAllowScrollActions()) {
            return super.performAccessibilityAction(host, action, args);
        }
        if (action == 4096 || action == 8192) {
            return super.performAccessibilityAction(host, action, args);
        }
        return false;
    }
}
