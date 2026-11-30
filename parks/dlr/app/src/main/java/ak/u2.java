package ak;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class u2 {

    @NotNull
    public final cj.c a = new cj.c("ViewUtil");

    public static final class a {
        public static int a(int i, @Nullable Context context) {
            Resources resources;
            DisplayMetrics displayMetrics;
            return (int) ((i / (((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 160 : displayMetrics.densityDpi) / 160)) + 0.5f);
        }
    }

    public static final class b extends Lambda implements Function2<Pair<? extends View, ? extends Integer>, Pair<? extends View, ? extends Integer>, Integer> {
        public static final b l = new b();

        public b() {
            super(2);
        }

        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(ui.a(((Number) ((Pair) obj).getSecond()).intValue(), ((Number) ((Pair) obj2).getSecond()).intValue()));
        }
    }

    public static final int a(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Nullable
    public final View b(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        final b bVar = b.l;
        PriorityQueue priorityQueue = new PriorityQueue(10, new Comparator() { // from class: ak.t2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return u2.a(bVar, obj, obj2);
            }
        });
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            this.a.f("View Group without children detected, returning " + viewGroup);
            return null;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null || childAt.getVisibility() != 0) {
                this.a.h("Child was null or invisible, skipping, " + childAt);
            } else {
                priorityQueue.add(new Pair(childAt, Integer.valueOf(childAt.getHeight() * childAt.getWidth())));
            }
        }
        Pair pair = (Pair) priorityQueue.poll();
        if (pair != null) {
            return (View) pair.getFirst();
        }
        return null;
    }
}
