package com.disney.wdpro.profile_ui.identity.v4;

import android.content.Context;
import com.disney.id.android.Config;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OneIDListener;
import com.disney.id.android.OneIDStateCallback;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.UpdateProfileCallbackData;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.ARPlusTutorialView;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.events.CloseEvent;
import com.disney.wdpro.profile_ui.identity.events.DeleteProfileEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityFlowEvent;
import com.disney.wdpro.profile_ui.identity.events.ReauthEvent;
import com.disney.wdpro.profile_ui.identity.events.UpdateProfileEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.identity.v4.mappers.V4MappersKt;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import gn0.g;
import java.net.URL;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 N2\u00020\u0001:\u0002ONB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0017\u001a\u00020\u00162\u0014\b\u0004\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0013H\u0082H¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001fH\u0096@¢\u0006\u0004\b&\u0010#J\u0018\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0096@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b+\u0010\u001eJ\u0018\u0010,\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0096@¢\u0006\u0004\b,\u0010*J:\u00101\u001a\u00028\u0000\"\u0004\b\u0000\u0010-2\u0006\u0010/\u001a\u00020.2\u001a\b\u0004\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000000\u0012\u0004\u0012\u00020\u00100\u0013H\u0086H¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "newRelicLogger", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;Lcom/disney/wdpro/service/business/AgeBandManager;)V", "", "method", "", "verifyInitialization", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$AtomicCancellableContinuation;", "block", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "suspendCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "identityListener", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRefresh", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "launchIdentityFlow", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "launchReauth", "T", "", "timeoutMillis", "Lkotlinx/coroutines/n;", "suspendCoroutineWithTimeout", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "getIdentityListener", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "setIdentityListener", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;)V", "Lgn0/a;", "initMutex", "Lgn0/a;", "initialized", "Z", "Lcom/disney/id/android/OneIDListener;", "oneIDv4Listener", "Lcom/disney/id/android/OneIDListener;", "isLoggedIn", "()Z", "getGuestSwid", "()Ljava/lang/String;", "guestSwid", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "Companion", "AtomicCancellableContinuation", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,444:1\n375#1,7:456\n375#1,7:463\n401#1:470\n402#1,2:480\n401#1:484\n402#1,2:494\n401#1:498\n402#1,2:508\n116#2,11:445\n426#3,9:471\n435#3,2:482\n426#3,9:485\n435#3,2:496\n426#3,9:499\n435#3,2:510\n426#3,11:512\n*S KotlinDebug\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4\n*L\n177#1:456,7\n210#1:463,7\n243#1:470\n243#1:480,2\n286#1:484\n286#1:494,2\n335#1:498\n335#1:508,2\n141#1:445,11\n243#1:471,9\n243#1:482,2\n286#1:485,9\n286#1:496,2\n335#1:499,9\n335#1:510,2\n401#1:512,11\n*E\n"})
public final class IdentityClientV4 implements IdentityClient {

    @NotNull
    private static final String ERROR_CODE_TIMEOUT = "ERROR_CODE_TIMEOUT";
    private static final long GET_GUEST_TIMEOUT = 3000;
    private static final long GET_TOKEN_TIMEOUT = 3000;

    @NotNull
    private final AgeBandManager ageBandManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;
    public IdentityManager.IdentityListener identityListener;

    @NotNull
    private final gn0.a initMutex;
    private boolean initialized;

    @NotNull
    private final ProfileIdentityNewRelicLogger newRelicLogger;

