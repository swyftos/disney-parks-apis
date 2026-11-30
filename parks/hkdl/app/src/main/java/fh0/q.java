package fh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import g3.c0;
import g3.e;
import g3.g0;
import kh0.r;
import kh0.s;
import kh0.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lh0.c;
import o0.e2;
import oo0.a;
import r3.h;
import r3.u;
import so0.b;
import u3.w;
import u3.x;

/* JADX INFO: renamed from: sj0.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkh0/q;", "d", "(Landroidx/compose/runtime/Composer;I)Lkh0/q;", "Loo0/a;", "Lno0/a;", "type", "c", "(Loo0/a;Lno0/a;)Loo0/a;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalAnnotator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalAnnotator.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/InternalAnnotatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,63:1\n1282#2,6:64\n1869#3,2:70\n1416#4,6:72\n*S KotlinDebug\n*F\n+ 1 InternalAnnotator.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/InternalAnnotatorKt\n*L\n23#1:64,6\n51#1:70,2\n36#1:72,6\n*E\n"})
public final class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final a c(a aVar, no0.a aVar2) {
        for (a aVar3 : aVar.getChildren()) {
            if (Intrinsics.areEqual(aVar3.getType(), aVar2)) {
                return aVar3;
            }
            a aVarC = c(aVar3, aVar2);
            if (aVarC != null) {
                return aVarC;
            }
        }
        return null;
    }

    public static final kh0.q d(Composer composer, int i) {
        if (d.P()) {
            d.Y(-1291729733, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.internalMarkdownAnnotator (InternalAnnotator.kt:22)");
        }
        r rVarA = s.a(true);
        Object objO = composer.O();
        if (objO == Composer.a.a()) {
            objO = new Function3() { // from class: sj0.g
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Boolean.valueOf(q.e((e.b) obj, (String) obj2, (a) obj3));
                }
            };
            composer.I(objO);
        }
        kh0.q qVarA = t.a(rVarA, (Function3) objO);
        if (d.P()) {
            d.X();
        }
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(e.b bVar, String str, a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$markdownAnnotator");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "child");
        no0.a type = aVar.getType();
        if (Intrinsics.areEqual(type, so0.e.g) || Intrinsics.areEqual(type, b.f) || Intrinsics.areEqual(type, b.g)) {
            bVar.m(c.c(aVar, str));
            return true;
        }
        if (!Intrinsics.areEqual(type, no0.c.v)) {
            return false;
        }
        int iU = bVar.u(new c0(0, 0, w.a(pk0.a.e.a.e(), x.b.b()), (r3.s) null, (g0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
        try {
            a aVarC = c(aVar, no0.c.p);
            if (aVarC != null) {
                e2.a(bVar, "MARKDOWN_IMAGE_URL", c.c(aVarC, str));
                Unit unit = Unit.INSTANCE;
            }
            return true;
        } finally {
            bVar.r(iU);
        }
    }
}
