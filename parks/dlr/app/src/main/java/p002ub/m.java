package p002ub;

import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import hb.h0;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nb.SourceFetchResult;
import nb.i;
import nb.j;
import okio.BufferedSource;
import okio.a0;
import okio.k;
import okio.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000lb.g0;
import p000lb.s;
import yb.Options;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJB\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\u0014\u0010,\u001a\u00020(*\u00020+H\u0082@¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020(*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b2\u00103J#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lub/m;", "Lnb/j;", "", "url", "Lyb/p;", "options", "Lkotlin/Lazy;", "Lub/i;", "networkClient", "Lmb/a;", "diskCache", "Lub/b;", "cacheStrategy", "Lub/d;", "connectivityChecker", "<init>", "(Ljava/lang/String;Lyb/p;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lub/d;)V", "Lmb/a$c;", "m", "()Lmb/a$c;", "snapshot", "Lub/q;", "cacheResponse", "Lub/o;", "networkRequest", "networkResponse", "r", "(Lmb/a$c;Lub/q;Lub/o;Lub/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()Lub/o;", "T", "request", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "h", "(Lub/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lmb/a$c;)Lub/q;", "Llb/s;", "o", "(Lmb/a$c;)Llb/s;", "Lub/r;", "n", "(Lub/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/e;", "p", "(Lokio/e;)Llb/s;", "Lnb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentType", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "Lyb/p;", "c", "Lkotlin/Lazy;", "d", "e", "f", "Lub/d;", "i", "()Ljava/lang/String;", "diskCacheKey", "Lokio/k;", "j", "()Lokio/k;", "fileSystem", "coil-network-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n84#2:293\n191#2:294\n95#2:295\n96#2:300\n73#2:331\n74#2:336\n58#3,4:296\n66#3,10:301\n62#3,18:311\n72#3:330\n58#3,4:332\n66#3,10:337\n62#3,3:347\n77#3,3:350\n1#4:329\n*S KotlinDebug\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n*L\n150#1:293\n150#1:294\n150#1:295\n150#1:300\n225#1:331\n225#1:336\n150#1:296,4\n150#1:301,10\n150#1:311,18\n225#1:330\n225#1:332,4\n225#1:337,10\n225#1:347,3\n225#1:350,3\n*E\n"})
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy<i> networkClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Lazy<mb.a> diskCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Lazy<p002ub.b> cacheStrategy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final p002ub.d connectivityChecker;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"T", "Lub/q;", "response", "<anonymous>"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {205}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
    static final class b<T> extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super T>, Object> {
        int o;
        /* synthetic */ Object p;
        final /* synthetic */ Function2<NetworkResponse, Continuation<? super T>, Object> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = function2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super T> continuation) {
            return create(networkResponse, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.q, continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int code = networkResponse.getCode();
            if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
                throw new p002ub.g(networkResponse);
            }
            Function2<NetworkResponse, Continuation<? super T>, Object> function2 = this.q;
            this.p = SpillingKt.nullOutSpilledVariable(networkResponse);
            this.o = 1;
            Object objInvoke = function2.invoke(networkResponse, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {61, 74, 102}, m = "fetch", n = {"snapshot", "cacheResponse", "snapshot", "readResult", "cacheResponse", "networkRequest", "snapshot", "readResult", "cacheResponse", "networkRequest", "fetchResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class c extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return m.this.a(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lub/q;", "response", "Lnb/o;", "<anonymous>", "(Lub/q;)Lnb/o;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {104}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
    static final class d extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {
        int o;
        /* synthetic */ Object p;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super SourceFetchResult> continuation) {
            return create(networkResponse, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = m.this.new d(continuation);
            dVar.p = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar = m.this;
                r rVarF = vb.e.f(networkResponse);
                this.p = networkResponse;
                this.o = 1;
                obj = mVar.n(rVarF, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m mVar2 = m.this;
            return new SourceFetchResult((s) obj, mVar2.k(mVar2.url, networkResponse.getHeaders().c("Content-Type")), p000lb.f.NETWORK);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lub/q;", "response", "Lnb/o;", "<anonymous>", "(Lub/q;)Lnb/o;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, 1}, l = {76, 87}, m = "invokeSuspend", n = {"response", "response"}, s = {"L$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<NetworkResponse, Continuation<? super SourceFetchResult>, Object> {
        Object o;
        int p;
        /* synthetic */ Object q;
        final /* synthetic */ Ref.ObjectRef<mb.a.c> r;
        final /* synthetic */ m s;
        final /* synthetic */ Ref.ObjectRef<NetworkResponse> t;
        final /* synthetic */ NetworkRequest u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<mb.a.c> objectRef, m mVar, Ref.ObjectRef<NetworkResponse> objectRef2, NetworkRequest networkRequest, Continuation<? super e> continuation) {
            super(2, continuation);
            this.r = objectRef;
            this.s = mVar;
            this.t = objectRef2;
            this.u = networkRequest;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, Continuation<? super SourceFetchResult> continuation) {
            return create(networkResponse, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.r, this.s, this.t, this.u, continuation);
            eVar.q = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
        
            if (r11 == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            e eVar;
            Ref.ObjectRef<mb.a.c> objectRef;
            NetworkHeaders headers;
            NetworkResponse networkResponse = (NetworkResponse) this.q;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            String strC = null;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.o;
                    ResultKt.throwOnFailure(obj);
                    eVar = this;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    eVar = this;
                }
                okio.e eVar2 = (okio.e) obj;
                if (eVar2.size() <= 0) {
                    return null;
                }
                s sVarP = eVar.s.p(eVar2);
                m mVar = eVar.s;
                return new SourceFetchResult(sVarP, mVar.k(mVar.url, networkResponse.getHeaders().c("Content-Type")), p000lb.f.NETWORK);
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<mb.a.c> objectRef2 = this.r;
            m mVar2 = this.s;
            mb.a.c cVar = (mb.a.c) objectRef2.element;
            NetworkResponse networkResponse2 = (NetworkResponse) this.t.element;
            NetworkRequest networkRequest = this.u;
            this.q = networkResponse;
            this.o = objectRef2;
            this.p = 1;
            eVar = this;
            Object objR = mVar2.r(cVar, networkResponse2, networkRequest, networkResponse, eVar);
            if (objR != coroutine_suspended) {
                objectRef = objectRef2;
                obj = objR;
            }
            return coroutine_suspended;
            objectRef.element = obj;
            Object obj2 = eVar.r.element;
            if (obj2 != null) {
                Ref.ObjectRef<NetworkResponse> objectRef3 = eVar.t;
                m mVar3 = eVar.s;
                Intrinsics.checkNotNull(obj2);
                objectRef3.element = mVar3.q((mb.a.c) obj2);
                m mVar4 = eVar.s;
                Object obj3 = eVar.r.element;
                Intrinsics.checkNotNull(obj3);
                s sVarO = mVar4.o((mb.a.c) obj3);
                m mVar5 = eVar.s;
                String str = mVar5.url;
                NetworkResponse networkResponse3 = (NetworkResponse) eVar.t.element;
                if (networkResponse3 != null && (headers = networkResponse3.getHeaders()) != null) {
                    strC = headers.c("Content-Type");
                }
                return new SourceFetchResult(sVarO, mVar5.k(str, strC), p000lb.f.NETWORK);
            }
            r rVarF = vb.e.f(networkResponse);
            eVar.q = networkResponse;
            eVar.o = null;
            eVar.p = 2;
            obj = vb.e.e(rVarF, eVar);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {245}, m = "toImageSource", n = {"$this$toImageSource", "buffer"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return m.this.n(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1, 1, 1, 1, 1}, l = {138, 153}, m = "writeToDiskCache", n = {"snapshot", "cacheResponse", "networkRequest", "networkResponse", "snapshot", "cacheResponse", "networkRequest", "networkResponse", "writeResult", "modifiedNetworkResponse", "editor"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class g extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        /* synthetic */ Object v;
        int x;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.v = obj;
            this.x |= Integer.MIN_VALUE;
            return m.this.r(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull String str, @NotNull Options options, @NotNull Lazy<? extends i> lazy, @NotNull Lazy<? extends mb.a> lazy2, @NotNull Lazy<? extends p002ub.b> lazy3, @NotNull p002ub.d dVar) {
        this.url = str;
        this.options = options;
        this.networkClient = lazy;
        this.diskCache = lazy2;
        this.cacheStrategy = lazy3;
        this.connectivityChecker = dVar;
    }

    private final <T> Object h(NetworkRequest networkRequest, Function2<? super NetworkResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        if (this.options.getNetworkCachePolicy().getReadEnabled()) {
            vb.f.a();
        }
        return ((i) this.networkClient.getValue()).a(networkRequest, new b(function2, null), continuation);
    }

    private final String i() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    private final k j() {
        k fileSystem;
        mb.a aVar = (mb.a) this.diskCache.getValue();
        return (aVar == null || (fileSystem = aVar.getFileSystem()) == null) ? this.options.getFileSystem() : fileSystem;
    }

    private final NetworkRequest l() {
        NetworkHeaders.a aVarD = h.b(this.options).d();
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean z = this.options.getNetworkCachePolicy().getReadEnabled() && this.connectivityChecker.a();
        if (!z && readEnabled) {
            aVarD.c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z || readEnabled) {
            if (!z && !readEnabled) {
                aVarD.c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            aVarD.c("Cache-Control", "no-cache");
        } else {
            aVarD.c("Cache-Control", "no-cache, no-store");
        }
        return new NetworkRequest(this.url, h.c(this.options), aVarD.b(), h.a(this.options), this.options.getExtras());
    }

    private final mb.a.c m() {
        mb.a aVar;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (aVar = (mb.a) this.diskCache.getValue()) == null) {
            return null;
        }
        return aVar.b(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(r rVar, Continuation<? super s> continuation) {
        f fVar;
        okio.e eVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.s = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            okio.e eVar2 = new okio.e();
            fVar.o = SpillingKt.nullOutSpilledVariable(rVar);
            fVar.p = eVar2;
            fVar.s = 1;
            if (rVar.e(eVar2, fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            eVar = eVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (okio.e) fVar.p;
            ResultKt.throwOnFailure(obj);
        }
        return p(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s o(mb.a.c cVar) {
        return g0.d(cVar.getData(), j(), i(), cVar, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s p(okio.e eVar) {
        return g0.c(eVar, j(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkResponse q(mb.a.c cVar) throws Throwable {
        Throwable th;
        NetworkResponse networkResponseA;
        try {
            BufferedSource bufferedSourceC = a0.c(j().source(cVar.getMetadata()));
            try {
                networkResponseA = p002ub.a.a.a(bufferedSourceC);
                if (bufferedSourceC != null) {
                    try {
                        bufferedSourceC.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (bufferedSourceC != null) {
                    try {
                        bufferedSourceC.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.addSuppressed(th3, th4);
                    }
                }
                th = th3;
                networkResponseA = null;
            }
            if (th == null) {
                return networkResponseA;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: Exception -> 0x0105, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010d, B:61:0x0113, B:67:0x014a, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0113 A[Catch: Exception -> 0x0105, TRY_LEAVE, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010d, B:61:0x0113, B:67:0x014a, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x014a A[Catch: Exception -> 0x0105, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010d, B:61:0x0113, B:67:0x014a, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        if (r0.G1(r10, r3, r6) == r7) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(mb.a.c cVar, NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, Continuation<? super mb.a.c> continuation) throws Exception {
        g gVar;
        NetworkResponse networkResponse3;
        NetworkRequest networkRequest2;
        NetworkResponse networkResponse4;
        mb.a.b bVar;
        mb.a.b bVarA;
        Exception exc;
        NetworkResponse networkResponse5;
        NetworkResponse networkResponse6;
        mb.a.b bVar2;
        okio.f fVarB;
        r body;
        r body2;
        r body3;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.x = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object objB = gVar2.v;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar2.x;
        Throwable th = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (!this.options.getDiskCachePolicy().getWriteEnabled()) {
                if (cVar != null) {
                    vb.e.c(cVar);
                }
                return null;
            }
            p002ub.b bVar3 = (p002ub.b) this.cacheStrategy.getValue();
            Options options = this.options;
            gVar2.o = cVar;
            gVar2.p = SpillingKt.nullOutSpilledVariable(networkResponse);
            gVar2.q = SpillingKt.nullOutSpilledVariable(networkRequest);
            gVar2.r = networkResponse2;
            gVar2.x = 1;
            objB = bVar3.b(networkResponse, networkRequest, networkResponse2, options, gVar2);
            if (objB != coroutine_suspended) {
                networkResponse3 = networkResponse;
                networkRequest2 = networkRequest;
                networkResponse4 = networkResponse2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (mb.a.b) gVar2.u;
            networkResponse6 = (NetworkResponse) gVar2.t;
            networkResponse5 = (NetworkResponse) gVar2.r;
            try {
                ResultKt.throwOnFailure(objB);
                return bVar2.a();
            } catch (Exception e2) {
                exc = e2;
                vb.e.a(bVar2);
                body2 = networkResponse5.getBody();
                if (body2 != null) {
                    vb.e.c(body2);
                }
                body3 = networkResponse6.getBody();
                if (body3 != null) {
                    throw exc;
                }
                vb.e.c(body3);
                throw exc;
            }
        }
        networkResponse4 = (NetworkResponse) gVar2.r;
        networkRequest2 = (NetworkRequest) gVar2.q;
        networkResponse3 = (NetworkResponse) gVar2.p;
        cVar = (mb.a.c) gVar2.o;
        ResultKt.throwOnFailure(objB);
        p002ub.b.WriteResult writeResult = (p002ub.b.WriteResult) objB;
        NetworkResponse response = writeResult.getResponse();
        if (response == null) {
            return null;
        }
        if (cVar == null) {
            mb.a aVar = (mb.a) this.diskCache.getValue();
            if (aVar != null) {
                bVarA = aVar.a(i());
            } else {
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            try {
                fVarB = a0.b(j().sink(bVar.getMetadata(), false));
                try {
                    p002ub.a.a.b(response, fVarB);
                    Unit unit = Unit.INSTANCE;
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.addSuppressed(th, th4);
                        }
                    }
                }
                if (th == null) {
                    throw th;
                }
                body = response.getBody();
                if (body != null) {
                    k kVarJ = j();
                    okio.g0 data = bVar.getData();
                    gVar2.o = SpillingKt.nullOutSpilledVariable(cVar);
                    gVar2.p = SpillingKt.nullOutSpilledVariable(networkResponse3);
                    gVar2.q = SpillingKt.nullOutSpilledVariable(networkRequest2);
                    gVar2.r = networkResponse4;
                    gVar2.s = SpillingKt.nullOutSpilledVariable(writeResult);
                    gVar2.t = response;
                    gVar2.u = bVar;
                    gVar2.x = 2;
                }
                networkResponse5 = networkResponse4;
                networkResponse6 = response;
                bVar2 = bVar;
                return bVar2.a();
            } catch (Exception e3) {
                exc = e3;
                networkResponse5 = networkResponse4;
                networkResponse6 = response;
                bVar2 = bVar;
                vb.e.a(bVar2);
                body2 = networkResponse5.getBody();
                if (body2 != null) {
                    vb.e.c(body2);
                }
                body3 = networkResponse6.getBody();
                if (body3 != null) {
                    throw exc;
                }
                vb.e.c(body3);
                throw exc;
            }
        }
        bVarA = cVar.N1();
        bVar = bVarA;
        if (bVar == null) {
            return null;
        }
        fVarB = a0.b(j().sink(bVar.getMetadata(), false));
        p002ub.a.a.b(response, fVarB);
        Unit unit2 = Unit.INSTANCE;
        if (fVarB != null) {
            fVarB.close();
        }
        if (th == null) {
            throw th;
        }
        body = response.getBody();
        if (body != null) {
            k kVarJ2 = j();
            okio.g0 data2 = bVar.getData();
            gVar2.o = SpillingKt.nullOutSpilledVariable(cVar);
            gVar2.p = SpillingKt.nullOutSpilledVariable(networkResponse3);
            gVar2.q = SpillingKt.nullOutSpilledVariable(networkRequest2);
            gVar2.r = networkResponse4;
            gVar2.s = SpillingKt.nullOutSpilledVariable(writeResult);
            gVar2.t = response;
            gVar2.u = bVar;
            gVar2.x = 2;
        }
        networkResponse5 = networkResponse4;
        networkResponse6 = response;
        bVar2 = bVar;
        return bVar2.a();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010b A[Catch: Exception -> 0x00d0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d0, blocks: (B:47:0x0103, B:49:0x010b, B:31:0x0090, B:33:0x0099, B:42:0x00d7, B:44:0x00e3, B:36:0x00b0, B:38:0x00ba), top: B:76:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0173 A[Catch: Exception -> 0x0045, TryCatch #4 {Exception -> 0x0045, blocks: (B:14:0x0040, B:70:0x019f, B:65:0x016f, B:67:0x0173), top: B:83:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019c, code lost:
    
        if (r15 == r1) goto L69;
     */
    @Override // nb.j
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super i> continuation) throws Exception {
        c cVar;
        Exception exc;
        m objectRef;
        Ref.ObjectRef objectRef2;
        p002ub.b.ReadResult readResult;
        Object objA;
        NetworkRequest request;
        NetworkRequest networkRequest;
        m mVar;
        Ref.ObjectRef objectRef3;
        NetworkRequest networkRequest2;
        SourceFetchResult sourceFetchResult;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.v = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objH = cVar.t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.v;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        networkRequest2 = (NetworkRequest) cVar.r;
                        objectRef3 = (Ref.ObjectRef) cVar.q;
                        readResult = (p002ub.b.ReadResult) cVar.p;
                        m mVar2 = (Ref.ObjectRef) cVar.o;
                        try {
                            ResultKt.throwOnFailure(objH);
                            mVar = this;
                            this = mVar2;
                            sourceFetchResult = (SourceFetchResult) objH;
                            if (sourceFetchResult != null) {
                                return sourceFetchResult;
                            }
                            NetworkRequest networkRequestL = mVar.l();
                            d dVar = mVar.new d(null);
                            cVar.o = this;
                            cVar.p = SpillingKt.nullOutSpilledVariable(readResult);
                            cVar.q = SpillingKt.nullOutSpilledVariable(objectRef3);
                            cVar.r = SpillingKt.nullOutSpilledVariable(networkRequest2);
                            cVar.s = SpillingKt.nullOutSpilledVariable(sourceFetchResult);
                            cVar.v = 3;
                            objH = mVar.h(networkRequestL, dVar, cVar);
                        } catch (Exception e2) {
                            exc = e2;
                            this = mVar2;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = (Ref.ObjectRef) cVar.o;
                        ResultKt.throwOnFailure(objH);
                    }
                    return (SourceFetchResult) objH;
                }
                objectRef2 = (Ref.ObjectRef) cVar.p;
                m mVar3 = (Ref.ObjectRef) cVar.o;
                try {
                    ResultKt.throwOnFailure(objH);
                    objA = objH;
                    objectRef = mVar3;
                    readResult = (p002ub.b.ReadResult) objA;
                    if (readResult.getResponse() != null) {
                        return new SourceFetchResult(o((mb.a.c) ((Ref.ObjectRef) objectRef).element), k(this.url, readResult.getResponse().getHeaders().c("Content-Type")), p000lb.f.DISK);
                    }
                } catch (Exception e3) {
                    exc = e3;
                    this = mVar3;
                }
                mb.a.c cVar2 = (mb.a.c) ((Ref.ObjectRef) this).element;
                if (cVar2 == null) {
                    throw exc;
                }
                vb.e.c(cVar2);
                throw exc;
            }
            ResultKt.throwOnFailure(objH);
            objectRef = new Ref.ObjectRef();
            ((Ref.ObjectRef) objectRef).element = m();
            try {
                objectRef2 = new Ref.ObjectRef();
                if (((Ref.ObjectRef) objectRef).element != null) {
                    Long lD = j().metadata(((mb.a.c) ((Ref.ObjectRef) objectRef).element).getMetadata()).d();
                    if (lD != null && lD.longValue() == 0) {
                        return new SourceFetchResult(o((mb.a.c) ((Ref.ObjectRef) objectRef).element), k(this.url, null), p000lb.f.DISK);
                    }
                    NetworkResponse networkResponseQ = q((mb.a.c) ((Ref.ObjectRef) objectRef).element);
                    objectRef2.element = networkResponseQ;
                    if (networkResponseQ != null) {
                        p002ub.b bVar = (p002ub.b) this.cacheStrategy.getValue();
                        NetworkResponse networkResponse = (NetworkResponse) objectRef2.element;
                        NetworkRequest networkRequestL2 = l();
                        Options options = this.options;
                        cVar.o = objectRef;
                        cVar.p = objectRef2;
                        cVar.v = 1;
                        objA = bVar.a(networkResponse, networkRequestL2, options, cVar);
                        if (objA != coroutine_suspended) {
                            readResult = (p002ub.b.ReadResult) objA;
                            if (readResult.getResponse() != null) {
                                return new SourceFetchResult(o((mb.a.c) ((Ref.ObjectRef) objectRef).element), k(this.url, readResult.getResponse().getHeaders().c("Content-Type")), p000lb.f.DISK);
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                readResult = null;
            } catch (Exception e4) {
                exc = e4;
                this = objectRef;
            }
            m mVar4 = objectRef;
            Ref.ObjectRef objectRef4 = objectRef2;
            if (readResult != null) {
                try {
                    request = readResult.getRequest();
                    if (request != null) {
                        networkRequest = request;
                        mVar = this;
                        e eVar = new e(mVar4, mVar, objectRef4, networkRequest, null);
                        cVar.o = mVar4;
                        cVar.p = SpillingKt.nullOutSpilledVariable(readResult);
                        cVar.q = SpillingKt.nullOutSpilledVariable(objectRef4);
                        cVar.r = SpillingKt.nullOutSpilledVariable(networkRequest);
                        cVar.v = 2;
                        objH = mVar.h(networkRequest, eVar, cVar);
                        if (objH != coroutine_suspended) {
                            this = mVar4;
                            objectRef3 = objectRef4;
                            networkRequest2 = networkRequest;
                            sourceFetchResult = (SourceFetchResult) objH;
                            if (sourceFetchResult != null) {
                                return sourceFetchResult;
                            }
                            NetworkRequest networkRequestL3 = mVar.l();
                            d dVar2 = mVar.new d(null);
                            cVar.o = this;
                            cVar.p = SpillingKt.nullOutSpilledVariable(readResult);
                            cVar.q = SpillingKt.nullOutSpilledVariable(objectRef3);
                            cVar.r = SpillingKt.nullOutSpilledVariable(networkRequest2);
                            cVar.s = SpillingKt.nullOutSpilledVariable(sourceFetchResult);
                            cVar.v = 3;
                            objH = mVar.h(networkRequestL3, dVar2, cVar);
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e5) {
                    exc = e5;
                    this = mVar4;
                }
            }
            request = l();
            networkRequest = request;
            mVar = this;
            e eVar2 = new e(mVar4, mVar, objectRef4, networkRequest, null);
            cVar.o = mVar4;
            cVar.p = SpillingKt.nullOutSpilledVariable(readResult);
            cVar.q = SpillingKt.nullOutSpilledVariable(objectRef4);
            cVar.r = SpillingKt.nullOutSpilledVariable(networkRequest);
            cVar.v = 2;
            objH = mVar.h(networkRequest, eVar2, cVar);
            if (objH != coroutine_suspended) {
                this = mVar4;
                objectRef3 = objectRef4;
                networkRequest2 = networkRequest;
                sourceFetchResult = (SourceFetchResult) objH;
                if (sourceFetchResult != null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestL4 = mVar.l();
                d dVar3 = mVar.new d(null);
                cVar.o = this;
                cVar.p = SpillingKt.nullOutSpilledVariable(readResult);
                cVar.q = SpillingKt.nullOutSpilledVariable(objectRef3);
                cVar.r = SpillingKt.nullOutSpilledVariable(networkRequest2);
                cVar.s = SpillingKt.nullOutSpilledVariable(sourceFetchResult);
                cVar.v = 3;
                objH = mVar.h(networkRequestL4, dVar3, cVar);
            }
            return coroutine_suspended;
        } catch (Exception e6) {
            exc = e6;
        }
    }

    @Nullable
    public final String k(@NotNull String url, @Nullable String contentType) {
        String strB;
        if ((contentType == null || StringsKt.startsWith$default(contentType, "text/plain", false, 2, (Object) null)) && (strB = u.a.b(url)) != null) {
            return strB;
        }
        if (contentType != null) {
            return StringsKt.substringBefore$default(contentType, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lub/m$a;", "Lnb/j$a;", "Lhb/h0;", "Lkotlin/Function0;", "Lub/i;", "networkClient", "Lub/b;", "cacheStrategy", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lub/d;", "connectivityChecker", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "data", "", "g", "(Lhb/h0;)Z", "Lyb/p;", "options", "Lhb/s;", "imageLoader", "Lnb/j;", "e", "(Lhb/h0;Lyb/p;Lhb/s;)Lnb/j;", "Lkotlin/Lazy;", "a", "Lkotlin/Lazy;", "networkClientLazy", "b", "cacheStrategyLazy", "Lvb/b;", "c", "Lvb/b;", "connectivityCheckerLazy", "coil-network-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a implements j.a<h0> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Lazy<i> networkClientLazy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Lazy<p002ub.b> cacheStrategyLazy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final vb.b<Context, p002ub.d> connectivityCheckerLazy;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: ub.m$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final /* synthetic */ class C0094a extends FunctionReferenceImpl implements Function1<Context, p002ub.d> {
            public static final C0094a l = new C0094a();

            C0094a() {
                super(1, p002ub.f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p002ub.d invoke(Context context) {
                return p002ub.f.a(context);
            }
        }

        public a(@NotNull Function0<? extends i> function0, @NotNull Function0<? extends p002ub.b> function1, @NotNull Function1<? super Context, ? extends p002ub.d> function2) {
            this.networkClientLazy = LazyKt.lazy(function0);
            this.cacheStrategyLazy = LazyKt.lazy(function1);
            this.connectivityCheckerLazy = vb.c.a(function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p002ub.b d() {
            return p002ub.b.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final mb.a f(hb.s sVar) {
            return sVar.a();
        }

        private final boolean g(h0 data) {
            return Intrinsics.areEqual(data.getScheme(), "http") || Intrinsics.areEqual(data.getScheme(), "https");
        }

        @Override // nb.j.a
        @Nullable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public j a(@NotNull h0 data, @NotNull Options options, @NotNull final hb.s imageLoader) {
            if (g(data)) {
                return new m(data.getData(), options, this.networkClientLazy, LazyKt.lazy(new Function0() { // from class: ub.k
                    public final Object invoke() {
                        return m.a.f(imageLoader);
                    }
                }), this.cacheStrategyLazy, this.connectivityCheckerLazy.a(options.getContext()));
            }
            return null;
        }

        public /* synthetic */ a(Function0 function0, Function0 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i & 2) != 0 ? new Function0() { // from class: ub.l
                public final Object invoke() {
                    return m.a.d();
                }
            } : function1, (i & 4) != 0 ? C0094a.l : function2);
        }
    }
}
