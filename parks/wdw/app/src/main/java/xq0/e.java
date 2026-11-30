package xq0;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq0.LocalParsingResult;
import wq0.i;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lxq0/e;", "Lwq0/f;", "<init>", "()V", "Lwq0/i;", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lwq0/f$b;", "a", "(Lwq0/i;Ljava/util/List;)Lwq0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class e implements wq0.f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: xq0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lxq0/e$a;", "", "<init>", "()V", "Lwq0/i$a;", "Lwq0/i;", "iterator", "Lwq0/d;", "a", "(Lwq0/i$a;)Lwq0/d;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final LocalParsingResult a(@NotNull i.a iterator) {
            Collection<wq0.f.Node> collectionEmptyList;
            Collection<wq0.f.Node> collectionEmptyList2;
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            int index = iterator.getIndex();
            f.Companion companion = f.INSTANCE;
            LocalParsingResult localParsingResultC = companion.c(iterator);
            if (localParsingResultC == null) {
                return null;
            }
            i.a iteratorPosition = localParsingResultC.getIteratorPosition();
            if (!Intrinsics.areEqual(iteratorPosition.j(1), gq0.e.h)) {
                return null;
            }
            i.a aVarA = iteratorPosition.a().a();
            gq0.a aVarH = aVarA.h();
            gq0.a aVar = gq0.e.q;
            if (Intrinsics.areEqual(aVarH, aVar)) {
                aVarA = aVarA.a();
            }
            LocalParsingResult localParsingResultA = companion.a(aVarA);
            if (localParsingResultA != null) {
                aVarA = localParsingResultA.getIteratorPosition().a();
                if (Intrinsics.areEqual(aVarA.h(), aVar)) {
                    aVarA = aVarA.a();
                }
            }
            LocalParsingResult localParsingResultD = companion.d(aVarA);
            if (localParsingResultD != null) {
                aVarA = localParsingResultD.getIteratorPosition().a();
                if (Intrinsics.areEqual(aVarA.h(), aVar)) {
                    aVarA = aVarA.a();
                }
            }
            if (!Intrinsics.areEqual(aVarA.h(), gq0.e.i)) {
                return null;
            }
            Collection<wq0.f.Node> collectionB = localParsingResultC.b();
            if (localParsingResultA == null || (collectionEmptyList = localParsingResultA.b()) == null) {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            List listPlus = CollectionsKt.plus(collectionB, collectionEmptyList);
            if (localParsingResultD == null || (collectionEmptyList2 = localParsingResultD.b()) == null) {
                collectionEmptyList2 = CollectionsKt.emptyList();
            }
            return new LocalParsingResult(aVarA, CollectionsKt.plus(CollectionsKt.plus(listPlus, collectionEmptyList2), new wq0.f.Node(new IntRange(index, aVarA.getIndex() + 1), gq0.c.INLINE_LINK)), localParsingResultC.a());
        }

        private Companion() {
        }
    }

    @Override // wq0.f
    @NotNull
    public wq0.f.b a(@NotNull i tokens, @NotNull List<IntRange> rangesToGlue) {
        LocalParsingResult localParsingResultA;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        wq0.f.c cVar = new wq0.f.c();
        wq0.e eVar = new wq0.e();
        i.a bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (!Intrinsics.areEqual(bVar.h(), gq0.e.j) || (localParsingResultA = INSTANCE.a(bVar)) == null) {
                eVar.b(bVar.getIndex());
                bVar = bVar.a();
            } else {
                bVar = localParsingResultA.getIteratorPosition().a();
                cVar = cVar.e(localParsingResultA);
            }
        }
        return cVar.c(eVar.a());
    }
}
