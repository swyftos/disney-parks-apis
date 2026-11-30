package j3;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001au\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b0\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u0010*\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"", "text", "Lj3/g3;", "style", "Lx3/b;", "constraints", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "", "Lj3/e$d;", "Lj3/p2;", "spanStyles", "Lj3/j0;", "placeholders", "", "maxLines", "Lu3/v;", "overflow", "Lj3/b0;", "a", "(Ljava/lang/String;Lj3/g3;JLx3/d;Ln3/m$b;Ljava/util/List;Ljava/util/List;II)Lj3/b0;", "Lj3/e0;", "paragraphIntrinsics", "c", "(Lj3/e0;JII)Lj3/b0;", "", "d", "(F)I", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g0 {
    @NotNull
    public static final b0 a(@NotNull String str, @NotNull TextStyle textStyle, long j6, @NotNull x3.d dVar, @NotNull n3.m.b bVar, @NotNull List<e.Range<SpanStyle>> list, @NotNull List<e.Range<Placeholder>> list2, int i6, int i7) {
        return r3.g.b(str, textStyle, list, list2, i6, i7, j6, dVar, bVar);
    }

    @NotNull
    public static final b0 c(@NotNull e0 e0Var, long j6, int i6, int i7) {
        return r3.g.a(e0Var, i6, i7, j6);
    }

    public static final int d(float f6) {
        return (int) Math.ceil(f6);
    }
}
