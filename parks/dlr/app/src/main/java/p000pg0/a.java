package p000pg0;

import androidx.compose.ui.graphics.i0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import i1.z7;
import kotlin.Metadata;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.e;
import p001qg0.u;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/i0;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "codeBackground", "inlineCodeBackground", "dividerColor", "tableBackground", "Lqg0/u;", "a", "(JJJJJLn1/m;II)Lqg0/u;", "multiplatform-markdown-renderer-m3_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @NotNull
    public static final u a(long j, long j2, long j3, long j4, long j5, @Nullable m mVar, int i, int i2) {
        mVar.s(1349673078);
        long jY = (i2 & 1) != 0 ? z7.a.a(mVar, z7.b).y() : j;
        long jQ = (i2 & 2) != 0 ? i0.q(z7.a.a(mVar, z7.b).y(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : j2;
        long j6 = (i2 & 4) != 0 ? jQ : j3;
        long jQ2 = (i2 & 8) != 0 ? z7.a.a(mVar, z7.b).Q() : j4;
        long jQ3 = (i2 & 16) != 0 ? i0.q(z7.a.a(mVar, z7.b).y(), 0.02f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : j5;
        if (w.P()) {
            w.Y(1349673078, i, -1, "com.mikepenz.markdown.m3.markdownColor (MarkdownColors.kt:39)");
        }
        i0.a aVar = i0.b;
        e eVar = new e(jY, aVar.j(), aVar.j(), aVar.j(), jQ, j6, jQ2, aVar.j(), jQ3, null);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return eVar;
    }
}
