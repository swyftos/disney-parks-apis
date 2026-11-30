package gp0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lgp0/g;", "", "<init>", "()V", "", "Lgp0/f;", "a", "()Ljava/util/List;", "Lgp0/i;", "tokensCache", "Lkotlin/ranges/IntRange;", "rangesToParse", "Lbp0/a;", "cancellationToken", "", "Lgp0/f$a;", "b", "(Lgp0/i;Ljava/util/List;Lbp0/a;)Ljava/util/Collection;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public abstract class g {
    @NotNull
    public abstract List<f> a();

    @NotNull
    public final Collection<f.Node> b(@NotNull i tokensCache, @NotNull List<IntRange> rangesToParse, @NotNull bp0.a cancellationToken) {
        Intrinsics.checkNotNullParameter(tokensCache, "tokensCache");
        Intrinsics.checkNotNullParameter(rangesToParse, "rangesToParse");
        Intrinsics.checkNotNullParameter(cancellationToken, "cancellationToken");
        ArrayList arrayList = new ArrayList();
        ArrayList<List<IntRange>> arrayList2 = new ArrayList();
        arrayList2.add(rangesToParse);
        for (f fVar : a()) {
            cancellationToken.a();
            ArrayList arrayList3 = new ArrayList();
            for (List<IntRange> list : arrayList2) {
                Intrinsics.checkNotNullExpressionValue(list, "parsingSpace");
                f.b bVarA = fVar.a(tokensCache, list);
                arrayList.addAll(bVarA.b());
                arrayList3.addAll(bVarA.a());
            }
            arrayList2 = arrayList3;
        }
        return arrayList;
    }
}
