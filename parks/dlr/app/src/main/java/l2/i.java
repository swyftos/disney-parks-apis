package l2;

import d9.i0;
import e9.b;
import e9.c;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ui0.a;
import yi0.ChatFeedPagingState;

/* JADX INFO: renamed from: zi0.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u0010\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e0\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001b\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lzm0/i;", "Ld9/i0;", "Lui0/a;", "Lkotlin/Function1;", "Lyi0/b;", "", "updateBlock", "Le9/b;", "b", "(Lzm0/i;Lkotlin/jvm/functions/Function1;Ln1/m;I)Le9/b;", "", "index", "g", "(Le9/b;I)Lui0/a;", "", "predicate", "c", "(Le9/b;Lkotlin/jvm/functions/Function1;)Ljava/lang/Integer;", "", "entryId", "d", "(Le9/b;Ljava/lang/String;)Ljava/lang/Integer;", "Lvi0/a$b;", "h", "(Le9/b;I)Lvi0/a$b;", "f", "(Le9/b;)Lyi0/b;", "asState", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingChatFeedEntryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1#2:43\n360#3,7:44\n*S KotlinDebug\n*F\n+ 1 PagingChatFeedEntryExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PagingChatFeedEntryExtKt\n*L\n35#1:44,7\n*E\n"})
public final class i {
    @NotNull
    public static final b<a> b(@NotNull zm0.i<i0<a>> iVar, @NotNull Function1<? super ChatFeedPagingState, Unit> function1, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "updateBlock");
        if (w.P()) {
            w.Y(-795761116, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.extensions.collectAsLazyPagingItems (PagingChatFeedEntryExt.kt:23)");
        }
        b<a> bVarB = c.b(iVar, (CoroutineContext) null, mVar, i & 14, 1);
        function1.invoke(f(bVarB));
        if (w.P()) {
            w.X();
        }
        return bVarB;
    }

    @Nullable
    public static final Integer c(@NotNull b<a> bVar, @NotNull Function1<? super a, Boolean> function1) {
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

    @Nullable
    public static final Integer d(@NotNull b<a> bVar, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return c(bVar, new Function1() { // from class: zi0.t
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i.e(str, (a) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(String str, a aVar) {
        a.C0085a c0085a = aVar instanceof a.C0085a ? (a.C0085a) aVar : null;
        return Intrinsics.areEqual(c0085a != null ? c0085a.getEntryId() : null, str);
    }

    @NotNull
    public static final ChatFeedPagingState f(@NotNull b<a> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return new ChatFeedPagingState(bVar.i().d(), bVar.i().c(), bVar.h());
    }

    @Nullable
    public static final a g(@NotNull b<a> bVar, int i) {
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

    @Nullable
    public static final vi0.a.b h(@NotNull b<a> bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        a aVarG = g(bVar, i);
        vi0.a.b bVar2 = aVarG instanceof vi0.a.b ? (vi0.a.b) aVarG : null;
        if (bVar2 == null || !bVar2.getIsUnread()) {
            return null;
        }
        return bVar2;
    }
}
