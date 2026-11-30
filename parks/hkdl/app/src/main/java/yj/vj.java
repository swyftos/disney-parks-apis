package yj;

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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nModuleStarter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n70#1:118\n800#2,11:119\n1855#2,2:130\n800#2,11:132\n*S KotlinDebug\n*F\n+ 1 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n*L\n37#1:118\n37#1:119,11\n57#1:130,2\n70#1:132,11\n*E\n"})
public final class vj {
    public static final aj.c a = new aj.c("ModuleStarter");
    public static final ArrayList b = new ArrayList();
    public static final Lazy c = LazyKt.lazy(a.a);
    public static final Lazy d = LazyKt.lazy(b.a);

    public static final class a extends Lambda implements Function0<si.a> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            aj.c cVar = vj.a;
            si.a aVar = null;
            try {
                aVar = (si.a) ComposeModule.class.asSubclass(si.a.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e) {
                vj.a.f("Loading module failed: " + e);
            }
            vj.a.f(aVar + " loaded and started");
            return aVar;
        }
    }

    public static final class b extends Lambda implements Function0<vi.b> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            vi.b bVar;
            aj.c cVar = vj.a;
            try {
                Heap heap = Heap.a;
                Intrinsics.checkNotNullExpressionValue(Heap.class, "heapClass");
                bVar = new vi.b(Heap.class, gk.a);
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

    public static final si.a a() {
        return (si.a) c.getValue();
    }

    @JvmStatic
    public static final void b(Context context) {
        oi.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        for (oi.b bVar2 : b) {
            bVar2.e(context);
            a.f(bVar2 + " stopped");
        }
        b.clear();
        try {
            bVar = (oi.b) ErrorAnalysisModule.class.asSubclass(oi.b.class).getConstructor(ti.b.class).newInstance(new nj.a());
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
