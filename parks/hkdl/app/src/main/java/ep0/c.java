package ep0;

import dp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\u0006R\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\u0006R\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lep0/c;", "Ldp0/a;", "<init>", "()V", "Ldp0/i;", "tokens", "Ldp0/i$a;", "iterator", "", "Ldp0/a$b;", "delimiters", "", "g", "(Ldp0/i;Ldp0/i$a;Ljava/util/List;)I", "Ldp0/f$c;", "result", "", "f", "(Ldp0/i;Ldp0/i$a;Ljava/util/List;Ldp0/f$c;)V", "b", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class c extends dp0.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ep0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lep0/c$a;", "", "<init>", "()V", "", "Ldp0/a$b;", "delimiters", "", "openerIndex", "closerIndex", "", "a", "(Ljava/util/List;II)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(List<dp0.a.Info> delimiters, int openerIndex, int closerIndex) {
            Intrinsics.checkNotNullParameter(delimiters, "delimiters");
            dp0.a.Info info = delimiters.get(openerIndex);
            dp0.a.Info info2 = delimiters.get(closerIndex);
            if (openerIndex <= 0) {
                return false;
            }
            int i = openerIndex - 1;
            return delimiters.get(i).getCloserIndex() == info.getCloserIndex() + 1 && delimiters.get(i).getMarker() == info.getMarker() && delimiters.get(i).getPosition() == info.getPosition() - 1 && delimiters.get(info.getCloserIndex() + 1).getPosition() == info2.getPosition() + 1;
        }

        private Companion() {
        }
    }

    @Override // dp0.a
    public void f(i tokens, i.a iterator, List<dp0.a.Info> delimiters, dp0.f.c result) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        Intrinsics.checkNotNullParameter(result, "result");
        int size = delimiters.size() - 1;
        if (size < 0) {
            return;
        }
        boolean zA = false;
        while (true) {
            int i = size - 1;
            if (zA) {
                zA = false;
            } else {
                dp0.a.Info info = delimiters.get(size);
                if (Intrinsics.areEqual(info.getTokenType(), no0.e.x) && info.getCloserIndex() != -1) {
                    zA = INSTANCE.a(delimiters, size, info.getCloserIndex());
                    dp0.a.Info info2 = delimiters.get(info.getCloserIndex());
                    result.d(zA ? new dp0.f.Node(new IntRange(info.getPosition() - 1, info2.getPosition() + 2), no0.c.STRONG) : new dp0.f.Node(new IntRange(info.getPosition(), info2.getPosition() + 1), no0.c.EMPH));
                }
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // dp0.a
    public int g(i tokens, i.a iterator, List<dp0.a.Info> delimiters) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (!Intrinsics.areEqual(iterator.h(), no0.e.x)) {
            return 0;
        }
        char cA = dp0.a.INSTANCE.a(iterator);
        i.a aVarA = iterator;
        int i = 1;
        for (int i2 = 0; i2 < 50 && Intrinsics.areEqual(aVarA.j(1), no0.e.x) && dp0.a.INSTANCE.a(aVarA.a()) == cA; i2++) {
            aVarA = aVarA.a();
            i++;
        }
        Pair<Boolean, Boolean> pairA = a(tokens, iterator, aVarA, cA == '*');
        boolean zBooleanValue = pairA.component1().booleanValue();
        boolean zBooleanValue2 = pairA.component2().booleanValue();
        for (int i3 = 0; i3 < i; i3++) {
            delimiters.add(new dp0.a.Info(no0.e.x, iterator.getIndex() + i3, i, zBooleanValue, zBooleanValue2, cA, 0, 64, null));
        }
        return i;
    }
}
