package lg0;

import j3.e;
import j3.h0;
import j3.l0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.e2;
import qg0.r;
import qg0.s;
import qg0.t;
import rg0.c;
import ro0.a;
import u3.h;
import u3.u;
import vo0.b;
import x3.x;

/* JADX INFO: renamed from: cj0.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lqg0/q;", "d", "(Ln1/m;I)Lqg0/q;", "Lro0/a;", "Lqo0/a;", "type", "c", "(Lro0/a;Lqo0/a;)Lro0/a;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalAnnotator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalAnnotator.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/InternalAnnotatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,63:1\n1282#2,6:64\n1869#3,2:70\n1416#4,6:72\n*S KotlinDebug\n*F\n+ 1 InternalAnnotator.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/InternalAnnotatorKt\n*L\n23#1:64,6\n51#1:70,2\n36#1:72,6\n*E\n"})
public final class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final a c(a aVar, qo0.a aVar2) {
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

    @NotNull
    public static final qg0.q d(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-1291729733, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.internalMarkdownAnnotator (InternalAnnotator.kt:22)");
        }
        r rVarA = s.a(true);
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = new Function3() { // from class: cj0.g
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Boolean.valueOf(q.e((e.b) obj, (String) obj2, (a) obj3));
                }
            };
            mVar.G(objN);
        }
        qg0.q qVarA = t.a(rVarA, (Function3) objN);
        if (w.P()) {
            w.X();
        }
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(e.b bVar, String str, a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$markdownAnnotator");
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "child");
        qo0.a type = aVar.getType();
        if (Intrinsics.areEqual(type, vo0.e.DOLLAR) || Intrinsics.areEqual(type, b.INLINE_MATH) || Intrinsics.areEqual(type, b.BLOCK_MATH)) {
            bVar.n(c.c(aVar, str));
            return true;
        }
        if (!Intrinsics.areEqual(type, qo0.c.IMAGE)) {
            return false;
        }
        int iV = bVar.v(new h0(0, 0, x3.w.a(zj0.a.e.a.e(), x.b.b()), (u3.s) null, (l0) null, (h) null, 0, 0, (u) null, 507, (DefaultConstructorMarker) null));
        try {
            a aVarC = c(aVar, qo0.c.LINK_DESTINATION);
            if (aVarC != null) {
                e2.a(bVar, "MARKDOWN_IMAGE_URL", c.c(aVarC, str));
                Unit unit = Unit.INSTANCE;
            }
            return true;
        } finally {
            bVar.s(iV);
        }
    }
}
