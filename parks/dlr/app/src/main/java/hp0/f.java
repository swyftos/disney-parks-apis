package hp0;

import gp0.LocalParsingResult;
import gp0.i;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lhp0/f;", "", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: hp0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lhp0/f$a;", "", "<init>", "()V", "Lgp0/i$a;", "Lgp0/i;", "iterator", "Lgp0/d;", "a", "(Lgp0/i$a;)Lgp0/d;", "b", "c", "d", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final LocalParsingResult a(@NotNull i.a iterator) {
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            if (Intrinsics.areEqual(iterator.h(), qo0.e.q) || Intrinsics.areEqual(iterator.h(), qo0.e.i)) {
                return null;
            }
            int index = iterator.getIndex();
            boolean zAreEqual = Intrinsics.areEqual(iterator.h(), qo0.e.l);
            if (zAreEqual) {
                iterator = iterator.a();
            }
            boolean z = false;
            while (iterator.h() != null && (!zAreEqual || !Intrinsics.areEqual(iterator.h(), qo0.e.m))) {
                if (!zAreEqual) {
                    if (Intrinsics.areEqual(iterator.h(), qo0.e.h)) {
                        if (z) {
                            break;
                        }
                        z = true;
                    }
                    qo0.a aVarJ = iterator.j(1);
                    if (gp0.h.INSTANCE.c(iterator, 1) || aVarJ == null) {
                        break;
                    }
                    if (!Intrinsics.areEqual(aVarJ, qo0.e.i)) {
                        continue;
                    } else {
                        if (!z) {
                            break;
                        }
                        z = false;
                    }
                }
                iterator = iterator.a();
            }
            if (iterator.h() == null || z) {
                return null;
            }
            return new LocalParsingResult(iterator, CollectionsKt.listOf(new gp0.f.Node(new IntRange(index, iterator.getIndex() + 1), qo0.c.LINK_DESTINATION)));
        }

        @Nullable
        public final LocalParsingResult b(@NotNull i.a iterator) {
            qo0.a aVar;
            int index;
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            if (!Intrinsics.areEqual(iterator.h(), qo0.e.j)) {
                return null;
            }
            int index2 = iterator.getIndex();
            gp0.e eVar = new gp0.e();
            i.a aVarA = iterator.a();
            while (true) {
                qo0.a aVarH = aVarA.h();
                aVar = qo0.e.k;
                if (Intrinsics.areEqual(aVarH, aVar) || aVarA.h() == null) {
                    break;
                }
                eVar.b(aVarA.getIndex());
                if (Intrinsics.areEqual(aVarA.h(), qo0.e.j)) {
                    break;
                }
                aVarA = aVarA.a();
            }
            if (!Intrinsics.areEqual(aVarA.h(), aVar) || (index = aVarA.getIndex()) == index2 + 1) {
                return null;
            }
            return new LocalParsingResult(aVarA, (Collection<gp0.f.Node>) CollectionsKt.listOf(new gp0.f.Node(new IntRange(index2, index + 1), qo0.c.LINK_LABEL)), eVar.a());
        }

        @Nullable
        public final LocalParsingResult c(@NotNull i.a iterator) {
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            if (!Intrinsics.areEqual(iterator.h(), qo0.e.j)) {
                return null;
            }
            int index = iterator.getIndex();
            gp0.e eVar = new gp0.e();
            i.a aVarA = iterator.a();
            int i = 1;
            while (aVarA.h() != null && (!Intrinsics.areEqual(aVarA.h(), qo0.e.k) || (i = i - 1) != 0)) {
                eVar.b(aVarA.getIndex());
                if (Intrinsics.areEqual(aVarA.h(), qo0.e.j)) {
                    i++;
                }
                aVarA = aVarA.a();
            }
            if (Intrinsics.areEqual(aVarA.h(), qo0.e.k)) {
                return new LocalParsingResult(aVarA, (Collection<gp0.f.Node>) CollectionsKt.listOf(new gp0.f.Node(new IntRange(index, aVarA.getIndex() + 1), qo0.c.LINK_TEXT)), eVar.a());
            }
            return null;
        }

        @Nullable
        public final LocalParsingResult d(@NotNull i.a iterator) {
            qo0.a aVarH;
            Intrinsics.checkNotNullParameter(iterator, "iterator");
            if (Intrinsics.areEqual(iterator.h(), qo0.e.q)) {
                return null;
            }
            int index = iterator.getIndex();
            if (Intrinsics.areEqual(iterator.h(), qo0.e.f) || Intrinsics.areEqual(iterator.h(), qo0.e.g)) {
                aVarH = iterator.h();
            } else {
                if (!Intrinsics.areEqual(iterator.h(), qo0.e.h)) {
                    return null;
                }
                aVarH = qo0.e.i;
            }
            i.a aVarA = iterator.a();
            while (aVarA.h() != null && !Intrinsics.areEqual(aVarA.h(), aVarH)) {
                aVarA = aVarA.a();
            }
            if (aVarA.h() != null) {
                return new LocalParsingResult(aVarA, CollectionsKt.listOf(new gp0.f.Node(new IntRange(index, aVarA.getIndex() + 1), qo0.c.LINK_TITLE)));
            }
            return null;
        }

        private Companion() {
        }
    }
}
