package com.disney.wdpro.reservation_mods.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bJ\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H'¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;", "", "getCookies", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$CookiesEvent;", "refreshToken", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;", "CookiesEvent", "RefreshTokenInfo", "RefreshTokenEvent", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CancelReservationManager {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$CookiesEvent;", "Lcom/disney/wdpro/commons/t;", "", "", "<init>", "()V", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CookiesEvent extends t<Map<String, String>> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenInfo;", "<init>", "()V", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RefreshTokenEvent extends t<RefreshTokenInfo> {
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenInfo;", "", "loggedIn", "", "token", "", "refreshToken", "jwtToken", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoggedIn", "()Z", "getToken", "()Ljava/lang/String;", "getRefreshToken", "getJwtToken", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RefreshTokenInfo {

        @Nullable
        private final String jwtToken;
        private final boolean loggedIn;

        @Nullable
        private final String refreshToken;

        @Nullable
        private final String token;

        public RefreshTokenInfo(boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.loggedIn = z;
            this.token = str;
            this.refreshToken = str2;
            this.jwtToken = str3;
        }

        public static /* synthetic */ RefreshTokenInfo copy$default(RefreshTokenInfo refreshTokenInfo, boolean z, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = refreshTokenInfo.loggedIn;
            }
            if ((i & 2) != 0) {
                str = refreshTokenInfo.token;
            }
            if ((i & 4) != 0) {
                str2 = refreshTokenInfo.refreshToken;
            }
            if ((i & 8) != 0) {
                str3 = refreshTokenInfo.jwtToken;
            }
            return refreshTokenInfo.copy(z, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoggedIn() {
            return this.loggedIn;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJwtToken() {
            return this.jwtToken;
        }

        @NotNull
        public final RefreshTokenInfo copy(boolean loggedIn, @Nullable String token, @Nullable String refreshToken, @Nullable String jwtToken) {
            return new RefreshTokenInfo(loggedIn, token, refreshToken, jwtToken);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshTokenInfo)) {
                return false;
            }
            RefreshTokenInfo refreshTokenInfo = (RefreshTokenInfo) other;
            return this.loggedIn == refreshTokenInfo.loggedIn && Intrinsics.areEqual(this.token, refreshTokenInfo.token) && Intrinsics.areEqual(this.refreshToken, refreshTokenInfo.refreshToken) && Intrinsics.areEqual(this.jwtToken, refreshTokenInfo.jwtToken);
        }

        @Nullable
        public final String getJwtToken() {
            return this.jwtToken;
        }

        public final boolean getLoggedIn() {
            return this.loggedIn;
        }

        @Nullable
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        @Nullable
        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loggedIn) * 31;
            String str = this.token;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.refreshToken;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jwtToken;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RefreshTokenInfo(loggedIn=" + this.loggedIn + ", token=" + this.token + ", refreshToken=" + this.refreshToken + ", jwtToken=" + this.jwtToken + ")";
        }
    }

    @UIEvent
    @NotNull
    CookiesEvent getCookies();

    @UIEvent
    @NotNull
    RefreshTokenEvent refreshToken();
}
