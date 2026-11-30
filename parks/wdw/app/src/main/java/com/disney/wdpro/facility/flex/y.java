package com.disney.wdpro.facility.flex;

import android.net.Uri;
import android.webkit.WebView;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.disney.wdpro.analytics.t;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0010J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J7\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&¨\u0006/"}, d2 = {"Lcom/disney/wdpro/support/util/y;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Landroidx/appcompat/app/d;", "activity", "", "webViewDisabledMessage", "webViewLifecyclePluginListener", "<init>", "(Landroidx/appcompat/app/d;Ljava/lang/String;Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;)V", "url", "", "d", "(Ljava/lang/String;)V", "Landroid/webkit/WebView;", "webView", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "()V", "Landroidx/appcompat/app/d;", "Ljava/lang/String;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "Landroidx/lifecycle/x;", "scope", "Landroidx/lifecycle/x;", "currentPageLoadTag", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y implements WebViewLifecyclePluginListener {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @Nullable
    private String currentPageLoadTag;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final x scope;

    @NotNull
    private final String webViewDisabledMessage;

    @NotNull
    private final WebViewLifecyclePluginListener webViewLifecyclePluginListener;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$initTracking$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nParksWebViewLifecyclePluginListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParksWebViewLifecyclePluginListener.kt\ncom/disney/wdpro/support/util/ParksWebViewLifecyclePluginListener$initTracking$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,242:1\n29#2:243\n*S KotlinDebug\n*F\n+ 1 ParksWebViewLifecyclePluginListener.kt\ncom/disney/wdpro/support/util/ParksWebViewLifecyclePluginListener$initTracking$1\n*L\n58#1:243\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ y this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, y yVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = yVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$url, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String host = Uri.parse(this.$url).getHost();
            if (host == null) {
                host = "unknown_host";
            }
            this.this$0.currentPageLoadTag = "HybridPageLoad_" + host;
            t tVarA = t.Companion.a();
            if (tVarA != null) {
                String str = this.this$0.currentPageLoadTag;
                Intrinsics.checkNotNull(str);
                String simpleName = this.this$0.activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                t.o(tVarA, str, simpleName, t.c.SHIELD, t.b.FULL, MapsKt.mapOf(TuplesKt.to("url", this.$url)), false, (Integer) null, 96, (Object) null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$onCancel$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $cancelType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$cancelType = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new b(this.$cancelType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = y.this.currentPageLoadTag;
            if (str != null) {
                int i = this.$cancelType;
                t.a aVar = t.Companion;
                t tVarA = aVar.a();
                if (tVarA != null) {
                    tVarA.s(str, MapsKt.mapOf(new Pair[]{TuplesKt.to("cancelled", Boxing.boxBoolean(true)), TuplesKt.to("cancelType", Boxing.boxInt(i))}));
                }
                t tVarA2 = aVar.a();
                if (tVarA2 != null) {
                    t.r(tVarA2, str, false, (Integer) null, 6, (Object) null);
                }
            }
            y.this.currentPageLoadTag = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/support/util/y$c", "Lcom/disney/wdpro/support/util/b0$a;", "", "onCloseDialog", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements b0.a {
        c() {
        }

        @Override // com.disney.wdpro.support.util.b0.a
        public void onCloseDialog() {
            y.this.activity.finish();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$onError$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $description;
        final /* synthetic */ int $errorCode;
        final /* synthetic */ int $errorType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, int i2, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$errorType = i;
            this.$errorCode = i2;
            this.$description = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new d(this.$errorType, this.$errorCode, this.$description, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = y.this.currentPageLoadTag;
            if (str != null) {
                int i = this.$errorType;
                int i2 = this.$errorCode;
                String str2 = this.$description;
                t.a aVar = t.Companion;
                t tVarA = aVar.a();
                if (tVarA != null) {
                    tVarA.s(str, MapsKt.mapOf(new Pair[]{TuplesKt.to("error", Boxing.boxBoolean(true)), TuplesKt.to("errorType", Boxing.boxInt(i)), TuplesKt.to("errorCode", Boxing.boxInt(i2)), TuplesKt.to("errorDescription", str2)}));
                }
                t tVarA2 = aVar.a();
                if (tVarA2 != null) {
                    t.r(tVarA2, str, false, (Integer) null, 6, (Object) null);
                }
            }
            y.this.currentPageLoadTag = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$onFinish$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            t tVarA;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = y.this.currentPageLoadTag;
            if (str != null && (tVarA = t.Companion.a()) != null) {
                t.r(tVarA, str, false, (Integer) null, 6, (Object) null);
            }
            y.this.currentPageLoadTag = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$onReady$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            t tVarA;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = y.this.currentPageLoadTag;
            if (str != null && (tVarA = t.Companion.a()) != null) {
                t.r(tVarA, str, false, (Integer) null, 6, (Object) null);
            }
            y.this.currentPageLoadTag = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener$onTimeout$1", f = "ParksWebViewLifecyclePluginListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $description;
        final /* synthetic */ int $timeoutType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$timeoutType = i;
            this.$description = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new g(this.$timeoutType, this.$description, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = y.this.currentPageLoadTag;
            if (str != null) {
                int i = this.$timeoutType;
                String str2 = this.$description;
                t.a aVar = t.Companion;
                t tVarA = aVar.a();
                if (tVarA != null) {
                    tVarA.s(str, MapsKt.mapOf(new Pair[]{TuplesKt.to("timeout", Boxing.boxBoolean(true)), TuplesKt.to("timeoutType", Boxing.boxInt(i)), TuplesKt.to("timeoutDescription", str2)}));
                }
                t tVarA2 = aVar.a();
                if (tVarA2 != null) {
                    t.r(tVarA2, str, false, (Integer) null, 6, (Object) null);
                }
            }
            y.this.currentPageLoadTag = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public y(@NotNull androidx.appcompat.app.d dVar, @NotNull String str, @NotNull WebViewLifecyclePluginListener webViewLifecyclePluginListener) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(str, "webViewDisabledMessage");
        Intrinsics.checkNotNullParameter(webViewLifecyclePluginListener, "webViewLifecyclePluginListener");
        this.activity = dVar;
        this.webViewDisabledMessage = str;
        this.webViewLifecyclePluginListener = webViewLifecyclePluginListener;
        this.ioDispatcher = g1.b();
        this.scope = f0.a(dVar);
    }

    private final void d(String url) {
        i.d(this.scope, this.ioDispatcher, (r0) null, new a(url, this, null), 2, (Object) null);
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        i.d(this.scope, this.ioDispatcher, (r0) null, new b(cancelType, null), 2, (Object) null);
        this.webViewLifecyclePluginListener.onCancel(webView, cancelType, url);
    }

    public void onDisabled() {
        b0 b0VarA = b0.INSTANCE.a(this.webViewDisabledMessage);
        b0VarA.h0(new c());
        b0VarA.show(this.activity.getSupportFragmentManager(), (String) null);
        this.webViewLifecyclePluginListener.onDisabled();
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        i.d(this.scope, this.ioDispatcher, (r0) null, new d(errorType, errorCode, description, null), 2, (Object) null);
        this.webViewLifecyclePluginListener.onError(webView, errorType, errorCode, description, url);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        i.d(this.scope, this.ioDispatcher, (r0) null, new e(null), 2, (Object) null);
        this.webViewLifecyclePluginListener.onFinish(webView, url);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        this.webViewLifecyclePluginListener.onLoading(webView, progressValue, url);
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        i.d(this.scope, this.ioDispatcher, (r0) null, new f(null), 2, (Object) null);
        this.webViewLifecyclePluginListener.onReady(webView, jsonResponse, url);
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        d(url);
        this.webViewLifecyclePluginListener.onStart(webView, url);
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        i.d(this.scope, this.ioDispatcher, (r0) null, new g(timeoutType, description, null), 2, (Object) null);
        this.webViewLifecyclePluginListener.onTimeout(webView, timeoutType, description, url);
    }

    public /* synthetic */ y(androidx.appcompat.app.d dVar, String str, WebViewLifecyclePluginListener webViewLifecyclePluginListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i & 2) != 0 ? "" : str, webViewLifecyclePluginListener);
    }
}
