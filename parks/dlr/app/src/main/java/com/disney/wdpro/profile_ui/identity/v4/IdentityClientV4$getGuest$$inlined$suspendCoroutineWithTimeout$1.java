package com.disney.wdpro.profile_ui.identity.v4;

import com.disney.id.android.Guest;
import com.disney.id.android.GuestCallbackData;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.v4.mappers.V4MappersKt;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "com/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2", "<anonymous>"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1", f = "IdentityClientV4.kt", i = {0}, l = {445}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"}, v = 1)
@SourceDebugExtension({"SMAP\nIdentityClientV4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4\n*L\n1#1,444:1\n426#2,9:445\n435#2,2:468\n178#3,8:454\n203#3,6:462\n*S KotlinDebug\n*F\n+ 1 IdentityClientV4.kt\ncom/disney/wdpro/profile_ui/identity/v4/IdentityClientV4$suspendCoroutineWithTimeout$2\n*L\n377#1:445,9\n377#1:468,2\n*E\n"})
public final class IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1 extends SuspendLambda implements Function2<p0, Continuation<? super IdentityGuest>, Object> {
    final /* synthetic */ boolean $forceRefresh$inlined;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ IdentityClientV4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1(Continuation continuation, boolean z, IdentityClientV4 identityClientV4) {
        super(2, continuation);
        this.$forceRefresh$inlined = z;
        this.this$0 = identityClientV4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityClientV4$getGuest$$inlined$suspendCoroutineWithTimeout$1(continuation, this.$forceRefresh$inlined, this.this$0);
    }

    public final Object invokeSuspend(Object obj) throws IdentityException {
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
        this.I$0 = 0;
        this.label = 1;
        p pVar = new p(IntrinsicsKt.intercepted(this), 1);
        pVar.C();
        this.this$0.verifyInitialization("getGuest");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = pVar;
        final IdentityClientV4 identityClientV4 = this.this$0;
        OneIDCallback<GuestCallbackData> oneIDCallback = new OneIDCallback<GuestCallbackData>() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getGuest$2$callbacks$1
            public void onFailure(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                n nVar = (n) objectRef.element;
                if (nVar != null) {
                    IdentityClientV4 identityClientV5 = identityClientV4;
                    long j = jCurrentTimeMillis;
                    OneIDError error = data.getError();
                    Intrinsics.checkNotNull(error);
                    IdentityException identityException = V4MappersKt.toIdentityException(error);
                    identityClientV5.newRelicLogger.logErrorEvent(NewRelicLogger.EventName.GetGuestFailure, identityException, j);
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(identityException)));
                }
            }

            public void onSuccess(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                n nVar = (n) objectRef.element;
                if (nVar == null) {
                    Objects.toString(data.getGuest());
                    return;
                }
                IdentityClientV4 identityClientV5 = identityClientV4;
                Objects.toString(data.getGuest());
                Result.Companion companion = Result.Companion;
                Guest guest = data.getGuest();
                Intrinsics.checkNotNull(guest);
                nVar.resumeWith(Result.constructor-impl(V4MappersKt.toIdentityGuest(guest, identityClientV5.ageBandManager)));
            }
        };
        pVar.v(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$getGuest$2$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                objectRef.element = null;
            }
        });
        OneID.getGuest$default(OneID.Companion.shared(), this.this$0.context, oneIDCallback, true, this.$forceRefresh$inlined, (OptionalConfigs) null, 16, (Object) null);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objU == coroutine_suspended ? coroutine_suspended : objU;
    }

    public final Object invoke(p0 p0Var, Continuation<? super IdentityGuest> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
