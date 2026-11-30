package i2;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import java.util.Iterator;
import kj0.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oj0.ChatFeedPagingState;
import w8.i0;
import x8.b;
import x8.c;

/* JADX INFO: renamed from: pj0.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u0010\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e0\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001b\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lln0/i;", "Lw8/i0;", "Lkj0/a;", "Lkotlin/Function1;", "Loj0/b;", "", "updateBlock", "Lx8/b;", "b", "(Lln0/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lx8/b;", "", "index", "g", "(Lx8/b;I)Lkj0/a;", "", "predicate", "c", "(Lx8/b;Lkotlin/jvm/functions/Function1;)Ljava/lang/Integer;", "", "entryId", "d", "(Lx8/b;Ljava/lang/String;)Ljava/lang/Integer;", "Llj0/a$b;", "h", "(Lx8/b;I)Llj0/a$b;", "f", "(Lx8/b;)Loj0/b;", "asState", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingChatFeedEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1#2:43\n360#3,7:44\n*S KotlinDebug\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt\n*L\n35#1:44,7\n*E\n"})
public final class i {
    public static final b<a> b(ln0.i<i0<a>> iVar, Function1<? super ChatFeedPagingState, Unit> function1, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "updateBlock");
        if (d.P()) {
            d.Y(-795761116, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.collectAsLazyPagingItems (PagingChatFeedEntryExt.kt:23)");
        }
        b<a> bVarB = c.b(iVar, (CoroutineContext) null, composer, i & 14, 1);
        function1.invoke(f(bVarB));
        if (d.P()) {
            d.X();
        }
        return bVarB;
    }

    public static final Integer c(b<a> bVar, Function1<? super a, Boolean> function1) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "predicate");
        Iterator it = bVar.h().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final Integer d(b<a> bVar, final String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return c(bVar, new Function1() { // from class: pj0.t
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i.e(str, (a) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(String str, a aVar) {
        a.a aVar2 = aVar instanceof a.a ? (a.a) aVar : null;
        return Intrinsics.areEqual(aVar2 != null ? aVar2.getEntryId() : null, str);
    }

    public static final ChatFeedPagingState f(b<a> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return new ChatFeedPagingState(bVar.i().d(), bVar.i().c(), bVar.h());
    }

    public static final a g(b<a> bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= bVar.h().size()) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return (a) bVar.j(numValueOf.intValue());
        }
        return null;
    }

    public static final lj0.a.b h(b<a> bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        lj0.a.b bVarG = g(bVar, i);
        lj0.a.b bVar2 = bVarG instanceof lj0.a.b ? bVarG : null;
        if (bVar2 == null || !bVar2.c()) {
            return null;
        }
        return bVar2;
    }
}
