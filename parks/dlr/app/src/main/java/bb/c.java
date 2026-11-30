package bb;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0018\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 JC\u0010!\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b!\u0010\u0019J#\u0010\"\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b$\u0010#J#\u0010%\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b%\u0010#JG\u0010'\u001a\u00020\u0016\"\b\b\u0000\u0010\u0010*\u00020&2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0016¢\u0006\u0004\b'\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010/¨\u00060"}, d2 = {"Lbb/c;", "Lbb/g;", "Lbb/o;", "network", "Lab/f;", "networkQueue", "Lab/e;", "callbackExecutor", "Lbb/s;", "retryPolicy", "Lbb/h;", "listener", "Lbb/m;", "loggingInterceptor", "<init>", "(Lbb/o;Lab/f;Lab/e;Lbb/s;Lbb/h;Lbb/m;)V", "T", "Lbb/q;", "request", "Lkotlin/Function1;", "Lfb/l;", "Lbb/t;", "", "callback", "j", "(Lbb/q;Lkotlin/jvm/functions/Function1;)V", "e", "(Lbb/q;)Lbb/t;", "", "statusCode", "", "k", "(Lbb/q;Ljava/lang/Integer;)Z", "i", "h", "(Lbb/q;)V", "g", "f", "", "a", "Lbb/o;", "b", "Lab/f;", "c", "Lab/e;", "d", "Lbb/s;", "Lbb/m;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final o network;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ab.f networkQueue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ab.e callbackExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final s retryPolicy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final m loggingInterceptor;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ q<T> l;
        final /* synthetic */ c p;
        final /* synthetic */ Function1<fb.l<HttpResponse<T>>, Unit> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(q<T> qVar, c cVar, Function1<? super fb.l<HttpResponse<T>>, Unit> function1) {
            super(0);
            this.l = qVar;
            this.p = cVar;
            this.q = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m203invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m203invoke() {
            q<T> qVar = this.l;
            qVar.g(qVar.getNumRetries() + 1);
            this.p.g(this.l);
            this.p.j(this.l, this.q);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ q<T> p;
        final /* synthetic */ Function1<fb.l<HttpResponse<T>>, Unit> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(q<T> qVar, Function1<? super fb.l<HttpResponse<T>>, Unit> function1) {
            super(0);
            this.p = qVar;
            this.q = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m204invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m204invoke() {
            c.this.h(this.p);
            c.this.j(this.p, this.q);
        }
    }

    /* JADX INFO: renamed from: bb.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class C0011c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<fb.l<HttpResponse<T>>, Unit> l;
        final /* synthetic */ HttpResponse<T> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0011c(Function1<? super fb.l<HttpResponse<T>>, Unit> function1, HttpResponse<T> httpResponse) {
            super(0);
            this.l = function1;
            this.p = httpResponse;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m205invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m205invoke() {
            this.l.invoke(new fb.l.Success(this.p, null, 2, null));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<fb.l<HttpResponse<T>>, Unit> l;
        final /* synthetic */ q<T> p;
        final /* synthetic */ Exception q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super fb.l<HttpResponse<T>>, Unit> function1, q<T> qVar, Exception exc) {
            super(0);
            this.l = function1;
            this.p = qVar;
            this.q = exc;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m206invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m206invoke() {
            this.l.invoke(new fb.l.Error(this.p, this.q));
        }
    }

    public c(@NotNull o oVar, @NotNull ab.f fVar, @NotNull ab.e eVar, @NotNull s sVar, @Nullable h hVar, @Nullable m mVar) {
        Intrinsics.checkNotNullParameter(oVar, "network");
        Intrinsics.checkNotNullParameter(fVar, "networkQueue");
        Intrinsics.checkNotNullParameter(eVar, "callbackExecutor");
        Intrinsics.checkNotNullParameter(sVar, "retryPolicy");
        this.network = oVar;
        this.networkQueue = fVar;
        this.callbackExecutor = eVar;
        this.retryPolicy = sVar;
        this.loggingInterceptor = mVar;
    }

    private final <T> HttpResponse<T> e(q<T> request) throws x, y, w {
        if (!this.network.b()) {
            if (l(this, request, null, 2, null)) {
                return null;
            }
            throw new w();
        }
        m mVar = this.loggingInterceptor;
        if (mVar != null) {
            mVar.intercept((q<?>) request);
        }
        HttpNetworkResponse httpNetworkResponseA = this.network.a(request);
        m mVar2 = this.loggingInterceptor;
        if (mVar2 != null) {
            mVar2.intercept(httpNetworkResponseA);
        }
        int statusCode = httpNetworkResponseA.getStatusCode();
        String statusMessage = httpNetworkResponseA.getStatusMessage();
        if ((200 <= statusCode && statusCode < 300) || statusCode == 304) {
            return new HttpResponse<>(statusCode, statusMessage, request.f(httpNetworkResponseA), httpNetworkResponseA.getHeaders(), httpNetworkResponseA.getDuration());
        }
        if (k(request, Integer.valueOf(statusCode))) {
            return null;
        }
        String str = new String(httpNetworkResponseA.getData(), Charsets.UTF_8);
        if (400 > statusCode || statusCode >= 500 || statusCode == 429) {
            throw new y(statusCode, statusMessage, str);
        }
        throw new x(statusCode, statusMessage, str, null, 8, null);
    }

    private final <T> void f(q<T> request) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void g(q<T> request) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void h(q<T> request) {
    }

    private final <T> void i(q<T> request, Function1<? super fb.l<HttpResponse<T>>, Unit> callback) {
        double dB = this.retryPolicy.b(request.getNumRetries());
        m mVar = this.loggingInterceptor;
        if (mVar != null) {
            mVar.retry(request, dB);
        }
        this.networkQueue.c(dB, new a(request, this, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void j(q<T> request, Function1<? super fb.l<HttpResponse<T>>, Unit> callback) {
        try {
            HttpResponse<T> httpResponseE = e(request);
            if (httpResponseE == null) {
                i(request, callback);
            } else {
                f(request);
                this.callbackExecutor.a(new C0011c(callback, httpResponseE));
            }
        } catch (Exception e) {
            f(request);
            this.callbackExecutor.a(new d(callback, request, e));
        }
    }

    private final <T> boolean k(q<T> request, Integer statusCode) {
        return this.retryPolicy.a(statusCode != null ? statusCode.intValue() : -1, request.getNumRetries());
    }

    static /* synthetic */ boolean l(c cVar, q qVar, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return cVar.k(qVar, num);
    }

    @Override // bb.g
    public <T> void a(@NotNull q<T> request, @NotNull Function1<? super fb.l<HttpResponse<T>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.networkQueue.a(new b(request, callback));
    }

    public /* synthetic */ c(o oVar, ab.f fVar, ab.e eVar, s sVar, h hVar, m mVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, fVar, eVar, sVar, (i & 16) != 0 ? null : hVar, (i & 32) != 0 ? null : mVar);
    }
}
