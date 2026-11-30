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
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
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
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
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
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 K2\u00020\u0001:\u0002LKB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0013\u001a\u00020\u00122\u0014\b\u0004\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0082H¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\"\u0010\u001fJ\u0018\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b'\u0010\u001aJ\u0018\u0010(\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b(\u0010&J:\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010)2\u0006\u0010+\u001a\u00020*2\u001a\b\u0004\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,\u0012\u0004\u0012\u00020\u00100\u000eH\u0086H¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0016\u0010F\u001a\u0004\u0018\u00010C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Landroid/content/Context;", "context", "Lso/a;", "disneyLocale", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "newRelicLogger", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "<init>", "(Landroid/content/Context;Lso/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;Lcom/disney/wdpro/service/business/AgeBandManager;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$AtomicCancellableContinuation;", "", "block", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "suspendCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "identityListener", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRefresh", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "launchIdentityFlow", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "launchReauth", "T", "", "timeoutMillis", "Lkotlinx/coroutines/n;", "suspendCoroutineWithTimeout", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lso/a;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "getIdentityListener", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "setIdentityListener", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;)V", "Lrn0/a;", "initMutex", "Lrn0/a;", "initialized", "Z", "Lcom/disney/id/android/OneIDListener;", "oneIDv4Listener", "Lcom/disney/id/android/OneIDListener;", "isLoggedIn", "()Z", "", "getGuestSwid", "()Ljava/lang/String;", VirtualQueueConstants.GUEST_SWID_PARAM, "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "Companion", "AtomicCancellableContinuation", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,417:1\n359#1,7:429\n359#1,7:436\n374#1:443\n375#1,2:453\n374#1:457\n375#1,2:467\n374#1:471\n375#1,2:481\n116#2,11:418\n426#3,9:444\n435#3,2:455\n426#3,9:458\n435#3,2:469\n426#3,9:472\n435#3,2:483\n426#3,11:485\n*S KotlinDebug\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4\n*L\n174#1:429,7\n205#1:436,7\n236#1:443\n236#1:453,2\n276#1:457\n276#1:467,2\n322#1:471\n322#1:481,2\n141#1:418,11\n236#1:444,9\n236#1:455,2\n276#1:458,9\n276#1:469,2\n322#1:472,9\n322#1:483,2\n374#1:485,11\n*E\n"})
public final class IdentityClientV4 implements IdentityClient {
    private static final String ERROR_CODE_TIMEOUT = "ERROR_CODE_TIMEOUT";
    private static final long GET_GUEST_TIMEOUT = 3000;
    private static final long GET_TOKEN_TIMEOUT = 3000;
    private final AgeBandManager ageBandManager;
    private final Context context;
    private final so.a disneyLocale;
    public IdentityManager.IdentityListener identityListener;
    private final rn0.a initMutex;
    private boolean initialized;
    private final ProfileIdentityNewRelicLogger newRelicLogger;
    private OneIDListener oneIDv4Listener;
    private final ProfileEnvironment profileEnvironment;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$AtomicCancellableContinuation;", "", "Lkotlinx/coroutines/n;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "cont", "<init>", "(Lkotlinx/coroutines/n;)V", "event", "", "resume", "(Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;)V", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;", "exception", "resumeWithException", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityException;)V", "Lkotlinx/coroutines/n;", "getCont", "()Lkotlinx/coroutines/n;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "resumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class AtomicCancellableContinuation {
        private final n<IdentityEvent> cont;
        private final AtomicBoolean resumed;

        /* JADX WARN: Multi-variable type inference failed */
        public AtomicCancellableContinuation(n<? super IdentityEvent> nVar) {
            Intrinsics.checkNotNullParameter(nVar, "cont");
            this.cont = nVar;
            this.resumed = new AtomicBoolean(false);
            nVar.u(new Function1() { // from class: com.disney.wdpro.profile_ui.identity.v4.a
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

        public final n<IdentityEvent> getCont() {
            return this.cont;
        }

        public final void resume(IdentityEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.resumed.compareAndSet(false, true)) {
                this.cont.resumeWith(Result.constructor-impl(event));
            }
        }

        public final void resumeWithException(IdentityException exception) {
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
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0, 0}, l = {419}, m = "getGuest", n = {"this_$iv", "forceRefresh", "timeoutMillis$iv", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "Z$0", "J$0", "I$0"}, v = 1)
    static final class C00911 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00911(Continuation<? super C00911> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.getGuest(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0, 0}, l = {419}, m = "getToken", n = {"this_$iv", "serverUpdate", "timeoutMillis$iv", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "Z$0", "J$0", "I$0"}, v = 1)
    static final class C00921 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00921(Continuation<? super C00921> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.getToken(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0}, l = {423}, m = "initialize", n = {"identityListener", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C00931 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00931(Continuation<? super C00931> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.initialize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4", f = "IdentityClientV4.kt", i = {0, 0, 0}, l = {360}, m = "suspendCoroutineWithTimeout", n = {"block", "timeoutMillis", "$i$f$suspendCoroutineWithTimeout"}, s = {"L$0", "J$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$1\n*L\n1#1,417:1\n*E\n"})
    static final class C00941<T> extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV4.this.suspendCoroutineWithTimeout(0L, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$suspendCoroutineWithTimeout$2", f = "IdentityClientV4.kt", i = {0, 0}, l = {418}, m = "invokeSuspend", n = {"block$iv", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,417:1\n426#2,11:418\n*S KotlinDebug\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n*L\n361#1:418,11\n*E\n"})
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
            pVar.D();
            function1.invoke(pVar);
            Object objV = pVar.v();
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objV == coroutine_suspended ? coroutine_suspended : objV;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Function1<n<? super T>, Unit> function1 = this.$block;
            InlineMarker.mark(0);
            p pVar = new p(IntrinsicsKt.intercepted(this), 1);
            pVar.D();
            function1.invoke(pVar);
            Object objV = pVar.v();
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            InlineMarker.mark(1);
            return objV;
        }

        public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public IdentityClientV4(Context context, so.a aVar, ProfileEnvironment profileEnvironment, ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger, AgeBandManager ageBandManager) {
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
        pVar.D();
        function1.invoke(new AtomicCancellableContinuation(pVar));
        Unit unit = Unit.INSTANCE;
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return objV;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public Object getGuest(boolean z, Continuation<? super IdentityGuest> continuation) throws IdentityException {
        C00911 c00911;
        if (continuation instanceof C00911) {
            c00911 = (C00911) continuation;
            int i = c00911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00911.label = i - Integer.MIN_VALUE;
            } else {
                c00911 = new C00911(continuation);
            }
        } else {
            c00911 = new C00911(continuation);
        }
        Object obj = c00911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00911.label;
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
            c00911.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c00911.Z$0 = z;
            c00911.J$0 = 3000L;
            c00911.I$0 = 0;
            c00911.label = 1;
            Object objC = m3.c(3000L, identityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1, c00911);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public String getGuestSwid() {
        if (isLoggedIn()) {
            return OneID.Companion.shared().getSWID();
        }
        return null;
    }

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
    public Object getToken(boolean z, Continuation<? super IdentityToken> continuation) throws IdentityException {
        C00921 c00921;
        if (continuation instanceof C00921) {
            c00921 = (C00921) continuation;
            int i = c00921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00921.label = i - Integer.MIN_VALUE;
            } else {
                c00921 = new C00921(continuation);
            }
        } else {
            c00921 = new C00921(continuation);
        }
        Object obj = c00921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00921.label;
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
            c00921.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c00921.Z$0 = z;
            c00921.J$0 = 3000L;
            c00921.I$0 = 0;
            c00921.label = 1;
            Object objC = m3.c(3000L, identityClientV4$getToken$$inlined$suspendCoroutineWithTimeout$1, c00921);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public TrustLevel getTrustLevel() {
        TrustLevel trustLevel;
        if (!isLoggedIn()) {
            trustLevel = TrustLevel.Anonymous;
        } else if (OneID.Companion.shared().isLowTrust()) {
            try {
                trustLevel = (TrustLevel) i.f((CoroutineContext) null, new IdentityClientV4$trustLevel$1(this, null), 1, (Object) null);
            } catch (Exception unused) {
                trustLevel = TrustLevel.Anonymous;
            }
        } else {
            trustLevel = TrustLevel.High;
        }
        Objects.toString(trustLevel);
        return trustLevel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public Object initialize(IdentityManager.IdentityListener identityListener, Continuation<? super Unit> continuation) {
        C00931 c00931;
        rn0.a aVar;
        IdentityManager.IdentityListener identityListener2;
        if (continuation instanceof C00931) {
            c00931 = (C00931) continuation;
            int i = c00931.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00931.label = i - Integer.MIN_VALUE;
            } else {
                c00931 = new C00931(continuation);
            }
        } else {
            c00931 = new C00931(continuation);
        }
        Object obj = c00931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00931.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StringsKt.trimMargin$default("IdentityClientV4 initialize - Identity (OneId v4) initializing...\n            |    Environment: " + this.profileEnvironment.getOneIdEnv() + "\n            |    ClientId: " + this.profileEnvironment.getOneIdClientId() + "\n        ", (String) null, 1, (Object) null);
            if (this.initialized) {
                return Unit.INSTANCE;
            }
            rn0.a aVar2 = this.initMutex;
            c00931.L$0 = identityListener;
            c00931.L$1 = aVar2;
            c00931.I$0 = 0;
            c00931.label = 1;
            if (aVar2.i((Object) null, c00931) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            identityListener2 = identityListener;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (rn0.a) c00931.L$1;
            identityListener2 = (IdentityManager.IdentityListener) c00931.L$0;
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
            aVar.k((Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            aVar.k((Object) null);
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
    public Object launchIdentityFlow(NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
        Objects.toString(eventData);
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
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public Object launchProfile(Continuation<? super IdentityEvent> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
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
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public Object launchReauth(NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) {
        p pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        final AtomicCancellableContinuation atomicCancellableContinuation = new AtomicCancellableContinuation(pVar);
        Objects.toString(eventData);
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
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    public Object logout(Continuation<? super Unit> continuation) {
        OneID.logout$default(OneID.Companion.shared(), (OptionalConfigs) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    public final void setIdentityListener(IdentityManager.IdentityListener identityListener) {
        Intrinsics.checkNotNullParameter(identityListener, "<set-?>");
        this.identityListener = identityListener;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object suspendCoroutineWithTimeout(long j, Function1<? super n<? super T>, Unit> function1, Continuation<? super T> continuation) throws IdentityException {
        C00941 c00941;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            int i = c00941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00941.label = i - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object obj = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00941.label;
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
            c00941.L$0 = SpillingKt.nullOutSpilledVariable(function1);
            c00941.J$0 = j;
            c00941.I$0 = 0;
            c00941.label = 1;
            Object objC = m3.c(j, anonymousClass2, c00941);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        } catch (k3 e) {
            throw new IdentityException(ERROR_CODE_TIMEOUT, null, e, 2, null);
        }
    }
}
