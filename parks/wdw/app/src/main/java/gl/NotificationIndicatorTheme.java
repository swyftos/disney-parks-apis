package gl;

import androidx.compose.ui.graphics.i0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.f, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001c"}, d2 = {"Lgl/f;", C4Constants.LogDomain.DEFAULT, "Landroidx/compose/ui/graphics/i0;", "alertBackgroundColor", C4Constants.LogDomain.DEFAULT, "xSmallMinWidth", "xSmallMinHeight", "cornerRadius", "<init>", "(JFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "F", "d", "()F", "c", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NotificationIndicatorTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long alertBackgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float xSmallMinWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float xSmallMinHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float cornerRadius;

    public /* synthetic */ NotificationIndicatorTheme(long j, float f, float f2, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f, f2, f3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAlertBackgroundColor() {
        return this.alertBackgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getXSmallMinHeight() {
        return this.xSmallMinHeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getXSmallMinWidth() {
        return this.xSmallMinWidth;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationIndicatorTheme)) {
            return false;
        }
        NotificationIndicatorTheme notificationIndicatorTheme = (NotificationIndicatorTheme) other;
        return i0.s(this.alertBackgroundColor, notificationIndicatorTheme.alertBackgroundColor) && Float.compare(this.xSmallMinWidth, notificationIndicatorTheme.xSmallMinWidth) == 0 && Float.compare(this.xSmallMinHeight, notificationIndicatorTheme.xSmallMinHeight) == 0 && Float.compare(this.cornerRadius, notificationIndicatorTheme.cornerRadius) == 0;
    }

    public int hashCode() {
        return (((((i0.y(this.alertBackgroundColor) * 31) + Float.hashCode(this.xSmallMinWidth)) * 31) + Float.hashCode(this.xSmallMinHeight)) * 31) + Float.hashCode(this.cornerRadius);
    }

    @NotNull
    public String toString() {
        return "NotificationIndicatorTheme(alertBackgroundColor=" + i0.z(this.alertBackgroundColor) + ", xSmallMinWidth=" + this.xSmallMinWidth + ", xSmallMinHeight=" + this.xSmallMinHeight + ", cornerRadius=" + this.cornerRadius + ")";
    }

    private NotificationIndicatorTheme(long j, float f, float f2, float f3) {
        this.alertBackgroundColor = j;
        this.xSmallMinWidth = f;
        this.xSmallMinHeight = f2;
        this.cornerRadius = f3;
    }
}
