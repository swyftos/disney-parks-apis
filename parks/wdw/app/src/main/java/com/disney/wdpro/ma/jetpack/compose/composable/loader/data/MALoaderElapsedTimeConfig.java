package com.disney.wdpro.ma.jetpack.compose.composable.loader.data;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "Legacy MA loader. Render the elapsed-time message in a sibling Text alongside VistaRadialLoaderCompose so the loader model stays stable (EXOPT-1188).")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/loader/data/MALoaderElapsedTimeConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "elapsedTimeInSeconds", _UrlKt.FRAGMENT_ENCODE_SET, "elapsedTimeText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(JLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getElapsedTimeInSeconds", "()J", "getElapsedTimeText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MALoaderElapsedTimeConfig {
    public static final int $stable = 8;
    private final long elapsedTimeInSeconds;

    @Nullable
    private final TextWithAccessibility elapsedTimeText;

    public MALoaderElapsedTimeConfig() {
        this(0L, null, 3, null);
    }

    public static /* synthetic */ MALoaderElapsedTimeConfig copy$default(MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig, long j, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            j = mALoaderElapsedTimeConfig.elapsedTimeInSeconds;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mALoaderElapsedTimeConfig.elapsedTimeText;
        }
        return mALoaderElapsedTimeConfig.copy(j, textWithAccessibility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getElapsedTimeText() {
        return this.elapsedTimeText;
    }

    @NotNull
    public final MALoaderElapsedTimeConfig copy(long elapsedTimeInSeconds, @Nullable TextWithAccessibility elapsedTimeText) {
        return new MALoaderElapsedTimeConfig(elapsedTimeInSeconds, elapsedTimeText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MALoaderElapsedTimeConfig)) {
            return false;
        }
        MALoaderElapsedTimeConfig mALoaderElapsedTimeConfig = (MALoaderElapsedTimeConfig) other;
        return this.elapsedTimeInSeconds == mALoaderElapsedTimeConfig.elapsedTimeInSeconds && Intrinsics.areEqual(this.elapsedTimeText, mALoaderElapsedTimeConfig.elapsedTimeText);
    }

    public final long getElapsedTimeInSeconds() {
        return this.elapsedTimeInSeconds;
    }

    @Nullable
    public final TextWithAccessibility getElapsedTimeText() {
        return this.elapsedTimeText;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.elapsedTimeInSeconds) * 31;
        TextWithAccessibility textWithAccessibility = this.elapsedTimeText;
        return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
    }

    @NotNull
    public String toString() {
        return "MALoaderElapsedTimeConfig(elapsedTimeInSeconds=" + this.elapsedTimeInSeconds + ", elapsedTimeText=" + this.elapsedTimeText + ")";
    }

    public MALoaderElapsedTimeConfig(long j, @Nullable TextWithAccessibility textWithAccessibility) {
        this.elapsedTimeInSeconds = j;
        this.elapsedTimeText = textWithAccessibility;
    }

    public /* synthetic */ MALoaderElapsedTimeConfig(long j, TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 3L : j, (i & 2) != 0 ? null : textWithAccessibility);
    }
}
