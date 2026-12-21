package com.disney.wdpro.profile_ui.lightbox;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Config;
import com.disney.id.android.OneID;
import com.disney.wdpro.dlog.DLog;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: LightBoxSession.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.wdpro.profile_ui.lightbox.LightBoxSession$initializeOneId$1", f = "LightBoxSession.kt", i = {0}, l = {513}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nLightBoxSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightBoxSession.kt\ncom/disney/wdpro/profile_ui/lightbox/LightBoxSession$initializeOneId$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,507:1\n120#2,10:508\n*S KotlinDebug\n*F\n+ 1 LightBoxSession.kt\ncom/disney/wdpro/profile_ui/lightbox/LightBoxSession$initializeOneId$1\n*L\n122#1:508,10\n*E\n"})
final class LightBoxSession$initializeOneId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ LightBoxSession.LightBoxOneIdListener $lightBoxOneIdListener;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LightBoxSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightBoxSession$initializeOneId$1(LightBoxSession lightBoxSession, LightBoxSession.LightBoxOneIdListener lightBoxOneIdListener, Continuation<? super LightBoxSession$initializeOneId$1> continuation) {
        super(2, continuation);
        this.this$0 = lightBoxSession;
        this.$lightBoxOneIdListener = lightBoxOneIdListener;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LightBoxSession$initializeOneId$1(this.this$0, this.$lightBoxOneIdListener, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        LightBoxSession lightBoxSession;
        Mutex mutex;
        LightBoxSession.LightBoxOneIdListener lightBoxOneIdListener;
        Object objBoxInt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DLog.d("Starting OneId Initialization...", new Object[0]);
            Mutex mutex2 = this.this$0.initMutex;
            lightBoxSession = this.this$0;
            LightBoxSession.LightBoxOneIdListener lightBoxOneIdListener2 = this.$lightBoxOneIdListener;
            this.L$0 = mutex2;
            this.L$1 = lightBoxSession;
            this.L$2 = lightBoxOneIdListener2;
            this.label = 1;
            if (mutex2.lock((Object) null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            lightBoxOneIdListener = lightBoxOneIdListener2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LightBoxSession.LightBoxOneIdListener lightBoxOneIdListener3 = (LightBoxSession.LightBoxOneIdListener) this.L$2;
            lightBoxSession = (LightBoxSession) this.L$1;
            mutex = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            lightBoxOneIdListener = lightBoxOneIdListener3;
        }
        try {
            if (!lightBoxSession.oneIdInitialized) {
                DLog.d("Initializing OneId...", new Object[0]);
                try {
                    String oneIdEnv = lightBoxSession.profileEnvironment.getOneIdEnv();
                    Intrinsics.checkNotNull(oneIdEnv);
                    OneID.Environment environmentValueOf = OneID.Environment.valueOf(oneIdEnv);
                    String oneIdClientId = lightBoxSession.profileEnvironment.getOneIdClientId();
                    Intrinsics.checkNotNull(oneIdClientId);
                    String languageCode = lightBoxSession.profileEnvironment.getLanguageCode();
                    Intrinsics.checkNotNull(languageCode);
                    OneID.Companion.initialize$default(OneID.INSTANCE, new Config(environmentValueOf, oneIdClientId, languageCode, new URL(lightBoxSession.profileEnvironment.getOneIdCssOverrideUrl()), OneID.LogLevel.ERROR), lightBoxOneIdListener, lightBoxSession.context, null, null, 24, null);
                    lightBoxSession.oneIdInitialized = true;
                    DLog.d("OneId Initialized", new Object[0]);
                    lightBoxOneIdListener.onInitialized();
                    objBoxInt = Unit.INSTANCE;
                } catch (MalformedURLException e) {
                    objBoxInt = Boxing.boxInt(DLog.e(e, "OneId failed to initialize", new Object[0]));
                }
            } else {
                objBoxInt = Boxing.boxInt(DLog.d("OneId already initialized...", new Object[0]));
            }
            mutex.unlock((Object) null);
            return objBoxInt;
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }
}
