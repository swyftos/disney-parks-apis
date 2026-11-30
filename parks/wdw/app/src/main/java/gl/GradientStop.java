package gl;

import androidx.compose.ui.graphics.i0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.d, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgl/d;", C4Constants.LogDomain.DEFAULT, "Landroidx/compose/ui/graphics/i0;", "color", C4Constants.LogDomain.DEFAULT, "position", "<init>", "(JFLkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "F", "getPosition", "()F", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GradientStop {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long color;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float position;

    public /* synthetic */ GradientStop(long j, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GradientStop)) {
            return false;
        }
        GradientStop gradientStop = (GradientStop) other;
        return i0.s(this.color, gradientStop.color) && Float.compare(this.position, gradientStop.position) == 0;
    }

    public int hashCode() {
        return (i0.y(this.color) * 31) + Float.hashCode(this.position);
    }

    @NotNull
    public String toString() {
        return "GradientStop(color=" + i0.z(this.color) + ", position=" + this.position + ")";
    }

    private GradientStop(long j, float f) {
        this.color = j;
        this.position = f;
    }
}
