package ak;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nScrollWatcherController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollWatcherController.kt\ncom/contentsquare/android/analytics/internal/exposuremetrics/scroll/ScrollWatcherController\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n215#2,2:207\n361#3,7:209\n361#3,7:219\n361#3,7:227\n1#4:216\n288#5,2:217\n1855#5:226\n1856#5:234\n*S KotlinDebug\n*F\n+ 1 ScrollWatcherController.kt\ncom/contentsquare/android/analytics/internal/exposuremetrics/scroll/ScrollWatcherController\n*L\n69#1:207,2\n78#1:209,7\n109#1:219,7\n133#1:227,7\n106#1:217,2\n131#1:226\n131#1:234\n*E\n"})
public final class lc implements ViewTreeObserver.OnGlobalLayoutListener {

    @NotNull
    public static final cj.c f = new cj.c("ScrollWatcherController");

    @NotNull
    public final nd a;

    @NotNull
    public final j3 b;

    @NotNull
    public Object c;

    @NotNull
    public final WeakHashMap<Activity, WeakHashMap<View, si.a>> d;

    @Nullable
    public WeakReference<Activity> e;

    public static final class a {
        @Nullable
        public static si.a a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Object tag = view.getTag(uh.n.contentsquare_scollwatcher);
            if (tag instanceof si.a) {
                return (si.a) tag;
            }
            return null;
        }

        public static boolean b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return view.getTag(uh.n.contentsquare_exclude_from_exposure_metric) != null;
        }
    }

    public static final class b extends Lambda implements Function3<Integer, Integer, Long, Unit> {
        public static final b l = new b();

        public b() {
            super(3);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            ((Number) obj).intValue();
            ((Number) obj2).intValue();
            ((Number) obj3).longValue();
            return Unit.INSTANCE;
        }
    }

    public lc(@NotNull nd ndVar, @NotNull j3 j3Var) {
        Intrinsics.checkNotNullParameter(ndVar, "scrollWatcherFactory");
        Intrinsics.checkNotNullParameter(j3Var, "uiNodesContext");
        this.a = ndVar;
        this.b = j3Var;
        this.c = b.l;
        this.d = new WeakHashMap<>();
    }

    public static boolean c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (view instanceof RecyclerView) || (view instanceof ScrollView) || (view instanceof HorizontalScrollView) || (view instanceof NestedScrollView);
    }

    public final void a(@NotNull Activity activity) {
        Activity activity2;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakHashMap<Activity, WeakHashMap<View, si.a>> weakHashMap = this.d;
        if (weakHashMap.get(activity) == null) {
            weakHashMap.put(activity, new WeakHashMap<>());
        }
        b(activity);
        Window window = activity.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        WeakReference<Activity> weakReference = this.e;
        if (weakReference != null && (activity2 = weakReference.get()) != null) {
            View decorView2 = activity2.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "activity.window.decorView");
            decorView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        this.e = new WeakReference<>(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlin.jvm.functions.Function3] */
    public final void b(Activity activity) {
        Window window;
        View decorView;
        List<ti.b> listA;
        WeakHashMap<View, si.a> weakHashMap;
        Object next;
        Object obj;
        r4 neVar;
        pi.a.Companion companion = pi.a.INSTANCE;
        boolean zA = zi.c.a(companion.a(), "exposure_metrics");
        boolean zA2 = zi.c.a(companion.a(), "heatmap");
        if ((!zA && !zA2) || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (listA = ti.c.a(new k2(this.b, decorView), new bd(this))) == null) {
            return;
        }
        f.f("Found scroll nodes: " + listA.size());
        if (zA) {
            Iterator<T> it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ti.b) next).d());
            ti.b bVar = (ti.b) next;
            if (bVar != null) {
                if (bVar instanceof k2) {
                    WeakHashMap weakHashMap2 = this.d.get(activity);
                    if (weakHashMap2 != null) {
                        Intrinsics.checkNotNullExpressionValue(weakHashMap2, "activitiesWatchers[activity]");
                        k2 k2Var = (k2) bVar;
                        View view = k2Var.b;
                        Object obj2 = weakHashMap2.get(view);
                        if (obj2 == null) {
                            View view2 = k2Var.b;
                            nd ndVar = this.a;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (view2 instanceof RecyclerView) {
                                obj = obj2;
                                neVar = new ne((RecyclerView) view2, ndVar.a);
                            } else {
                                obj = obj2;
                                neVar = new yb(view2, ndVar.a);
                            }
                            view2.setTag(uh.n.contentsquare_scollwatcher, neVar);
                            neVar.k(this.c);
                            f.f("Exposure: attaching " + k2Var.b.getClass().getSimpleName() + " to " + neVar.getClass().getSimpleName());
                            weakHashMap2.put(view, neVar);
                            obj = neVar;
                        }
                        obj = obj2;
                    }
                } else {
                    si.a aVarC = bVar.c();
                    if (aVarC != 0) {
                        aVarC.k(this.c);
                        f.f("Exposure: attaching compose ".concat(aVarC.getClass().getSimpleName()));
                    }
                }
            }
        }
        if (zA2) {
            for (ti.b bVar2 : listA) {
                if ((bVar2 instanceof k2) && (weakHashMap = this.d.get(activity)) != null) {
                    Intrinsics.checkNotNullExpressionValue(weakHashMap, "activitiesWatchers[activity]");
                    k2 k2Var2 = (k2) bVar2;
                    View view3 = k2Var2.b;
                    si.a aVar = weakHashMap.get(view3);
                    if (aVar == null) {
                        View view4 = k2Var2.b;
                        nd ndVar2 = this.a;
                        Intrinsics.checkNotNullParameter(view4, "view");
                        si.a neVar2 = view4 instanceof RecyclerView ? new ne((RecyclerView) view4, ndVar2.a) : new yb(view4, ndVar2.a);
                        view4.setTag(uh.n.contentsquare_scollwatcher, neVar2);
                        f.f("Heatmaps: attaching " + k2Var2.b.getClass().getSimpleName() + " to " + neVar2.getClass().getSimpleName());
                        weakHashMap.put(view3, neVar2);
                        aVar = neVar2;
                    }
                }
                si.a aVarC2 = bVar2.c();
                if (aVarC2 != null) {
                    aVarC2.j(false);
                }
            }
            ti.b bVar3 = (ti.b) CollectionsKt.firstOrNull(listA);
            if (bVar3 != null) {
                si.a aVarC3 = bVar3.c();
                if (aVarC3 != null) {
                    aVarC3.j(true);
                }
                cj.c cVar = f;
                StringBuilder sb = new StringBuilder("Heatmaps: main is ");
                si.a aVarC4 = bVar3.c();
                sb.append(aVarC4 != null ? aVarC4.getClass().getSimpleName() : null);
                cVar.f(sb.toString());
            }
        }
    }

    public final void d(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = null;
        WeakHashMap<View, si.a> weakHashMap = this.d.get(activity);
        if (weakHashMap != null) {
            for (Map.Entry<View, si.a> entry : weakHashMap.entrySet()) {
                entry.getKey().setTag(uh.n.contentsquare_scollwatcher, null);
                entry.getValue().d();
            }
            weakHashMap.clear();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Activity activity;
        WeakReference<Activity> weakReference = this.e;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return;
        }
        b(activity);
    }
}
