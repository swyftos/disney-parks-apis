package com.disney.wdpro.async_messaging.salesforce;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.httpclient.j0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001e\u001fB#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0016J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0019\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/p;", "", "Lcom/disney/wdpro/httpclient/l;", "client", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lil/b;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lkotlinx/coroutines/l0;Lil/b;)V", "", "cartType", "f", "(Ljava/lang/String;)Ljava/lang/String;", "cartUrl", "cartJson", "", "d", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/j0;", "e", "c", "(Lcom/disney/wdpro/httpclient/j0;)Ljava/lang/String;", "sde", "conversationId", "g", "Lcom/disney/wdpro/httpclient/l;", "Lkotlinx/coroutines/l0;", "Lil/b;", "Companion", "a", "b", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSalesForceSdeSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceSdeSender.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceSdeSender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class p {

    @NotNull
    private static final String CART_TYPE_CART = "cart";

    @NotNull
    private static final String CART_TYPE_PURCHASE = "purchase";

    @NotNull
    private static final String KEY_CONVERSATION_ID = "conversationId";

    @NotNull
    private static final String KEY_TYPE = "type";
    private static final int MAX_HTTP_ERROR_LOG_CHARS = 512;
    public static final long SEND_DELAY = 5000;

    @NotNull
    private final com.disney.wdpro.httpclient.l client;

    @NotNull
    private final il.b environment;

    @NotNull
    private final l0 ioDispatcher;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/p$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "message", "Ljava/lang/String;", "getMessage", "setMessage", "(Ljava/lang/String;)V", UXProxyConstants.SemanticAction.STATUS_KEY, "getStatus", "setStatus", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b {
        public static final int $stable = 8;

        @Nullable
        private String message;

        @Nullable
        private String status;

        @NotNull
        public String toString() {
            return this.status + ": " + this.message;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceSdeSender", f = "SalesForceSdeSender.kt", i = {0, 0}, l = {C4Constants.HttpError.STATUS_MIN}, m = "putCart", n = {"cartUrl", "cartJson"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return p.this.d(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.SalesForceSdeSender$sendSde$2", f = "SalesForceSdeSender.kt", i = {0, 0, 0, 0}, l = {75}, m = "invokeSuspend", n = {"sdeArray", "cartObject", "cartType", "cartUrl"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    @Instrumented
    @SourceDebugExtension({"SMAP\nSalesForceSdeSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceSdeSender.kt\ncom/disney/wdpro/async_messaging/salesforce/SalesForceSdeSender$sendSde$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ String $sde;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ p this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, p pVar, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$sde = str;
            this.this$0 = pVar;
            this.$conversationId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$sde, this.this$0, this.$conversationId, continuation);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JSONArray jSONArray = new JSONArray(this.$sde);
                if (jSONArray.length() >= 2) {
                    Object obj2 = jSONArray.get(1);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject = (JSONObject) obj2;
                    String strOptString = jSONObject.optString("type", "");
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        new IllegalStateException("cart object missing non-blank \"type\"");
                        return Unit.INSTANCE;
                    }
                    String strF = this.this$0.f(strOptString);
                    if (strF == null) {
                        new IllegalStateException("unsupported cart type \"" + strOptString + "\"");
                        return Unit.INSTANCE;
                    }
                    jSONObject.put("conversationId", this.$conversationId);
                    p pVar = this.this$0;
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(jSONArray);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(jSONObject);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(strOptString);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(strF);
                    this.label = 1;
                    if (pVar.d(strF, string, this) == coroutine_suspended) {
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

    @Inject
    public p(@NotNull com.disney.wdpro.httpclient.l lVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull il.b bVar) {
        Intrinsics.checkNotNullParameter(lVar, "client");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(bVar, "environment");
        this.client = lVar;
        this.ioDispatcher = l0Var;
        this.environment = bVar;
    }

    private final String c(j0 e) {
        ArrayList arrayList = new ArrayList();
        String message = e.getMessage();
        if (message != null) {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message != null) {
                arrayList.add("message=" + message);
            }
        }
        String strE = e(e);
        if (strE != null) {
            String str = StringsKt.isBlank(strE) ? null : strE;
            if (str != null) {
                arrayList.add("serviceError=" + StringsKt.take(str, MAX_HTTP_ERROR_LOG_CHARS));
            }
        }
        if (arrayList.isEmpty()) {
            return "detail=(none)";
        }
        return "detail=" + CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            cVar.L$0 = str;
            cVar.L$1 = str2;
            cVar.label = 1;
            if (z0.b(5000L, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) cVar.L$1;
            str = (String) cVar.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            Objects.toString((b) this.client.j(str, b.class).m().p(str2).i().c());
        } catch (Exception e) {
            e.getMessage();
        } catch (j0 e2) {
            e2.getStatusCode();
            c(e2);
        }
        return Unit.INSTANCE;
    }

    private final String e(j0 e) {
        try {
            Object objInvoke = j0.class.getMethod("getServiceError", null).invoke(e, null);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (ReflectiveOperationException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(String cartType) {
        if (Intrinsics.areEqual(cartType, CART_TYPE_CART)) {
            return this.environment.getSalesforceCartUrl();
        }
        if (Intrinsics.areEqual(cartType, CART_TYPE_PURCHASE)) {
            return this.environment.getSalesforcePurchaseUrl();
        }
        return null;
    }

    @Nullable
    public final Object g(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(this.ioDispatcher, new d(str, this, str2, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
