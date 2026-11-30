package p001qg0;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qg0.f0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lx3/h;", "block", "list", "listItemTop", "listItemBottom", "indentList", "listIndent", "Landroidx/compose/foundation/layout/s2;", "codeBlock", "blockQuote", "blockQuoteText", "Landroidx/compose/foundation/layout/s2$a;", "blockQuoteBar", "Lqg0/e0;", "a", "(FFFFLx3/h;FLandroidx/compose/foundation/layout/s2;Landroidx/compose/foundation/layout/s2;Landroidx/compose/foundation/layout/s2;Landroidx/compose/foundation/layout/s2$a;Ln1/m;II)Lqg0/e0;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownPadding.kt\ncom/mikepenz/markdown/model/MarkdownPaddingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,66:1\n113#2:67\n113#2:68\n113#2:69\n113#2:70\n113#2:71\n113#2:72\n113#2:73\n113#2:74\n113#2:75\n*S KotlinDebug\n*F\n+ 1 MarkdownPadding.kt\ncom/mikepenz/markdown/model/MarkdownPaddingKt\n*L\n44#1:67\n45#1:68\n46#1:69\n47#1:70\n50#1:71\n51#1:72\n52#1:73\n53#1:74\n54#1:75\n*E\n"})
public final class h {
    @NotNull
    public static final e0 a(float f, float f2, float f3, float f4, @Nullable x3.h hVar, float f5, @Nullable s2 s2Var, @Nullable s2 s2Var2, @Nullable s2 s2Var3, @Nullable s2.a aVar, @Nullable m mVar, int i, int i2) {
        s2.a aVar2;
        mVar.s(-1184703318);
        float fH = (i2 & 1) != 0 ? x3.h.h(2) : f;
        float fH2 = (i2 & 2) != 0 ? x3.h.h(4) : f2;
        float fH3 = (i2 & 4) != 0 ? x3.h.h(4) : f3;
        float fH4 = (i2 & 8) != 0 ? x3.h.h(4) : f4;
        x3.h hVar2 = (i2 & 16) != 0 ? null : hVar;
        float fH5 = (i2 & 32) != 0 ? x3.h.h(8) : f5;
        s2 s2VarE = (i2 & 64) != 0 ? p2.e(x3.h.h(8)) : s2Var;
        s2 s2VarF = (i2 & Gestures.TYPE_LONG_PRESS) != 0 ? p2.f(x3.h.h(16), x3.h.h(0)) : s2Var2;
        s2 s2VarG = (i2 & 256) != 0 ? p2.g(0.0f, x3.h.h(4), 1, (Object) null) : s2Var3;
        if ((i2 & 512) != 0) {
            float f6 = 4;
            float f7 = 2;
            aVar2 = new s2.a(x3.h.h(f6), x3.h.h(f7), x3.h.h(f6), x3.h.h(f7), (DefaultConstructorMarker) null);
        } else {
            aVar2 = aVar;
        }
        if (w.P()) {
            w.Y(-1184703318, i, -1, "com.mikepenz.markdown.model.markdownPadding (MarkdownPadding.kt:54)");
        }
        if (hVar2 != null) {
            fH5 = hVar2.o();
        }
        i iVar = new i(fH, fH2, fH3, fH4, fH5, s2VarE, s2VarF, s2VarG, aVar2, null);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return iVar;
    }
}
