package hp0;

import gp0.LocalParsingResult;
import gp0.i;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhp0/h;", "Lgp0/f;", "<init>", "()V", "Lgp0/i;", "tokens", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lgp0/f$b;", "a", "(Lgp0/i;Ljava/util/List;)Lgp0/f$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h implements gp0.f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: hp0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lhp0/h$a;", "", "<init>", "()V", "Lgp0/i$a;", "Lgp0/i;", "iterator", "Lgp0/d;", "a", "(Lgp0/i$a;)Lgp0/d;", "c", "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final LocalParsingResult a(i.a iterator) {
            int index = iterator.getIndex();
            f.Companion companion = f.INSTANCE;
            LocalParsingResult localParsingResultC = companion.c(iterator);
            if (localParsingResultC == null) {
                return null;
            }
            i.a aVarA = localParsingResultC.getIteratorPosition().a();
            if (Intrinsics.areEqual(aVarA.h(), qo0.e.q)) {
                aVarA = aVarA.a();
            }
            LocalParsingResult localParsingResultB = companion.b(aVarA);
            if (localParsingResultB == null) {
                return null;
            }
            i.a iteratorPosition = localParsingResultB.getIteratorPosition();
            return new LocalParsingResult(iteratorPosition, (Collection<gp0.f.Node>) CollectionsKt.plus(CollectionsKt.plus(localParsingResultC.b(), localParsingResultB.b()), new gp0.f.Node(new IntRange(index, iteratorPosition.getIndex() + 1), qo0.c.FULL_REFERENCE_LINK)), (Collection<? extends List<IntRange>>) CollectionsKt.plus(localParsingResultC.a(), localParsingResultB.a()));
        }

        private final LocalParsingResult c(i.a iterator) {
            int index = iterator.getIndex();
            LocalParsingResult localParsingResultB = f.INSTANCE.b(iterator);
            if (localParsingResultB == null) {
                return null;
            }
            i.a iteratorPosition = localParsingResultB.getIteratorPosition();
            i.a aVarA = iteratorPosition.a();
            if (Intrinsics.areEqual(aVarA.h(), qo0.e.q)) {
                aVarA = aVarA.a();
            }
            if (Intrinsics.areEqual(aVarA.h(), qo0.e.j) && Intrinsics.areEqual(aVarA.j(1), qo0.e.k)) {
                iteratorPosition = aVarA.a();
            }
            return new LocalParsingResult(iteratorPosition, CollectionsKt.plus(localParsingResultB.b(), new gp0.f.Node(new IntRange(index, iteratorPosition.getIndex() + 1), qo0.c.SHORT_REFERENCE_LINK)), localParsingResultB.a());
        }

        @Nullable
        public final LocalParsingResult b(@NotNull i.a iterator) {
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            LocalParsingResult localParsingResultA = a(iterator);
            return localParsingResultA == null ? c(iterator) : localParsingResultA;
        }

        private Companion() {
        }
    }

    @Override // gp0.f
    @NotNull
    public gp0.f.b a(@NotNull i tokens, @NotNull List<IntRange> rangesToGlue) {
        LocalParsingResult localParsingResultB;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        gp0.f.c cVar = new gp0.f.c();
        gp0.e eVar = new gp0.e();
        i.a bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (!Intrinsics.areEqual(bVar.h(), qo0.e.j) || (localParsingResultB = INSTANCE.b(bVar)) == null) {
                eVar.b(bVar.getIndex());
                bVar = bVar.a();
            } else {
                bVar = localParsingResultB.getIteratorPosition().a();
                cVar = cVar.e(localParsingResultB);
            }
        }
        return cVar.c(eVar.a());
    }
}
