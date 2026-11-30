package og0;

import androidx.compose.ui.graphics.i0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.b3;
import j3.p;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Log0/a;", "", "<init>", "()V", "Lj3/p2;", "span", "", "start", "end", "Lj3/e;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lj3/e$b;", "builder", "b", "(Lj3/p2;IILj3/e;Lj3/e$b;)Lj3/p2;", "Lj3/p;", "linkAnnotation", "a", "(Lj3/p;IILj3/e;Lj3/e$b;)Lj3/p;", "Lj3/b3;", "layoutResult", "Landroidx/compose/ui/graphics/i0;", "color", "Log0/e;", "c", "(Lj3/b3;Landroidx/compose/ui/graphics/i0;)Log0/e;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtendedSpanPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedSpanPainter.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpanPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Lists.kt\ncom/mikepenz/markdown/compose/extendedspans/internal/ListsKt\n*L\n1#1,107:1\n54#2:108\n85#3:109\n16#4,5:110\n*S KotlinDebug\n*F\n+ 1 ExtendedSpanPainter.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpanPainter\n*L\n75#1:108\n75#1:109\n86#1:110,5\n*E\n"})
public abstract class a {
    @NotNull
    public abstract p a(@NotNull p linkAnnotation, int start, int end, @NotNull j3.e text, @NotNull j3.e.b builder);

    @NotNull
    public abstract p2 b(@NotNull p2 span, int start, int end, @NotNull j3.e text, @NotNull j3.e.b builder);

    @NotNull
    public abstract e c(@NotNull b3 layoutResult, @Nullable i0 color);
}
