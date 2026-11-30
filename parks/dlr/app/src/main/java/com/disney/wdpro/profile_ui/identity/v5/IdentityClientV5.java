package com.disney.wdpro.profile_ui.identity.v5;

import android.content.Context;
import com.disney.id.android.APIResult;
import com.disney.id.android.Identity;
import com.disney.id.android.NotInitialized;
import com.disney.id.android.SessionProvider;
import com.disney.id.android.core.configuration.Environment;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.configuration.PlatformExperience;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.model.GuestResult;
import com.disney.id.android.uxproxy.UXProxy;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.events.CloseEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityFlowEvent;
import com.disney.wdpro.profile_ui.identity.events.ReauthEvent;
import com.disney.wdpro.profile_ui.identity.events.UpdateProfileEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.identity.v5.mappers.V5MappersKt;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import gn0.g;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b!\u0010\"J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b&\u0010'J\u0018\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020#H\u0096@¢\u0006\u0004\b*\u0010'J\u0018\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0096@¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020-H\u0096@¢\u0006\u0004\b0\u0010\"J\u0018\u00101\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0096@¢\u0006\u0004\b1\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010L\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/v5/IdentityClientV5;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "newRelicLogger", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;Lcom/disney/wdpro/service/business/AgeBandManager;Lkotlinx/coroutines/l0;)V", "Lcom/disney/id/android/core/state/IdentityState;", "identityState", "", "onIdentityState", "(Lcom/disney/id/android/core/state/IdentityState;)V", "Lcom/disney/id/android/core/state/IdentityEvent;", "identityEvent", "onIdentityEvent", "(Lcom/disney/id/android/core/state/IdentityEvent;)V", "", "method", "verifyInitialization", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "identityListener", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRefresh", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "launchIdentityFlow", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "launchReauth", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "getIdentityListener", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "setIdentityListener", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;)V", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "Lgn0/a;", "initMutex", "Lgn0/a;", "initialized", "Z", "Lkotlinx/coroutines/f2;", "stateObserver", "Lkotlinx/coroutines/f2;", "isLoggedIn", "()Z", "getGuestSwid", "()Ljava/lang/String;", "guestSwid", "Lcom/disney/wdpro/httpclient/authentication/model/g;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/g;", "trustLevel", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentityClientV5.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV5.kt\ncom/disney/wdpro/profile_ui/identity/v5/IdentityClientV5\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,361:1\n116#2,11:362\n*S KotlinDebug\n*F\n+ 1 IdentityClientV5.kt\ncom/disney/wdpro/profile_ui/identity/v5/IdentityClientV5\n*L\n125#1:362,11\n*E\n"})
public final class IdentityClientV5 implements IdentityClient {

    @NotNull
    private final AgeBandManager ageBandManager;

    @NotNull
    private final Context context;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final a disneyLocale;
    public IdentityManager.IdentityListener identityListener;

    @NotNull
    private final gn0.a initMutex;
    private boolean initialized;

