package b1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b \u0010\u000eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Lb1/b1;", "", "Lb1/x;", "selectable", "b", "(Lb1/x;)Lb1/x;", "", "i", "(Lb1/x;)V", "", "f", "()J", "selectableId", "c", "(J)V", "Lx2/r;", "layoutCoordinates", "Lh2/e;", "startPosition", "Lb1/g0;", "adjustment", "", "isInTouchMode", "a", "(Lx2/r;JLb1/g0;Z)V", "newPosition", "previousPosition", "isStartHandle", "e", "(Lx2/r;JJZLb1/g0;Z)Z", "d", "()V", "h", "Landroidx/collection/x;", "Lb1/a0;", "g", "()Landroidx/collection/x;", "subselections", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface b1 {
    void a(@NotNull x2.r layoutCoordinates, long startPosition, @NotNull g0 adjustment, boolean isInTouchMode);

    @NotNull
    x b(@NotNull x selectable);

    void c(long selectableId);

    void d();

    boolean e(@NotNull x2.r layoutCoordinates, long newPosition, long previousPosition, boolean isStartHandle, @NotNull g0 adjustment, boolean isInTouchMode);

    long f();

    @NotNull
    androidx.collection.x<Selection> g();

    void h(long selectableId);

    void i(@NotNull x selectable);
}
