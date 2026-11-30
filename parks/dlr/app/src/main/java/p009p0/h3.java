package p009p0;

import j3.SpanStyle;
import j3.e;
import j3.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, d2 = {"Lp0/h3;", "", "Lj3/e;", "initialText", "<init>", "(Lj3/e;)V", "Lj3/e$d;", "Lj3/p;", "linkRange", "Lj3/p2;", "newStyle", "", "c", "(Lj3/e$d;Lj3/p2;)V", "a", "Lj3/e;", "b", "()Lj3/e;", "setStyledText", "styledText", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e initialText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private e styledText;

    public h3(@NotNull e eVar) {
        this.initialText = eVar;
        this.styledText = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.Range d(Ref.BooleanRef booleanRef, e.Range range, SpanStyle spanStyle, e.Range range2) {
        e.Range range3;
        e.Range range4;
        if (booleanRef.element && (range2.g() instanceof SpanStyle) && range2.h() == range.h() && range2.f() == range.f()) {
            range3 = new e.Range(spanStyle == null ? new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null) : spanStyle, range2.h(), range2.f());
            range4 = range2;
        } else {
            range3 = range2;
            range4 = range3;
        }
        booleanRef.element = Intrinsics.areEqual(range, range4);
        return range3;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getStyledText() {
        return this.styledText;
    }

    public final void c(@NotNull final e.Range<p> linkRange, @Nullable final SpanStyle newStyle) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.styledText = this.initialText.r(new Function1() { // from class: p0.g3
            public final Object invoke(Object obj) {
                return h3.d(booleanRef, linkRange, newStyle, (e.Range) obj);
            }
        });
    }
}
