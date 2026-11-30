package q2;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lq2/a;", "", "Lh2/e;", "position", "", "uptimeMillis", "Lq2/d;", "type", "Landroid/view/MotionEvent;", "nativeEvent", "<init>", "(JJILandroid/view/MotionEvent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "getPosition-F1C5BW0", "()J", "b", "getUptimeMillis", "c", "I", "getType-LxEHWp8", "()I", "d", "Landroid/view/MotionEvent;", "getNativeEvent$ui_release", "()Landroid/view/MotionEvent;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long position;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long uptimeMillis;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final MotionEvent nativeEvent;

    public /* synthetic */ a(long j6, long j7, int i6, MotionEvent motionEvent, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, i6, motionEvent);
    }

    private a(long j6, long j7, int i6, MotionEvent motionEvent) {
        this.position = j6;
        this.uptimeMillis = j7;
        this.type = i6;
        this.nativeEvent = motionEvent;
    }
}
