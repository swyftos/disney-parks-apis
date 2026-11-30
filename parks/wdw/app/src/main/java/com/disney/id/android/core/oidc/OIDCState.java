package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.model.RegisterMarketingInput;
import com.disney.id.android.model.RegisterMetadataInput;
import com.disney.id.android.model.RegisterProfileInput;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Initial", "InitialLoginContext", "InitialRegisterContext", "InitialOtpContext", "Authorized", "OtpAuthorized", "LoginPerformed", "RegisterPerformed", "MigratedToken", "FinishAuthorized", "FinishState", "Lcom/disney/id/android/core/oidc/OIDCState$Authorized;", "Lcom/disney/id/android/core/oidc/OIDCState$FinishAuthorized;", "Lcom/disney/id/android/core/oidc/OIDCState$FinishState;", "Lcom/disney/id/android/core/oidc/OIDCState$Initial;", "Lcom/disney/id/android/core/oidc/OIDCState$InitialLoginContext;", "Lcom/disney/id/android/core/oidc/OIDCState$InitialOtpContext;", "Lcom/disney/id/android/core/oidc/OIDCState$InitialRegisterContext;", "Lcom/disney/id/android/core/oidc/OIDCState$LoginPerformed;", "Lcom/disney/id/android/core/oidc/OIDCState$MigratedToken;", "Lcom/disney/id/android/core/oidc/OIDCState$OtpAuthorized;", "Lcom/disney/id/android/core/oidc/OIDCState$RegisterPerformed;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class OIDCState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$Authorized;", "Lcom/disney/id/android/core/oidc/OIDCState;", "interactionToken", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getInteractionToken", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Authorized extends OIDCState {
        public static final int $stable = 0;

        @NotNull
        private final String interactionToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Authorized(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "interactionToken");
            this.interactionToken = str;
        }

        public static /* synthetic */ Authorized copy$default(Authorized authorized, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authorized.interactionToken;
            }
            return authorized.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final Authorized copy(@NotNull String interactionToken) {
            Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
            return new Authorized(interactionToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Authorized) && Intrinsics.areEqual(this.interactionToken, ((Authorized) other).interactionToken);
        }

        @NotNull
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        public int hashCode() {
            return this.interactionToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Authorized(interactionToken=" + this.interactionToken + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$FinishAuthorized;", "Lcom/disney/id/android/core/oidc/OIDCState;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/guest/GuestWrapper;Ljava/lang/String;)V", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class FinishAuthorized extends OIDCState {
        public static final int $stable = 8;

        @NotNull
        private final String code;

        @Nullable
        private final GuestWrapper guest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishAuthorized(@Nullable GuestWrapper guestWrapper, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.CODE);
            this.guest = guestWrapper;
            this.code = str;
        }

        public static /* synthetic */ FinishAuthorized copy$default(FinishAuthorized finishAuthorized, GuestWrapper guestWrapper, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                guestWrapper = finishAuthorized.guest;
            }
            if ((i & 2) != 0) {
                str = finishAuthorized.code;
            }
            return finishAuthorized.copy(guestWrapper, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final FinishAuthorized copy(@Nullable GuestWrapper guest, @NotNull String code) {
            Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
            return new FinishAuthorized(guest, code);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishAuthorized)) {
                return false;
            }
            FinishAuthorized finishAuthorized = (FinishAuthorized) other;
            return Intrinsics.areEqual(this.guest, finishAuthorized.guest) && Intrinsics.areEqual(this.code, finishAuthorized.code);
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @Nullable
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        public int hashCode() {
            GuestWrapper guestWrapper = this.guest;
            return ((guestWrapper == null ? 0 : guestWrapper.hashCode()) * 31) + this.code.hashCode();
        }

        @NotNull
        public String toString() {
            return "FinishAuthorized(guest=" + this.guest + ", code=" + this.code + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$FinishState;", "Lcom/disney/id/android/core/oidc/OIDCState;", "token", "Lcom/disney/id/android/core/token/Token;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "session", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/core/guest/GuestWrapper;Ljava/lang/String;)V", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getSession", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class FinishState extends OIDCState {
        public static final int $stable = 8;

        @Nullable
        private final GuestWrapper guest;

        @Nullable
        private final String session;

        @NotNull
        private final Token token;

        public /* synthetic */ FinishState(Token token, GuestWrapper guestWrapper, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(token, guestWrapper, (i & 4) != 0 ? null : str);
        }

        public static /* synthetic */ FinishState copy$default(FinishState finishState, Token token, GuestWrapper guestWrapper, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                token = finishState.token;
            }
            if ((i & 2) != 0) {
                guestWrapper = finishState.guest;
            }
            if ((i & 4) != 0) {
                str = finishState.session;
            }
            return finishState.copy(token, guestWrapper, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Token getToken() {
            return this.token;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSession() {
            return this.session;
        }

        @NotNull
        public final FinishState copy(@NotNull Token token, @Nullable GuestWrapper guest, @Nullable String session) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new FinishState(token, guest, session);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishState)) {
                return false;
            }
            FinishState finishState = (FinishState) other;
            return Intrinsics.areEqual(this.token, finishState.token) && Intrinsics.areEqual(this.guest, finishState.guest) && Intrinsics.areEqual(this.session, finishState.session);
        }

        @Nullable
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @Nullable
        public final String getSession() {
            return this.session;
        }

        @NotNull
        public final Token getToken() {
            return this.token;
        }

        public int hashCode() {
            int iHashCode = this.token.hashCode() * 31;
            GuestWrapper guestWrapper = this.guest;
            int iHashCode2 = (iHashCode + (guestWrapper == null ? 0 : guestWrapper.hashCode())) * 31;
            String str = this.session;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FinishState(token=" + this.token + ", guest=" + this.guest + ", session=" + this.session + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishState(@NotNull Token token, @Nullable GuestWrapper guestWrapper, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.guest = guestWrapper;
            this.session = str;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$Initial;", "Lcom/disney/id/android/core/oidc/OIDCState;", "<init>", "()V", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Initial extends OIDCState {
        public static final int $stable = 0;

        @NotNull
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Initial);
        }

        public int hashCode() {
            return 1431187619;
        }

        @NotNull
        public String toString() {
            return "Initial";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$InitialLoginContext;", "Lcom/disney/id/android/core/oidc/OIDCState;", IdentityBiometricSupport.LOGIN_VALUE, C4Constants.LogDomain.DEFAULT, "password", "metadata", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "codeVerifier", "codeChallenge", "recaptchaToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoginValue", "()Ljava/lang/String;", "getPassword", "getMetadata", "()Ljava/util/Map;", "getCodeVerifier", "getCodeChallenge", "getRecaptchaToken", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class InitialLoginContext extends OIDCState {
        public static final int $stable = 8;

        @NotNull
        private final String codeChallenge;

        @NotNull
        private final String codeVerifier;

        @NotNull
        private final String loginValue;

        @Nullable
        private final Map<String, Boolean> metadata;

        @NotNull
        private final String password;

        @Nullable
        private final String recaptchaToken;

        public /* synthetic */ InitialLoginContext(String str, String str2, Map map, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : map, str3, str4, str5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitialLoginContext copy$default(InitialLoginContext initialLoginContext, String str, String str2, Map map, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = initialLoginContext.loginValue;
            }
            if ((i & 2) != 0) {
                str2 = initialLoginContext.password;
            }
            if ((i & 4) != 0) {
                map = initialLoginContext.metadata;
            }
            if ((i & 8) != 0) {
                str3 = initialLoginContext.codeVerifier;
            }
            if ((i & 16) != 0) {
                str4 = initialLoginContext.codeChallenge;
            }
            if ((i & 32) != 0) {
                str5 = initialLoginContext.recaptchaToken;
            }
            String str6 = str4;
            String str7 = str5;
            return initialLoginContext.copy(str, str2, map, str3, str6, str7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLoginValue() {
            return this.loginValue;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        @Nullable
        public final Map<String, Boolean> component3() {
            return this.metadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        @NotNull
        public final InitialLoginContext copy(@NotNull String loginValue, @NotNull String password, @Nullable Map<String, Boolean> metadata, @NotNull String codeVerifier, @NotNull String codeChallenge, @Nullable String recaptchaToken) {
            Intrinsics.checkNotNullParameter(loginValue, IdentityBiometricSupport.LOGIN_VALUE);
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
            return new InitialLoginContext(loginValue, password, metadata, codeVerifier, codeChallenge, recaptchaToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitialLoginContext)) {
                return false;
            }
            InitialLoginContext initialLoginContext = (InitialLoginContext) other;
            return Intrinsics.areEqual(this.loginValue, initialLoginContext.loginValue) && Intrinsics.areEqual(this.password, initialLoginContext.password) && Intrinsics.areEqual(this.metadata, initialLoginContext.metadata) && Intrinsics.areEqual(this.codeVerifier, initialLoginContext.codeVerifier) && Intrinsics.areEqual(this.codeChallenge, initialLoginContext.codeChallenge) && Intrinsics.areEqual(this.recaptchaToken, initialLoginContext.recaptchaToken);
        }

        @NotNull
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @NotNull
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        public final String getLoginValue() {
            return this.loginValue;
        }

        @Nullable
        public final Map<String, Boolean> getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final String getPassword() {
            return this.password;
        }

        @Nullable
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        public int hashCode() {
            int iHashCode = ((this.loginValue.hashCode() * 31) + this.password.hashCode()) * 31;
            Map<String, Boolean> map = this.metadata;
            int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.codeVerifier.hashCode()) * 31) + this.codeChallenge.hashCode()) * 31;
            String str = this.recaptchaToken;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InitialLoginContext(loginValue=" + this.loginValue + ", password=" + this.password + ", metadata=" + this.metadata + ", codeVerifier=" + this.codeVerifier + ", codeChallenge=" + this.codeChallenge + ", recaptchaToken=" + this.recaptchaToken + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitialLoginContext(@NotNull String str, @NotNull String str2, @Nullable Map<String, Boolean> map, @NotNull String str3, @NotNull String str4, @Nullable String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(str, IdentityBiometricSupport.LOGIN_VALUE);
            Intrinsics.checkNotNullParameter(str2, "password");
            Intrinsics.checkNotNullParameter(str3, "codeVerifier");
            Intrinsics.checkNotNullParameter(str4, "codeChallenge");
            this.loginValue = str;
            this.password = str2;
            this.metadata = map;
            this.codeVerifier = str3;
            this.codeChallenge = str4;
            this.recaptchaToken = str5;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$InitialOtpContext;", "Lcom/disney/id/android/core/oidc/OIDCState;", "idpIdToken", C4Constants.LogDomain.DEFAULT, "codeVerifier", "codeChallenge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIdpIdToken", "()Ljava/lang/String;", "getCodeVerifier", "getCodeChallenge", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class InitialOtpContext extends OIDCState {
        public static final int $stable = 0;

        @NotNull
        private final String codeChallenge;

        @NotNull
        private final String codeVerifier;

        @NotNull
        private final String idpIdToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitialOtpContext(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "idpIdToken");
            Intrinsics.checkNotNullParameter(str2, "codeVerifier");
            Intrinsics.checkNotNullParameter(str3, "codeChallenge");
            this.idpIdToken = str;
            this.codeVerifier = str2;
            this.codeChallenge = str3;
        }

        public static /* synthetic */ InitialOtpContext copy$default(InitialOtpContext initialOtpContext, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = initialOtpContext.idpIdToken;
            }
            if ((i & 2) != 0) {
                str2 = initialOtpContext.codeVerifier;
            }
            if ((i & 4) != 0) {
                str3 = initialOtpContext.codeChallenge;
            }
            return initialOtpContext.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdpIdToken() {
            return this.idpIdToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @NotNull
        public final InitialOtpContext copy(@NotNull String idpIdToken, @NotNull String codeVerifier, @NotNull String codeChallenge) {
            Intrinsics.checkNotNullParameter(idpIdToken, "idpIdToken");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
            return new InitialOtpContext(idpIdToken, codeVerifier, codeChallenge);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitialOtpContext)) {
                return false;
            }
            InitialOtpContext initialOtpContext = (InitialOtpContext) other;
            return Intrinsics.areEqual(this.idpIdToken, initialOtpContext.idpIdToken) && Intrinsics.areEqual(this.codeVerifier, initialOtpContext.codeVerifier) && Intrinsics.areEqual(this.codeChallenge, initialOtpContext.codeChallenge);
        }

        @NotNull
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @NotNull
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        public final String getIdpIdToken() {
            return this.idpIdToken;
        }

        public int hashCode() {
            return (((this.idpIdToken.hashCode() * 31) + this.codeVerifier.hashCode()) * 31) + this.codeChallenge.hashCode();
        }

        @NotNull
        public String toString() {
            return "InitialOtpContext(idpIdToken=" + this.idpIdToken + ", codeVerifier=" + this.codeVerifier + ", codeChallenge=" + this.codeChallenge + ")";
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0083\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$InitialRegisterContext;", "Lcom/disney/id/android/core/oidc/OIDCState;", SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT, "password", "codeVerifier", "codeChallenge", "legalAssertions", C4Constants.LogDomain.DEFAULT, "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "recaptchaToken", "profile", "Lcom/disney/id/android/model/RegisterProfileInput;", "autogenerateUsername", C4Constants.LogDomain.DEFAULT, "metadata", "Lcom/disney/id/android/model/RegisterMetadataInput;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/id/android/model/RegisterProfileInput;ZLcom/disney/id/android/model/RegisterMetadataInput;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getCodeVerifier", "getCodeChallenge", "getLegalAssertions", "()Ljava/util/List;", "getMarketing", "getRecaptchaToken", "getProfile", "()Lcom/disney/id/android/model/RegisterProfileInput;", "getAutogenerateUsername", "()Z", "getMetadata", "()Lcom/disney/id/android/model/RegisterMetadataInput;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class InitialRegisterContext extends OIDCState {
        public static final int $stable = 8;
        private final boolean autogenerateUsername;

        @NotNull
        private final String codeChallenge;

        @NotNull
        private final String codeVerifier;

        @NotNull
        private final String email;

        @Nullable
        private final List<String> legalAssertions;

        @Nullable
        private final List<RegisterMarketingInput> marketing;

        @Nullable
        private final RegisterMetadataInput metadata;

        @NotNull
        private final String password;

        @Nullable
        private final RegisterProfileInput profile;

        @Nullable
        private final String recaptchaToken;

        public /* synthetic */ InitialRegisterContext(String str, String str2, String str3, String str4, List list, List list2, String str5, RegisterProfileInput registerProfileInput, boolean z, RegisterMetadataInput registerMetadataInput, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, list, list2, str5, (i & 128) != 0 ? null : registerProfileInput, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? false : z, (i & 512) != 0 ? null : registerMetadataInput);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitialRegisterContext copy$default(InitialRegisterContext initialRegisterContext, String str, String str2, String str3, String str4, List list, List list2, String str5, RegisterProfileInput registerProfileInput, boolean z, RegisterMetadataInput registerMetadataInput, int i, Object obj) {
            if ((i & 1) != 0) {
                str = initialRegisterContext.email;
            }
            if ((i & 2) != 0) {
                str2 = initialRegisterContext.password;
            }
            if ((i & 4) != 0) {
                str3 = initialRegisterContext.codeVerifier;
            }
            if ((i & 8) != 0) {
                str4 = initialRegisterContext.codeChallenge;
            }
            if ((i & 16) != 0) {
                list = initialRegisterContext.legalAssertions;
            }
            if ((i & 32) != 0) {
                list2 = initialRegisterContext.marketing;
            }
            if ((i & 64) != 0) {
                str5 = initialRegisterContext.recaptchaToken;
            }
            if ((i & 128) != 0) {
                registerProfileInput = initialRegisterContext.profile;
            }
            if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
                z = initialRegisterContext.autogenerateUsername;
            }
            if ((i & 512) != 0) {
                registerMetadataInput = initialRegisterContext.metadata;
            }
            boolean z2 = z;
            RegisterMetadataInput registerMetadataInput2 = registerMetadataInput;
            String str6 = str5;
            RegisterProfileInput registerProfileInput2 = registerProfileInput;
            List list3 = list;
            List list4 = list2;
            return initialRegisterContext.copy(str, str2, str3, str4, list3, list4, str6, registerProfileInput2, z2, registerMetadataInput2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final RegisterMetadataInput getMetadata() {
            return this.metadata;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @Nullable
        public final List<String> component5() {
            return this.legalAssertions;
        }

        @Nullable
        public final List<RegisterMarketingInput> component6() {
            return this.marketing;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final RegisterProfileInput getProfile() {
            return this.profile;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getAutogenerateUsername() {
            return this.autogenerateUsername;
        }

        @NotNull
        public final InitialRegisterContext copy(@NotNull String email, @NotNull String password, @NotNull String codeVerifier, @NotNull String codeChallenge, @Nullable List<String> legalAssertions, @Nullable List<RegisterMarketingInput> marketing, @Nullable String recaptchaToken, @Nullable RegisterProfileInput profile, boolean autogenerateUsername, @Nullable RegisterMetadataInput metadata) {
            Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
            return new InitialRegisterContext(email, password, codeVerifier, codeChallenge, legalAssertions, marketing, recaptchaToken, profile, autogenerateUsername, metadata);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitialRegisterContext)) {
                return false;
            }
            InitialRegisterContext initialRegisterContext = (InitialRegisterContext) other;
            return Intrinsics.areEqual(this.email, initialRegisterContext.email) && Intrinsics.areEqual(this.password, initialRegisterContext.password) && Intrinsics.areEqual(this.codeVerifier, initialRegisterContext.codeVerifier) && Intrinsics.areEqual(this.codeChallenge, initialRegisterContext.codeChallenge) && Intrinsics.areEqual(this.legalAssertions, initialRegisterContext.legalAssertions) && Intrinsics.areEqual(this.marketing, initialRegisterContext.marketing) && Intrinsics.areEqual(this.recaptchaToken, initialRegisterContext.recaptchaToken) && Intrinsics.areEqual(this.profile, initialRegisterContext.profile) && this.autogenerateUsername == initialRegisterContext.autogenerateUsername && Intrinsics.areEqual(this.metadata, initialRegisterContext.metadata);
        }

        public final boolean getAutogenerateUsername() {
            return this.autogenerateUsername;
        }

        @NotNull
        public final String getCodeChallenge() {
            return this.codeChallenge;
        }

        @NotNull
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        @NotNull
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final List<String> getLegalAssertions() {
            return this.legalAssertions;
        }

        @Nullable
        public final List<RegisterMarketingInput> getMarketing() {
            return this.marketing;
        }

        @Nullable
        public final RegisterMetadataInput getMetadata() {
            return this.metadata;
        }

        @NotNull
        public final String getPassword() {
            return this.password;
        }

        @Nullable
        public final RegisterProfileInput getProfile() {
            return this.profile;
        }

        @Nullable
        public final String getRecaptchaToken() {
            return this.recaptchaToken;
        }

        public int hashCode() {
            int iHashCode = ((((((this.email.hashCode() * 31) + this.password.hashCode()) * 31) + this.codeVerifier.hashCode()) * 31) + this.codeChallenge.hashCode()) * 31;
            List<String> list = this.legalAssertions;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<RegisterMarketingInput> list2 = this.marketing;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str = this.recaptchaToken;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            RegisterProfileInput registerProfileInput = this.profile;
            int iHashCode5 = (((iHashCode4 + (registerProfileInput == null ? 0 : registerProfileInput.hashCode())) * 31) + Boolean.hashCode(this.autogenerateUsername)) * 31;
            RegisterMetadataInput registerMetadataInput = this.metadata;
            return iHashCode5 + (registerMetadataInput != null ? registerMetadataInput.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InitialRegisterContext(email=" + this.email + ", password=" + this.password + ", codeVerifier=" + this.codeVerifier + ", codeChallenge=" + this.codeChallenge + ", legalAssertions=" + this.legalAssertions + ", marketing=" + this.marketing + ", recaptchaToken=" + this.recaptchaToken + ", profile=" + this.profile + ", autogenerateUsername=" + this.autogenerateUsername + ", metadata=" + this.metadata + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitialRegisterContext(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable List<String> list, @Nullable List<RegisterMarketingInput> list2, @Nullable String str5, @Nullable RegisterProfileInput registerProfileInput, boolean z, @Nullable RegisterMetadataInput registerMetadataInput) {
            super(null);
            Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.EMAIL);
            Intrinsics.checkNotNullParameter(str2, "password");
            Intrinsics.checkNotNullParameter(str3, "codeVerifier");
            Intrinsics.checkNotNullParameter(str4, "codeChallenge");
            this.email = str;
            this.password = str2;
            this.codeVerifier = str3;
            this.codeChallenge = str4;
            this.legalAssertions = list;
            this.marketing = list2;
            this.recaptchaToken = str5;
            this.profile = registerProfileInput;
            this.autogenerateUsername = z;
            this.metadata = registerMetadataInput;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$LoginPerformed;", "Lcom/disney/id/android/core/oidc/OIDCState;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "idToken", C4Constants.LogDomain.DEFAULT, "interactionToken", "<init>", "(Lcom/disney/id/android/core/guest/GuestWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getIdToken", "()Ljava/lang/String;", "getInteractionToken", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class LoginPerformed extends OIDCState {
        public static final int $stable = 8;

        @Nullable
        private final GuestWrapper guest;

        @NotNull
        private final String idToken;

        @NotNull
        private final String interactionToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginPerformed(@Nullable GuestWrapper guestWrapper, @NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "idToken");
            Intrinsics.checkNotNullParameter(str2, "interactionToken");
            this.guest = guestWrapper;
            this.idToken = str;
            this.interactionToken = str2;
        }

        public static /* synthetic */ LoginPerformed copy$default(LoginPerformed loginPerformed, GuestWrapper guestWrapper, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                guestWrapper = loginPerformed.guest;
            }
            if ((i & 2) != 0) {
                str = loginPerformed.idToken;
            }
            if ((i & 4) != 0) {
                str2 = loginPerformed.interactionToken;
            }
            return loginPerformed.copy(guestWrapper, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIdToken() {
            return this.idToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final LoginPerformed copy(@Nullable GuestWrapper guest, @NotNull String idToken, @NotNull String interactionToken) {
            Intrinsics.checkNotNullParameter(idToken, "idToken");
            Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
            return new LoginPerformed(guest, idToken, interactionToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginPerformed)) {
                return false;
            }
            LoginPerformed loginPerformed = (LoginPerformed) other;
            return Intrinsics.areEqual(this.guest, loginPerformed.guest) && Intrinsics.areEqual(this.idToken, loginPerformed.idToken) && Intrinsics.areEqual(this.interactionToken, loginPerformed.interactionToken);
        }

        @Nullable
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        public final String getIdToken() {
            return this.idToken;
        }

        @NotNull
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        public int hashCode() {
            GuestWrapper guestWrapper = this.guest;
            return ((((guestWrapper == null ? 0 : guestWrapper.hashCode()) * 31) + this.idToken.hashCode()) * 31) + this.interactionToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoginPerformed(guest=" + this.guest + ", idToken=" + this.idToken + ", interactionToken=" + this.interactionToken + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$MigratedToken;", "Lcom/disney/id/android/core/oidc/OIDCState;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "ssoIdToken", C4Constants.LogDomain.DEFAULT, "interactionToken", "<init>", "(Lcom/disney/id/android/core/guest/GuestWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getSsoIdToken", "()Ljava/lang/String;", "getInteractionToken", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class MigratedToken extends OIDCState {
        public static final int $stable = 8;

        @Nullable
        private final GuestWrapper guest;

        @NotNull
        private final String interactionToken;

        @NotNull
        private final String ssoIdToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MigratedToken(@Nullable GuestWrapper guestWrapper, @NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "ssoIdToken");
            Intrinsics.checkNotNullParameter(str2, "interactionToken");
            this.guest = guestWrapper;
            this.ssoIdToken = str;
            this.interactionToken = str2;
        }

        public static /* synthetic */ MigratedToken copy$default(MigratedToken migratedToken, GuestWrapper guestWrapper, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                guestWrapper = migratedToken.guest;
            }
            if ((i & 2) != 0) {
                str = migratedToken.ssoIdToken;
            }
            if ((i & 4) != 0) {
                str2 = migratedToken.interactionToken;
            }
            return migratedToken.copy(guestWrapper, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSsoIdToken() {
            return this.ssoIdToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final MigratedToken copy(@Nullable GuestWrapper guest, @NotNull String ssoIdToken, @NotNull String interactionToken) {
            Intrinsics.checkNotNullParameter(ssoIdToken, "ssoIdToken");
            Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
            return new MigratedToken(guest, ssoIdToken, interactionToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MigratedToken)) {
                return false;
            }
            MigratedToken migratedToken = (MigratedToken) other;
            return Intrinsics.areEqual(this.guest, migratedToken.guest) && Intrinsics.areEqual(this.ssoIdToken, migratedToken.ssoIdToken) && Intrinsics.areEqual(this.interactionToken, migratedToken.interactionToken);
        }

        @Nullable
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final String getSsoIdToken() {
            return this.ssoIdToken;
        }

        public int hashCode() {
            GuestWrapper guestWrapper = this.guest;
            return ((((guestWrapper == null ? 0 : guestWrapper.hashCode()) * 31) + this.ssoIdToken.hashCode()) * 31) + this.interactionToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "MigratedToken(guest=" + this.guest + ", ssoIdToken=" + this.ssoIdToken + ", interactionToken=" + this.interactionToken + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$OtpAuthorized;", "Lcom/disney/id/android/core/oidc/OIDCState;", "idpIdToken", C4Constants.LogDomain.DEFAULT, "interactionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIdpIdToken", "()Ljava/lang/String;", "getInteractionToken", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class OtpAuthorized extends OIDCState {
        public static final int $stable = 0;

        @NotNull
        private final String idpIdToken;

        @NotNull
        private final String interactionToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OtpAuthorized(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "idpIdToken");
            Intrinsics.checkNotNullParameter(str2, "interactionToken");
            this.idpIdToken = str;
            this.interactionToken = str2;
        }

        public static /* synthetic */ OtpAuthorized copy$default(OtpAuthorized otpAuthorized, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = otpAuthorized.idpIdToken;
            }
            if ((i & 2) != 0) {
                str2 = otpAuthorized.interactionToken;
            }
            return otpAuthorized.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdpIdToken() {
            return this.idpIdToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final OtpAuthorized copy(@NotNull String idpIdToken, @NotNull String interactionToken) {
            Intrinsics.checkNotNullParameter(idpIdToken, "idpIdToken");
            Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
            return new OtpAuthorized(idpIdToken, interactionToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtpAuthorized)) {
                return false;
            }
            OtpAuthorized otpAuthorized = (OtpAuthorized) other;
            return Intrinsics.areEqual(this.idpIdToken, otpAuthorized.idpIdToken) && Intrinsics.areEqual(this.interactionToken, otpAuthorized.interactionToken);
        }

        @NotNull
        public final String getIdpIdToken() {
            return this.idpIdToken;
        }

        @NotNull
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        public int hashCode() {
            return (this.idpIdToken.hashCode() * 31) + this.interactionToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "OtpAuthorized(idpIdToken=" + this.idpIdToken + ", interactionToken=" + this.interactionToken + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCState$RegisterPerformed;", "Lcom/disney/id/android/core/oidc/OIDCState;", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/GuestWrapper;", "idToken", C4Constants.LogDomain.DEFAULT, "interactionToken", "<init>", "(Lcom/disney/id/android/core/guest/GuestWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getGuest", "()Lcom/disney/id/android/core/guest/GuestWrapper;", "getIdToken", "()Ljava/lang/String;", "getInteractionToken", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class RegisterPerformed extends OIDCState {
        public static final int $stable = 8;

        @Nullable
        private final GuestWrapper guest;

        @NotNull
        private final String idToken;

        @NotNull
        private final String interactionToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterPerformed(@Nullable GuestWrapper guestWrapper, @NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "idToken");
            Intrinsics.checkNotNullParameter(str2, "interactionToken");
            this.guest = guestWrapper;
            this.idToken = str;
            this.interactionToken = str2;
        }

        public static /* synthetic */ RegisterPerformed copy$default(RegisterPerformed registerPerformed, GuestWrapper guestWrapper, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                guestWrapper = registerPerformed.guest;
            }
            if ((i & 2) != 0) {
                str = registerPerformed.idToken;
            }
            if ((i & 4) != 0) {
                str2 = registerPerformed.interactionToken;
            }
            return registerPerformed.copy(guestWrapper, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIdToken() {
            return this.idToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        @NotNull
        public final RegisterPerformed copy(@Nullable GuestWrapper guest, @NotNull String idToken, @NotNull String interactionToken) {
            Intrinsics.checkNotNullParameter(idToken, "idToken");
            Intrinsics.checkNotNullParameter(interactionToken, "interactionToken");
            return new RegisterPerformed(guest, idToken, interactionToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterPerformed)) {
                return false;
            }
            RegisterPerformed registerPerformed = (RegisterPerformed) other;
            return Intrinsics.areEqual(this.guest, registerPerformed.guest) && Intrinsics.areEqual(this.idToken, registerPerformed.idToken) && Intrinsics.areEqual(this.interactionToken, registerPerformed.interactionToken);
        }

        @Nullable
        public final GuestWrapper getGuest() {
            return this.guest;
        }

        @NotNull
        public final String getIdToken() {
            return this.idToken;
        }

        @NotNull
        public final String getInteractionToken() {
            return this.interactionToken;
        }

        public int hashCode() {
            GuestWrapper guestWrapper = this.guest;
            return ((((guestWrapper == null ? 0 : guestWrapper.hashCode()) * 31) + this.idToken.hashCode()) * 31) + this.interactionToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegisterPerformed(guest=" + this.guest + ", idToken=" + this.idToken + ", interactionToken=" + this.interactionToken + ")";
        }
    }

    public /* synthetic */ OIDCState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OIDCState() {
    }
}
