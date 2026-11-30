package com.disney.wdpro.park.onetrust;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import java.util.List;
import java.util.function.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0019B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/park/onetrust/m;", "Lcom/disney/wdpro/park/onetrust/l;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/onetrust/c;", "oneTrustEnvironment", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/onetrust/c;Lkotlinx/coroutines/l0;)V", "", ExperienceConstants.SWID, "Lcom/disney/wdpro/park/onetrust/q;", "f", "(Ljava/lang/String;)Lcom/disney/wdpro/park/onetrust/q;", "d", "(Ljava/lang/String;)Ljava/lang/String;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/util/function/Consumer;", "callback", "", "a", "(Ljava/util/function/Consumer;)V", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/onetrust/c;", "Lkotlinx/coroutines/l0;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements l {

    @NotNull
    private static final String IDENTITY_CLIENT_ID_HEADER = "x-disney-identity-client-id";

    @NotNull
    private static final String TAG = "OneTrustTokenApi";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final x httpApiClient;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final com.disney.wdpro.park.onetrust.c oneTrustEnvironment;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.OneTrustTokenApiImpl$fetchOneTrustToken$2", f = "OneTrustTokenApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new b(this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                OneTrustTokenResult oneTrustTokenResultF = m.this.f(this.$swid);
                if (oneTrustTokenResultF != null) {
                    return oneTrustTokenResultF.getOneTrustToken();
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.OneTrustTokenApiImpl$fetchOneTrustTokenAsync$1", f = "OneTrustTokenApiImpl.kt", i = {1}, l = {98, 99}, m = "invokeSuspend", n = {"token"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Consumer<String> $callback;
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.onetrust.OneTrustTokenApiImpl$fetchOneTrustTokenAsync$1$1", f = "OneTrustTokenApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Consumer<String> $callback;
            final /* synthetic */ String $token;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Consumer<String> consumer, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$callback = consumer;
                this.$token = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$callback, this.$token, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.accept(this.$token);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Consumer<String> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$callback = consumer;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new c(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r3, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar = m.this;
                this.label = 1;
                obj = mVar.e(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = (String) obj;
            p2 p2VarC = g1.c();
            a aVar = new a(this.$callback, str, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/park/onetrust/q;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/park/onetrust/q;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.OneTrustTokenApiImpl$fetchOneTrustTokenResult$2", f = "OneTrustTokenApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super OneTrustTokenResult>, Object> {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new d(this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return m.this.f(this.$swid);
            } catch (Exception unused) {
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super OneTrustTokenResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public m(@NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.park.onetrust.c cVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(xVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cVar, "oneTrustEnvironment");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.httpApiClient = xVar;
        this.authenticationManager = authenticationManager;
        this.oneTrustEnvironment = cVar;
        this.ioDispatcher = l0Var;
    }

    private final String d(String swid) {
        return StringsKt.trimIndent("\n            {\n                \"query\": \"mutation createOneTrustToken($input: CreateOneTrustTokenInput!) { createOneTrustToken(input: $input) { id idType oneTrustToken } }\",\n                \"variables\": {\n                    \"input\": {\n                        \"swid\": \"" + swid + "\"\n                    }\n                },\n                \"operationName\": \"createOneTrustToken\"\n            }\n        ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneTrustTokenResult f(String swid) {
        OneTrustTokenData data;
        OneTrustTokenGraphQLResponse oneTrustTokenGraphQLResponse = (OneTrustTokenGraphQLResponse) x.a.d(this.httpApiClient.d(this.oneTrustEnvironment.b(), OneTrustTokenGraphQLResponse.class), (List) null, 1, (Object) null).t(IDENTITY_CLIENT_ID_HEADER, this.oneTrustEnvironment.getOneIdClientId()).p(d(swid)).m().d().i().c();
        if (oneTrustTokenGraphQLResponse == null || (data = oneTrustTokenGraphQLResponse.getData()) == null) {
            return null;
        }
        return data.getCreateOneTrustToken();
    }

    @Override // com.disney.wdpro.park.onetrust.l
    public void a(@NotNull Consumer<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.i.d(q0.a(this.ioDispatcher), (CoroutineContext) null, (r0) null, new c(callback, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.park.onetrust.l
    @Nullable
    public Object b(@NotNull Continuation<? super OneTrustTokenResult> continuation) {
        String userSwid;
        if (!this.authenticationManager.isUserAuthenticated() || (userSwid = this.authenticationManager.getUserSwid()) == null || userSwid.length() == 0) {
            return null;
        }
        return kotlinx.coroutines.i.g(this.ioDispatcher, new d(userSwid, null), continuation);
    }

    @Nullable
    public Object e(@NotNull Continuation<? super String> continuation) {
        String userSwid;
        if (!this.authenticationManager.isUserAuthenticated() || (userSwid = this.authenticationManager.getUserSwid()) == null || userSwid.length() == 0) {
            return null;
        }
        return kotlinx.coroutines.i.g(this.ioDispatcher, new b(userSwid, null), continuation);
    }
}
