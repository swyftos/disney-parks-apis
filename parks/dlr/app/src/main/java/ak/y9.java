package ak;

import android.view.View;
import android.webkit.WebView;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nExternalViewsProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExternalViewsProcessor.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ExternalViewsProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,255:1\n215#2,2:256\n*S KotlinDebug\n*F\n+ 1 ExternalViewsProcessor.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/ExternalViewsProcessor\n*L\n103#1:256,2\n*E\n"})
public final class y9 implements com.contentsquare.android.api.bridge.flutter.b {

    @NotNull
    public static final WeakHashMap<View, com.contentsquare.android.api.bridge.flutter.a> h = new WeakHashMap<>();

    @NotNull
    public final le a;

    @NotNull
    public final o6 b;

    @NotNull
    public final kotlinx.coroutines.p0 c;

    @NotNull
    public final cj.c d;
    public a e;

    @NotNull
    public final WeakHashMap<WebView, q8> f;

    @NotNull
    public final WeakHashMap<View, b> g;

    public static final class a {

        @NotNull
        public final g a;

        @NotNull
        public final String b;

        @NotNull
        public final sg c;

        @NotNull
        public final n8 d;

        @NotNull
        public final zm0.d0<t1> e;

        public a(@NotNull g gVar, @NotNull String str, @NotNull sg sgVar, @NotNull n8 n8Var, @NotNull zm0.d0<t1> d0Var) {
            Intrinsics.checkNotNullParameter(gVar, "screenGraph");
            Intrinsics.checkNotNullParameter(str, "screenshot");
            Intrinsics.checkNotNullParameter(sgVar, "result");
            Intrinsics.checkNotNullParameter(n8Var, "screenGraphCallbackListener");
            Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
            this.a = gVar;
            this.b = str;
            this.c = sgVar;
            this.d = n8Var;
            this.e = d0Var;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e);
        }

        public final int hashCode() {
            return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "Parameter(screenGraph=" + this.a + ", screenshot=" + this.b + ", result=" + this.c + ", screenGraphCallbackListener=" + this.d + ", snapshotStateFlow=" + this.e + ')';
        }
    }

    public static final class b {

        @NotNull
        public final q8 a;

        @Nullable
        public final com.contentsquare.android.api.bridge.flutter.a b;

        public b(@NotNull q8 q8Var, @Nullable com.contentsquare.android.api.bridge.flutter.a aVar) {
            Intrinsics.checkNotNullParameter(q8Var, "jsonView");
            this.a = q8Var;
            this.b = aVar;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b);
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            com.contentsquare.android.api.bridge.flutter.a aVar = this.b;
            return iHashCode + (aVar == null ? 0 : aVar.hashCode());
        }

        @NotNull
        public final String toString() {
            return "ViewFound(jsonView=" + this.a + ", listener=" + this.b + ')';
        }
    }

    public static final class c extends Lambda implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public final /* synthetic */ Ref.IntRef l;
        public final /* synthetic */ y9 p;
        public final /* synthetic */ q8 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef, y9 y9Var, q8 q8Var) {
            super(1);
            this.l = intRef;
            this.p = y9Var;
            this.q = q8Var;
        }

        public final Object invoke(Object obj) {
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "result");
            if (Intrinsics.areEqual(pair, k9.d)) {
                this.l.element++;
                if (this.p.f.isEmpty()) {
                    this.p.a(this.l.element);
                } else {
                    this.p.e(this.l.element);
                }
            } else {
                y9 y9Var = this.p;
                kotlinx.coroutines.i.d(y9Var.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ja(pair, y9Var, this.q, this.l, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }
    }

    public y9(le leVar, o6 o6Var) {
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.a());
        Intrinsics.checkNotNullParameter(leVar, "pathDescriptor");
        Intrinsics.checkNotNullParameter(o6Var, "webViewDomUpdater");
        Intrinsics.checkNotNullParameter(p0VarA, "webViewProcessingScope");
        this.a = leVar;
        this.b = o6Var;
        this.c = p0VarA;
        this.d = new cj.c("ExternalViewsProcessor");
        this.f = new WeakHashMap<>();
        this.g = new WeakHashMap<>();
    }

    public final void a(int i) {
        this.f.clear();
        a aVar = null;
        if (i == 0) {
            c(null);
            return;
        }
        a aVar2 = this.e;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
            aVar2 = null;
        }
        String str = aVar2.a.b;
        a aVar3 = this.e;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
        } else {
            aVar = aVar3;
        }
        aVar.d.a(str);
    }

    public final void b(@NotNull g gVar, @NotNull String str, @NotNull sg sgVar, @NotNull n8 n8Var, @NotNull zm0.d0<t1> d0Var) {
        Intrinsics.checkNotNullParameter(gVar, "screenGraph");
        Intrinsics.checkNotNullParameter(str, "screenshot");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Intrinsics.checkNotNullParameter(n8Var, "screenGraphCallbackListener");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        this.e = new a(gVar, str, sgVar, n8Var, d0Var);
        f(null);
    }

    public final void c(Boolean bool) {
        boolean zA;
        a aVar = null;
        if (bool != null) {
            zA = !bool.booleanValue();
        } else {
            a aVar2 = this.e;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parameter");
                aVar2 = null;
            }
            zA = aVar2.c.a();
        }
        a aVar3 = this.e;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
            aVar3 = null;
        }
        aVar3.e.h(t1.g.a);
        a aVar4 = this.e;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
            aVar4 = null;
        }
        n8 n8Var = aVar4.d;
        a aVar5 = this.e;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
            aVar5 = null;
        }
        g gVar = aVar5.a;
        a aVar6 = this.e;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parameter");
        } else {
            aVar = aVar6;
        }
        n8Var.a(gVar, aVar.b, zA);
    }

    public final boolean d() {
        return (this.f.isEmpty() && this.g.isEmpty()) ? false : true;
    }

    public final void e(int i) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        Set<Map.Entry<WebView, q8>> setEntrySet = this.f.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "webViewFound.entries");
        Map.Entry entry = (Map.Entry) CollectionsKt.first(setEntrySet);
        Intrinsics.checkNotNullExpressionValue(entry, "first()");
        WebView webView = (WebView) entry.getKey();
        q8 q8Var = (q8) entry.getValue();
        this.f.remove(webView);
        gd gdVar = gd.a;
        Intrinsics.checkNotNullExpressionValue(webView, "webView");
        gdVar.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        c8 c8Var = gd.g.get(webView);
        k9 k9Var = c8Var != null ? c8Var.g : null;
        if (k9Var != null) {
            k9Var.d(new c(intRef, this, q8Var));
        } else if (this.f.isEmpty()) {
            a(intRef.element);
        } else {
            e(intRef.element);
        }
    }

    public final void f(Boolean bool) {
        if (this.g.isEmpty()) {
            if (this.f.isEmpty()) {
                c(bool);
                return;
            } else {
                e(0);
                return;
            }
        }
        Set<Map.Entry<View, b>> setEntrySet = this.g.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "registeredViewsFound.entries");
        Object objFirst = CollectionsKt.first(setEntrySet);
        Intrinsics.checkNotNullExpressionValue(objFirst, "registeredViewsFound.entries.first()");
        Map.Entry entry = (Map.Entry) objFirst;
        com.contentsquare.android.api.bridge.flutter.a aVar = h.get(entry.getKey());
        String strA = this.a.a((View) entry.getKey());
        if (aVar != null) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "viewFound.key");
            aVar.a((View) key, strA, this);
        }
    }
}
