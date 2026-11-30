package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jq0.a1;
import jq0.o1;
import jq0.x0;
import jq0.z0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\t\u001d\u001e\u001f !\"#$%B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\u000f\u001a\u00020\u000e2+\u0010\r\u001a'\b\u0001\u0012\b\u0012\u00060\tR\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0002\b\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0005\u001a\u00020\u000b*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder;", "", "Landroid/content/Context;", "appContext", "", "serializeFailures", "<init>", "(Landroid/content/Context;Z)V", "Lkotlin/Function2;", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/serialization/json/JsonObject;", "formJson", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "failures", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "constraints", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "Z", "ApiLevelConstraint", "AttributeFailure", "AttributeFailureCategory", "Companion", "Constraint", "FailureGroup", "FeatureConstraint", "LogBuilderSession", "PermissionConstraint", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,367:1\n27#2,4:368\n1855#3:372\n1856#3:374\n1#4:373\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder\n*L\n67#1:368,4\n81#1:372\n81#1:374\n*E\n"})
public final class b0 {

    @NotNull
    public static final h d = new h(null);

    @NotNull
    private static final Json e;
    public static int f = 56;
    public static int g = 0;
    public static int h = 1;
    public static int i = 2;

    @NotNull
    private final Context a;
    private final boolean b;

