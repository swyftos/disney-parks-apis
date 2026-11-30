package p001d0;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import t2.o;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Ld0/m1;", "", "Lt2/o;", NotificationCompat.CATEGORY_EVENT, "", "c", "(Lt2/o;)Z", "Lx3/d;", "Lx3/r;", "bounds", "Lh2/e;", "b", "(Lx3/d;Lt2/o;J)J", "a", "()Z", "isSmoothScrollingEnabled", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface m1 {
    default boolean a() {
        return true;
    }

    long b(@NotNull d dVar, @NotNull o oVar, long j6);

    default boolean c(@NotNull o event) {
        return false;
    }
}