    @NotNull
    private final ProfileIdentityNewRelicLogger newRelicLogger;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @Nullable
    private f2 stateObserver;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[IdentitySDKErrorCode.values().length];
            try {
                iArr[IdentitySDKErrorCode.USER_CANCELLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IdentityState.values().length];
            try {
                iArr2[IdentityState.INITIALIZING.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[IdentityState.NOT_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[IdentityState.PERMANENT_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IdentityState.READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IdentityState.DEGRADED.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[IdentityEvent.values().length];
            try {
                iArr3[IdentityEvent.ON_LOGOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 0}, l = {168}, m = "getGuest", n = {"forceRefresh", "startTime"}, s = {"Z$0", "J$0"}, v = 1)
    static final class C01081 extends ContinuationImpl {
        long J$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01081(Continuation<? super C01081> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.getGuest(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$getToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 0}, l = {188}, m = "getToken", n = {"serverUpdate", "startTime"}, s = {"Z$0", "J$0"}, v = 1)
    static final class C01091 extends ContinuationImpl {
        long J$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01091(Continuation<? super C01091> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.getToken(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {367, 145}, m = "initialize", n = {"identityListener", "$this$withLock_u24default$iv", "$i$f$withLock", "identityListener", "$this$withLock_u24default$iv", "config", "$i$f$withLock", "$i$a$-withLock$default-IdentityClientV5$initialize$2"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class C01101 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01101(Continuation<? super C01101> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.initialize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 0}, l = {210}, m = "launchIdentityFlow", n = {"eventData", "startTime"}, s = {"L$0", "J$0"}, v = 1)
    static final class C01111 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01111(Continuation<? super C01111> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.launchIdentityFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {242, 248, 255}, m = "launchProfile", n = {"startTime", "result", "it", "startTime", "$i$a$-let-IdentityClientV5$launchProfile$2", "result", "$this$launchProfile_u24lambda_u241", "startTime", "$i$a$-run-IdentityClientV5$launchProfile$3"}, s = {"J$0", "L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "J$0", "I$0"}, v = 1)
    static final class C01121 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01121(Continuation<? super C01121> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.launchProfile(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5", f = "IdentityClientV5.kt", i = {0, 0}, l = {278}, m = "launchReauth", n = {"eventData", "startTime"}, s = {"L$0", "J$0"}, v = 1)
    static final class C01131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01131(Continuation<? super C01131> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityClientV5.this.launchReauth(null, this);
        }
    }

    public IdentityClientV5(@NotNull Context context, @NotNull a aVar, @NotNull ProfileEnvironment profileEnvironment, @NotNull ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger, @NotNull AgeBandManager ageBandManager, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(profileIdentityNewRelicLogger, "newRelicLogger");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.context = context;
        this.disneyLocale = aVar;
        this.profileEnvironment = profileEnvironment;
        this.newRelicLogger = profileIdentityNewRelicLogger;
        this.ageBandManager = ageBandManager;
        this.coroutineDispatcher = l0Var;
        this.coroutineScope = q0.a(b3.b((f2) null, 1, (Object) null).plus(l0Var));
        this.initMutex = g.b(false, 1, (Object) null);
        profileIdentityNewRelicLogger.setIdentityVersion(IdentityClient.IdentityVersion.V5);
        profileIdentityNewRelicLogger.setNewRelicLoggerDataProvider(new NewRelicLogger.NewRelicLoggerDataProvider() { // from class: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5.1
            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public String getSwid() {
                return IdentityClientV5.this.getGuestSwid();
            }

            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public boolean isGuestLoggedIn() {
                return IdentityClientV5.this.isLoggedIn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onIdentityEvent(IdentityEvent identityEvent) throws NoWhenBranchMatchedException {
        Objects.toString(identityEvent);
        if (WhenMappings.$EnumSwitchMapping$2[identityEvent.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        getIdentityListener().onLogout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onIdentityState(IdentityState identityState) throws NoWhenBranchMatchedException {
        Objects.toString(identityState);
        int i = WhenMappings.$EnumSwitchMapping$1[identityState.ordinal()];
        if (i == 1 || i == 2) {
            return;
        }
        if (i == 3) {
            getIdentityListener().onInitialized(false);
            return;
        }
        if (i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        this.initialized = true;
        identityState.toString();
        Identity.Companion companion = Identity.Companion;
        companion.shared().setDefaultOptions(IdentityOptions.IdentityOptionsBuilder.displayOptions$default(new IdentityOptions.IdentityOptionsBuilder(), Boolean.FALSE, (Boolean) null, (PlatformExperience) null, 6, (Object) null).build());
        getIdentityListener().onInitialized(true);
        try {
            Identity identityShared = companion.shared();
            f2 f2Var = this.stateObserver;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.stateObserver = i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new IdentityClientV5$onIdentityState$1$1(identityShared, this, null), 3, (Object) null);
            Unit unit = Unit.INSTANCE;
        } catch (NotInitialized e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("IdentityClientV5 onIdentityState -> Initialization Failed ");
            sb.append(message);
        }
    }

    private final void verifyInitialization(String method) throws IdentityException {
        if (this.initialized) {
            return;
        }
        IdentityException identityException = new IdentityException("IDENTITY_CLIENT_NOT_INITIALIZED", "IdentityClientV5 " + method + " -> called before Identity v5 successful initialization", null, 4, null);
        identityException.getMessage();
        throw identityException;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object getGuest(boolean z, @NotNull Continuation<? super IdentityGuest> continuation) throws IdentityException {
        C01081 c01081;
        long j;
        if (continuation instanceof C01081) {
            c01081 = (C01081) continuation;
            int i = c01081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01081.label = i - Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(continuation);
            }
        } else {
            c01081 = new C01081(continuation);
        }
        C01081 c01082 = c01081;
        Object guest$default = c01082.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01082.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(guest$default);
            verifyInitialization("getGuest");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Identity identityShared = Identity.Companion.shared();
            c01082.Z$0 = z;
            c01082.J$0 = jCurrentTimeMillis;
            c01082.label = 1;
            guest$default = Identity.getGuest$default(identityShared, z, (IdentityOptions) null, c01082, 2, (Object) null);
            if (guest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c01082.J$0;
            ResultKt.throwOnFailure(guest$default);
        }
        APIResult aPIResult = (APIResult) guest$default;
        Guest guest = (Guest) aPIResult.getValue();
        if (guest != null) {
            guest.toString();
            IdentityGuest identityGuest = V5MappersKt.toIdentityGuest(guest, this.ageBandManager);
            if (identityGuest != null) {
                return identityGuest;
            }
        }
        IdentitySDKError error = aPIResult.getError();
        Intrinsics.checkNotNull(error);
        IdentityException identityException = V5MappersKt.toIdentityException(error);
        identityException.getMessage();
        this.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.GetGuestFailure, identityException, j);
        throw identityException;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public String getGuestSwid() {
        if (isLoggedIn()) {
            return Identity.Companion.shared().getSWID();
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object getToken(boolean z, @NotNull Continuation<? super IdentityToken> continuation) throws IdentityException {
        C01091 c01091;
        long j;
        if (continuation instanceof C01091) {
            c01091 = (C01091) continuation;
            int i = c01091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01091.label = i - Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(continuation);
            }
        } else {
            c01091 = new C01091(continuation);
        }
        C01091 c01092 = c01091;
        Object token$default = c01092.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01092.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(token$default);
            verifyInitialization("getToken");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Identity identityShared = Identity.Companion.shared();
            c01092.Z$0 = z;
            c01092.J$0 = jCurrentTimeMillis;
            c01092.label = 1;
            token$default = Identity.getToken$default(identityShared, (IdentityOptions) null, z, c01092, 1, (Object) null);
            if (token$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c01092.J$0;
            ResultKt.throwOnFailure(token$default);
        }
        APIResult aPIResult = (APIResult) token$default;
        Token token = (Token) aPIResult.getValue();
        if (token != null) {
            token.toString();
            IdentityToken identityToken = V5MappersKt.toIdentityToken(token);
            if (identityToken != null) {
                return identityToken;
            }
        }
        IdentitySDKError error = aPIResult.getError();
        Intrinsics.checkNotNull(error);
        IdentityException identityException = V5MappersKt.toIdentityException(error);
        identityException.getMessage();
        this.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.GetTokenFailure, identityException, j);
        throw identityException;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @NotNull
    public com.disney.wdpro.httpclient.authentication.model.g getTrustLevel() {
        com.disney.wdpro.httpclient.authentication.model.g gVar;
        if (isLoggedIn()) {
            try {
                gVar = (com.disney.wdpro.httpclient.authentication.model.g) i.f((CoroutineContext) null, new IdentityClientV5$trustLevel$1(this, null), 1, (Object) null);
            } catch (Exception unused) {
                gVar = com.disney.wdpro.httpclient.authentication.model.g.Anonymous;
            }
        } else {
            gVar = com.disney.wdpro.httpclient.authentication.model.g.Anonymous;
        }
        Objects.toString(gVar);
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object initialize(@NotNull IdentityManager.IdentityListener identityListener, @NotNull Continuation<? super Unit> continuation) {
        C01101 c01101;
        gn0.a aVar;
        IdentityManager.IdentityListener identityListener2;
        int i;
        IdentityManager.IdentityListener identityListener3;
        gn0.a aVar2;
        if (continuation instanceof C01101) {
            c01101 = (C01101) continuation;
            int i2 = c01101.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01101.label = i2 - Integer.MIN_VALUE;
            } else {
                c01101 = new C01101(continuation);
            }
        } else {
            c01101 = new C01101(continuation);
        }
        C01101 c01102 = c01101;
        Object obj = c01102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c01102.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                StringsKt.trimMargin$default("IdentityClientV5 initialize -> Identity (OneId v5) initializing...\n            |    Environment: " + this.profileEnvironment.getOneIdEnv() + "\n            |    ClientId: " + this.profileEnvironment.getOneIdClientId() + "\n        ", (String) null, 1, (Object) null);
                if (this.initialized) {
                    return Unit.INSTANCE;
                }
                gn0.a aVar3 = this.initMutex;
                c01102.L$0 = identityListener;
                c01102.L$1 = aVar3;
                c01102.I$0 = 0;
                c01102.label = 1;
                if (aVar3.q((Object) null, c01102) != coroutine_suspended) {
                    aVar = aVar3;
                    identityListener2 = identityListener;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (gn0.a) c01102.L$1;
                identityListener3 = (IdentityManager.IdentityListener) c01102.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    aVar = aVar2;
                } catch (Throwable unused) {
                    aVar = aVar2;
                    identityListener3.onInitialized(false);
                }
                Unit unit = Unit.INSTANCE;
                aVar.u((Object) null);
                return Unit.INSTANCE;
            }
            i = c01102.I$0;
            gn0.a aVar4 = (gn0.a) c01102.L$1;
            IdentityManager.IdentityListener identityListener4 = (IdentityManager.IdentityListener) c01102.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar4;
            identityListener2 = identityListener4;
            if (!this.initialized) {
                Identity.Companion companion = Identity.Companion;
                IdentityClient.Companion companion2 = IdentityClient.INSTANCE;
                companion.setLogLevel(companion2.isDebugEnabled() ? LogLevel.TRACE : LogLevel.ERROR);
                setIdentityListener(identityListener2);
                Environment.PROD prod = Intrinsics.areEqual(this.profileEnvironment.getOneIdEnv(), "PROD") ? Environment.PROD.INSTANCE : Environment.QA.INSTANCE;
                String oneIdClientId = this.profileEnvironment.getOneIdClientId();
                Intrinsics.checkNotNull(oneIdClientId);
                IdentityConfig identityConfig = new IdentityConfig(prod, oneIdClientId, companion2.getLocale(this.disneyLocale), (Map) null, 8, (DefaultConstructorMarker) null);
                try {
                    i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new IdentityClientV5$initialize$2$1(this, null), 3, (Object) null);
                    Context context = this.context;
                    p0 p0Var = this.coroutineScope;
                    c01102.L$0 = identityListener2;
                    c01102.L$1 = aVar;
                    c01102.L$2 = SpillingKt.nullOutSpilledVariable(identityConfig);
                    c01102.I$0 = i;
                    c01102.I$1 = 0;
                    c01102.label = 2;
                    if (Identity.Companion.initialize$default(companion, context, identityConfig, p0Var, (SessionProvider) null, c01102, 8, (Object) null) != coroutine_suspended) {
                        aVar2 = aVar;
                        aVar = aVar2;
                    }
                    return coroutine_suspended;
                } catch (Throwable unused2) {
                    identityListener3 = identityListener2;
                    identityListener3.onInitialized(false);
                }
            }
            Unit unit2 = Unit.INSTANCE;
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
            return Identity.Companion.shared().isLoggedIn();
        }
        new Throwable();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object launchIdentityFlow(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super com.disney.wdpro.profile_ui.identity.events.IdentityEvent> continuation) throws IdentityException {
        C01111 c01111;
        long j;
        if (continuation instanceof C01111) {
            c01111 = (C01111) continuation;
            int i = c01111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01111.label = i - Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuation);
            }
        } else {
            c01111 = new C01111(continuation);
        }
        C01111 c01112 = c01111;
        Object objLaunchIdentityFlow$default = c01112.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01112.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchIdentityFlow$default);
            Objects.toString(eventData);
            verifyInitialization("launchIdentityFlow");
            NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LaunchIdentityFlow, null, 2, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Identity identityShared = Identity.Companion.shared();
            Context context = this.context;
            c01112.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c01112.J$0 = jCurrentTimeMillis;
            c01112.label = 1;
            objLaunchIdentityFlow$default = Identity.launchIdentityFlow$default(identityShared, context, (IdentityOptions) null, (UXProxy) null, c01112, 6, (Object) null);
            if (objLaunchIdentityFlow$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c01112.J$0;
            ResultKt.throwOnFailure(objLaunchIdentityFlow$default);
        }
        APIResult aPIResult = (APIResult) objLaunchIdentityFlow$default;
        GuestResult guestResult = (GuestResult) aPIResult.getValue();
        if (guestResult != null) {
            guestResult.toString();
            this.newRelicLogger.logDebugEvent(guestResult.getAccountCreated() ? NewRelicLogger.EventName.RegistrationSuccess : NewRelicLogger.EventName.LoginSuccess, j);
            return new IdentityFlowEvent(guestResult.getAccountCreated(), V5MappersKt.toIdentityGuest(guestResult.getGuest(), this.ageBandManager));
        }
        IdentitySDKError error = aPIResult.getError();
        Intrinsics.checkNotNull(error);
        if (WhenMappings.$EnumSwitchMapping$0[error.getCode().ordinal()] == 1) {
            return new CloseEvent();
        }
        IdentitySDKError error2 = aPIResult.getError();
        Intrinsics.checkNotNull(error2);
        IdentityException identityException = V5MappersKt.toIdentityException(error2);
        identityException.getMessage();
        this.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.IdentityFlowFailure, identityException, j);
        throw identityException;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b5, code lost:
    
        if (r14 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0108, code lost:
    
        if (r14 == r0) goto L34;
     */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object launchProfile(@NotNull Continuation<? super com.disney.wdpro.profile_ui.identity.events.IdentityEvent> continuation) throws IdentityException {
        C01121 c01121;
        long j;
        if (continuation instanceof C01121) {
            c01121 = (C01121) continuation;
            int i = c01121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01121.label = i - Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuation);
            }
        } else {
            c01121 = new C01121(continuation);
        }
        C01121 c01122 = c01121;
        Object objLaunchProfile$default = c01122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01122.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchProfile$default);
            verifyInitialization("launchProfile");
            NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LaunchUpdateProfile, null, 2, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Identity identityShared = Identity.Companion.shared();
            Context context = this.context;
            c01122.J$0 = jCurrentTimeMillis;
            c01122.label = 1;
            objLaunchProfile$default = Identity.launchProfile$default(identityShared, context, (IdentityOptions) null, (UXProxy) null, c01122, 6, (Object) null);
            if (objLaunchProfile$default != coroutine_suspended) {
                c01122 = c01122;
                j = jCurrentTimeMillis;
            }
            c01122 = c01122;
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objLaunchProfile$default);
                APIResult aPIResult = (APIResult) objLaunchProfile$default;
                Objects.toString(aPIResult.getValue());
                Object value = aPIResult.getValue();
                Intrinsics.checkNotNull(value);
                return new UpdateProfileEvent(V5MappersKt.toIdentityGuest((Guest) value, this.ageBandManager));
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (IdentityClientV5) c01122.L$1;
            ResultKt.throwOnFailure(objLaunchProfile$default);
            Guest guest = (Guest) ((APIResult) objLaunchProfile$default).getValue();
            if (guest == null) {
                return new CloseEvent();
            }
            guest.toString();
            return new UpdateProfileEvent(V5MappersKt.toIdentityGuest(guest, this.ageBandManager));
        }
        j = c01122.J$0;
        ResultKt.throwOnFailure(objLaunchProfile$default);
        APIResult aPIResult2 = (APIResult) objLaunchProfile$default;
        GuestResult guestResult = (GuestResult) aPIResult2.getValue();
        if (guestResult != null) {
            guestResult.toString();
            this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.UpdateProfileSuccess, j);
            Identity identityShared2 = Identity.Companion.shared();
            c01122.L$0 = aPIResult2;
            c01122.L$1 = SpillingKt.nullOutSpilledVariable(guestResult);
            c01122.J$0 = j;
            c01122.I$0 = 0;
            c01122.label = 2;
            objLaunchProfile$default = Identity.getGuest$default(identityShared2, true, (IdentityOptions) null, c01122, 2, (Object) null);
        } else {
            IdentitySDKError error = aPIResult2.getError();
            Intrinsics.checkNotNull(error);
            if (WhenMappings.$EnumSwitchMapping$0[error.getCode().ordinal()] != 1) {
                IdentitySDKError error2 = aPIResult2.getError();
                Intrinsics.checkNotNull(error2);
                IdentityException identityException = V5MappersKt.toIdentityException(error2);
                identityException.getMessage();
                this.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.UpdateProfileFailure, identityException, j);
                throw identityException;
            }
            Identity identityShared3 = Identity.Companion.shared();
            c01122.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult2);
            c01122.L$1 = this;
            c01122.J$0 = j;
            c01122.I$0 = 0;
            c01122.label = 3;
            objLaunchProfile$default = Identity.getGuest$default(identityShared3, true, (IdentityOptions) null, c01122, 2, (Object) null);
        }
        c01122 = c01122;
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object launchReauth(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super com.disney.wdpro.profile_ui.identity.events.IdentityEvent> continuation) throws IdentityException {
        C01131 c01131;
        long j;
        if (continuation instanceof C01131) {
            c01131 = (C01131) continuation;
            int i = c01131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01131.label = i - Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuation);
            }
        } else {
            c01131 = new C01131(continuation);
        }
        C01131 c01132 = c01131;
        Object objLaunchReauth$default = c01132.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01132.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLaunchReauth$default);
            Objects.toString(eventData);
            verifyInitialization("launchReauth");
            this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LaunchReauth, eventData);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Identity identityShared = Identity.Companion.shared();
            Context context = this.context;
            c01132.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c01132.J$0 = jCurrentTimeMillis;
            c01132.label = 1;
            objLaunchReauth$default = Identity.launchReauth$default(identityShared, context, (IdentityOptions) null, c01132, 2, (Object) null);
            if (objLaunchReauth$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c01132.J$0;
            ResultKt.throwOnFailure(objLaunchReauth$default);
        }
        APIResult aPIResult = (APIResult) objLaunchReauth$default;
        GuestResult guestResult = (GuestResult) aPIResult.getValue();
        if (guestResult != null) {
            guestResult.toString();
            this.newRelicLogger.logInfoEvent(NewRelicLogger.EventName.ReauthSuccess, j);
            return new ReauthEvent(V5MappersKt.toIdentityGuest(guestResult.getGuest(), this.ageBandManager));
        }
        IdentitySDKError error = aPIResult.getError();
        Intrinsics.checkNotNull(error);
        if (WhenMappings.$EnumSwitchMapping$0[error.getCode().ordinal()] == 1) {
            return new CloseEvent();
        }
        IdentitySDKError error2 = aPIResult.getError();
        Intrinsics.checkNotNull(error2);
        IdentityException identityException = V5MappersKt.toIdentityException(error2);
        identityException.getMessage();
        this.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.ReauthFailure, identityException, j);
        throw identityException;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityClient
    @Nullable
    public Object logout(@NotNull Continuation<? super Unit> continuation) throws IdentityException {
        verifyInitialization("logout");
        Object objLogout$default = Identity.logout$default(Identity.Companion.shared(), (IdentityOptions) null, continuation, 1, (Object) null);
        return objLogout$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLogout$default : Unit.INSTANCE;
    }

    public final void setIdentityListener(@NotNull IdentityManager.IdentityListener identityListener) {
        Intrinsics.checkNotNullParameter(identityListener, "<set-?>");
        this.identityListener = identityListener;
    }
}
