package com.disney.wdpro.beaconservices.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.beaconservices.manager.BeaconConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/beaconservices/model/FetchConfigTask;", "", "Lcom/disney/wdpro/beaconservices/manager/BeaconConfig;", "beaconConfig", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lcom/disney/wdpro/beaconservices/manager/BeaconConfig;Lkotlinx/coroutines/l0;)V", "Ljava/net/URL;", "url", "", "doInBackground", "(Ljava/net/URL;)V", "", UXProxyConstants.Telemetry.RESULT_KEY, "onPostExecute", "(Ljava/lang/String;)V", "execute", "Lcom/disney/wdpro/beaconservices/manager/BeaconConfig;", "Lkotlinx/coroutines/l0;", "beacon-services_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FetchConfigTask {

    @NotNull
    private final BeaconConfig beaconConfig;

    @NotNull
    private final l0 dispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.beaconservices.model.FetchConfigTask$doInBackground$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.beaconservices.model.FetchConfigTask$doInBackground$1", f = "FetchConfigTask.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"urlConnection"}, s = {"L$0"}, v = 1)
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $result;
        final /* synthetic */ URL $url;
        Object L$0;
        int label;
        final /* synthetic */ FetchConfigTask this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.beaconservices.model.FetchConfigTask$doInBackground$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.beaconservices.model.FetchConfigTask$doInBackground$1$1", f = "FetchConfigTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00271 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<String> $result;
            int label;
            final /* synthetic */ FetchConfigTask this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00271(FetchConfigTask fetchConfigTask, Ref.ObjectRef<String> objectRef, Continuation<? super C00271> continuation) {
                super(2, continuation);
                this.this$0 = fetchConfigTask;
                this.$result = objectRef;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00271(this.this$0, this.$result, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.onPostExecute((String) this.$result.element);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(URL url, Ref.ObjectRef<String> objectRef, FetchConfigTask fetchConfigTask, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = url;
            this.$result = objectRef;
            this.this$0 = fetchConfigTask;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.$result, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
        public final Object invokeSuspend(Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            p2 p2VarC;
            C00271 c00271;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                HttpURLConnection httpURLConnection2 = null;
                try {
                    URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(this.$url.openConnection());
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        try {
                            httpURLConnection.setRequestProperty("Accept", "application/json");
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                            ArrayList arrayList = new ArrayList();
                            boolean z = true;
                            while (true) {
                                if (!z) {
                                    break;
                                }
                                int i3 = bufferedInputStream.read();
                                if (i3 == -1) {
                                    z = false;
                                } else {
                                    Boxing.boxBoolean(arrayList.add(Boxing.boxInt(i3)));
                                }
                            }
                            bufferedInputStream.close();
                            int size = arrayList.size();
                            if (size > 0) {
                                byte[] bArr = new byte[size];
                                for (i = 0; i < size; i++) {
                                    bArr[i] = (byte) ((Number) arrayList.get(i)).intValue();
                                }
                                Ref.ObjectRef<String> objectRef = this.$result;
                                Charset charsetForName = Charset.forName("UTF-8");
                                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                objectRef.element = new String(bArr, charsetForName);
                            }
                            if (httpURLConnection.getResponseCode() != 200) {
                                Boxing.boxInt(httpURLConnection.getResponseCode());
                                httpURLConnection.toString();
                            }
                        } catch (Exception unused) {
                            this.$url.toString();
                            if (httpURLConnection != null) {
                            }
                            p2VarC = g1.c();
                            c00271 = new C00271(this.this$0, this.$result, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpURLConnection);
                            this.label = 1;
                            if (i.g(p2VarC, c00271, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    httpURLConnection = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
                httpURLConnection.disconnect();
                p2VarC = g1.c();
                c00271 = new C00271(this.this$0, this.$result, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpURLConnection);
                this.label = 1;
                if (i.g(p2VarC, c00271, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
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

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FetchConfigTask(@NotNull BeaconConfig beaconConfig) {
        Intrinsics.checkNotNullParameter(beaconConfig, "beaconConfig");
        l0 l0Var = null;
        this(beaconConfig, l0Var, 2, l0Var);
    }

    private final void doInBackground(URL url) {
        i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new AnonymousClass1(url, new Ref.ObjectRef(), this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPostExecute(String result) {
        if (result != null) {
            this.beaconConfig.loadFrom(result);
        }
    }

    public final void execute(@NotNull URL url) {
        Intrinsics.checkNotNullParameter(url, "url");
        doInBackground(url);
    }

    @JvmOverloads
    public FetchConfigTask(@NotNull BeaconConfig beaconConfig, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(beaconConfig, "beaconConfig");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.beaconConfig = beaconConfig;
        this.dispatcher = l0Var;
    }

    public /* synthetic */ FetchConfigTask(BeaconConfig beaconConfig, l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(beaconConfig, (i & 2) != 0 ? g1.a() : l0Var);
    }
}
