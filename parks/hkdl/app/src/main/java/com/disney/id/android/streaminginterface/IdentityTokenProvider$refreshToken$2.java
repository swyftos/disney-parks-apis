package com.disney.id.android.streaminginterface;

import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.extensions.SIResultExtensionsKt;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.StreamingTokenKt;
import com.disney.id.android.session.CommitResult;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "refreshedToken", "Lcom/disney/id/android/core/token/Token;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2", f = "IdentityTokenProvider.kt", i = {0, 0, 1, 1}, l = {348, 349}, m = "invokeSuspend", n = {"refreshedToken", "expectedEpoch", "refreshedToken", "expectedEpoch"}, s = {"L$0", "J$0", "L$0", "J$0"})
@SourceDebugExtension({"SMAP\nIdentityTokenProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityTokenProvider.kt\ncom/disney/id/android/streaminginterface/IdentityTokenProvider$refreshToken$2\n+ 2 SIResultExtensions.kt\ncom/disney/id/android/extensions/SIResultExtensionsKt\n*L\n1#1,1157:1\n14#2,4:1158\n*S KotlinDebug\n*F\n+ 1 IdentityTokenProvider.kt\ncom/disney/id/android/streaminginterface/IdentityTokenProvider$refreshToken$2\n*L\n365#1:1158,4\n*E\n"})
final class IdentityTokenProvider$refreshToken$2 extends SuspendLambda implements Function2<Token, Continuation<? super SIResult<? extends com.disney.id.android.model.Token>>, Object> {
    final /* synthetic */ TelemetryEventKey $eventKey;
    long J$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ IdentityTokenProvider this$0;

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/core/guest/Guest;", "swid", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$1", f = "IdentityTokenProvider.kt", i = {0}, l = {348}, m = "invokeSuspend", n = {"swid"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super SIResult<? extends Guest>>, Object> {
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ Token $refreshedToken;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ IdentityTokenProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(IdentityTokenProvider identityTokenProvider, Token token, TelemetryEventKey telemetryEventKey, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = identityTokenProvider;
            this.$refreshedToken = token;
            this.$eventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$refreshedToken, this.$eventKey, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            String str = (String) this.L$0;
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
            IdentityTokenProvider identityTokenProvider = this.this$0;
            String accessToken = this.$refreshedToken.getAccessToken();
            TelemetryEventKey telemetryEventKey = this.$eventKey;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            Object guest = identityTokenProvider.getGuest(str, accessToken, telemetryEventKey, this);
            return guest == coroutine_suspended ? coroutine_suspended : guest;
        }

        public final Object invoke(String str, Continuation<? super SIResult<Guest>> continuation) {
            return create(str, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "", "guest", "Lcom/disney/id/android/core/guest/Guest;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$2", f = "IdentityTokenProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Guest, Continuation<? super SIResult<? extends Unit>>, Object> {
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ long $expectedEpoch;
        final /* synthetic */ Token $refreshedToken;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ IdentityTokenProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(IdentityTokenProvider identityTokenProvider, long j, TelemetryEventKey telemetryEventKey, Token token, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = identityTokenProvider;
            this.$expectedEpoch = j;
            this.$eventKey = telemetryEventKey;
            this.$refreshedToken = token;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$expectedEpoch, this.$eventKey, this.$refreshedToken, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(Guest guest, Continuation<? super SIResult<Unit>> continuation) {
            return create(guest, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final Guest guest = (Guest) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Session session = this.this$0.session;
            long j = this.$expectedEpoch;
            final IdentityTokenProvider identityTokenProvider = this.this$0;
            final Token token = this.$refreshedToken;
            final TelemetryEventKey telemetryEventKey = this.$eventKey;
            CommitResult commitResultCommitIfCurrent = session.commitIfCurrent(j, false, new Function0() { // from class: com.disney.id.android.streaminginterface.e
                public final Object invoke() {
                    return Boolean.valueOf(IdentityTokenProvider.access$saveTokenAndGuest(identityTokenProvider, guest, token, telemetryEventKey));
                }
            });
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Committed.INSTANCE)) {
                return new SIResult.Success(Unit.INSTANCE);
            }
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.Stale.INSTANCE)) {
                return new SIResult.Failure(this.this$0.handleNotLoggedInError(this.$eventKey, "Session changed during refresh", "error(session_changed)"));
            }
            if (Intrinsics.areEqual(commitResultCommitIfCurrent, CommitResult.PersistFailed.INSTANCE)) {
                return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "Failed to save guest token")));
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityTokenProvider$refreshToken$2(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, Continuation<? super IdentityTokenProvider$refreshToken$2> continuation) {
        super(2, continuation);
        this.this$0 = identityTokenProvider;
        this.$eventKey = telemetryEventKey;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IdentityTokenProvider$refreshToken$2 identityTokenProvider$refreshToken$2 = new IdentityTokenProvider$refreshToken$2(this.this$0, this.$eventKey, continuation);
        identityTokenProvider$refreshToken$2.L$0 = obj;
        return identityTokenProvider$refreshToken$2;
    }

    public final Object invoke(Token token, Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
        return create(token, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (r11 == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        long jCurrentSessionEpoch;
        Token token = (Token) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            jCurrentSessionEpoch = this.this$0.session.currentSessionEpoch();
            SIResult swid = this.this$0.getSwid(token, this.$eventKey);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, token, this.$eventKey, null);
            this.L$0 = token;
            this.J$0 = jCurrentSessionEpoch;
            this.label = 1;
            obj = SIResultExtensionsKt.flatMap(swid, anonymousClass1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            long j = this.J$0;
            ResultKt.throwOnFailure(obj);
            jCurrentSessionEpoch = j;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SIResult sIResult = (SIResult) obj;
        if (sIResult instanceof SIResult.Success) {
            return new SIResult.Success(StreamingTokenKt.toStreamingToken(token));
        }
        if (sIResult instanceof SIResult.Failure) {
            return sIResult;
        }
        throw new NoWhenBranchMatchedException();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, jCurrentSessionEpoch, this.$eventKey, token, null);
        this.L$0 = token;
        this.J$0 = jCurrentSessionEpoch;
        this.label = 2;
        obj = SIResultExtensionsKt.flatMap((SIResult) obj, anonymousClass2, this);
    }
}
