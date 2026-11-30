package x2;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lx2/v;", "", "", "Lx2/h0;", "x", "()Ljava/util/List;", "Lx2/r;", "p", "()Lx2/r;", "coordinates", "", "v", "()Z", "isPlaced", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "t", "isAttached", "", "w", "()I", "semanticsId", "y", "isDeactivated", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface v {
    @NotNull
    x3.d getDensity();

    @NotNull
    x3.t getLayoutDirection();

    @NotNull
    r p();

    boolean t();

    boolean v();

    /* JADX INFO: renamed from: w */
    int getSemanticsId();

    @NotNull
    List<ModifierInfo> x();

    /* JADX INFO: renamed from: y */
    default boolean getIsDeactivated() {
        return false;
    }
}
