package el0;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import gn0.g;
import hl0.j;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", Utils.Str.EMPTY_STRING, "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lgn0/a;", "a", "Lgn0/a;", "()Lgn0/a;", "mutex", "Branch-SDK_release"}, k = 2, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b {

    @NotNull
    private static final gn0.a a = g.b(false, 1, (Object) null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", Utils.Str.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2", f = "DeviceSignals.kt", i = {0}, l = {90}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        Object o;
        Object p;
        int q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.r = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.r, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            gn0.a aVar;
            Context context;
            String defaultUserAgent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gn0.a aVarA = b.a();
                Context context2 = this.r;
                this.o = aVarA;
                this.p = context2;
                this.q = 1;
                if (aVarA.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVarA;
                context = context2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.p;
                aVar = (gn0.a) this.o;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (TextUtils.isEmpty(hl0.c.y)) {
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
                    j.l("UserAgent cached " + hl0.c.y);
                    defaultUserAgent = hl0.c.y;
                }
                return defaultUserAgent;
            } finally {
                aVar.u((Object) null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super String> continuation) {
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: el0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", Utils.Str.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2", f = "DeviceSignals.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C0015b extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int o;
        final /* synthetic */ Context p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0015b(Context context, Continuation<? super C0015b> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C0015b(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!TextUtils.isEmpty(hl0.c.y)) {
                j.l("UserAgent cached " + hl0.c.y);
                return hl0.c.y;
            }
            String userAgentString = null;
            try {
                j.l("Begin getUserAgentSync " + Thread.currentThread());
                WebView webView = new WebView(this.p);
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
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super String> continuation) {
            return ((C0015b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final gn0.a a() {
        return a;
    }

    @Nullable
    public static final Object b(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        return i.g(g1.a(), new a(context, null), continuation);
    }

    @Nullable
    public static final Object c(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        return i.g(g1.c(), new C0015b(context, null), continuation);
    }
}
