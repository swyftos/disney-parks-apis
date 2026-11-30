package ku;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ku.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lku/f;", "", "Landroidx/compose/ui/graphics/i0;", "color", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "fontWeight", "", "fontSize", "<init>", "(JLcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "a", "()J", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "c", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "I", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MALoaderTextStyleConfiguration {
    public static final int $stable = 0;
    private final long color;
    private final int fontSize;

    @NotNull
    private final MAHyperionTypography.HyperionFontWeight fontWeight;

    public /* synthetic */ MALoaderTextStyleConfiguration(long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, hyperionFontWeight, i);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MALoaderTextStyleConfiguration)) {
            return false;
        }
        MALoaderTextStyleConfiguration mALoaderTextStyleConfiguration = (MALoaderTextStyleConfiguration) other;
        return i0.s(this.color, mALoaderTextStyleConfiguration.color) && this.fontWeight == mALoaderTextStyleConfiguration.fontWeight && this.fontSize == mALoaderTextStyleConfiguration.fontSize;
    }

    public int hashCode() {
        return (((i0.y(this.color) * 31) + this.fontWeight.hashCode()) * 31) + Integer.hashCode(this.fontSize);
    }

    @NotNull
    public String toString() {
        return "MALoaderTextStyleConfiguration(color=" + i0.z(this.color) + ", fontWeight=" + this.fontWeight + ", fontSize=" + this.fontSize + ")";
    }

    private MALoaderTextStyleConfiguration(long j, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i) {
        Intrinsics.checkNotNullParameter(hyperionFontWeight, "fontWeight");
        this.color = j;
        this.fontWeight = hyperionFontWeight;
        this.fontSize = i;
    }
}
