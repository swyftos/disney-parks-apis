package og0;

import androidx.compose.ui.graphics.i0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.b3;
import j3.h0;
import j3.i3;
import j3.j3;
import j3.p;
import j3.p2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0004J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Log0/b;", "", "Lj3/b3;", "", "a", "(Lj3/b3;)V", "Lj3/e;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "b", "(Lj3/e;)Lj3/e;", "layoutResult", "Landroidx/compose/ui/graphics/i0;", "color", "d", "(Lj3/b3;Landroidx/compose/ui/graphics/i0;)V", "", "Log0/a;", "Ljava/util/List;", "painters", "Log0/e;", "c", "()Ljava/util/List;", "setDrawInstructions$multiplatform_markdown_renderer_release", "(Ljava/util/List;)V", "drawInstructions", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtendedSpans.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpans\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,114:1\n1565#2:115\n34#3,4:116\n269#3,3:120\n34#3,6:123\n272#3:129\n39#3:130\n34#3,6:131\n34#3,6:137\n34#3,6:143\n34#3,6:149\n34#3,4:155\n269#3,3:159\n34#3,6:162\n272#3:168\n39#3:169\n150#3,3:170\n34#3,6:173\n153#3:179\n*S KotlinDebug\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpans\n*L\n33#1:115\n45#1:116,4\n46#1:120,3\n46#1:123,6\n46#1:129\n45#1:130\n51#1:131,6\n54#1:137,6\n62#1:143,6\n66#1:149,6\n69#1:155,4\n70#1:159,3\n70#1:162,6\n70#1:168\n69#1:169\n84#1:170,3\n84#1:173,6\n84#1:179\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<a> painters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private List<? extends e> drawInstructions;

    private final void a(b3 b3Var) {
        if (b3Var.l().j().k("extended_spans_marker", 0, 0).isEmpty()) {
            throw new IllegalStateException("ExtendedSpans#extend(AnnotatedString) wasn't called for this Text().");
        }
    }

    @NotNull
    public final j3.e b(@NotNull j3.e text) {
        j3.e eVar = text;
        Intrinsics.checkNotNullParameter(eVar, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        bVar.n(eVar.l());
        bVar.d("extended_spans_marker", String.valueOf(hashCode()), 0, 0);
        List listH = eVar.h();
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            j3.e.d dVar = (j3.e.d) listH.get(i);
            List<a> list = this.painters;
            Object objG = dVar.g();
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                objG = list.get(i2).b((p2) objG, dVar.h(), dVar.f(), eVar, bVar);
            }
            bVar.f((p2) objG, dVar.h(), dVar.f());
        }
        List listF = eVar.f();
        int size3 = listF.size();
        for (int i3 = 0; i3 < size3; i3++) {
            j3.e.d dVar2 = (j3.e.d) listF.get(i3);
            bVar.e((h0) dVar2.g(), dVar2.h(), dVar2.f());
        }
        List listJ = eVar.j(0, eVar.length());
        int size4 = listJ.size();
        for (int i4 = 0; i4 < size4; i4++) {
            j3.e.d dVar3 = (j3.e.d) listJ.get(i4);
            bVar.d(dVar3.i(), (String) dVar3.g(), dVar3.h(), dVar3.f());
        }
        List listM = eVar.m(0, eVar.length());
        int size5 = listM.size();
        for (int i5 = 0; i5 < size5; i5++) {
            j3.e.d dVar4 = (j3.e.d) listM.get(i5);
            bVar.g((i3) dVar4.g(), dVar4.h(), dVar4.f());
        }
        List listN = eVar.n(0, eVar.length());
        int size6 = listN.size();
        for (int i6 = 0; i6 < size6; i6++) {
            j3.e.d dVar5 = (j3.e.d) listN.get(i6);
            bVar.h((j3) dVar5.g(), dVar5.h(), dVar5.f());
        }
        List listE = eVar.e(0, eVar.length());
        int size7 = listE.size();
        int i7 = 0;
        while (i7 < size7) {
            j3.e.d dVar6 = (j3.e.d) listE.get(i7);
            List<a> list2 = this.painters;
            Object objG2 = dVar6.g();
            int size8 = list2.size();
            int i8 = 0;
            while (i8 < size8) {
                objG2 = list2.get(i8).a((p) objG2, dVar6.h(), dVar6.f(), eVar, bVar);
                i8++;
                eVar = text;
            }
            p.b bVar2 = (p) objG2;
            if (bVar2 instanceof p.b) {
                bVar.c(bVar2, dVar6.h(), dVar6.f());
            } else if (bVar2 instanceof p.a) {
                bVar.b((p.a) bVar2, dVar6.h(), dVar6.f());
            }
            i7++;
            eVar = text;
        }
        return bVar.x();
    }

    @NotNull
    public final List<e> c() {
        return this.drawInstructions;
    }

    public final void d(@NotNull b3 layoutResult, @Nullable i0 color) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        a(layoutResult);
        List<a> list = this.painters;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i).c(layoutResult, color));
        }
        this.drawInstructions = arrayList;
    }
}
