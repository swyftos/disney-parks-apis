package ua;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0018\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 JC\u0010!\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b!\u0010\u0019J#\u0010\"\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b$\u0010#J#\u0010%\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\b%\u0010#JG\u0010'\u001a\u00020\u0016\"\b\b\u0000\u0010\u0010*\u00020&2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u001e\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013H\u0016¢\u0006\u0004\b'\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010/¨\u00060"}, d2 = {"Lua/c;", "Lua/g;", "Lua/o;", "network", "Lta/f;", "networkQueue", "Lta/e;", "callbackExecutor", "Lua/s;", "retryPolicy", "Lua/h;", "listener", "Lua/m;", "loggingInterceptor", "<init>", "(Lua/o;Lta/f;Lta/e;Lua/s;Lua/h;Lua/m;)V", "T", "Lua/q;", "request", "Lkotlin/Function1;", "Lya/l;", "Lua/t;", "", "callback", "j", "(Lua/q;Lkotlin/jvm/functions/Function1;)V", "e", "(Lua/q;)Lua/t;", "", "statusCode", "", "k", "(Lua/q;Ljava/lang/Integer;)Z", "i", "h", "(Lua/q;)V", "g", "f", "", "a", "Lua/o;", "b", "Lta/f;", "c", "Lta/e;", "d", "Lua/s;", "Lua/m;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final o network;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ta.f networkQueue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ta.e callbackExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final s retryPolicy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final m loggingInterceptor;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ q<T> a;
        final /* synthetic */ c b;
        final /* synthetic */ Function1<ya.l<HttpResponse<T>>, Unit> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(q<T> qVar, c cVar, Function1<? super ya.l<HttpResponse<T>>, Unit> function1) {
            super(0);
            this.a = qVar;
            this.b = cVar;
            this.c = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m246invoke();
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
        public final void m246invoke() {
            q<T> qVar = this.a;
            qVar.g(qVar.getNumRetries() + 1);
            this.b.g(this.a);
            this.b.j(this.a, this.c);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ q<T> b;
        final /* synthetic */ Function1<ya.l<HttpResponse<T>>, Unit> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(q<T> qVar, Function1<? super ya.l<HttpResponse<T>>, Unit> function1) {
            super(0);
            this.b = qVar;
            this.c = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m247invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m247invoke() {
            c.this.h(this.b);
            c.this.j(this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: ua.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class C0098c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<ya.l<HttpResponse<T>>, Unit> a;
        final /* synthetic */ HttpResponse<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0098c(Function1<? super ya.l<HttpResponse<T>>, Unit> function1, HttpResponse<T> httpResponse) {
            super(0);
            this.a = function1;
            this.b = httpResponse;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m248invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m248invoke() {
            this.a.invoke(new ya.l.Success(this.b, null, 2, null));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<ya.l<HttpResponse<T>>, Unit> a;
        final /* synthetic */ q<T> b;
        final /* synthetic */ Exception c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super ya.l<HttpResponse<T>>, Unit> function1, q<T> qVar, Exception exc) {
            super(0);
            this.a = function1;
            this.b = qVar;
            this.c = exc;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m249invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m249invoke() {
            this.a.invoke(new ya.l.Error(this.b, this.c));
        }
    }

    public c(o oVar, ta.f fVar, ta.e eVar, s sVar, h hVar, m mVar) {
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

    private final <T> void i(q<T> request, Function1<? super ya.l<HttpResponse<T>>, Unit> callback) {
        double dB = this.retryPolicy.b(request.getNumRetries());
        m mVar = this.loggingInterceptor;
        if (mVar != null) {
            mVar.retry(request, dB);
        }
        this.networkQueue.c(dB, new a(request, this, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void j(q<T> request, Function1<? super ya.l<HttpResponse<T>>, Unit> callback) {
        try {
            HttpResponse<T> httpResponseE = e(request);
            if (httpResponseE == null) {
                i(request, callback);
            } else {
                f(request);
                this.callbackExecutor.a(new C0098c(callback, httpResponseE));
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

    @Override // ua.g
    public <T> void a(q<T> request, Function1<? super ya.l<HttpResponse<T>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.networkQueue.a(new b(request, callback));
    }

    public /* synthetic */ c(o oVar, ta.f fVar, ta.e eVar, s sVar, h hVar, m mVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, fVar, eVar, sVar, (i & 16) != 0 ? null : hVar, (i & 32) != 0 ? null : mVar);
    }
}
