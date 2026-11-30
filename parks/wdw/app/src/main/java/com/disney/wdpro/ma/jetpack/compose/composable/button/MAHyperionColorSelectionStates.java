package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\tJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\t¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", _UrlKt.FRAGMENT_ENCODE_SET, "Landroidx/compose/ui/graphics/i0;", "enabled", "pressed", "disabled", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2-0d7_KjU", "component2", "component3-0d7_KjU", "component3", "copy-ysEtTa8", "(JJJ)Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "copy", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "()Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "J", "getEnabled-0d7_KjU", "getPressed-0d7_KjU", "getDisabled-0d7_KjU", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAHyperionColorSelectionStates {
    public static final int $stable = 0;
    private final long disabled;
    private final long enabled;
    private final long pressed;

    public /* synthetic */ MAHyperionColorSelectionStates(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }

    /* JADX INFO: renamed from: copy-ysEtTa8$default, reason: not valid java name */
    public static /* synthetic */ MAHyperionColorSelectionStates m234copyysEtTa8$default(MAHyperionColorSelectionStates mAHyperionColorSelectionStates, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = mAHyperionColorSelectionStates.enabled;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = mAHyperionColorSelectionStates.pressed;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = mAHyperionColorSelectionStates.disabled;
        }
        return mAHyperionColorSelectionStates.m238copyysEtTa8(j4, j5, j3);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getPressed() {
        return this.pressed;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ysEtTa8, reason: not valid java name */
    public final MAHyperionColorSelectionStates m238copyysEtTa8(long enabled, long pressed, long disabled) {
        return new MAHyperionColorSelectionStates(enabled, pressed, disabled, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAHyperionColorSelectionStates)) {
            return false;
        }
        MAHyperionColorSelectionStates mAHyperionColorSelectionStates = (MAHyperionColorSelectionStates) other;
        return i0.s(this.enabled, mAHyperionColorSelectionStates.enabled) && i0.s(this.pressed, mAHyperionColorSelectionStates.pressed) && i0.s(this.disabled, mAHyperionColorSelectionStates.disabled);
    }

    /* JADX INFO: renamed from: getDisabled-0d7_KjU, reason: not valid java name */
    public final long m239getDisabled0d7_KjU() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: getEnabled-0d7_KjU, reason: not valid java name */
    public final long m240getEnabled0d7_KjU() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: getPressed-0d7_KjU, reason: not valid java name */
    public final long m241getPressed0d7_KjU() {
        return this.pressed;
    }

    public int hashCode() {
        return (((i0.y(this.enabled) * 31) + i0.y(this.pressed)) * 31) + i0.y(this.disabled);
    }

    @NotNull
    public String toString() {
        return "MAHyperionColorSelectionStates(enabled=" + i0.z(this.enabled) + ", pressed=" + i0.z(this.pressed) + ", disabled=" + i0.z(this.disabled) + ")";
    }

    private MAHyperionColorSelectionStates(long j, long j2, long j3) {
        this.enabled = j;
        this.pressed = j2;
        this.disabled = j3;
    }

    public /* synthetic */ MAHyperionColorSelectionStates(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? j : j2, (i & 4) != 0 ? j : j3, null);
    }
}
