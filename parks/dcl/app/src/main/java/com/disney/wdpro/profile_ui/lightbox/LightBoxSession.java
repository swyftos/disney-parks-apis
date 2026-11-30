package com.disney.wdpro.profile_ui.lightbox;

import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OneIDListener;
import com.disney.id.android.Token;
import com.disney.id.android.UpdateProfileCallbackData;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Cancellable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LightBoxSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "This class is being internalized. Use LightBoxSessionManager instead", replaceWith = @ReplaceWith(expression = "LightBoxSessionManager", imports = {}))
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001NB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\n2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001dH\u0000¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010)\u001a\u00020&H\u0000¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b*\u0010\u0018J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0000¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u000209078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010J¨\u0006O"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "newRelicLogger", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;)V", "Lio/reactivex/Maybe;", "Lcom/disney/id/android/Token;", "getTokenData", "()Lio/reactivex/Maybe;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession$LightBoxOneIdListener;", "lightBoxOneIdListener", "initializeOneId$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession$LightBoxOneIdListener;)Ljava/lang/Object;", "initializeOneId", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lio/reactivex/Observable;", "Lcom/disney/wdpro/profile_ui/lightbox/BaseEvent;", "startLogin$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)Lio/reactivex/Observable;", "startLogin", "getToken$profile_ui_release", "()Lcom/disney/id/android/Token;", "getToken", "", "fullPayload", "forceRefresh", "Lcom/disney/id/android/Guest;", "getGuest$profile_ui_release", "(ZZ)Lio/reactivex/Maybe;", "getGuest", "startReauth$profile_ui_release", "startReauth", "", "startLogout$profile_ui_release", "()V", "startLogout", "startRegistration$profile_ui_release", "startRegistration", "startProfile$profile_ui_release", "()Lio/reactivex/Observable;", "startProfile", "Landroid/content/Context;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "Lkotlinx/coroutines/sync/Mutex;", "initMutex", "Lkotlinx/coroutines/sync/Mutex;", "oneIdInitialized", "Z", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/profile_ui/lightbox/GuestCallbacks;", "callbackHolder", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicInteger;", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lcom/disney/id/android/OneID;", "oneId$delegate", "Lkotlin/Lazy;", "getOneId", "()Lcom/disney/id/android/OneID;", "oneId", "", "getSwid$profile_ui_release", "()Ljava/lang/String;", "swid", "isLoggedIn$profile_ui_release", "()Z", "isLoggedIn", "isLowTrust$profile_ui_release", AnalyticsConstants.LOW_TRUST_NAME, "LightBoxOneIdListener", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LightBoxSession {
    private final ConcurrentHashMap<Integer, GuestCallbacks> callbackHolder;
    private final Context context;
    private final AtomicInteger counter;
    private final Mutex initMutex;
    private final NewRelicLogger newRelicLogger;

    /* JADX INFO: renamed from: oneId$delegate, reason: from kotlin metadata */
    private final Lazy oneId;
    private boolean oneIdInitialized;
    private final ProfileEnvironment profileEnvironment;

    /* JADX INFO: compiled from: LightBoxSession.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession$LightBoxOneIdListener;", "Lcom/disney/id/android/OneIDListener;", "onInitialized", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface LightBoxOneIdListener extends OneIDListener {
        void onInitialized();
    }

    public LightBoxSession(Context context, ProfileEnvironment profileEnvironment, NewRelicLogger newRelicLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(newRelicLogger, "newRelicLogger");
        this.context = context;
        this.profileEnvironment = profileEnvironment;
        this.newRelicLogger = newRelicLogger;
        this.initMutex = MutexKt.Mutex$default(false, 1, null);
        this.callbackHolder = new ConcurrentHashMap<>();
        this.counter = new AtomicInteger(0);
        newRelicLogger.setNewRelicLoggerDataProvider(new NewRelicLogger.NewRelicLoggerDataProvider() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession.1
            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public String getSwid() {
                if (LightBoxSession.this.isLoggedIn$profile_ui_release()) {
                    return LightBoxSession.this.getSwid$profile_ui_release();
                }
                return null;
            }

            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public boolean isGuestLoggedIn() {
                return LightBoxSession.this.isLoggedIn$profile_ui_release();
            }
        });
        this.oneId = LazyKt.lazy(new Function0<OneID>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$oneId$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final OneID invoke() {
                if (this.this$0.oneIdInitialized) {
                    DLog.d("Retrieving shared OneId on first access...", new Object[0]);
                    return OneID.INSTANCE.shared();
                }
                DLog.d("Initializing shared OneId on first access...", new Object[0]);
                this.this$0.initializeOneId$profile_ui_release(new LightBoxSession.LightBoxOneIdListener() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$oneId$2.1
                    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxSession.LightBoxOneIdListener
                    public void onInitialized() {
                        DLog.d("LightBoxSession onInitialized() called...", new Object[0]);
                    }

                    @Override // com.disney.id.android.OneIDListener
                    public void onLogout() {
                        DLog.d("LightBoxSession onLogout() called...", new Object[0]);
                    }

                    @Override // com.disney.id.android.OneIDListener
                    public void onTokenRefreshSuccess() {
                        DLog.d("LightBoxSession onTokenRefreshSuccess() called...", new Object[0]);
                    }

                    @Override // com.disney.id.android.OneIDListener
                    public void onTokenRefreshFailure() {
                        DLog.d("LightBoxSession onTokenRefreshFailure() called...", new Object[0]);
                    }
                });
                return OneID.INSTANCE.shared();
            }
        });
    }

    public final String getSwid$profile_ui_release() {
        return getOneId().getSWID();
    }

    public final boolean isLoggedIn$profile_ui_release() {
        return getOneId().isLoggedIn();
    }

    public final boolean isLowTrust$profile_ui_release() {
        return getOneId().isLowTrust();
    }

    private final OneID getOneId() {
        return (OneID) this.oneId.getValue();
    }

    public final Object initializeOneId$profile_ui_release(LightBoxOneIdListener lightBoxOneIdListener) {
        Intrinsics.checkNotNullParameter(lightBoxOneIdListener, "lightBoxOneIdListener");
        return BuildersKt__BuildersKt.runBlocking$default(null, new LightBoxSession$initializeOneId$1(this, lightBoxOneIdListener, null), 1, null);
    }

    public final Observable<BaseEvent> startLogin$profile_ui_release(NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LaunchLogin, eventData);
        getSwid$profile_ui_release();
        Observable<BaseEvent> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda6
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                LightBoxSession.startLogin$lambda$2(this.f$0, observableEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create { emitter: Observ…guestCallbacks)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLogin$lambda$2(final LightBoxSession this$0, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final GuestCallbacks guestCallbacks = new GuestCallbacks();
        guestCallbacks.setOnSuccessCallback(new Function1<GuestCallbackData, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startLogin$1$guestCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GuestCallbackData guestCallbackData) {
                invoke2(guestCallbackData);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GuestCallbackData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.LoginSuccess, null, 2, null);
                ObservableEmitter<BaseEvent> observableEmitter = emitter;
                boolean zAreEqual = Intrinsics.areEqual(it.getAccountCreated(), Boolean.TRUE);
                Guest guest = it.getGuest();
                Intrinsics.checkNotNull(guest);
                observableEmitter.onNext(new LoginEvent(zAreEqual, guest));
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnCloseCallback(new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startLogin$1$guestCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.LoginClosed, null, 2, null);
                emitter.onNext(new CloseEvent());
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnErrorCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startLogin$1$guestCallbacks$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.LoginFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(it);
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda10
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.startLogin$lambda$2$lambda$1(guestCallbacks);
            }
        });
        OneID.launchLogin$default(this$0.getOneId(), this$0.context, guestCallbacks, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLogin$lambda$2$lambda$1(GuestCallbacks guestCallbacks) {
        Intrinsics.checkNotNullParameter(guestCallbacks, "$guestCallbacks");
        guestCallbacks.setOnSuccessCallback(null);
        guestCallbacks.setOnCloseCallback(null);
        guestCallbacks.setOnErrorCallback(null);
    }

    public final Token getToken$profile_ui_release() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new NetworkOnMainThreadException();
        }
        try {
            return getTokenData().blockingGet();
        } catch (OneIDError e) {
            DLog.e(e, "LightBoxSession getToken onError(" + e.getLocalizedMessage() + ")", new Object[0]);
            return null;
        }
    }

    private final Maybe<Token> getTokenData() {
        Maybe<Token> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda0
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                LightBoxSession.getTokenData$lambda$5(this.f$0, maybeEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create { emitter: MaybeE…tokenCallbacks)\n        }");
        return maybeCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTokenData$lambda$5(final LightBoxSession this$0, final MaybeEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final TokenCallbacks tokenCallbacks = new TokenCallbacks();
        tokenCallbacks.setOnSuccessCallback(new Function1<Token, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$getTokenData$1$tokenCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Token token) {
                invoke2(token);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Token it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.GetTokenSuccess, null, 2, null);
                emitter.onSuccess(it);
            }
        });
        tokenCallbacks.setOnFailureCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$getTokenData$1$tokenCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.GetTokenFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(it);
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.getTokenData$lambda$5$lambda$4(tokenCallbacks);
            }
        });
        OneID.getToken$default(this$0.getOneId(), tokenCallbacks, null, false, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTokenData$lambda$5$lambda$4(TokenCallbacks tokenCallbacks) {
        Intrinsics.checkNotNullParameter(tokenCallbacks, "$tokenCallbacks");
        tokenCallbacks.setOnSuccessCallback(null);
        tokenCallbacks.setOnFailureCallback(null);
    }

    public static /* synthetic */ Maybe getGuest$profile_ui_release$default(LightBoxSession lightBoxSession, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return lightBoxSession.getGuest$profile_ui_release(z, z2);
    }

    public final Maybe<Guest> getGuest$profile_ui_release(final boolean fullPayload, final boolean forceRefresh) {
        DLog.d("getGuest called fullyPayload = " + fullPayload + ", forceRefresh = " + forceRefresh, new Object[0]);
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.GetGuest, null, 2, null);
        Maybe<Guest> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda1
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                LightBoxSession.getGuest$lambda$8(this.f$0, fullPayload, forceRefresh, maybeEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create { emitter: MaybeE…tGuest called\")\n        }");
        return maybeCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGuest$lambda$8(final LightBoxSession this$0, boolean z, boolean z2, final MaybeEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final int iIncrementAndGet = this$0.counter.incrementAndGet();
        final GuestCallbacks guestCallbacks = new GuestCallbacks();
        guestCallbacks.setOnSuccessCallback(new Function1<GuestCallbackData, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$getGuest$1$guestCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GuestCallbackData guestCallbackData) {
                invoke2(guestCallbackData);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GuestCallbackData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DLog.d("guest callbacks onSuccessCallback called " + it.getGuest(), new Object[0]);
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.GetGuestSuccess, null, 2, null);
                MaybeEmitter<Guest> maybeEmitter = emitter;
                Guest guest = it.getGuest();
                Intrinsics.checkNotNull(guest);
                maybeEmitter.onSuccess(guest);
                this.this$0.callbackHolder.remove(Integer.valueOf(iIncrementAndGet));
            }
        });
        guestCallbacks.setOnErrorCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$getGuest$1$guestCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DLog.d("guest callbacks onFailureCallback called " + it, new Object[0]);
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.GetGuestFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(new LightBoxSessionException("Error getting OneId guest", it.getThrowable()));
                this.this$0.callbackHolder.remove(Integer.valueOf(iIncrementAndGet));
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.getGuest$lambda$8$lambda$7(iIncrementAndGet, this$0, guestCallbacks);
            }
        });
        this$0.callbackHolder.put(Integer.valueOf(iIncrementAndGet), guestCallbacks);
        DLog.d("GuestCallbacks created id = " + iIncrementAndGet, new Object[0]);
        OneID.getGuest$default(this$0.getOneId(), this$0.context, guestCallbacks, z, z2, null, 16, null);
        DLog.d("OneID getGuest called", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGuest$lambda$8$lambda$7(int i, LightBoxSession this$0, GuestCallbacks guestCallbacks) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(guestCallbacks, "$guestCallbacks");
        DLog.d("setCancellable called id = " + i, new Object[0]);
        this$0.callbackHolder.remove(Integer.valueOf(i));
        guestCallbacks.setOnSuccessCallback(null);
        guestCallbacks.setOnErrorCallback(null);
    }

    public final Observable<BaseEvent> startReauth$profile_ui_release(NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LaunchReauth, eventData);
        getSwid$profile_ui_release();
        Observable<BaseEvent> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda8
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                LightBoxSession.startReauth$lambda$11(this.f$0, observableEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create { emitter: Observ…guestCallbacks)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReauth$lambda$11(final LightBoxSession this$0, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final GuestCallbacks guestCallbacks = new GuestCallbacks();
        guestCallbacks.setOnSuccessCallback(new Function1<GuestCallbackData, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startReauth$1$guestCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GuestCallbackData guestCallbackData) {
                invoke2(guestCallbackData);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GuestCallbackData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logInfoEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.ReauthSuccess, null, 2, null);
                ObservableEmitter<BaseEvent> observableEmitter = emitter;
                Guest guest = it.getGuest();
                Intrinsics.checkNotNull(guest);
                observableEmitter.onNext(new ReauthEvent(guest));
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnCloseCallback(new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startReauth$1$guestCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NewRelicLogger.logWarningEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.ReauthClosed, null, 2, null);
                emitter.onNext(new CloseEvent());
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnErrorCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startReauth$1$guestCallbacks$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.ReauthFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(it);
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda11
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.startReauth$lambda$11$lambda$10(guestCallbacks);
            }
        });
        OneID.launchReauth$default(this$0.getOneId(), this$0.context, guestCallbacks, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReauth$lambda$11$lambda$10(GuestCallbacks guestCallbacks) {
        Intrinsics.checkNotNullParameter(guestCallbacks, "$guestCallbacks");
        guestCallbacks.setOnSuccessCallback(null);
        guestCallbacks.setOnCloseCallback(null);
        guestCallbacks.setOnErrorCallback(null);
    }

    public final void startLogout$profile_ui_release() {
        OneID.logout$default(getOneId(), null, 1, null);
    }

    public final Observable<BaseEvent> startRegistration$profile_ui_release(NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LaunchRegistration, eventData);
        getSwid$profile_ui_release();
        Observable<BaseEvent> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                LightBoxSession.startRegistration$lambda$14(this.f$0, observableEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create { emitter: Observ…guestCallbacks)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRegistration$lambda$14(final LightBoxSession this$0, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final GuestCallbacks guestCallbacks = new GuestCallbacks();
        guestCallbacks.setOnSuccessCallback(new Function1<GuestCallbackData, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startRegistration$1$guestCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GuestCallbackData guestCallbackData) {
                invoke2(guestCallbackData);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GuestCallbackData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.RegistrationSuccess, null, 2, null);
                ObservableEmitter<BaseEvent> observableEmitter = emitter;
                boolean z = !Intrinsics.areEqual(it.getAccountCreated(), Boolean.TRUE);
                Guest guest = it.getGuest();
                Intrinsics.checkNotNull(guest);
                observableEmitter.onNext(new RegistrationEvent(z, guest));
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnCloseCallback(new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startRegistration$1$guestCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.RegistrationClosed, null, 2, null);
                emitter.onNext(new CloseEvent());
                emitter.onComplete();
            }
        });
        guestCallbacks.setOnErrorCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startRegistration$1$guestCallbacks$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.RegistrationFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(it);
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda9
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.startRegistration$lambda$14$lambda$13(guestCallbacks);
            }
        });
        OneID.launchRegistration$default(this$0.getOneId(), this$0.context, guestCallbacks, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRegistration$lambda$14$lambda$13(GuestCallbacks guestCallbacks) {
        Intrinsics.checkNotNullParameter(guestCallbacks, "$guestCallbacks");
        guestCallbacks.setOnSuccessCallback(null);
        guestCallbacks.setOnCloseCallback(null);
        guestCallbacks.setOnErrorCallback(null);
    }

    public final Observable<BaseEvent> startProfile$profile_ui_release() {
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LaunchUpdateProfile, null, 2, null);
        getSwid$profile_ui_release();
        Observable<BaseEvent> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda3
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                LightBoxSession.startProfile$lambda$17(this.f$0, observableEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create { emitter: Observ…ofileCallbacks)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProfile$lambda$17(final LightBoxSession this$0, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final UpdateProfileCallbacks updateProfileCallbacks = new UpdateProfileCallbacks();
        updateProfileCallbacks.setOnUpdateCallback(new Function1<UpdateProfileCallbackData, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startProfile$1$updateProfileCallbacks$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateProfileCallbackData updateProfileCallbackData) {
                invoke2(updateProfileCallbackData);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UpdateProfileCallbackData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.UpdateProfileSuccess, null, 2, null);
                ObservableEmitter<BaseEvent> observableEmitter = emitter;
                Guest guest = it.getGuest();
                Intrinsics.checkNotNull(guest);
                observableEmitter.onNext(new UpdateProfileEvent(guest));
                emitter.onComplete();
            }
        });
        updateProfileCallbacks.setOnCloseCallback(new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startProfile$1$updateProfileCallbacks$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NewRelicLogger.logDebugEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.UpdateProfileClosed, null, 2, null);
                emitter.onNext(new CloseEvent());
                emitter.onComplete();
            }
        });
        updateProfileCallbacks.setOnErrorCallback(new Function1<OneIDError, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$startProfile$1$updateProfileCallbacks$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OneIDError oneIDError) {
                invoke2(oneIDError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OneIDError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NewRelicLogger.logErrorEvent$default(this.this$0.newRelicLogger, NewRelicLogger.EventName.UpdateProfileFailure, new Exception(it.getThrowable()), null, 4, null);
                emitter.onError(it);
            }
        });
        emitter.setCancellable(new Cancellable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSession$$ExternalSyntheticLambda5
            @Override // io.reactivex.functions.Cancellable
            public final void cancel() {
                LightBoxSession.startProfile$lambda$17$lambda$16(updateProfileCallbacks);
            }
        });
        OneID.launchProfile$default(this$0.getOneId(), this$0.context, updateProfileCallbacks, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProfile$lambda$17$lambda$16(UpdateProfileCallbacks updateProfileCallbacks) {
        Intrinsics.checkNotNullParameter(updateProfileCallbacks, "$updateProfileCallbacks");
        updateProfileCallbacks.setOnUpdateCallback(null);
        updateProfileCallbacks.setOnCloseCallback(null);
        updateProfileCallbacks.setOnErrorCallback(null);
    }
}
