package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0085\u0001\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b6\u0010#¨\u00067"}, d2 = {"Li1/bc;", "", "Landroidx/compose/ui/graphics/i0;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "d", "(JJJJJJJJJJJJ)Li1/bc;", "", "enabled", "active", "a", "(ZZ)J", "checked", "c", "b", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getActiveContainerColor-0d7_KjU", "()J", "getActiveContentColor-0d7_KjU", "getActiveBorderColor-0d7_KjU", "getInactiveContainerColor-0d7_KjU", "e", "getInactiveContentColor-0d7_KjU", "f", "getInactiveBorderColor-0d7_KjU", "g", "getDisabledActiveContainerColor-0d7_KjU", "h", "getDisabledActiveContentColor-0d7_KjU", "i", "getDisabledActiveBorderColor-0d7_KjU", "j", "getDisabledInactiveContainerColor-0d7_KjU", "k", "getDisabledInactiveContentColor-0d7_KjU", "l", "getDisabledInactiveBorderColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,848:1\n646#2:849\n635#2:850\n646#2:851\n635#2:852\n646#2:853\n635#2:854\n646#2:855\n635#2:856\n646#2:857\n635#2:858\n646#2:859\n635#2:860\n646#2:861\n635#2:862\n646#2:863\n635#2:864\n646#2:865\n635#2:866\n646#2:867\n635#2:868\n646#2:869\n635#2:870\n646#2:871\n635#2:872\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonColors\n*L\n728#1:849\n728#1:850\n729#1:851\n729#1:852\n730#1:853\n730#1:854\n731#1:855\n731#1:856\n732#1:857\n732#1:858\n733#1:859\n733#1:860\n734#1:861\n734#1:862\n735#1:863\n735#1:864\n736#1:865\n736#1:866\n737#1:867\n737#1:868\n738#1:869\n738#1:870\n739#1:871\n739#1:872\n*E\n"})
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long activeContainerColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long activeContentColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long activeBorderColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long inactiveContainerColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long inactiveContentColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long inactiveBorderColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long disabledActiveContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long disabledActiveContentColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long disabledActiveBorderColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long disabledInactiveContainerColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long disabledInactiveContentColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long disabledInactiveBorderColor;

    public /* synthetic */ bc(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17);
    }

    public final long a(boolean enabled, boolean active) {
        if (enabled && active) {
            return this.activeBorderColor;
        }
        if (!enabled || active) {
            return (enabled || !active) ? this.disabledInactiveBorderColor : this.disabledActiveBorderColor;
        }
        return this.inactiveBorderColor;
    }

    public final long b(boolean enabled, boolean active) {
        if (enabled && active) {
            return this.activeContainerColor;
        }
        if (!enabled || active) {
            return (enabled || !active) ? this.disabledInactiveContainerColor : this.disabledActiveContainerColor;
        }
        return this.inactiveContainerColor;
    }

    public final long c(boolean enabled, boolean checked) {
        if (enabled && checked) {
            return this.activeContentColor;
        }
        if (!enabled || checked) {
            return (enabled || !checked) ? this.disabledInactiveContentColor : this.disabledActiveContentColor;
        }
        return this.inactiveContentColor;
    }

    @NotNull
    public final bc d(long activeContainerColor, long activeContentColor, long activeBorderColor, long inactiveContainerColor, long inactiveContentColor, long inactiveBorderColor, long disabledActiveContainerColor, long disabledActiveContentColor, long disabledActiveBorderColor, long disabledInactiveContainerColor, long disabledInactiveContentColor, long disabledInactiveBorderColor) {
        return new bc(activeContainerColor != 16 ? activeContainerColor : this.activeContainerColor, activeContentColor != 16 ? activeContentColor : this.activeContentColor, activeBorderColor != 16 ? activeBorderColor : this.activeBorderColor, inactiveContainerColor != 16 ? inactiveContainerColor : this.inactiveContainerColor, inactiveContentColor != 16 ? inactiveContentColor : this.inactiveContentColor, inactiveBorderColor != 16 ? inactiveBorderColor : this.inactiveBorderColor, disabledActiveContainerColor != 16 ? disabledActiveContainerColor : this.disabledActiveContainerColor, disabledActiveContentColor != 16 ? disabledActiveContentColor : this.disabledActiveContentColor, disabledActiveBorderColor != 16 ? disabledActiveBorderColor : this.disabledActiveBorderColor, disabledInactiveContainerColor != 16 ? disabledInactiveContainerColor : this.disabledInactiveContainerColor, disabledInactiveContentColor != 16 ? disabledInactiveContentColor : this.disabledInactiveContentColor, disabledInactiveBorderColor != 16 ? disabledInactiveBorderColor : this.disabledInactiveBorderColor, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || bc.class != other.getClass()) {
            return false;
        }
        bc bcVar = (bc) other;
        return i0.s(this.activeBorderColor, bcVar.activeBorderColor) && i0.s(this.activeContentColor, bcVar.activeContentColor) && i0.s(this.activeContainerColor, bcVar.activeContainerColor) && i0.s(this.inactiveBorderColor, bcVar.inactiveBorderColor) && i0.s(this.inactiveContentColor, bcVar.inactiveContentColor) && i0.s(this.inactiveContainerColor, bcVar.inactiveContainerColor) && i0.s(this.disabledActiveBorderColor, bcVar.disabledActiveBorderColor) && i0.s(this.disabledActiveContentColor, bcVar.disabledActiveContentColor) && i0.s(this.disabledActiveContainerColor, bcVar.disabledActiveContainerColor) && i0.s(this.disabledInactiveBorderColor, bcVar.disabledInactiveBorderColor) && i0.s(this.disabledInactiveContentColor, bcVar.disabledInactiveContentColor) && i0.s(this.disabledInactiveContainerColor, bcVar.disabledInactiveContainerColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((i0.y(this.activeBorderColor) * 31) + i0.y(this.activeContentColor)) * 31) + i0.y(this.activeContainerColor)) * 31) + i0.y(this.inactiveBorderColor)) * 31) + i0.y(this.inactiveContentColor)) * 31) + i0.y(this.inactiveContainerColor)) * 31) + i0.y(this.disabledActiveBorderColor)) * 31) + i0.y(this.disabledActiveContentColor)) * 31) + i0.y(this.disabledActiveContainerColor)) * 31) + i0.y(this.disabledInactiveBorderColor)) * 31) + i0.y(this.disabledInactiveContentColor)) * 31) + i0.y(this.disabledInactiveContainerColor);
    }

    private bc(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.activeContainerColor = j6;
        this.activeContentColor = j7;
        this.activeBorderColor = j8;
        this.inactiveContainerColor = j9;
        this.inactiveContentColor = j10;
        this.inactiveBorderColor = j11;
        this.disabledActiveContainerColor = j12;
        this.disabledActiveContentColor = j13;
        this.disabledActiveBorderColor = j14;
        this.disabledInactiveContainerColor = j15;
        this.disabledInactiveContentColor = j16;
        this.disabledInactiveBorderColor = j17;
    }
}
