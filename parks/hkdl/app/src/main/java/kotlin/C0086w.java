package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.coroutines.InMobileRootLogCallback;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: renamed from: kh0.w, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lu3/h;", "dividerThickness", "codeBackgroundCornerSize", "blockQuoteThickness", "tableMaxWidth", "tableCellWidth", "tableCellPadding", "tableCornerSize", "Lkh0/v;", "a", "(FFFFFFFLandroidx/compose/runtime/Composer;II)Lkh0/v;", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownDimens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownDimens.kt\ncom/mikepenz/markdown/model/MarkdownDimensKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,47:1\n113#2:48\n113#2:49\n113#2:50\n113#2:51\n113#2:52\n113#2:53\n*S KotlinDebug\n*F\n+ 1 MarkdownDimens.kt\ncom/mikepenz/markdown/model/MarkdownDimensKt\n*L\n31#1:48\n32#1:49\n33#1:50\n35#1:51\n36#1:52\n37#1:53\n*E\n"})
public final class C0086w {
    public static final v a(float f, float f2, float f3, float f4, float f5, float f6, float f7, Composer composer, int i, int i2) {
        composer.v(1463461627);
        if ((i2 & 1) != 0) {
            f = h.h(1);
        }
        float f8 = f;
        if ((i2 & 2) != 0) {
            f2 = h.h(8);
        }
        float f9 = f2;
        if ((i2 & 4) != 0) {
            f3 = h.h(2);
        }
        float f10 = f3;
        if ((i2 & 8) != 0) {
            f4 = h.b.c();
        }
        float f11 = f4;
        float fH = (i2 & 16) != 0 ? h.h(160) : f5;
        float fH2 = (i2 & 32) != 0 ? h.h(16) : f6;
        float fH3 = (i2 & 64) != 0 ? h.h(8) : f7;
        if (d.P()) {
            d.Y(1463461627, i, -1, "com.mikepenz.markdown.model.markdownDimens (MarkdownDimens.kt:37)");
        }
        f fVar = new f(f8, f9, f10, f11, fH, fH2, fH3, null);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return fVar;
    }
}
