package com.disney.wdpro.dash.couchbase;

import android.app.Activity;
import android.net.http.X509TrustManagerExtensions;
import android.security.KeyChain;
import android.security.KeyChainAliasCallback;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.o;
import java.lang.ref.WeakReference;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.util.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/util/w;", "Landroid/security/KeyChainAliasCallback;", "Landroid/app/Activity;", "hostActivity", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/app/Activity;Lcom/disney/wdpro/analytics/o;)V", "", "alias", "", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "activityWeak", "Ljava/lang/ref/WeakReference;", "Landroidx/lifecycle/r0;", "certValidationRequest", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "onCertValidation", "Landroidx/lifecycle/m0;", "d", "()Landroidx/lifecycle/m0;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C0043w implements KeyChainAliasCallback {
    public static final int $stable = 8;

    @NotNull
    private final WeakReference<Activity> activityWeak;

    @NotNull
    private final r0<String> certValidationRequest;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final m0<Unit> onCertValidation;

    /* JADX INFO: renamed from: com.disney.wdpro.park.util.w$a */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/park/util/w$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Exception {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Exception exc) {
            Intrinsics.checkNotNullParameter(exc, "exception");
            String message = exc.getMessage();
            super(message == null ? exc.toString() : message);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.util.w$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/n0;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.util.SecretSettingsCertValidator$onCertValidation$1$1", f = "SecretSettingsCertValidator.kt", i = {0}, l = {37}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<n0<Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $alias;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.park.util.w$b$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.util.SecretSettingsCertValidator$onCertValidation$1$1$1", f = "SecretSettingsCertValidator.kt", i = {0, 0, 0, 0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"activity", "chain", "userCredential", "tmf", "xtm", "xtmExtensions"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ n0<Unit> $$this$liveData;
            final /* synthetic */ String $alias;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ C0043w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0043w c0043w, String str, n0<Unit> n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = c0043w;
                this.$alias = str;
                this.$$this$liveData = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$alias, this.$$this$liveData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Activity activity = (Activity) this.this$0.activityWeak.get();
                        if (activity == null) {
                            throw new IllegalStateException("Activity must not be null");
                        }
                        X509Certificate[] certificateChain = KeyChain.getCertificateChain(activity, this.$alias);
                        if (certificateChain == null || certificateChain.length == 0) {
                            throw new IllegalStateException("Certificate chain empty for the alias: " + this.$alias);
                        }
                        X509Certificate x509Certificate = certificateChain[0];
                        if (x509Certificate.getNotAfter().before(new Date())) {
                            throw new IllegalStateException("Certificate date invalid");
                        }
                        String name = x509Certificate.getSubjectDN().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.contains$default(name, "CN=mobile-experience-settings.disney.com", false, 2, (Object) null)) {
                            throw new IllegalStateException("Certificate from invalid host");
                        }
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        Intrinsics.checkNotNullExpressionValue(trustManagerFactory, "getInstance(...)");
                        trustManagerFactory.init((KeyStore) null);
                        TrustManager trustManager = trustManagerFactory.getTrustManagers()[0];
                        Intrinsics.checkNotNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        X509TrustManagerExtensions x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
                        x509TrustManagerExtensions.checkServerTrusted(new X509Certificate[]{x509Certificate}, "RSA", "mobile-experience-settings.disney.com");
                        n0<Unit> n0Var = this.$$this$liveData;
                        Unit unit = Unit.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(certificateChain);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(x509Certificate);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(trustManagerFactory);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(x509TrustManager);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(x509TrustManagerExtensions);
                        this.label = 1;
                        if (n0Var.emit(unit, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e) {
                    this.this$0.crashHelper.recordHandledException(new a(e));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$alias = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<Unit> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C0043w.this.new b(this.$alias, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                a aVar = new a(C0043w.this, this.$alias, n0Var, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (i.g(l0VarB, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public C0043w(@NotNull Activity activity, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(activity, "hostActivity");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
        this.activityWeak = new WeakReference<>(activity);
        r0<String> r0Var = new r0<>();
        this.certValidationRequest = r0Var;
        this.onCertValidation = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.park.util.v
            public final Object invoke(Object obj) {
                return C0043w.e(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 e(C0043w c0043w, String str) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, c0043w.new b(str, null), 3, (Object) null);
    }

    @Override // android.security.KeyChainAliasCallback
    public void alias(@Nullable String alias) {
        if (alias != null) {
            this.certValidationRequest.postValue(alias);
        }
    }

    @NotNull
    public final m0<Unit> d() {
        return this.onCertValidation;
    }
}
