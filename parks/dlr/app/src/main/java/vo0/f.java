package vo0;

import gp0.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\u0006R\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u00060\u0006R\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lvo0/f;", "Lgp0/a;", "<init>", "()V", "Lgp0/i;", "tokens", "Lgp0/i$a;", "iterator", "", "Lgp0/a$b;", "delimiters", "", "g", "(Lgp0/i;Lgp0/i$a;Ljava/util/List;)I", "Lgp0/f$c;", "result", "", "f", "(Lgp0/i;Lgp0/i$a;Ljava/util/List;Lgp0/f$c;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class f extends gp0.a {
    @Override // gp0.a
    public void f(@NotNull i tokens, @NotNull i.a iterator, @NotNull List<gp0.a.Info> delimiters, @NotNull gp0.f.c result) {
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
                gp0.a.Info info = delimiters.get(size);
                if (Intrinsics.areEqual(info.getTokenType(), e.TILDE) && info.getCloserIndex() != -1) {
                    zA = hp0.c.INSTANCE.a(delimiters, size, info.getCloserIndex());
                    gp0.a.Info info2 = delimiters.get(info.getCloserIndex());
                    if (zA) {
                        result.d(new gp0.f.Node(new IntRange(info.getPosition() - 1, info2.getPosition() + 2), b.STRIKETHROUGH));
                    }
                }
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // gp0.a
    public int g(@NotNull i tokens, @NotNull i.a iterator, @NotNull List<gp0.a.Info> delimiters) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (!Intrinsics.areEqual(iterator.h(), e.TILDE)) {
            return 0;
        }
        i.a aVarA = iterator;
        int i = 1;
        for (int i2 = 0; i2 < 50 && Intrinsics.areEqual(aVarA.j(1), e.TILDE); i2++) {
            aVarA = aVarA.a();
            i++;
        }
        Pair<Boolean, Boolean> pairA = a(tokens, iterator, aVarA, true);
        boolean zBooleanValue = ((Boolean) pairA.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairA.component2()).booleanValue();
        for (int i3 = 0; i3 < i; i3++) {
            delimiters.add(new gp0.a.Info(e.TILDE, iterator.getIndex() + i3, 0, zBooleanValue, zBooleanValue2, '~', 0, 64, null));
        }
        return i;
    }
}
