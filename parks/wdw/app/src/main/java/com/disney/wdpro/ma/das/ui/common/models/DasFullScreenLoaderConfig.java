package com.disney.wdpro.ma.das.ui.common.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "isTranslucent", _UrlKt.FRAGMENT_ENCODE_SET, "message", _UrlKt.FRAGMENT_ENCODE_SET, "animationStyle", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(ZLjava/lang/String;I)V", "()Z", "getMessage", "()Ljava/lang/String;", "getAnimationStyle", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasFullScreenLoaderConfig {
    public static final int $stable = 0;
    private final int animationStyle;
    private final boolean isTranslucent;

    @NotNull
    private final String message;

    public DasFullScreenLoaderConfig(boolean z, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.isTranslucent = z;
        this.message = str;
        this.animationStyle = i;
    }

    public static /* synthetic */ DasFullScreenLoaderConfig copy$default(DasFullScreenLoaderConfig dasFullScreenLoaderConfig, boolean z, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = dasFullScreenLoaderConfig.isTranslucent;
        }
        if ((i2 & 2) != 0) {
            str = dasFullScreenLoaderConfig.message;
        }
        if ((i2 & 4) != 0) {
            i = dasFullScreenLoaderConfig.animationStyle;
        }
        return dasFullScreenLoaderConfig.copy(z, str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTranslucent() {
        return this.isTranslucent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAnimationStyle() {
        return this.animationStyle;
    }

    @NotNull
    public final DasFullScreenLoaderConfig copy(boolean isTranslucent, @NotNull String message, int animationStyle) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new DasFullScreenLoaderConfig(isTranslucent, message, animationStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasFullScreenLoaderConfig)) {
            return false;
        }
        DasFullScreenLoaderConfig dasFullScreenLoaderConfig = (DasFullScreenLoaderConfig) other;
        return this.isTranslucent == dasFullScreenLoaderConfig.isTranslucent && Intrinsics.areEqual(this.message, dasFullScreenLoaderConfig.message) && this.animationStyle == dasFullScreenLoaderConfig.animationStyle;
    }

    public final int getAnimationStyle() {
        return this.animationStyle;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isTranslucent) * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.animationStyle);
    }

    public final boolean isTranslucent() {
        return this.isTranslucent;
    }

    @NotNull
    public String toString() {
        return "DasFullScreenLoaderConfig(isTranslucent=" + this.isTranslucent + ", message=" + this.message + ", animationStyle=" + this.animationStyle + ")";
    }
}