    @NotNull
    private OneIDListener oneIDv4Listener;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$AtomicCancellableContinuation;", "", "Lkotlinx/coroutines/n;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "cont", "<init>", "(Lkotlinx/coroutines/n;)V", "event", "", "resume", "(Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;)V", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;", "exception", "resumeWithException", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;)V", "Lkotlinx/coroutines/n;", "getCont", "()Lkotlinx/coroutines/n;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "resumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class AtomicCancellableContinuation {

        @NotNull
        private final n<IdentityEvent> cont;

        @NotNull
        private final AtomicBoolean resumed;

        /* JADX WARN: Multi-variable type inference failed */
        public AtomicCancellableContinuation(@NotNull n<? super IdentityEvent> nVar) {
            Intrinsics.checkNotNullParameter(nVar, "cont");
            this.cont = nVar;
            this.resumed = new AtomicBoolean(false);
            nVar.v(new Function1() { // from class: com.disney.wdpro.profile_ui.identity.v4.a
                public final Object invoke(Object obj) {
                    return IdentityClientV4.AtomicCancellableContinuation._init_$lambda$0(this.a, (Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(AtomicCancellableContinuation atomicCancellableContinuation, Throwable th) {
            atomicCancellableContinuation.resumed.set(true);
            return Unit.INSTANCE;
        }

        @NotNull
        public final n<IdentityEvent> getCont() {
            return this.cont;
        }

        public final void resume(@NotNull IdentityEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.resumed.compareAndSet(false, true)) {
                this.cont.resumeWith(Result.constructor-impl(event));
            }
        }

        public final void resumeWithException(@NotNull IdentityException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            if (this.resumed.compareAndSet(false, true)) {
                n<IdentityEvent> nVar = this.cont;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0, 0}, l = {446}, m = "getGuest", n = {"this_$iv", "forceRefresh", "timeoutMillis$iv", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "Z$0", "J$0", "I$0"}, v = 1)
    static final class C01041 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01041(Continuation<? super C01041> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.getGuest(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0, 0}, l = {446}, m = "getToken", n = {"this_$iv", "serverUpdate", "timeoutMillis$iv", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "Z$0", "J$0", "I$0"}, v = 1)
    static final class C01051 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01051(Continuation<? super C01051> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.getToken(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0}, l = {450}, m = "initialize", n = {"identityListener", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01061 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01061(Continuation<? super C01061> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.initialize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0}, l = {376}, m = "suspendCoroutineWithTimeout", n = {"block", "timeoutMillis", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "J$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$1\n*L\n1#1,444:1\n*E\n"})
    static final class C01071<T> extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01071(Continuation<? super C01071> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.suspendCoroutineWithTimeout(0L, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$2", f = "IdentityClientV4.kt", i = {0, 0}, l = {445}, m = "invokeSuspend", n = {"block$iv", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,444:1\n426#2,11:445\n*S KotlinDebug\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n*L\n377#1:445,11\n*E\n"})
    public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<n<? super T>, Unit> $block;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1<? super n<? super T>, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<n<? super T>, Unit> function1 = this.$block;
            this.L$0 = function1;
            this.I$0 = 0;
            this.label = 1;
            p pVar = new p(IntrinsicsKt.intercepted(this), 1);
            pVar.C();
            function1.invoke(pVar);
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Function1<n<? super T>, Unit> function1 = this.$block;
            InlineMarker.mark(0);
            p pVar = new p(IntrinsicsKt.intercepted(this), 1);
            pVar.C();
            function1.invoke(pVar);
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            InlineMarker.mark(1);
            return objU;
        }

        public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public IdentityClientV4(@NotNull Context context, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull ProfileEnvironment profileEnvironment, @NotNull ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger, @NotNull AgeBandManager ageBandManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(profileIdentityNewRelicLogger, "newRelicLogger");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        this.context = context;
        this.disneyLocale = aVar;
        this.profileEnvironment = profileEnvironment;
        this.newRelicLogger = profileIdentityNewRelicLogger;
        this.ageBandManager = ageBandManager;
        this.initMutex = g.b(false, 1, (Object) null);
        this.oneIDv4Listener = new OneIDListener() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$oneIDv4Listener$1
            public void onLogout() {
                this.this$0.getIdentityListener().onLogout();
            }

            public void onTokenRefreshFailure() {
                this.this$0.getIdentityListener().onTokenRefreshFailure();
            }

            public void onTokenRefreshSuccess() {
                this.this$0.getIdentityListener().onTokenRefreshSuccess();
            }
        };
        profileIdentityNewRelicLogger.setIdentityVersion(IdentityClient.IdentityVersion.V4);
        profileIdentityNewRelicLogger.setNewRelicLoggerDataProvider(new NewRelicLogger.NewRelicLoggerDataProvider() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4.1
            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public String getSwid() {
                return IdentityClientV4.this.getGuestSwid();
            }

            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public boolean isGuestLoggedIn() {
                return IdentityClientV4.this.isLoggedIn();
            }
        });
    }

    private final Object suspendCoroutine(Function1<? super AtomicCancellableContinuation, Unit> function1, Continuation<? super IdentityEvent> continuation) {
        InlineMarker.mark(0);
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        function1.invoke(new AtomicCancellableContinuation(pVar));
        Unit unit = Unit.INSTANCE;
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return objU;
    }

    private final <T> Object suspendCoroutineWithTimeout$$forInline(long j, Function1<? super n<? super T>, Unit> function1, Continuation<? super T> continuation) throws IdentityException {
        try {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
            InlineMarker.mark(0);
            Object objC = m3.c(j, anonymousClass2, continuation);
            InlineMarker.mark(1);
            return objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyInitialization(String method) throws IdentityException {
        if (this.initialized) {
            return;
        }
        IdentityException identityException = new IdentityException("IDENTITY_CLIENT_NOT_INITIALIZED", "IdentityClientV4 " + method + " -> called before OneId v4 successful initialization", null, 4, null);
        identityException.getMessage();
        throw identityException;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object getGuest(boolean z, @NotNull Continuation<? super IdentityGuest> continuation) throws IdentityException {
        C01041 c01041;
        if (continuation instanceof C01041) {
            c01041 = (C01041) continuation;
            int i = c01041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01041.label = i - Integer.MIN_VALUE;
            } else {
                c01041 = new C01041(continuation);
            }
        } else {
            c01041 = new C01041(continuation);
        }
        Object obj = c01041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01041.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1 identityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1 = new IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1(null, z, this);
            c01041.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c01041.Z$0 = z;
            c01041.J$0 = ARPlusTutorialView.INITIAL_DELAY_BUBBLES;
            c01041.I$0 = 0;
            c01041.label = 1;
            Object objC = m3.c(ARPlusTutorialView.INITIAL_DELAY_BUBBLES, identityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1, c01041);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public String getGuestSwid() {
        if (isLoggedIn()) {
            return OneID.Companion.shared().getSWID();
        }
        return null;
    }

    @NotNull
    public final IdentityManager.IdentityListener getIdentityListener() {
        IdentityManager.IdentityListener identityListener = this.identityListener;
        if (identityListener != null) {
            return identityListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityListener");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object getToken(boolean z, @NotNull Continuation<? super IdentityToken> continuation) throws IdentityException {
        C01051 c01051;
        if (continuation instanceof C01051) {
            c01051 = (C01051) continuation;
            int i = c01051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01051.label = i - Integer.MIN_VALUE;
            } else {
                c01051 = new C01051(continuation);
            }
        } else {
            c01051 = new C01051(continuation);
        }
        Object obj = c01051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01051.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            IdentityClientV4$getToken$$inlined$suspendCoroutineWithTimeout$1 identityClientV4$getToken$$inlined$suspendCoroutineWithTimeout$1 = new IdentityClientV4$getToken$$inlined$suspendCoroutineWithTimeout$1(null, z, this);
            c01051.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c01051.Z$0 = z;
            c01051.J$0 = ARPlusTutorialView.INITIAL_DELAY_BUBBLES;
            c01051.I$0 = 0;
            c01051.label = 1;
            Object objC = m3.c(ARPlusTutorialView.INITIAL_DELAY_BUBBLES, identityClientV4$getToken$$inlined$suspendCoroutineWithTimeout$1, c01051);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @NotNull
    public com.disney.wdpro.httpclient.authentication.model.g getTrustLevel() {
        com.disney.wdpro.httpclient.authentication.model.g gVar;
        if (!isLoggedIn()) {
            gVar = com.disney.wdpro.httpclient.authentication.model.g.Anonymous;
        } else if (OneID.Companion.shared().isLowTrust()) {
            try {
                gVar = (com.disney.wdpro.httpclient.authentication.model.g) i.f((CoroutineContext) null, new IdentityClientV4$trustLevel$1(this, null), 1, (Object) null);
            } catch (Exception unused) {
                gVar = com.disney.wdpro.httpclient.authentication.model.g.Anonymous;
            }
        } else {
            gVar = com.disney.wdpro.httpclient.authentication.model.g.High;
        }
        Objects.toString(gVar);
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object initialize(@NotNull IdentityManager.IdentityListener identityListener, @NotNull Continuation<? super Unit> continuation) {
        C01061 c01061;
        gn0.a aVar;
        IdentityManager.IdentityListener identityListener2;
        if (continuation instanceof C01061) {
            c01061 = (C01061) continuation;
            int i = c01061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01061.label = i - Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(continuation);
            }
        } else {
            c01061 = new C01061(continuation);
        }
        Object obj = c01061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StringsKt.trimMargin$default("IdentityClientV4 initialize - Identity (OneId v4) initializing...\n            |    Environment: " + this.profileEnvironment.getOneIdEnv() + "\n            |    ClientId: " + this.profileEnvironment.getOneIdClientId() + "\n        ", (String) null, 1, (Object) null);
            if (this.initialized) {
                return Unit.INSTANCE;
            }
            gn0.a aVar2 = this.initMutex;
            c01061.L$0 = identityListener;
            c01061.L$1 = aVar2;
            c01061.I$0 = 0;
            c01061.label = 1;
            if (aVar2.q((Object) null, c01061) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            identityListener2 = identityListener;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (gn0.a) c01061.L$1;
            identityListener2 = (IdentityManager.IdentityListener) c01061.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (!this.initialized) {
                setIdentityListener(identityListener2);
                try {
                    String oneIdEnv = this.profileEnvironment.getOneIdEnv();
                    Intrinsics.checkNotNull(oneIdEnv);
                    OneID.Environment environmentValueOf = OneID.Environment.valueOf(oneIdEnv);
                    String oneIdClientId = this.profileEnvironment.getOneIdClientId();
                    Intrinsics.checkNotNull(oneIdClientId);
                    IdentityClient.Companion companion = IdentityClient.INSTANCE;
                    OneID.Companion.initialize$default(OneID.Companion, new Config(environmentValueOf, oneIdClientId, companion.getLocale(this.disneyLocale), new URL(this.profileEnvironment.getOneIdCssOverrideUrl()), companion.isDebugEnabled() ? OneID.LogLevel.TRACE : OneID.LogLevel.ERROR), this.oneIDv4Listener, this.context, (String) null, (OneIDStateCallback) null, 24, (Object) null);
                    this.initialized = true;
                    identityListener2.onInitialized(true);
                } catch (Throwable unused) {
                    identityListener2.onInitialized(false);
                }
            }
            Unit unit = Unit.INSTANCE;
            aVar.u((Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            aVar.u((Object) null);
            throw th;
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public boolean isLoggedIn() {
        if (this.initialized) {
            return OneID.Companion.shared().isLoggedIn();
        }
        new Throwable();
        return false;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object launchIdentityFlow(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
        Objects.toString(eventData);
        verifyInitialization("launchIdentityFlow");
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LaunchIdentityFlow, null, 2, null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        OneID.launchIdentityFlow$default(OneID.Companion.shared(), this.context, (String) null, new OneIDCallback<GuestCallbackData>() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$launchIdentityFlow$2$callbacks$1
            public void onFailure(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data.getError());
                OneIDError error = data.getError();
                Intrinsics.checkNotNull(error);
                if (Intrinsics.areEqual(error.getCode(), "USER_CANCELLED")) {
                    atomicCancellableContinuation.resume(new CloseEvent());
                    return;
                }
                OneIDError error2 = data.getError();
                Intrinsics.checkNotNull(error2);
                IdentityException identityException = V4MappersKt.toIdentityException(error2);
                IdentityClientV4 identityClientV4 = this.this$0;
                long j = jCurrentTimeMillis;
                IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                identityClientV4.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.IdentityFlowFailure, identityException, j);
                atomicCancellableContinuation2.resumeWithException(identityException);
            }

            public void onSuccess(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data);
                try {
                    this.this$0.newRelicLogger.logDebugEvent(Intrinsics.areEqual(data.getAccountCreated(), Boolean.TRUE) ? NewRelicLogger.EventName.RegistrationSuccess : NewRelicLogger.EventName.LoginSuccess, jCurrentTimeMillis);
                    IdentityGuest identityGuest = (IdentityGuest) i.f((CoroutineContext) null, new IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1(this.this$0, null), 1, (Object) null);
                    IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                    Boolean accountCreated = data.getAccountCreated();
                    Intrinsics.checkNotNull(accountCreated);
                    atomicCancellableContinuation2.resume(new IdentityFlowEvent(accountCreated.booleanValue(), identityGuest));
                } catch (IdentityException unused) {
                    IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation3 = atomicCancellableContinuation;
                    Boolean accountCreated2 = data.getAccountCreated();
                    Intrinsics.checkNotNull(accountCreated2);
                    boolean zBooleanValue = accountCreated2.booleanValue();
                    Guest guest = data.getGuest();
                    Intrinsics.checkNotNull(guest);
                    atomicCancellableContinuation3.resume(new IdentityFlowEvent(zBooleanValue, V4MappersKt.toIdentityGuest(guest, this.this$0.ageBandManager)));
                }
            }
        }, (OptionalConfigs) null, 10, (Object) null);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object launchProfile(@NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
        verifyInitialization("launchProfile");
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LaunchUpdateProfile, null, 2, null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        OneID.launchProfile$default(OneID.Companion.shared(), this.context, new OneIDCallback<UpdateProfileCallbackData>() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$launchProfile$2$callbacks$1
            private boolean firstCancel = true;

            public final boolean getFirstCancel() {
                return this.firstCancel;
            }

            public final void setFirstCancel(boolean z) {
                this.firstCancel = z;
            }

            public void onFailure(UpdateProfileCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data.getError());
                OneIDError error = data.getError();
                Intrinsics.checkNotNull(error);
                if (Intrinsics.areEqual(error.getCode(), "USER_CANCELLED")) {
                    if (this.firstCancel) {
                        this.firstCancel = false;
                        return;
                    } else {
                        atomicCancellableContinuation.resume(new CloseEvent());
                        return;
                    }
                }
                OneIDError error2 = data.getError();
                Intrinsics.checkNotNull(error2);
                IdentityException identityException = V4MappersKt.toIdentityException(error2);
                IdentityClientV4 identityClientV4 = this.this$0;
                long j = jCurrentTimeMillis;
                IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                identityClientV4.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.UpdateProfileFailure, identityException, j);
                atomicCancellableContinuation2.resumeWithException(identityException);
            }

            public void onSuccess(UpdateProfileCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data);
                if (Intrinsics.areEqual(data.getAccountDeleted(), Boolean.TRUE)) {
                    this.this$0.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.DeleteAccountSuccess, jCurrentTimeMillis);
                    atomicCancellableContinuation.resume(new DeleteProfileEvent(false, 1, null));
                    return;
                }
                this.this$0.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.UpdateProfileSuccess, jCurrentTimeMillis);
                IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                Guest guest = data.getGuest();
                Intrinsics.checkNotNull(guest);
                atomicCancellableContinuation2.resume(new UpdateProfileEvent(V4MappersKt.toIdentityGuest(guest, this.this$0.ageBandManager)));
            }
        }, (OptionalConfigs) null, 4, (Object) null);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object launchReauth(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
        Objects.toString(eventData);
        verifyInitialization("launchReauth");
        this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LaunchReauth, eventData);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        OneID.launchReauth$default(OneID.Companion.shared(), this.context, new OneIDCallback<GuestCallbackData>() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$launchReauth$2$callbacks$1
            public void onFailure(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data.getError());
                OneIDError error = data.getError();
                Intrinsics.checkNotNull(error);
                if (Intrinsics.areEqual(error.getCode(), "USER_CANCELLED")) {
                    atomicCancellableContinuation.resume(new CloseEvent());
                    return;
                }
                OneIDError error2 = data.getError();
                Intrinsics.checkNotNull(error2);
                IdentityException identityException = V4MappersKt.toIdentityException(error2);
                IdentityClientV4 identityClientV4 = this.this$0;
                long j = jCurrentTimeMillis;
                IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                identityClientV4.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.ReauthFailure, identityException, j);
                atomicCancellableContinuation2.resumeWithException(identityException);
            }

            public void onSuccess(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Objects.toString(data);
                try {
                    this.this$0.newRelicLogger.logInfoEvent(NewRelicLogger.EventName.ReauthSuccess, jCurrentTimeMillis);
                    atomicCancellableContinuation.resume(new ReauthEvent((IdentityGuest) i.f((CoroutineContext) null, new IdentityClientV4$launchReauth$2$callbacks$1$onSuccess$guest$1(this.this$0, null), 1, (Object) null)));
                } catch (IdentityException unused) {
                    IdentityClientV4.AtomicCancellableContinuation atomicCancellableContinuation2 = atomicCancellableContinuation;
                    Guest guest = data.getGuest();
                    Intrinsics.checkNotNull(guest);
                    atomicCancellableContinuation2.resume(new ReauthEvent(V4MappersKt.toIdentityGuest(guest, this.this$0.ageBandManager)));
                }
            }
        }, (OptionalConfigs) null, 4, (Object) null);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object logout(@NotNull Continuation<? super Unit> continuation) throws IdentityException {
        verifyInitialization("logout");
        OneID.logout$default(OneID.Companion.shared(), (OptionalConfigs) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    public final void setIdentityListener(@NotNull IdentityManager.IdentityListener identityListener) {
        Intrinsics.checkNotNullParameter(identityListener, "<set-?>");
        this.identityListener = identityListener;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final <T> Object suspendCoroutineWithTimeout(long j, @NotNull Function1<? super n<? super T>, Unit> function1, @NotNull Continuation<? super T> continuation) throws IdentityException {
        C01071 c01071;
        if (continuation instanceof C01071) {
            c01071 = (C01071) continuation;
            int i = c01071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01071.label = i - Integer.MIN_VALUE;
            } else {
                c01071 = new C01071(continuation);
            }
        } else {
            c01071 = new C01071(continuation);
        }
        Object obj = c01071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01071.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
            c01071.L$0 = SpillingKt.nullOutSpilledVariable(function1);
            c01071.J$0 = j;
            c01071.I$0 = 0;
            c01071.label = 1;
            Object objC = m3.c(j, anonymousClass2, c01071);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }
}
