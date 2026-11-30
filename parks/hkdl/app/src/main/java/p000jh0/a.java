package p000jh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import com.coroutines.InMobileRootLogCallback;
import g1.u7;
import kotlin.Metadata;
import kotlin.e;
import kotlin.u;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "text", "codeBackground", "inlineCodeBackground", "dividerColor", "tableBackground", "Lkh0/u;", "a", "(JJJJJLandroidx/compose/runtime/Composer;II)Lkh0/u;", "multiplatform-markdown-renderer-m3_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class a {
    public static final u a(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        composer.v(1349673078);
        long jV = (i2 & 1) != 0 ? u7.a.a(composer, u7.b).v() : j;
        long jP = (i2 & 2) != 0 ? i0.p(u7.a.a(composer, u7.b).v(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : j2;
        long j6 = (i2 & 4) != 0 ? jP : j3;
        long jN = (i2 & 8) != 0 ? u7.a.a(composer, u7.b).N() : j4;
        long jP2 = (i2 & 16) != 0 ? i0.p(u7.a.a(composer, u7.b).v(), 0.02f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : j5;
        if (d.P()) {
            d.Y(1349673078, i, -1, "com.mikepenz.markdown.m3.markdownColor (MarkdownColors.kt:39)");
        }
        i0.a aVar = i0.b;
        e eVar = new e(jV, aVar.i(), aVar.i(), aVar.i(), jP, j6, jN, aVar.i(), jP2, null);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return eVar;
    }
}