    @NotNull
    private final o1<String, e> c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$PermissionConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "permission", "Ljava/lang/String;", "getPermission", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements e {
        @NotNull
        public final String a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1855#2,2:368\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2\n*L\n92#1:368,2\n*E\n"})
    public static final class b extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ List<k> l;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/inmobile/sse/datacollection/LogBuilder$FailureGroup;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function1<k, Comparable<?>> {
            public static final a l;

            static {
                a aVar = new a();
                int i = i() + h();
                int i2 = ((i() + h()) * i()) % f();
                g();
                int i3 = (i * i()) % f();
                g();
                l = aVar;
            }

            public a() {
                super(1);
            }

            public static int f() {
                return 2;
            }

            public static int g() {
                return 0;
            }

            public static int h() {
                return 1;
            }

            public static int i() {
                return 87;
            }

            @Nullable
            public final Comparable<?> a(@NotNull k kVar) {
                Intrinsics.checkNotNullParameter(kVar, "it");
                int i = ((i() + h()) * i()) % f();
                g();
                return kVar.e();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int i = ((i() + h()) * i()) % f();
                g();
                return a((k) obj);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.b0$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/inmobile/sse/datacollection/LogBuilder$FailureGroup;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0014b extends Lambda implements Function1<k, Comparable<?>> {
            public static final C0014b l = new C0014b();

            static {
                int i = i();
                int iH = (i * (h() + i)) % f();
            }

            public C0014b() {
                super(1);
            }

            public static int f() {
                return 2;
            }

            public static int g() {
                return 0;
            }

            public static int h() {
                return 1;
            }

            public static int i() {
                return 71;
            }

            @Nullable
            public final Comparable<?> a(@NotNull k kVar) {
                Intrinsics.checkNotNullParameter(kVar, "it");
                if (((i() + h()) * i()) % f() != g()) {
                    int i = ((i() + h()) * i()) % f();
                    g();
                }
                return kVar.f();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int i = ((i() + h()) * i()) % f();
                g();
                return a((k) obj);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class c extends Lambda implements Function1<JsonObjectBuilder, Unit> {
            public final /* synthetic */ k l;

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2$3$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1855#2,2:368\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$serializeFailures$2$3$1$1\n*L\n95#1:368,2\n*E\n"})
            public static final class a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
                public final /* synthetic */ k l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(k kVar) {
                    super(1);
                    this.l = kVar;
                }

                public static int f() {
                    return 2;
                }

                public static int g() {
                    return 0;
                }

                public static int h() {
                    return 1;
                }

                public static int i() {
                    return 98;
                }

                public final void a(@NotNull JsonArrayBuilder jsonArrayBuilder) {
                    Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
                    for (String str : CollectionsKt.sorted(this.l.g())) {
                        int i = ((i() + h()) * i()) % f();
                        g();
                        JsonElementBuildersKt.add(jsonArrayBuilder, str);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    int i = ((i() + h()) * i()) % f();
                    g();
                    a((JsonArrayBuilder) obj);
                    int i2 = ((i() + h()) * i()) % f();
                    g();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(k kVar) {
                super(1);
                this.l = kVar;
            }

            public static int f() {
                return 2;
            }

            public static int g() {
                return 0;
            }

            public static int h() {
                return 1;
            }

            public static int i() {
                return 45;
            }

            public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
                int i = i();
                int iH = h();
                int i2 = ((i() + h()) * i()) % f();
                g();
                int i3 = ((i + iH) * i()) % f();
                g();
                Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "attributes", new a(this.l));
                JsonElementBuildersKt.put(jsonObjectBuilder, OppServicesCrashHelper.CATEGORY, this.l.e().name());
                JsonElementBuildersKt.put(jsonObjectBuilder, "cause", this.l.f());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int i = i() + h();
                int i2 = i();
                int i3 = ((i() + h()) * i()) % f();
                g();
                int iF = (i * i2) % f();
                g();
                a((JsonObjectBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<k> list) {
            super(1);
            this.l = list;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 54;
        }

        public final void a(@NotNull JsonArrayBuilder jsonArrayBuilder) {
            int i = ((i() + h()) * i()) % f();
            g();
            Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
            List<k> list = this.l;
            int i2 = i();
            int iH = (i2 * (h() + i2)) % f();
            Iterator it = CollectionsKt.sortedWith(list, ComparisonsKt.compareBy(new Function1[]{a.l, C0014b.l})).iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new c((k) it.next()));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int i = ((i() + h()) * i()) % f();
            g();
            a((JsonArrayBuilder) obj);
            Unit unit = Unit.INSTANCE;
            int i2 = ((i() + h()) * i()) % f();
            g();
            return unit;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.LogBuilder", f = "LogBuilder.kt", i = {0, 0, 0, 0}, l = {69}, m = "formJson", n = {"this", "builder$iv", "$this$formJson_u24lambda_u240", "session"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class c extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public /* synthetic */ Object s;
        public int u;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 51;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            b0 b0Var = b0.this;
            int iN = ((n() + l()) * n()) % m();
            k();
            int iN2 = n();
            int iL = (iN2 * (l() + iN2)) % m();
            return b0Var.c(null, this);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\nJ.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "", "", "attribute", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", OppServicesCrashHelper.CATEGORY, "message", "<init>", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "()Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "component3", "copy", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;)Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "Ljava/lang/String;", "getAttribute", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "getCategory", "getMessage", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class d {
        public static int d = 4;
        public static int e = 0;
        public static int f = 1;
        public static int g = 2;

        @NotNull
        private final String a;

        @NotNull
        private final l b;

        @NotNull
        private final String c;

        public d(@NotNull String str, @NotNull l lVar, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "attribute");
            Intrinsics.checkNotNullParameter(lVar, OppServicesCrashHelper.CATEGORY);
            Intrinsics.checkNotNullParameter(str2, "message");
            this.a = str;
            this.b = lVar;
            this.c = str2;
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 25;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 1;
        }

        @NotNull
        public final String e() {
            int i = d + f;
            int iB = b();
            if ((iB * (f + iB)) % c() != 0) {
                d = b();
                e = b();
            }
            if ((i * d) % g != e) {
                d = 17;
                e = b();
            }
            return this.a;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            if (((b() + d()) * b()) % g != a()) {
                d = b();
                e = 65;
            }
            if (!Intrinsics.areEqual(this.a, dVar.a)) {
                return false;
            }
            if (this.b == dVar.b) {
                return Intrinsics.areEqual(this.c, dVar.c);
            }
            int i = d;
            if ((i * (f + i)) % g != 0) {
                d = 20;
                e = 6;
            }
            return false;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getC() {
            return this.c;
        }

        @NotNull
        public final l g() {
            int i = d;
            if (((f + i) * i) % g != e) {
                d = b();
                e = b();
            }
            l lVar = this.b;
            int i2 = d;
            if ((i2 * (f + i2)) % g != 0) {
                d = 35;
                e = b();
            }
            return lVar;
        }

        public int hashCode() {
            int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
            int i = d;
            int i2 = f;
            int i3 = g;
            int i4 = ((i + i2) * i) % i3;
            if (((i2 + i) * i) % i3 != e) {
                d = b();
                e = b();
            }
            if (i4 != e) {
                d = b();
                e = 8;
            }
            return (iHashCode * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.a;
            int i = d;
            if (((f + i) * i) % g != e) {
                d = b();
                e = 88;
            }
            String str2 = "AttributeFailure(attribute=" + str + ", category=" + this.b + ", message=" + this.c + ")";
            if (((b() + d()) * b()) % c() != e) {
                d = b();
                e = b();
            }
            return str2;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$FeatureConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$PermissionConstraint;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface e {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$FeatureConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "feature", "Ljava/lang/String;", "getFeature", "()Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f implements e {
        @NotNull
        public final String a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class g extends Lambda implements Function1<JsonBuilder, Unit> {
        public static final g l;

        static {
            int iG = ((g() + h()) * g()) % f();
            i();
            l = new g();
            int iG2 = ((g() + h()) * g()) % f();
            i();
        }

        public g() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 9;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            j((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void j(@NotNull JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            jsonBuilder.setPrettyPrint(true);
            int iG = g();
            int iH = h();
            int iG2 = g();
            int iH2 = (iG2 * (h() + iG2)) % f();
            int iF = (iG * (iH + iG)) % f();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/json/Json;", "jsonPrettyPrint", "Lkotlinx/serialization/json/Json;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class h {
        private h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0011Jo\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142(\b\n\u0010\u0019\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001aH\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJo\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142(\b\n\u0010\u0019\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001aH\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ'\u0010 \u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0010J\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010\"Jo\u0010$\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142(\b\n\u0010\u0019\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001aH\u0086Hø\u0001\u0000¢\u0006\u0004\b$\u0010\u001dJ%\u0010$\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010#H\u0087@ø\u0001\u0000¢\u0006\u0004\b$\u0010&Jo\u0010(\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142(\b\n\u0010\u0019\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001aH\u0086Hø\u0001\u0000¢\u0006\u0004\b(\u0010\u001dJo\u0010)\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142(\b\n\u0010\u0019\u001a\"\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001aH\u0086Hø\u0001\u0000¢\u0006\u0004\b)\u0010\u001dJ%\u0010)\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0002¢\u0006\u0004\b-\u0010.Jq\u00100\u001a\u00020\u000e\"\u0004\b\u0000\u0010/2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142&\b\n\u0010\u0019\u001a \b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aH\u0082Hø\u0001\u0000¢\u0006\u0004\b0\u0010\u001dJ\r\u00101\u001a\u00020\u000e¢\u0006\u0004\b1\u00102R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R(\u00105\u001a\b\u0012\u0004\u0012\u00020,048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "jsonObjectBuilder", "Lcom/inmobile/sse/utilities/MultiMap;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "constraints", "<init>", "(Lcom/inmobile/sse/datacollection/LogBuilder;Lkotlinx/serialization/json/JsonObjectBuilder;Lcom/inmobile/sse/utilities/MultiMap;)V", "attribute", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", OppServicesCrashHelper.CATEGORY, "message", "", "attrRejection", "(Ljava/lang/String;Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "serializeNull", "", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lkotlinx/serialization/json/JsonArray;", "fallback", "Lkotlin/Function0;", "collector", "captureArray", "(Ljava/lang/String;ZLjava/util/Collection;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureBoolean", "failureType", "captureFailure", "error", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "", "captureNumber", ServicesConstants.VALUE, "(Ljava/lang/String;Ljava/lang/Number;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/serialization/json/JsonObject;", "captureObject", "captureString", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "additionalConstraints", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "checkConstraints", "(Ljava/lang/String;Ljava/util/Collection;)Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailure;", "T", "collect", "logFailures", "()V", "Lcom/inmobile/sse/utilities/MultiMap;", "", "failures", "Ljava/util/List;", "getFailures", "()Ljava/util/List;", "setFailures", "(Ljava/util/List;)V", "Lkotlinx/serialization/json/JsonObjectBuilder;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 5 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 6 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,367:1\n131#1,35:370\n217#1,8:405\n131#1,35:413\n231#1:448\n131#1,35:449\n241#1,8:484\n131#1,35:492\n255#1:527\n131#1,35:528\n131#1,35:563\n131#1,35:598\n1855#2,2:368\n27#3,4:633\n113#4:637\n32#5:638\n80#6:639\n*S KotlinDebug\n*F\n+ 1 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n224#1:370,35\n238#1:405,8\n238#1:413,35\n238#1:448\n248#1:449,35\n262#1:484,8\n262#1:492,35\n262#1:527\n272#1:528,35\n296#1:563,35\n312#1:598,35\n171#1:368,2\n358#1:633,4\n361#1:637\n361#1:638\n361#1:639\n*E\n"})
    public final class i {
        public static int e = 69;
        public static int f = 1;
        public static int g = 2;
        public static int h;

        @NotNull
        private final JsonObjectBuilder a;

        @NotNull
        private final a1<String, e> b;

        @NotNull
        private List<d> c;
        public final /* synthetic */ b0 d;

        /* JADX WARN: Multi-variable type inference failed */
        public i(@NotNull b0 b0Var, @NotNull JsonObjectBuilder jsonObjectBuilder, a1<String, ? extends e> a1Var) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "jsonObjectBuilder");
            Intrinsics.checkNotNullParameter(a1Var, "constraints");
            this.d = b0Var;
            this.a = jsonObjectBuilder;
            this.b = a1Var;
            this.c = new ArrayList();
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 31;
        }

        public static int d() {
            return 0;
        }

        private final void e(String str, l lVar, String str2) {
            this.c.add(new d(str, lVar, str2));
        }

        public static final /* synthetic */ d f(i iVar, String str, Collection collection) {
            if (((e + b()) * e) % a() != d()) {
                e = 56;
                h = 16;
            }
            int iC = c();
            if ((iC * (f + iC)) % g != 0) {
                e = 57;
                h = 11;
            }
            return iVar.g(str, collection);
        }

        private final d g(String str, Collection<? extends e> collection) throws Throwable {
            IntRange intRangeB;
            StringBuilder sb;
            String str2;
            Set<e> setUnion = CollectionsKt.union(this.b.a(str), collection);
            b0 b0Var = this.d;
            for (e eVar : setUnion) {
                if (eVar instanceof j) {
                    j jVar = (j) eVar;
                    boolean z = false;
                    boolean z2 = jVar.b() != null && Build.VERSION.SDK_INT < jVar.b().intValue();
                    int i = e;
                    if ((i * (f + i)) % a() != 0) {
                        e = c();
                        h = c();
                    }
                    if (jVar.c() != null && Build.VERSION.SDK_INT > jVar.c().intValue()) {
                        z = true;
                    }
                    if (z2 || z) {
                        if (jVar.b() != null && jVar.c() != null) {
                            intRangeB = new IntRange(jVar.b().intValue(), jVar.c().intValue());
                            sb = new StringBuilder();
                            str2 = "API ";
                        } else if (jVar.c() != null) {
                            intRangeB = jVar.c();
                            sb = new StringBuilder();
                            str2 = "API <= ";
                        } else {
                            intRangeB = jVar.b();
                            sb = new StringBuilder();
                            str2 = "API >= ";
                        }
                        sb.append(str2);
                        sb.append(intRangeB);
                        sb.append(" required");
                        return new d(str, l.f19042804280428, sb.toString());
                    }
                } else if (eVar instanceof f) {
                    try {
                        f fVar = (f) eVar;
                        if (!((PackageManager) Class.forName(C0032.m13770472047204720472("G2\u000b|\u0015`H',?3^q\u000e|F\u0019$\u0011cB\u0010=", (char) (C0065.m1430041504150415() ^ 1675860151), (char) (C0065.m1430041504150415() ^ 1675860184), (char) (C0064.m1426041504150415() ^ (-1960808928)))).getMethod(C0032.m137304720472047204720472("0-;\u0016&'.#(%\f\u001f+\u001d\"\u001f+", (char) (C0064.m1426041504150415() ^ (-1960808938)), (char) (C0064.m1426041504150415() ^ (-1960808924))), null).invoke(b0Var.a, null)).hasSystemFeature(fVar.a())) {
                            return new d(str, l.f2204280428, fVar.a());
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } else if (eVar instanceof a) {
                    int i2 = e;
                    if (((f + i2) * i2) % g != h) {
                        e = 90;
                        h = c();
                    }
                    a aVar = (a) eVar;
                    if (!z0.e(b0Var.a, aVar.a())) {
                        return new d(str, l.f2204280428, aVar.a());
                    }
                } else {
                    continue;
                }
            }
            return null;
        }

        public static final /* synthetic */ JsonObjectBuilder h(i iVar) {
            int i = e;
            if (((f + i) * i) % g != h) {
                e = 31;
                h = 53;
            }
            int iC = c();
            if ((iC * (f + iC)) % g != 0) {
                e = c();
                h = 64;
            }
            return iVar.a;
        }

        private final void i(String str, Throwable th) {
            String message;
            String message2;
            if ((th instanceof IllegalStateException) && (message2 = th.getMessage()) != null) {
                boolean zStartsWith$default = StringsKt.startsWith$default(message2, "No DataProvider found for", false, 2, (Object) null);
                int i = e;
                if (((f + i) * i) % g != h) {
                    e = 25;
                    h = 9;
                }
                if (zStartsWith$default) {
                    e(str, l.f2304280428, "This data is not using this version of the SDK");
                    return;
                } else if (((e + b()) * e) % g != h) {
                    e = c();
                    h = 55;
                }
            }
            if ((th instanceof IllegalStateException) && (message = th.getMessage()) != null && StringsKt.startsWith$default(message, "DataIdentifier", false, 2, (Object) null)) {
                String message3 = th.getMessage();
                Intrinsics.checkNotNull(message3);
                if (StringsKt.contains$default(message3, "unavailable due to missing permission", false, 2, (Object) null)) {
                    String message4 = th.getMessage();
                    Intrinsics.checkNotNull(message4);
                    e(str, l.f250428, "android.permission." + StringsKt.split$default(message4, new String[]{"android.permission."}, false, 0, 6, (Object) null).get(1));
                    return;
                }
            }
            e(str, l.f20042804280428, Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage());
        }

        public static final /* synthetic */ void k(i iVar, String str, Throwable th) {
            int i = e;
            int i2 = f;
            if (((i + i2) * i) % g != h) {
                if ((i * (i2 + i)) % a() != 0) {
                    e = c();
                    h = c();
                }
                e = c();
                h = c();
            }
            iVar.i(str, th);
        }

        @NotNull
        public final List<d> j() {
            List<d> list = this.c;
            int i = e;
            if (((f + i) * i) % g != h) {
                e = c();
                h = 62;
            }
            return list;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "Lcom/inmobile/sse/datacollection/LogBuilder$Constraint;", "", "minApi", "maxApi", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMaxApi", "()Ljava/lang/Integer;", "getMinApi", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class j implements e {
        public static int c = 54;
        public static int d = 0;
        public static int e = 1;
        public static int f = 2;

        @Nullable
        private final Integer a;

        @Nullable
        private final Integer b;

        public j(@Nullable Integer num, @Nullable Integer num2) {
            this.a = num;
            this.b = num2;
        }

        public static int a() {
            return 8;
        }

        @Nullable
        public final Integer b() {
            int i = c;
            if ((i * (e + i)) % f != 0) {
                c = a();
                d = 98;
            }
            return this.a;
        }

        @Nullable
        public final Integer c() {
            int iA = a();
            if ((iA * (e + iA)) % f != 0) {
                c = 56;
                d = 40;
            }
            return this.b;
        }

        public /* synthetic */ j(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000bJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$FailureGroup;", "", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", OppServicesCrashHelper.CATEGORY, "", "cause", "", "attributes", "<init>", "(Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "component2", "component3", "()Ljava/util/List;", "copy", "(Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;Ljava/lang/String;Ljava/util/List;)Lcom/inmobile/sse/datacollection/LogBuilder$FailureGroup;", "Ljava/util/List;", "getAttributes", "Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "getCategory", "Ljava/lang/String;", "getCause", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final /* data */ class k {
        public static int d = 84;
        public static int e = 0;
        public static int f = 2;
        public static int g = 1;

        @NotNull
        private final l a;

        @NotNull
        private final String b;

        @NotNull
        private final List<String> c;

        public k(@NotNull l lVar, @NotNull String str, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(lVar, OppServicesCrashHelper.CATEGORY);
            Intrinsics.checkNotNullParameter(str, "cause");
            Intrinsics.checkNotNullParameter(list, "attributes");
            this.a = lVar;
            this.b = str;
            this.c = list;
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 56;
        }

        public static int d() {
            return 0;
        }

        @NotNull
        public final l e() {
            l lVar = this.a;
            int iB = (d + b()) * d;
            int i = f;
            if (iB % i != e) {
                d = 12;
                e = 24;
                if ((12 * (g + 12)) % i != 0) {
                    d = c();
                    e = c();
                }
            }
            return lVar;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof k) {
                k kVar = (k) other;
                return this.a == kVar.a && Intrinsics.areEqual(this.b, kVar.b) && Intrinsics.areEqual(this.c, kVar.c);
            }
            int i = d;
            if (((g + i) * i) % a() != e) {
                d = 68;
                e = c();
                int i2 = d;
                if ((i2 * (g + i2)) % f != 0) {
                    d = 82;
                    e = c();
                }
            }
            return false;
        }

        @NotNull
        public final String f() {
            int iC = (c() + g) * c();
            int i = f;
            int i2 = d;
            if (((g + i2) * i2) % a() != e) {
                d = 28;
                e = 47;
            }
            if (iC % i != e) {
                d = 10;
                e = 59;
            }
            return this.b;
        }

        @NotNull
        public final List<String> g() {
            int i = d;
            if ((i * (g + i)) % f != 0) {
                d = c();
                e = 67;
            }
            int i2 = d;
            if (((g + i2) * i2) % f != e) {
                d = c();
                e = 53;
            }
            return this.c;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int i = d;
            if (((g + i) * i) % f != e) {
                d = 76;
                e = c();
            }
            int iHashCode2 = str.hashCode();
            int i2 = d;
            if ((i2 * (g + i2)) % f != 0) {
                d = c();
                e = 14;
            }
            return ((iHashCode + iHashCode2) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            l lVar = this.a;
            String str = this.b;
            List<String> list = this.c;
            int i = d;
            if (((g + i) * i) % f != d()) {
                int i2 = d;
                if ((i2 * (g + i2)) % f != 0) {
                    d = c();
                    e = c();
                }
                d = 44;
                e = 57;
            }
            return "FailureGroup(category=" + lVar + ", cause=" + str + ", attributes=" + list + ")";
        }

        public /* synthetic */ k(l lVar, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(lVar, str, (i & 4) != 0 ? new ArrayList() : list);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/inmobile/sse/datacollection/LogBuilder$AttributeFailureCategory;", "", "<init>", "(Ljava/lang/String;I)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum l {
        f2204280428,
        f19042804280428,
        f250428,
        f2104280428,
        f2304280428,
        f20042804280428;

        static {
            int iM132004060406 = m132004060406();
            int iM1319040604060406 = (iM132004060406 * (m1319040604060406() + iM132004060406)) % m132204060406();
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static l[] valuesCustom() {
            int iM132004060406 = m132004060406();
            int iM1319040604060406 = (iM132004060406 * (m1319040604060406() + iM132004060406)) % m132204060406();
            int iM132004060407 = ((m132004060406() + m1319040604060406()) * m132004060406()) % m132204060406();
            m132104060406();
            return (l[]) values().clone();
        }

        /* JADX INFO: renamed from: І04060406ІІ0406І, reason: contains not printable characters */
        public static int m1319040604060406() {
            return 1;
        }

        /* JADX INFO: renamed from: І0406ІІІ0406І, reason: contains not printable characters */
        public static int m132004060406() {
            return 70;
        }

        /* JADX INFO: renamed from: ІІ0406ІІ0406І, reason: contains not printable characters */
        public static int m132104060406() {
            return 0;
        }

        /* JADX INFO: renamed from: ІІІ0406І0406І, reason: contains not printable characters */
        public static int m132204060406() {
            return 2;
        }

        /* JADX INFO: renamed from: ѧ04670467ѧ046704670467, reason: contains not printable characters */
        public static l m132304670467046704670467(String str) {
            Enum enumM1348041F041F041F041F = C0026.m1348041F041F041F041F(l.class, str);
            int iM132004060406 = m132004060406();
            if ((iM132004060406 * (m1319040604060406() + iM132004060406)) % m132204060406() != 0) {
                int iM132004060407 = m132004060406();
                int iM1319040604060406 = (iM132004060407 * (m1319040604060406() + iM132004060407)) % m132204060406();
            }
            return (l) enumM1348041F041F041F041F;
        }
    }

    static {
        int i2 = f;
        if (((h + i2) * i2) % i != g) {
            f = d();
            g = 45;
        }
        e = JsonKt.Json$default((Json) null, g.l, 1, (Object) null);
    }

    public b0(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.a = context;
        this.b = z;
        this.c = x0.b(new Pair[0]);
    }

    private final void b(JsonObjectBuilder jsonObjectBuilder, List<d> list) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (d dVar : list) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                k kVar = (k) next;
                if (kVar.e() == dVar.g() && Intrinsics.areEqual(kVar.f(), dVar.getC())) {
                    int i2 = f;
                    if ((i2 * (h + i2)) % e() == 0) {
                        break;
                    }
                    f = 24;
                    g = d();
                    break;
                }
            }
            k kVar2 = (k) next;
            if (kVar2 == null) {
                k kVar3 = new k(dVar.g(), dVar.getC(), null, 4, null);
                arrayList.add(kVar3);
                kVar2 = kVar3;
            }
            kVar2.g().add(dVar.e());
            int i3 = f;
            if ((i3 * (h + i3)) % e() != 0) {
                f = 63;
                g = d();
            }
        }
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "failures", new b(arrayList));
    }

    public static int d() {
        return 79;
    }

    public static int e() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Nullable
    public final Object c(@NotNull Function2<? super i, ? super Continuation<? super Unit>, ?> function2, @NotNull Continuation<? super JsonObject> continuation) {
        c cVar;
        i iVar;
        JsonObjectBuilder jsonObjectBuilder;
        JsonObjectBuilder jsonObjectBuilder2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.u & Integer.MIN_VALUE;
            int i3 = f;
            if (((h + i3) * i3) % e() != g) {
                f = 53;
                g = d();
            }
            if (i2 != 0) {
                cVar.u -= Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cVar.u;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            iVar = new i(this, jsonObjectBuilder3, x0.a(this.c));
            cVar.o = this;
            cVar.p = jsonObjectBuilder3;
            cVar.q = jsonObjectBuilder3;
            cVar.r = iVar;
            cVar.u = 1;
            if (function2.invoke(iVar, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObjectBuilder = jsonObjectBuilder3;
            jsonObjectBuilder2 = jsonObjectBuilder;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i iVar2 = (i) cVar.r;
            Object obj2 = cVar.q;
            int i5 = f;
            if ((i5 * (h + i5)) % i != 0) {
                f = 3;
                g = 71;
            }
            jsonObjectBuilder = (JsonObjectBuilder) obj2;
            jsonObjectBuilder2 = (JsonObjectBuilder) cVar.p;
            b0 b0Var = (b0) cVar.o;
            ResultKt.throwOnFailure(obj);
            iVar = iVar2;
            this = b0Var;
        }
        if (this.b) {
            this.b(jsonObjectBuilder, iVar.j());
        }
        return jsonObjectBuilder2.build();
    }
}
