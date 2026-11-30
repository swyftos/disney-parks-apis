package hp0;

import gp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lhp0/a;", "Lgp0/f;", "", "Lqo0/a;", "typesAfterLT", "<init>", "(Ljava/util/List;)V", "Lgp0/i;", "tokens", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lgp0/f$b;", "a", "(Lgp0/i;Ljava/util/List;)Lgp0/f$b;", "Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutolinkParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutolinkParser.kt\norg/intellij/markdown/parser/sequentialparsers/impl/AutolinkParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class a implements gp0.f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<qo0.a> typesAfterLT;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends qo0.a> list) {
        Intrinsics.checkNotNullParameter(list, "typesAfterLT");
        this.typesAfterLT = list;
    }

    @Override // gp0.f
    @NotNull
    public gp0.f.b a(@NotNull i tokens, @NotNull List<IntRange> rangesToGlue) {
        qo0.a aVarJ;
        qo0.a aVar;
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        gp0.f.c cVar = new gp0.f.c();
        gp0.e eVar = new gp0.e();
        i.b bVar = new i.b(tokens, rangesToGlue);
        while (bVar.h() != null) {
            if (Intrinsics.areEqual(bVar.h(), qo0.e.l) && (aVarJ = bVar.j(1)) != null && this.typesAfterLT.contains(aVarJ)) {
                int index = bVar.getIndex();
                while (true) {
                    qo0.a aVarH = bVar.h();
                    aVar = qo0.e.m;
                    if (Intrinsics.areEqual(aVarH, aVar) || bVar.h() == null) {
                        break;
                    }
                    bVar = bVar.a();
                }
                if (Intrinsics.areEqual(bVar.h(), aVar)) {
                    cVar.d(new gp0.f.Node(new IntRange(index, bVar.getIndex() + 1), qo0.c.AUTOLINK));
                }
            } else {
                eVar.b(bVar.getIndex());
            }
            bVar = bVar.a();
        }
        return cVar.c(eVar.a());
    }
}
