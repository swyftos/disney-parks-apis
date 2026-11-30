package io.branch.coroutines;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import io.branch.referral.Branch;
import io.branch.referral.BranchLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: DeviceSignals.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"mutex", "Lkotlinx/coroutines/sync/Mutex;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "getUserAgentAsync", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserAgentSync", "Branch-SDK_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DeviceSignalsKt {
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);

    public static final Mutex getMutex() {
        return mutex;
    }

    /* JADX INFO: renamed from: io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceSignals.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2", f = "DeviceSignals.kt", i = {0}, l = {90}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            Context context;
            String defaultUserAgent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = DeviceSignalsKt.getMutex();
                Context context2 = this.$context;
                this.L$0 = mutex2;
                this.L$1 = context2;
                this.label = 1;
                if (mutex2.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                context = context2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (!TextUtils.isEmpty(Branch._userAgentString)) {
                    BranchLogger.v("UserAgent cached " + Branch._userAgentString);
                    defaultUserAgent = Branch._userAgentString;
                } else {
                    try {
                        BranchLogger.v("Begin getUserAgentAsync " + Thread.currentThread());
                        defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                        try {
                            BranchLogger.v("End getUserAgentAsync " + Thread.currentThread() + ' ' + defaultUserAgent);
                        } catch (Exception e) {
                            e = e;
                            BranchLogger.e("Failed to retrieve userAgent string. " + e.getMessage());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        defaultUserAgent = null;
                    }
                }
                return defaultUserAgent;
            } finally {
                mutex.unlock((Object) null);
            }
        }
    }

    public static final Object getUserAgentAsync(Context context, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceSignals.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2", f = "DeviceSignals.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00302(Context context, Continuation<? super C00302> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00302(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!TextUtils.isEmpty(Branch._userAgentString)) {
                    BranchLogger.v("UserAgent cached " + Branch._userAgentString);
                    return Branch._userAgentString;
                }
                String userAgentString = null;
                try {
                    BranchLogger.v("Begin getUserAgentSync " + Thread.currentThread());
                    WebView webView = new WebView(this.$context);
                    userAgentString = webView.getSettings().getUserAgentString();
                    webView.destroy();
                    BranchLogger.v("End getUserAgentSync " + Thread.currentThread() + ' ' + userAgentString);
                    return userAgentString;
                } catch (Exception e) {
                    BranchLogger.e("Failed to retrieve userAgent string. " + e.getMessage());
                    return userAgentString;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final Object getUserAgentSync(Context context, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C00302(context, null), continuation);
    }
}
