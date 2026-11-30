package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.extensions.SIResultExtensionsKt;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.StreamingTokenKt;
import com.disney.id.android.session.CommitResult;
import com.disney.id.android.session.RevokeInfo;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "refreshedToken", "Lcom/disney/id/android/core/token/Token;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2", f = "IdentityTokenProvider.kt", i = {0, 0, 1, 1}, l = {355, 356}, m = "invokeSuspend", n = {"refreshedToken", "expectedEpoch", "refreshedToken", "expectedEpoch"}, s = {"L$0", "J$0", "L$0", "J$0"})
final class IdentityTokenProvider$refreshToken$2 extends SuspendLambda implements Function2<Token, Continuation<? super SIResult<? extends com.disney.id.android.model.Token>>, Object> {
    final /* synthetic */ TelemetryEventKey $eventKey;
    long J$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ IdentityTokenProvider this$0;

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/core/guest/Guest;", "swid", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$1", f = "IdentityTokenProvider.kt", i = {0}, l = {355}, m = "invokeSuspend", n = {"swid"}, s = {"L$0"})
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
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Token;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshToken$2$2", f = "IdentityTokenProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Guest, Continuation<? super SIResult<? extends com.disney.id.android.model.Token>>, Object> {
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ long $expectedEpoch;
        final /* synthetic */ Token $refreshedToken;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ IdentityTokenProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, Token token, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = identityTokenProvider;
            this.$eventKey = telemetryEventKey;
            this.$refreshedToken = token;
            this.$expectedEpoch = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair invokeSuspend$lambda$1(final IdentityTokenProvider identityTokenProvider, final Token token, final TelemetryEventKey telemetryEventKey, long j, final Guest guest) {
            Guest guest2 = identityTokenProvider.session.guest();
            Token token2 = guest2 != null ? guest2.getToken() : null;
            if (token2 == null || !token2.provablySupersedes$IdentitySDK_release(token, identityTokenProvider.serverTimeHolder.correctedNowSeconds())) {
                return TuplesKt.to(identityTokenProvider.session.commitIfCurrent(j, false, new Function0() { // from class: com.disney.id.android.streaminginterface.g
                    public final Object invoke() {
                        return Boolean.valueOf(IdentityTokenProvider.access$saveTokenAndGuest(identityTokenProvider, guest, token, telemetryEventKey));
                    }
                }), token);
            }
            Telemetry.appendCodes$default(identityTokenProvider.telemetry, telemetryEventKey, null, null, "skipped(stale_refresh_result)", null, null, 54, null);
            identityTokenProvider.session.revokeRefreshToken(token.getRefreshToken$IdentitySDK_release(), telemetryEventKey, RevokeInfo.STALE_ROTATED_TOKEN);
            return TuplesKt.to(CommitResult.Committed.INSTANCE, token2);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$eventKey, this.$refreshedToken, this.$expectedEpoch, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(Guest guest, Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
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
            final IdentityTokenProvider identityTokenProvider = this.this$0;
            final Token token = this.$refreshedToken;
            final TelemetryEventKey telemetryEventKey = this.$eventKey;
            final long j = this.$expectedEpoch;
            Pair pair = (Pair) session.withCommitLock(new Function0() { // from class: com.disney.id.android.streaminginterface.f
                public final Object invoke() {
                    return IdentityTokenProvider$refreshToken$2.AnonymousClass2.invokeSuspend$lambda$1(identityTokenProvider, token, telemetryEventKey, j, guest);
                }
            });
            CommitResult commitResult = (CommitResult) pair.component1();
            Token token2 = (Token) pair.component2();
            if (Intrinsics.areEqual(commitResult, CommitResult.Committed.INSTANCE)) {
                return new SIResult.Success(StreamingTokenKt.toStreamingToken(token2));
            }
            if (Intrinsics.areEqual(commitResult, CommitResult.Stale.INSTANCE)) {
                return new SIResult.Failure(this.this$0.handleNotLoggedInError(this.$eventKey, "Session changed during refresh", "error(session_changed)"));
            }
            if (Intrinsics.areEqual(commitResult, CommitResult.PersistFailed.INSTANCE)) {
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
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        long j = this.J$0;
        ResultKt.throwOnFailure(obj);
        jCurrentSessionEpoch = j;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$eventKey, token, jCurrentSessionEpoch, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(token);
        this.J$0 = jCurrentSessionEpoch;
        this.label = 2;
        Object objFlatMap = SIResultExtensionsKt.flatMap((SIResult) obj, anonymousClass2, this);
        return objFlatMap == coroutine_suspended ? coroutine_suspended : objFlatMap;
    }
}
