package nl0;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import ql0.j;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lrn0/a;", "a", "Lrn0/a;", "()Lrn0/a;", "mutex", "Branch-SDK_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class b {
    private static final rn0.a a = g.b(false, 1, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2", f = "DeviceSignals.kt", i = {0}, l = {90}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        Object j;
        Object k;
        int l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.m = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.m, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            rn0.a aVar;
            Context context;
            String defaultUserAgent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.l;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rn0.a aVarA = b.a();
                Context context2 = this.m;
                this.j = aVarA;
                this.k = context2;
                this.l = 1;
                if (aVarA.i(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVarA;
                context = context2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.k;
                aVar = (rn0.a) this.j;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (TextUtils.isEmpty(ql0.c.y)) {
                    try {
                        j.l("Begin getUserAgentAsync " + Thread.currentThread());
                        defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                        try {
                            j.l("End getUserAgentAsync " + Thread.currentThread() + ' ' + defaultUserAgent);
                        } catch (Exception e) {
                            e = e;
                            j.b("Failed to retrieve userAgent string. " + e.getMessage());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        defaultUserAgent = null;
                    }
                } else {
                    j.l("UserAgent cached " + ql0.c.y);
                    defaultUserAgent = ql0.c.y;
                }
                return defaultUserAgent;
            } finally {
                aVar.k(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: nl0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2", f = "DeviceSignals.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0074b extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int j;
        final /* synthetic */ Context k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0074b(Context context, Continuation<? super C0074b> continuation) {
            super(2, continuation);
            this.k = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0074b(this.k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!TextUtils.isEmpty(ql0.c.y)) {
                j.l("UserAgent cached " + ql0.c.y);
                return ql0.c.y;
            }
            String userAgentString = null;
            try {
                j.l("Begin getUserAgentSync " + Thread.currentThread());
                WebView webView = new WebView(this.k);
                userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                j.l("End getUserAgentSync " + Thread.currentThread() + ' ' + userAgentString);
                return userAgentString;
            } catch (Exception e) {
                j.b("Failed to retrieve userAgent string. " + e.getMessage());
                return userAgentString;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return ((C0074b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final rn0.a a() {
        return a;
    }

    public static final Object b(Context context, Continuation<? super String> continuation) {
        return i.g(g1.a(), new a(context, null), continuation);
    }

    public static final Object c(Context context, Continuation<? super String> continuation) {
        return i.g(g1.c(), new C0074b(context, null), continuation);
    }
}
