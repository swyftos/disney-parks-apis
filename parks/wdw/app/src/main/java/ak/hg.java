package ak;

import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWindowManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowManager.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/windows/WindowManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,57:1\n766#2:58\n857#2:59\n858#2:61\n1045#2:62\n1855#2,2:63\n260#3:60\n*S KotlinDebug\n*F\n+ 1 WindowManager.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/windows/WindowManager\n*L\n14#1:58\n14#1:59\n14#1:61\n23#1:62\n54#1:63,2\n16#1:60\n*E\n"})
public final class hg {

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WindowManager.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/windows/WindowManager\n*L\n1#1,328:1\n23#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Float.valueOf(((View) t).getZ()), Float.valueOf(((View) t2).getZ()));
        }
    }

    public final void a() {
        synchronized (this.a) {
            try {
                Iterator it = this.a.keySet().iterator();
                while (it.hasNext()) {
                    b((View) it.next());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(@NotNull View view) {
        List listC;
        Intrinsics.checkNotNullParameter(view, "view");
        synchronized (this.a) {
            try {
                Object objRemove = this.a.remove(view);
                tf tfVar = (tf) objRemove;
                if (tfVar != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) tfVar.f.getValue());
                    view.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) tfVar.e.getValue());
                    Window windowA = gm0.i.a(view);
                    if (windowA != null && (listC = gm0.i.c(windowA)) != null) {
                        listC.remove((gm0.g) tfVar.d.getValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NotNull
    public final List<View> c() {
        Set setKeySet = this.a.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            View view = (View) obj;
            if (view.isAttachedToWindow() && view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0 && view.getAlpha() >= 0.001d && !(view instanceof ViewStub)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(CollectionsKt.toList(arrayList), new a());
    }
}
