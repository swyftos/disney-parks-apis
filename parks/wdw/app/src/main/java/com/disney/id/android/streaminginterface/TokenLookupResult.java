package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.model.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/streaminginterface/TokenLookupResult;", C4Constants.LogDomain.DEFAULT, "AuthenticationExpired", "Missing", "Success", "Lcom/disney/id/android/streaminginterface/TokenLookupResult$AuthenticationExpired;", "Lcom/disney/id/android/streaminginterface/TokenLookupResult$Missing;", "Lcom/disney/id/android/streaminginterface/TokenLookupResult$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface TokenLookupResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/streaminginterface/TokenLookupResult$AuthenticationExpired;", "Lcom/disney/id/android/streaminginterface/TokenLookupResult;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AuthenticationExpired implements TokenLookupResult {
        public static final int $stable = 0;

        @NotNull
        public static final AuthenticationExpired INSTANCE = new AuthenticationExpired();

        private AuthenticationExpired() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/streaminginterface/TokenLookupResult$Missing;", "Lcom/disney/id/android/streaminginterface/TokenLookupResult;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Missing implements TokenLookupResult {
        public static final int $stable = 0;

        @NotNull
        public static final Missing INSTANCE = new Missing();

        private Missing() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/streaminginterface/TokenLookupResult$Success;", "Lcom/disney/id/android/streaminginterface/TokenLookupResult;", "token", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "<init>", "(Lcom/disney/id/android/model/Token;)V", "getToken", "()Lcom/disney/id/android/model/Token;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success implements TokenLookupResult {
        public static final int $stable = 8;

        @NotNull
        private final Token token;

        public Success(@NotNull Token token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
        }

        public static /* synthetic */ Success copy$default(Success success, Token token, int i, Object obj) {
            if ((i & 1) != 0) {
                token = success.token;
            }
            return success.copy(token);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Token getToken() {
            return this.token;
        }

        @NotNull
        public final Success copy(@NotNull Token token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new Success(token);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.token, ((Success) other).token);
        }

        @NotNull
        public final Token getToken() {
            return this.token;
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(token=" + this.token + ")";
        }
    }
}
