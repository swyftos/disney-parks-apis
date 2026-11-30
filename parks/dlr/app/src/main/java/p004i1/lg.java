package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010#R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b6\u0010#¨\u00067"}, d2 = {"Li1/lg;", "", "Landroidx/compose/ui/graphics/i0;", "clockDialColor", "selectorColor", "containerColor", "periodSelectorBorderColor", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "<init>", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "selected", "e", "(Z)J", "f", "g", "h", "a", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "b", "()J", "d", "c", "getContainerColor-0d7_KjU", "getClockDialSelectedContentColor-0d7_KjU", "getClockDialUnselectedContentColor-0d7_KjU", "getPeriodSelectorSelectedContainerColor-0d7_KjU", "getPeriodSelectorUnselectedContainerColor-0d7_KjU", "i", "getPeriodSelectorSelectedContentColor-0d7_KjU", "j", "getPeriodSelectorUnselectedContentColor-0d7_KjU", "k", "getTimeSelectorSelectedContainerColor-0d7_KjU", "l", "getTimeSelectorUnselectedContainerColor-0d7_KjU", "m", "getTimeSelectorSelectedContentColor-0d7_KjU", "n", "getTimeSelectorUnselectedContentColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2144:1\n646#2:2145\n635#2:2146\n646#2:2147\n635#2:2148\n646#2:2149\n635#2:2150\n646#2:2151\n635#2:2152\n646#2:2153\n635#2:2154\n646#2:2155\n635#2:2156\n646#2:2157\n635#2:2158\n646#2:2159\n635#2:2160\n646#2:2161\n635#2:2162\n646#2:2163\n635#2:2164\n646#2:2165\n635#2:2166\n646#2:2167\n635#2:2168\n646#2:2169\n635#2:2170\n646#2:2171\n635#2:2172\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerColors\n*L\n454#1:2145\n454#1:2146\n455#1:2147\n455#1:2148\n456#1:2149\n456#1:2150\n457#1:2151\n457#1:2152\n458#1:2153\n458#1:2154\n459#1:2155\n459#1:2156\n460#1:2157\n460#1:2158\n463#1:2159\n463#1:2160\n466#1:2161\n466#1:2162\n469#1:2163\n469#1:2164\n472#1:2165\n472#1:2166\n475#1:2167\n475#1:2168\n478#1:2169\n478#1:2170\n479#1:2171\n479#1:2172\n*E\n"})
public final class lg {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long clockDialColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long selectorColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long periodSelectorBorderColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long clockDialSelectedContentColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long clockDialUnselectedContentColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long periodSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long periodSelectorUnselectedContainerColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long periodSelectorSelectedContentColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long periodSelectorUnselectedContentColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long timeSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long timeSelectorUnselectedContainerColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long timeSelectorSelectedContentColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final long timeSelectorUnselectedContentColor;

    public /* synthetic */ lg(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    public final long a(boolean selected) {
        return selected ? this.clockDialSelectedContentColor : this.clockDialUnselectedContentColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getClockDialColor() {
        return this.clockDialColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getPeriodSelectorBorderColor() {
        return this.periodSelectorBorderColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSelectorColor() {
        return this.selectorColor;
    }

    public final long e(boolean selected) {
        return selected ? this.periodSelectorSelectedContainerColor : this.periodSelectorUnselectedContainerColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || lg.class != other.getClass()) {
            return false;
        }
        lg lgVar = (lg) other;
        return i0.s(this.clockDialColor, lgVar.clockDialColor) && i0.s(this.selectorColor, lgVar.selectorColor) && i0.s(this.containerColor, lgVar.containerColor) && i0.s(this.periodSelectorBorderColor, lgVar.periodSelectorBorderColor) && i0.s(this.periodSelectorSelectedContainerColor, lgVar.periodSelectorSelectedContainerColor) && i0.s(this.periodSelectorUnselectedContainerColor, lgVar.periodSelectorUnselectedContainerColor) && i0.s(this.periodSelectorSelectedContentColor, lgVar.periodSelectorSelectedContentColor) && i0.s(this.periodSelectorUnselectedContentColor, lgVar.periodSelectorUnselectedContentColor) && i0.s(this.timeSelectorSelectedContainerColor, lgVar.timeSelectorSelectedContainerColor) && i0.s(this.timeSelectorUnselectedContainerColor, lgVar.timeSelectorUnselectedContainerColor) && i0.s(this.timeSelectorSelectedContentColor, lgVar.timeSelectorSelectedContentColor) && i0.s(this.timeSelectorUnselectedContentColor, lgVar.timeSelectorUnselectedContentColor);
    }

    public final long f(boolean selected) {
        return selected ? this.periodSelectorSelectedContentColor : this.periodSelectorUnselectedContentColor;
    }

    public final long g(boolean selected) {
        return selected ? this.timeSelectorSelectedContainerColor : this.timeSelectorUnselectedContainerColor;
    }

    public final long h(boolean selected) {
        return selected ? this.timeSelectorSelectedContentColor : this.timeSelectorUnselectedContentColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((i0.y(this.clockDialColor) * 31) + i0.y(this.selectorColor)) * 31) + i0.y(this.containerColor)) * 31) + i0.y(this.periodSelectorBorderColor)) * 31) + i0.y(this.periodSelectorSelectedContainerColor)) * 31) + i0.y(this.periodSelectorUnselectedContainerColor)) * 31) + i0.y(this.periodSelectorSelectedContentColor)) * 31) + i0.y(this.periodSelectorUnselectedContentColor)) * 31) + i0.y(this.timeSelectorSelectedContainerColor)) * 31) + i0.y(this.timeSelectorUnselectedContainerColor)) * 31) + i0.y(this.timeSelectorSelectedContentColor)) * 31) + i0.y(this.timeSelectorUnselectedContentColor);
    }

    private lg(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.clockDialColor = j6;
        this.selectorColor = j7;
        this.containerColor = j8;
        this.periodSelectorBorderColor = j9;
        this.clockDialSelectedContentColor = j10;
        this.clockDialUnselectedContentColor = j11;
        this.periodSelectorSelectedContainerColor = j12;
        this.periodSelectorUnselectedContainerColor = j13;
        this.periodSelectorSelectedContentColor = j14;
        this.periodSelectorUnselectedContentColor = j15;
        this.timeSelectorSelectedContainerColor = j16;
        this.timeSelectorUnselectedContainerColor = j17;
        this.timeSelectorSelectedContentColor = j18;
        this.timeSelectorUnselectedContentColor = j19;
    }
}
