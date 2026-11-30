package ep0;

import dp0.LocalParsingResult;
import dp0.i;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lep0/e;", "Ldp0/f;", "<init>", "()V", "Ldp0/i;", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Ldp0/f$b;", "a", "(Ldp0/i;Ljava/util/List;)Ldp0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class e implements dp0.f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ep0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lep0/e$a;", "", "<init>", "()V", "Ldp0/i$a;", "Ldp0/i;", "iterator", "Ldp0/d;", "a", "(Ldp0/i$a;)Ldp0/d;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalParsingResult a(i.a iterator) {
            Collection<dp0.f.Node> collectionEmptyList;
            Collection<dp0.f.Node> collectionEmptyList2;
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            int index = iterator.getIndex();
            f.Companion companion = f.INSTANCE;
            LocalParsingResult localParsingResultC = companion.c(iterator);
            if (localParsingResultC == null) {
                return null;
            }
            i.a iteratorPosition = localParsingResultC.getIteratorPosition();
            if (!Intrinsics.areEqual(iteratorPosition.j(1), no0.e.h)) {
                return null;
            }
            i.a aVarA = iteratorPosition.a().a();
            no0.a aVarH = aVarA.h();
            no0.a aVar = no0.e.q;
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
            if (!Intrinsics.areEqual(aVarA.h(), no0.e.i)) {
                return null;
            }
            Collection<dp0.f.Node> collectionB = localParsingResultC.b();
            if (localParsingResultA == null || (collectionEmptyList = localParsingResultA.b()) == null) {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            List listPlus = CollectionsKt.plus((Collection) collectionB, (Iterable) collectionEmptyList);
            if (localParsingResultD == null || (collectionEmptyList2 = localParsingResultD.b()) == null) {
                collectionEmptyList2 = CollectionsKt.emptyList();
            }
            return new LocalParsingResult(aVarA, CollectionsKt.plus((Collection<? extends dp0.f.Node>) CollectionsKt.plus((Collection) listPlus, (Iterable) collectionEmptyList2), new dp0.f.Node(new IntRange(index, aVarA.getIndex() + 1), no0.c.INLINE_LINK)), localParsingResultC.a());
        }

        private Companion() {
        }
    }

    @Override // dp0.f
    public dp0.f.b a(i tokens, List<IntRange> rangesToGlue) {
        LocalParsingResult localParsingResultA;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        dp0.f.c cVar = new dp0.f.c();
        dp0.e eVar = new dp0.e();
        i.a bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (!Intrinsics.areEqual(bVar.h(), no0.e.j) || (localParsingResultA = INSTANCE.a(bVar)) == null) {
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
