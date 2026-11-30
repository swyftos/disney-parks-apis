package r3;

import j3.Placeholder;
import j3.TextStyle;
import j3.b0;
import j3.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"", "text", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "Lj3/j0;", "placeholders", "", "maxLines", "Lu3/v;", "overflow", "Lx3/b;", "constraints", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "Lj3/b0;", "b", "(Ljava/lang/String;Lj3/g3;Ljava/util/List;Ljava/util/List;IIJLx3/d;Ln3/m$b;)Lj3/b0;", "Lj3/e0;", "paragraphIntrinsics", "a", "(Lj3/e0;IIJ)Lj3/b0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "AndroidParagraph_androidKt")
public final class g {
    @NotNull
    public static final b0 a(@NotNull e0 e0Var, int i6, int i7, long j6) {
        Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new j3.b((e) e0Var, i6, i7, j6, null);
    }

    @NotNull
    public static final b0 b(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, @NotNull List<j3.e.Range<Placeholder>> list2, int i6, int i7, long j6, @NotNull x3.d dVar, @NotNull n3.m.b bVar) {
        return new j3.b(new e(str, textStyle, list, list2, bVar, dVar), i6, i7, j6, null);
    }
}
