package yi;

import aj.c;
import com.baidu.mapsdkplatform.comapi.d;
import ej.v;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0019\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$¨\u0006&"}, d2 = {"Lyi/b;", "", "Lxi/b;", "configuration", "Lzi/a;", "httpConnection", "Lej/b;", "buildConfig", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lxi/b;Lzi/a;Lej/b;Lkotlinx/coroutines/l0;)V", "", "endpoint", "userId", "packageName", d.a, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lzi/d;", "response", "e", "(Lzi/d;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "", "onDownloadedCallback", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "a", "Lxi/b;", "b", "Lzi/a;", "Lej/b;", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Laj/c;", "Laj/c;", "logger", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final xi.b configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final zi.a httpConnection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ej.b buildConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final c logger;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.core.features.config.network.ConfigurationDownloader$execute$1", f = "ConfigurationDownloader.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ Function0<Unit> o;

        /* JADX INFO: renamed from: yi.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.contentsquare.android.core.features.config.network.ConfigurationDownloader$execute$1$1", f = "ConfigurationDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0313a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ Function0<Unit> k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0313a(Function0<Unit> function0, Continuation<? super C0313a> continuation) {
                super(2, continuation);
                this.k = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0313a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.k.invoke();
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.l, this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strD = b.this.d(this.l, this.m, this.n);
                if (strD != null) {
                    b.this.configuration.k(strD);
                    p2 p2VarC = g1.c();
                    C0313a c0313a = new C0313a(this.o, null);
                    this.j = 1;
                    if (i.g(p2VarC, c0313a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public b(xi.b bVar, zi.a aVar, ej.b bVar2) {
        this(bVar, aVar, bVar2, null, 8, null);
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar2, "buildConfig");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(String endpoint, String userId, String packageName) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        if (this.configuration.getLastETag().length() > 0) {
            mapCreateMapBuilder.put("If-None-Match", this.configuration.getLastETag());
        }
        if (userId != null && Intrinsics.areEqual(this.buildConfig.a(), "qa")) {
            mapCreateMapBuilder.put("uid", userId);
        }
        return e(this.httpConnection.d(endpoint, MapsKt.build(mapCreateMapBuilder)), endpoint, packageName);
    }

    private final String e(zi.d response, String endpoint, String packageName) {
        int status = response.getStatus();
        if (status == 200) {
            String stringResponse = response.getStringResponse();
            if (stringResponse != null) {
                xi.b bVar = this.configuration;
                List<String> list = response.e().get("ETag");
                String str = list != null ? (String) CollectionsKt.first(list) : null;
                if (str == null) {
                    str = "";
                }
                bVar.l(str);
                this.logger.f("Got remote config: ".concat(stringResponse));
                return stringResponse;
            }
        } else if (status == 304) {
            this.configuration.i();
        } else if (status != 404) {
            this.logger.l("Failed to get the Contentsquare configuration from server: " + response.getStatus() + " HTTP code.");
        } else {
            this.logger.h("Got HTTP_NOT_FOUND for endpoint " + endpoint);
            this.logger.k("Config for package name '" + packageName + "' could not be retrieved. A Contentsquare project mightnot have been created for you yet. Send your package name to your Contentsquare contact.");
        }
        return null;
    }

    public final void c(String userId, String packageName, Function0<Unit> onDownloadedCallback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(onDownloadedCallback, "onDownloadedCallback");
        if (this.configuration.d()) {
            this.logger.f("Config expired, replacing with an empty config until we fetch a new one");
            this.configuration.g();
        }
        i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new a(v.e(packageName), userId, packageName, onDownloadedCallback, null), 3, (Object) null);
    }

    @JvmOverloads
    public b(xi.b bVar, zi.a aVar, ej.b bVar2, l0 l0Var) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar2, "buildConfig");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.configuration = bVar;
        this.httpConnection = aVar;
        this.buildConfig = bVar2;
        this.coroutineScope = q0.j(q0.a(l0Var), new o0("ConfigurationDownloader"));
        this.logger = new c("ConfigurationDownloader");
    }

    public /* synthetic */ b(xi.b bVar, zi.a aVar, ej.b bVar2, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, bVar2, (i & 8) != 0 ? g1.b() : l0Var);
    }
}
