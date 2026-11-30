package ak;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nViewLightMaskingResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLightMaskingResolver.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/masking/ViewLightMaskingResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1855#2,2:115\n*S KotlinDebug\n*F\n+ 1 ViewLightMaskingResolver.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/masking/ViewLightMaskingResolver\n*L\n58#1:115,2\n*E\n"})
public final class nm {

    @NotNull
    public final ah a;

    @NotNull
    public lf b;

    public nm(@NotNull ah ahVar) {
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        this.a = ahVar;
        this.b = lf.b;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0095  */
    /* JADX WARN: Code duplicated, block: B:23:0x0155  */
    public final void a(@NotNull yi.c cVar, @Nullable yi.c cVar2) {
        wh whVarA;
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.getText() != null) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            if (cVar.getEditableText() == null && cVar.getErrorText() == null && cVar.getHintText() == null) {
                wh.a aVar = wh.a.a;
                lf lfVar = this.b;
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                Intrinsics.checkNotNullParameter(lfVar, "forceMaskingSource");
                wh whVarA2 = hi.a(aVar, new y8(lfVar));
                ah ahVar = this.a;
                Intrinsics.checkNotNullParameter(whVarA2, "<this>");
                Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
                wh whVarA3 = hi.a(whVarA2, new a8(ahVar));
                ah ahVar2 = this.a;
                Intrinsics.checkNotNullParameter(whVarA3, "<this>");
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                Intrinsics.checkNotNullParameter(ahVar2, "sessionReplayConfiguration");
                wh whVarA4 = hi.a(whVarA3, new w9(ahVar2, cVar));
                Intrinsics.checkNotNullParameter(whVarA4, "<this>");
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                wh whVarA5 = hi.a(whVarA4, new ha(cVar));
                Intrinsics.checkNotNullParameter(whVarA5, "<this>");
                wh whVarA6 = hi.a(whVarA5, new l9(cVar2));
                ah ahVar3 = this.a;
                Intrinsics.checkNotNullParameter(whVarA6, "<this>");
                Intrinsics.checkNotNullParameter(ahVar3, "sessionReplayConfiguration");
                whVarA = hi.a(whVarA6, new e6(ahVar3));
            } else {
                Intrinsics.checkNotNullParameter(cVar, "<this>");
                if (cVar.getEditableText() == null || cVar.getErrorText() != null || cVar.getHintText() != null) {
                    wh.a aVar2 = wh.a.a;
                    lf lfVar2 = this.b;
                    Intrinsics.checkNotNullParameter(aVar2, "<this>");
                    Intrinsics.checkNotNullParameter(lfVar2, "forceMaskingSource");
                    wh whVarA7 = hi.a(aVar2, new y8(lfVar2));
                    ah ahVar4 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA7, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar4, "sessionReplayConfiguration");
                    wh whVarA8 = hi.a(whVarA7, new a8(ahVar4));
                    ah ahVar5 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA8, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar5, "sessionReplayConfiguration");
                    wh whVarA9 = hi.a(whVarA8, new m8(ahVar5));
                    Intrinsics.checkNotNullParameter(whVarA9, "<this>");
                    Intrinsics.checkNotNullParameter(cVar, "viewLight");
                    wh whVarA10 = hi.a(whVarA9, new ha(cVar));
                    Intrinsics.checkNotNullParameter(whVarA10, "<this>");
                    wh whVarA11 = hi.a(whVarA10, new l9(cVar2));
                    ah ahVar6 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA11, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar6, "sessionReplayConfiguration");
                    whVarA = hi.a(whVarA11, new t5(ahVar6));
                } else if (cVar.getIsImage()) {
                    wh.a aVar3 = wh.a.a;
                    lf lfVar3 = this.b;
                    Intrinsics.checkNotNullParameter(aVar3, "<this>");
                    Intrinsics.checkNotNullParameter(lfVar3, "forceMaskingSource");
                    wh whVarA12 = hi.a(aVar3, new y8(lfVar3));
                    ah ahVar7 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA12, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar7, "sessionReplayConfiguration");
                    wh whVarA13 = hi.a(whVarA12, new p6(ahVar7));
                    Intrinsics.checkNotNullParameter(whVarA13, "<this>");
                    Intrinsics.checkNotNullParameter(cVar, "viewLight");
                    wh whVarA14 = hi.a(whVarA13, new ha(cVar));
                    Intrinsics.checkNotNullParameter(whVarA14, "<this>");
                    wh whVarA15 = hi.a(whVarA14, new l9(cVar2));
                    ah ahVar8 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA15, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar8, "sessionReplayConfiguration");
                    wh whVarA16 = hi.a(whVarA15, new o7(ahVar8));
                    ah ahVar9 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA16, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar9, "sessionReplayConfiguration");
                    whVarA = hi.a(whVarA16, new t5(ahVar9));
                } else {
                    wh.a aVar4 = wh.a.a;
                    lf lfVar4 = this.b;
                    Intrinsics.checkNotNullParameter(aVar4, "<this>");
                    Intrinsics.checkNotNullParameter(lfVar4, "forceMaskingSource");
                    wh whVarA17 = hi.a(aVar4, new y8(lfVar4));
                    Intrinsics.checkNotNullParameter(whVarA17, "<this>");
                    Intrinsics.checkNotNullParameter(cVar, "viewLight");
                    wh whVarA18 = hi.a(whVarA17, new ha(cVar));
                    Intrinsics.checkNotNullParameter(whVarA18, "<this>");
                    wh whVarA19 = hi.a(whVarA18, new l9(cVar2));
                    ah ahVar10 = this.a;
                    Intrinsics.checkNotNullParameter(whVarA19, "<this>");
                    Intrinsics.checkNotNullParameter(ahVar10, "sessionReplayConfiguration");
                    whVarA = hi.a(whVarA19, new t5(ahVar10));
                }
            }
        } else {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            if (cVar.getEditableText() == null) {
                wh.a aVar5 = wh.a.a;
                lf lfVar5 = this.b;
                Intrinsics.checkNotNullParameter(aVar5, "<this>");
                Intrinsics.checkNotNullParameter(lfVar5, "forceMaskingSource");
                wh whVarA20 = hi.a(aVar5, new y8(lfVar5));
                ah ahVar11 = this.a;
                Intrinsics.checkNotNullParameter(whVarA20, "<this>");
                Intrinsics.checkNotNullParameter(ahVar11, "sessionReplayConfiguration");
                wh whVarA21 = hi.a(whVarA20, new a8(ahVar11));
                ah ahVar12 = this.a;
                Intrinsics.checkNotNullParameter(whVarA21, "<this>");
                Intrinsics.checkNotNullParameter(ahVar12, "sessionReplayConfiguration");
                wh whVarA22 = hi.a(whVarA21, new m8(ahVar12));
                Intrinsics.checkNotNullParameter(whVarA22, "<this>");
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                wh whVarA110 = hi.a(whVarA22, new ha(cVar));
                Intrinsics.checkNotNullParameter(whVarA110, "<this>");
                wh whVarA111 = hi.a(whVarA110, new l9(cVar2));
                ah ahVar13 = this.a;
                Intrinsics.checkNotNullParameter(whVarA111, "<this>");
                Intrinsics.checkNotNullParameter(ahVar13, "sessionReplayConfiguration");
                whVarA = hi.a(whVarA111, new t5(ahVar13));
            } else {
                wh.a aVar6 = wh.a.a;
                lf lfVar6 = this.b;
                Intrinsics.checkNotNullParameter(aVar6, "<this>");
                Intrinsics.checkNotNullParameter(lfVar6, "forceMaskingSource");
                wh whVarA23 = hi.a(aVar6, new y8(lfVar6));
                ah ahVar14 = this.a;
                Intrinsics.checkNotNullParameter(whVarA23, "<this>");
                Intrinsics.checkNotNullParameter(ahVar14, "sessionReplayConfiguration");
                wh whVarA24 = hi.a(whVarA23, new a8(ahVar14));
                ah ahVar15 = this.a;
                Intrinsics.checkNotNullParameter(whVarA24, "<this>");
                Intrinsics.checkNotNullParameter(ahVar15, "sessionReplayConfiguration");
                wh whVarA25 = hi.a(whVarA24, new m8(ahVar15));
                Intrinsics.checkNotNullParameter(whVarA25, "<this>");
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                wh whVarA112 = hi.a(whVarA25, new ha(cVar));
                Intrinsics.checkNotNullParameter(whVarA112, "<this>");
                wh whVarA113 = hi.a(whVarA112, new l9(cVar2));
                ah ahVar16 = this.a;
                Intrinsics.checkNotNullParameter(whVarA113, "<this>");
                Intrinsics.checkNotNullParameter(ahVar16, "sessionReplayConfiguration");
                whVarA = hi.a(whVarA113, new t5(ahVar16));
            }
        }
        if (!Intrinsics.areEqual(whVarA, wh.a.a)) {
            if (whVarA instanceof wh.b) {
                cVar.e0(Boolean.TRUE);
                cVar.f0(((wh.b) whVarA).a);
            } else if (whVarA instanceof wh.c) {
                cVar.e0(Boolean.FALSE);
                cVar.f0(((wh.c) whVarA).a);
            }
        }
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            a((yi.c) it.next(), cVar);
        }
    }
}
