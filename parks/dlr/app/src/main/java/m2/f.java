package m2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010J=\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lm2/f;", "", "<init>", "()V", "a", "()Lm2/f;", "", "x", "y", "h", "(FF)Lm2/f;", "f", "dx", "dy", "g", "d", "(F)Lm2/f;", "e", "i", "j", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "b", "(FFFFFF)Lm2/f;", "Ljava/util/ArrayList;", "Lm2/h;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "_nodes", "", "c", "()Ljava/util/List;", "nodes", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList<h> _nodes = new ArrayList<>(32);

    @NotNull
    public final f a() {
        this._nodes.add(h.b.f19215c);
        return this;
    }

    @NotNull
    public final f b(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3) {
        this._nodes.add(new h.RelativeCurveTo(dx1, dy1, dx2, dy2, dx3, dy3));
        return this;
    }

    @NotNull
    public final List<h> c() {
        return this._nodes;
    }

    @NotNull
    public final f d(float x5) {
        this._nodes.add(new h.HorizontalTo(x5));
        return this;
    }

    @NotNull
    public final f e(float dx) {
        this._nodes.add(new h.RelativeHorizontalTo(dx));
        return this;
    }

    @NotNull
    public final f f(float x5, float y5) {
        this._nodes.add(new h.LineTo(x5, y5));
        return this;
    }

    @NotNull
    public final f g(float dx, float dy) {
        this._nodes.add(new h.RelativeLineTo(dx, dy));
        return this;
    }

    @NotNull
    public final f h(float x5, float y5) {
        this._nodes.add(new h.MoveTo(x5, y5));
        return this;
    }

    @NotNull
    public final f i(float y5) {
        this._nodes.add(new h.VerticalTo(y5));
        return this;
    }

    @NotNull
    public final f j(float dy) {
        this._nodes.add(new h.RelativeVerticalTo(dy));
        return this;
    }
}
