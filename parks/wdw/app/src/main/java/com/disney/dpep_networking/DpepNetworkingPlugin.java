package com.disney.dpep_networking;

import android.app.Application;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.dpep_networking.util.NetworkingUtils;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.b;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.a0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\fJM\u0010\u0015\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00112\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\n2\b\b\u0001\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\n2\b\b\u0001\u0010#\u001a\u00020\"2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\n2\b\b\u0001\u0010&\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010!R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/dpep_networking/DpepNetworkingPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, "message", C4Constants.LogDomain.DEFAULT, "handleError", "(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/gson/JsonElement;", "response", C4Constants.LogDomain.DEFAULT, "responseCode", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, "error", "handleResponse", "(Lcom/google/gson/JsonElement;ILjava/util/Map;Ljava/lang/String;Lio/flutter/plugin/common/MethodChannel$Result;)V", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "transformArrayResponse", "(Ljava/lang/String;)Ljava/util/List;", "map", "flatMapWithListOfStrings", "(Ljava/util/Map;)Ljava/util/Map;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", "TAG", "Ljava/lang/String;", "REQUEST_BUILDER_ERROR_CODE", "REQUEST_BUILDER_ERROR_MSG", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/x;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "dpep_networking_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nDpepNetworkingPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpepNetworkingPlugin.kt\ncom/disney/dpep_networking/DpepNetworkingPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
public final class DpepNetworkingPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private MethodChannel channel;
    private x oAuthApiClient;

    @NotNull
    private final String TAG = "DpepNetworkingPlugin";

    @NotNull
    private final String REQUEST_BUILDER_ERROR_CODE = "-1";

    @NotNull
    private final String REQUEST_BUILDER_ERROR_MSG = "DpepNetworkingPlugin: Something went wrong when creating RequestBuilder";

    @NotNull
    private p0 scope = q0.a(g1.b());

    /* JADX INFO: renamed from: com.disney.dpep_networking.DpepNetworkingPlugin$handleError$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_networking.DpepNetworkingPlugin$handleError$2", f = "DpepNetworkingPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $message;
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MethodChannel.Result result, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$result = result;
            this.$code = str;
            this.$message = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$result, this.$code, this.$message, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$result.error(this.$code, this.$message, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1", f = "DpepNetworkingPlugin.kt", i = {0, 0, 1, 1, 2, 2}, l = {75, 85, 89}, m = "invokeSuspend", n = {"responseFromBuilder", "requestBuilder", "responseFromBuilder", "requestBuilder", "responseFromBuilder", "exception"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, Object> $data;
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DpepNetworkingPlugin this$0;

        /* JADX INFO: renamed from: com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1$1", f = "DpepNetworkingPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<e0<? extends Object>> $responseFromBuilder;
            final /* synthetic */ MethodChannel.Result $result;
            int label;
            final /* synthetic */ DpepNetworkingPlugin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00121(DpepNetworkingPlugin dpepNetworkingPlugin, Ref.ObjectRef<e0<? extends Object>> objectRef, MethodChannel.Result result, Continuation<? super C00121> continuation) {
                super(2, continuation);
                this.this$0 = dpepNetworkingPlugin;
                this.$responseFromBuilder = objectRef;
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00121(this.this$0, this.$responseFromBuilder, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DpepNetworkingPlugin dpepNetworkingPlugin = this.this$0;
                JsonElement jsonElement = (JsonElement) ((e0) this.$responseFromBuilder.element).c();
                int iD = ((e0) this.$responseFromBuilder.element).d();
                Map mapB = ((e0) this.$responseFromBuilder.element).b();
                Intrinsics.checkNotNullExpressionValue(mapB, "getHeaders(...)");
                dpepNetworkingPlugin.handleResponse(jsonElement, iD, mapB, C4Constants.LogDomain.DEFAULT, this.$result);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1$2", f = "DpepNetworkingPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Exception $exception;
            final /* synthetic */ MethodChannel.Result $result;
            int label;
            final /* synthetic */ DpepNetworkingPlugin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Exception exc, DpepNetworkingPlugin dpepNetworkingPlugin, MethodChannel.Result result, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$exception = exc;
                this.this$0 = dpepNetworkingPlugin;
                this.$result = result;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$exception, this.this$0, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                i0 i0Var = this.$exception;
                if (i0Var instanceof i0) {
                    DpepNetworkingPlugin dpepNetworkingPlugin = this.this$0;
                    JsonElement jsonElement = (JsonElement) i0Var.getServiceError();
                    int statusCode = this.$exception.getStatusCode();
                    Map headers = this.$exception.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
                    dpepNetworkingPlugin.handleResponse(jsonElement, statusCode, headers, this.$exception.getMessage(), this.$result);
                } else {
                    DpepNetworkingPlugin dpepNetworkingPlugin2 = this.this$0;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String message = this.$exception.getMessage();
                    if (message == null) {
                        message = this.this$0.REQUEST_BUILDER_ERROR_MSG;
                    }
                    dpepNetworkingPlugin2.handleResponse(null, -1, linkedHashMap, message, this.$result);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Map<String, ? extends Object> map, DpepNetworkingPlugin dpepNetworkingPlugin, MethodChannel.Result result, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = map;
            this.this$0 = dpepNetworkingPlugin;
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$data, this.this$0, this.$result, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
        
            if (r10 == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ba, code lost:
        
            if (kotlinx.coroutines.i.g(r4, r5, (kotlin.coroutines.Continuation) r10) == r0) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v1, types: [com.disney.dpep_networking.DpepNetworkingPlugin$onMethodCall$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Object objHandleError;
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 != 0) {
                    if (r1 == 1 || r1 == 2) {
                        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = objectRef2;
                        this = this;
                    } else {
                        if (r1 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                l.d<?> dVarCreateRequestBuilder = NetworkingUtils.INSTANCE.createRequestBuilder(this.$data);
                if (dVarCreateRequestBuilder != null) {
                    objectRef.element = dVarCreateRequestBuilder.i();
                    p2 p2VarC = g1.c();
                    C00121 c00121 = new C00121(this.this$0, objectRef, this.$result, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(dVarCreateRequestBuilder);
                    this.label = 1;
                    objG = i.g(p2VarC, c00121, (Continuation) this);
                    if (objG == coroutine_suspended) {
                        r1 = objectRef;
                        this = objG;
                        r1 = objectRef;
                        this = objHandleError;
                        return coroutine_suspended;
                    }
                } else {
                    DpepNetworkingPlugin dpepNetworkingPlugin = this.this$0;
                    MethodChannel.Result result = this.$result;
                    String str = dpepNetworkingPlugin.REQUEST_BUILDER_ERROR_CODE;
                    String str2 = this.this$0.REQUEST_BUILDER_ERROR_MSG;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(objectRef);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(dVarCreateRequestBuilder);
                    this.label = 2;
                    objHandleError = dpepNetworkingPlugin.handleError(result, str, str2, this);
                }
                return Unit.INSTANCE;
                r1 = objectRef;
                this = objHandleError;
                r1 = objectRef;
                this = objG;
            } catch (Exception e) {
                String unused = this.this$0.TAG;
                e.getMessage();
                p2 p2VarC2 = g1.c();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(e, this.this$0, this.$result, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r1);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 3;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final Map<String, String> flatMapWithListOfStrings(Map<String, List<String>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), CollectionsKt.joinToString$default(entry.getValue(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleError(MethodChannel.Result result, String str, String str2, Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new AnonymousClass2(result, str, str2, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(JsonElement response, int responseCode, Map<String, List<String>> headers, String error, MethodChannel.Result result) {
        Object objTransformResponse = null;
        if (response != null) {
            if (response.isJsonArray()) {
                objTransformResponse = transformArrayResponse(response.getAsJsonArray().toString());
            } else if (response.isJsonObject()) {
                objTransformResponse = NetworkingUtils.INSTANCE.transformResponse(response.getAsJsonObject().toString());
            }
        }
        result.success(MapsKt.mapOf(new Pair[]{TuplesKt.to("response", objTransformResponse), TuplesKt.to("responseCode", Integer.valueOf(responseCode)), TuplesKt.to("headersDictionary", flatMapWithListOfStrings(headers)), TuplesKt.to("error", error)}));
    }

    private final List<Object> transformArrayResponse(String response) {
        Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
        Type type = new TypeToken<List<? extends Object>>() { // from class: com.disney.dpep_networking.DpepNetworkingPlugin$transformArrayResponse$type$1
        }.getType();
        if (response != null) {
            List<Object> list = (List) (gsonCreate == null ? gsonCreate.fromJson(response, type) : GsonInstrumentation.fromJson(gsonCreate, response, type));
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        a aVarA;
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        this.scope = q0.a(g1.b());
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_networking");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        try {
            a0 applicationContext = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            this.oAuthApiClient = ((Application) applicationContext).z().a();
            x xVar = null;
            try {
                b applicationContext2 = flutterPluginBinding.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
                aVarA = ((Application) applicationContext2).r().a();
            } catch (Exception e) {
                e.getMessage();
                aVarA = null;
            }
            NetworkingUtils networkingUtils = NetworkingUtils.INSTANCE;
            x xVar2 = this.oAuthApiClient;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oAuthApiClient");
            } else {
                xVar = xVar2;
            }
            networkingUtils.init(xVar, aVarA);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        q0.f(this.scope, (CancellationException) null, 1, (Object) null);
    }

    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        if (!Intrinsics.areEqual(call.method, "execute")) {
            result.notImplemented();
            return;
        }
        try {
            Object obj = call.arguments;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return;
            }
            i.d(this.scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(map, this, result, null), 3, (Object) null);
        } catch (Throwable th) {
            result.error(InternalSDKError.ErrorCodeNames.ERROR, th.getLocalizedMessage(), (Object) null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
