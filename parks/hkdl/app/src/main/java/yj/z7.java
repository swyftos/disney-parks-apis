package yj;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z7 {
    public final l1 a;
    public final Lazy b;
    public oi.a c;
    public j4 d;

    @SourceDebugExtension({"SMAP\nWebViewEventProcessorsFactoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEventProcessorsFactoryImpl.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewEventProcessorsFactoryImpl$createWebViewSessionReplayEventProcessor$1\n+ 2 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n70#2:102\n800#3,11:103\n*S KotlinDebug\n*F\n+ 1 WebViewEventProcessorsFactoryImpl.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewEventProcessorsFactoryImpl$createWebViewSessionReplayEventProcessor$1\n*L\n92#1:102\n92#1:103,11\n*E\n"})
    public static final class a extends Lambda implements Function0<ti.a> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            ArrayList arrayList = vj.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof ti.a) {
                    arrayList2.add(obj);
                }
            }
            return (ti.a) CollectionsKt.firstOrNull(arrayList2);
        }
    }

    public static final class b extends Lambda implements Function0<pg> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            pg.k.getClass();
            return pg.l;
        }
    }

    public static final class c extends Lambda implements Function0<uj> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            return new uj(z7.this.a, 126);
        }
    }

    public z7(l1 l1Var) {
        Intrinsics.checkNotNullParameter(l1Var, "touchTargetDetector");
        this.a = l1Var;
        this.b = LazyKt.lazy(new c());
    }

    public final ra a() {
        uj.b bVarI = uj.b.i();
        if (bVarI == null) {
            return null;
        }
        q7 q7VarD = bVarI.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "appModule.eventsBuildersFactory");
        a aVar = a.a;
        b bVar = b.a;
        j4 j4Var = this.d;
        if (j4Var == null) {
            oi.a aVarB = b();
            if (aVarB != null) {
                this.d = new j4(aVarB);
            }
            j4Var = this.d;
        }
        j4 j4Var2 = j4Var;
        Intrinsics.checkNotNull(j4Var2);
        oi.a aVarB2 = b();
        Intrinsics.checkNotNull(aVarB2);
        return new ra(q7VarD, aVar, bVar, j4Var2, aVarB2);
    }

    public final oi.a b() {
        bj.d preferencesStore;
        oi.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        ni.a aVarA = ni.a.INSTANCE.a();
        if (aVarA != null && (preferencesStore = aVarA.getPreferencesStore()) != null) {
            this.c = new oi.a(preferencesStore);
        }
        return this.c;
    }
}
