package gp0;

import gp0.i.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lgp0/h;", "", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gp0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lgp0/h$a;", "", "<init>", "()V", "Lgp0/i$a;", "Lgp0/i;", "info", "", "lookup", "", "c", "(Lgp0/i$a;I)Z", "b", "tokensCache", "Lkotlin/ranges/IntRange;", "textRange", "", "a", "(Lgp0/i;Lkotlin/ranges/IntRange;)Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<IntRange> a(@NotNull i tokensCache, @NotNull IntRange textRange) {
            Intrinsics.checkNotNullParameter(tokensCache, "tokensCache");
            Intrinsics.checkNotNullParameter(textRange, "textRange");
            ArrayList arrayList = new ArrayList();
            int first = textRange.getFirst();
            int last = textRange.getLast();
            int i = last - 1;
            if (first <= i) {
                int i2 = first;
                while (true) {
                    if (Intrinsics.areEqual(tokensCache.new a(first).h(), qo0.e.d)) {
                        if (i2 < first) {
                            arrayList.add(new IntRange(i2, first - 1));
                        }
                        i2 = first + 1;
                    }
                    if (first == i) {
                        break;
                    }
                    first++;
                }
                first = i2;
            }
            if (first < last) {
                arrayList.add(new IntRange(first, last));
            }
            return arrayList;
        }

        public final boolean b(@NotNull i.a info, int lookup) {
            Intrinsics.checkNotNullParameter(info, "info");
            return yo0.b.b(info.b(lookup));
        }

        public final boolean c(@NotNull i.a info, int lookup) {
            Intrinsics.checkNotNullParameter(info, "info");
            return yo0.b.c(info.b(lookup));
        }

        private Companion() {
        }
    }
}
