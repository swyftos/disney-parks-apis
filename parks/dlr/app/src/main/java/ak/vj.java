package ak;

import android.content.Context;
import com.contentsquare.android.ComposeModule;
import com.contentsquare.android.ErrorAnalysisModule;
import com.contentsquare.android.survey.SurveyModule;
import io.heap.core.Heap;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nModuleStarter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n70#1:118\n800#2,11:119\n1855#2,2:130\n800#2,11:132\n*S KotlinDebug\n*F\n+ 1 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n*L\n37#1:118\n37#1:119,11\n57#1:130,2\n70#1:132,11\n*E\n"})
public final class vj {

    @NotNull
    public static final cj.c a = new cj.c("ModuleStarter");

    @NotNull
    public static final ArrayList b = new ArrayList();

    @NotNull
    public static final Lazy c = LazyKt.lazy(a.l);

    @NotNull
    public static final Lazy d = LazyKt.lazy(b.l);

    public static final class a extends Lambda implements Function0<ui.a> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            cj.c cVar = vj.a;
            ui.a aVar = null;
            try {
                aVar = (ui.a) ComposeModule.class.asSubclass(ui.a.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e) {
                vj.a.f("Loading module failed: " + e);
            }
            vj.a.f(aVar + " loaded and started");
            return aVar;
        }
    }

    public static final class b extends Lambda implements Function0<xi.b> {
        public static final b l = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            xi.b bVar;
            cj.c cVar = vj.a;
            try {
                Heap heap = Heap.a;
                Intrinsics.checkNotNullExpressionValue(Heap.class, "heapClass");
                bVar = new xi.b(Heap.class, gk.l);
            } catch (Exception e) {
                vj.a.f("Loading Heap module failed: " + e);
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            vj.a.f("Heap Detected and loaded: " + bVar);
            return bVar;
        }
    }

    @Nullable
    public static final ui.a a() {
        return (ui.a) c.getValue();
    }

    @JvmStatic
    public static final void b(@NotNull Context context) {
        qi.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        for (qi.b bVar2 : b) {
            bVar2.f(context);
            a.f(bVar2 + " stopped");
        }
        b.clear();
        try {
            bVar = (qi.b) ErrorAnalysisModule.class.asSubclass(qi.b.class).getConstructor(vi.b.class).newInstance(new pj.a());
        } catch (Exception e) {
            a.f("Loading module failed: " + e);
            bVar = null;
        }
        if (bVar != null) {
            bVar.a(context);
            b.add(bVar);
            a.f(bVar + " loaded and started");
        }
        SurveyModule surveyModuleA = SurveyModule.INSTANCE.a();
        surveyModuleA.a(context);
        b.add(surveyModuleA);
        a.f(surveyModuleA + " loaded and started");
    }
}
