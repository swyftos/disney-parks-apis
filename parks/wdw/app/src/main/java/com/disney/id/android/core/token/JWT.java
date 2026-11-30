package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001.B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u001cR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0013\u0010!\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\nR\u0013\u0010#\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/disney/id/android/core/token/JWT;", C4Constants.LogDomain.DEFAULT, "payload", "Lcom/disney/id/android/core/token/JWT$Payload;", "headerIssuer", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/token/JWT$Payload;Ljava/lang/String;)V", "subject", "getSubject", "()Ljava/lang/String;", "authMethodsRefs", C4Constants.LogDomain.DEFAULT, "getAuthMethodsRefs", "()Ljava/util/List;", "issuer", "getIssuer", "clientID", "getClientID", "sessionID", "getSessionID", "audience", "getAudience", "scope", "getScope", "authContextRef", "getAuthContextRef", "authTime", C4Constants.LogDomain.DEFAULT, "getAuthTime", "()Ljava/lang/Long;", "expiration", "getExpiration", "jwtID", "getJwtID", OneIDRecoveryContext.CREATED_AT, "getCreatedAt", "aalLevel", "Lcom/disney/id/android/core/token/AALLevel;", "getAalLevel", "()Lcom/disney/id/android/core/token/AALLevel;", "isExpired", C4Constants.LogDomain.DEFAULT, "bufferSeconds", C4Constants.LogDomain.DEFAULT, "nowMillis", "Payload", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class JWT {
    public static final int $stable = 8;

    @SerializedName("headerIssuer")
    @Nullable
    private final String headerIssuer;

    @SerializedName("payload")
    @Nullable
    private final Payload payload;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ¶\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001e¨\u00067"}, d2 = {"Lcom/disney/id/android/core/token/JWT$Payload;", C4Constants.LogDomain.DEFAULT, "sub", C4Constants.LogDomain.DEFAULT, "amr", C4Constants.LogDomain.DEFAULT, "iss", "clientID", "sid", "aud", "scp", "acr", "authTime", C4Constants.LogDomain.DEFAULT, UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY, "jti", "iat", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V", "getSub", "()Ljava/lang/String;", "getAmr", "()Ljava/util/List;", "getIss", "getClientID", "getSid", "getAud", "getScp", "getAcr", "getAuthTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExp", "getJti", "getIat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Lcom/disney/id/android/core/token/JWT$Payload;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Payload {
        public static final int $stable = 8;

        @SerializedName("acr")
        @Nullable
        private final List<String> acr;

        @SerializedName("amr")
        @Nullable
        private final List<String> amr;

        @SerializedName("aud")
        @Nullable
        private final List<String> aud;

        @SerializedName("auth_time")
        @Nullable
        private final Long authTime;

        @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID)
        @Nullable
        private final String clientID;

        @SerializedName(UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY)
        @Nullable
        private final Long exp;

        @SerializedName("iat")
        @Nullable
        private final Long iat;

        @SerializedName("iss")
        @Nullable
        private final String iss;

        @SerializedName("jti")
        @Nullable
        private final String jti;

        @SerializedName("scp")
        @Nullable
        private final List<String> scp;

        @SerializedName("sid")
        @Nullable
        private final String sid;

        @SerializedName("sub")
        @Nullable
        private final String sub;

        public Payload(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable Long l, @Nullable Long l2, @Nullable String str5, @Nullable Long l3) {
            this.sub = str;
            this.amr = list;
            this.iss = str2;
            this.clientID = str3;
            this.sid = str4;
            this.aud = list2;
            this.scp = list3;
            this.acr = list4;
            this.authTime = l;
            this.exp = l2;
            this.jti = str5;
            this.iat = l3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Payload copy$default(Payload payload, String str, List list, String str2, String str3, String str4, List list2, List list3, List list4, Long l, Long l2, String str5, Long l3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = payload.sub;
            }
            if ((i & 2) != 0) {
                list = payload.amr;
            }
            if ((i & 4) != 0) {
                str2 = payload.iss;
            }
            if ((i & 8) != 0) {
                str3 = payload.clientID;
            }
            if ((i & 16) != 0) {
                str4 = payload.sid;
            }
            if ((i & 32) != 0) {
                list2 = payload.aud;
            }
            if ((i & 64) != 0) {
                list3 = payload.scp;
            }
            if ((i & 128) != 0) {
                list4 = payload.acr;
            }
            if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
                l = payload.authTime;
            }
            if ((i & 512) != 0) {
                l2 = payload.exp;
            }
            if ((i & 1024) != 0) {
                str5 = payload.jti;
            }
            if ((i & 2048) != 0) {
                l3 = payload.iat;
            }
            String str6 = str5;
            Long l4 = l3;
            Long l5 = l;
            Long l6 = l2;
            List list5 = list3;
            List list6 = list4;
            String str7 = str4;
            List list7 = list2;
            return payload.copy(str, list, str2, str3, str7, list7, list5, list6, l5, l6, str6, l4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSub() {
            return this.sub;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Long getExp() {
            return this.exp;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getJti() {
            return this.jti;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Long getIat() {
            return this.iat;
        }

        @Nullable
        public final List<String> component2() {
            return this.amr;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIss() {
            return this.iss;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getClientID() {
            return this.clientID;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSid() {
            return this.sid;
        }

        @Nullable
        public final List<String> component6() {
            return this.aud;
        }

        @Nullable
        public final List<String> component7() {
            return this.scp;
        }

        @Nullable
        public final List<String> component8() {
            return this.acr;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Long getAuthTime() {
            return this.authTime;
        }

        @NotNull
        public final Payload copy(@Nullable String sub, @Nullable List<String> amr, @Nullable String iss, @Nullable String clientID, @Nullable String sid, @Nullable List<String> aud, @Nullable List<String> scp, @Nullable List<String> acr, @Nullable Long authTime, @Nullable Long exp, @Nullable String jti, @Nullable Long iat) {
            return new Payload(sub, amr, iss, clientID, sid, aud, scp, acr, authTime, exp, jti, iat);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.sub, payload.sub) && Intrinsics.areEqual(this.amr, payload.amr) && Intrinsics.areEqual(this.iss, payload.iss) && Intrinsics.areEqual(this.clientID, payload.clientID) && Intrinsics.areEqual(this.sid, payload.sid) && Intrinsics.areEqual(this.aud, payload.aud) && Intrinsics.areEqual(this.scp, payload.scp) && Intrinsics.areEqual(this.acr, payload.acr) && Intrinsics.areEqual(this.authTime, payload.authTime) && Intrinsics.areEqual(this.exp, payload.exp) && Intrinsics.areEqual(this.jti, payload.jti) && Intrinsics.areEqual(this.iat, payload.iat);
        }

        @Nullable
        public final List<String> getAcr() {
            return this.acr;
        }

        @Nullable
        public final List<String> getAmr() {
            return this.amr;
        }

        @Nullable
        public final List<String> getAud() {
            return this.aud;
        }

        @Nullable
        public final Long getAuthTime() {
            return this.authTime;
        }

        @Nullable
        public final String getClientID() {
            return this.clientID;
        }

        @Nullable
        public final Long getExp() {
            return this.exp;
        }

        @Nullable
        public final Long getIat() {
            return this.iat;
        }

        @Nullable
        public final String getIss() {
            return this.iss;
        }

        @Nullable
        public final String getJti() {
            return this.jti;
        }

        @Nullable
        public final List<String> getScp() {
            return this.scp;
        }

        @Nullable
        public final String getSid() {
            return this.sid;
        }

        @Nullable
        public final String getSub() {
            return this.sub;
        }

        public int hashCode() {
            String str = this.sub;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.amr;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.iss;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.clientID;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sid;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<String> list2 = this.aud;
            int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.scp;
            int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<String> list4 = this.acr;
            int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
            Long l = this.authTime;
            int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.exp;
            int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
            String str5 = this.jti;
            int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Long l3 = this.iat;
            return iHashCode11 + (l3 != null ? l3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Payload(sub=" + this.sub + ", amr=" + this.amr + ", iss=" + this.iss + ", clientID=" + this.clientID + ", sid=" + this.sid + ", aud=" + this.aud + ", scp=" + this.scp + ", acr=" + this.acr + ", authTime=" + this.authTime + ", exp=" + this.exp + ", jti=" + this.jti + ", iat=" + this.iat + ")";
        }
    }

    public JWT(@Nullable Payload payload, @Nullable String str) {
        this.payload = payload;
        this.headerIssuer = str;
    }

    public static /* synthetic */ boolean isExpired$default(JWT jwt, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 60;
        }
        if ((i2 & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return jwt.isExpired(i, j);
    }

    @NotNull
    public final AALLevel getAalLevel() {
        List<String> authContextRef = getAuthContextRef();
        if (authContextRef == null) {
            return AALLevel.UNKNOWN;
        }
        AALLevel aALLevel = AALLevel.AAL2;
        if (authContextRef.contains(aALLevel.getUrn())) {
            return aALLevel;
        }
        AALLevel aALLevel2 = AALLevel.AAL1;
        return authContextRef.contains(aALLevel2.getUrn()) ? aALLevel2 : AALLevel.UNKNOWN;
    }

    @Nullable
    public final List<String> getAudience() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getAud();
        }
        return null;
    }

    @Nullable
    public final List<String> getAuthContextRef() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getAcr();
        }
        return null;
    }

    @Nullable
    public final List<String> getAuthMethodsRefs() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getAmr();
        }
        return null;
    }

    @Nullable
    public final Long getAuthTime() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getAuthTime();
        }
        return null;
    }

    @Nullable
    public final String getClientID() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getClientID();
        }
        return null;
    }

    @Nullable
    public final Long getCreatedAt() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getIat();
        }
        return null;
    }

    @Nullable
    public final Long getExpiration() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getExp();
        }
        return null;
    }

    @Nullable
    public final String getIssuer() {
        String iss;
        Payload payload = this.payload;
        return (payload == null || (iss = payload.getIss()) == null) ? this.headerIssuer : iss;
    }

    @Nullable
    public final String getJwtID() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getJti();
        }
        return null;
    }

    @Nullable
    public final List<String> getScope() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getScp();
        }
        return null;
    }

    @Nullable
    public final String getSessionID() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getSid();
        }
        return null;
    }

    @Nullable
    public final String getSubject() {
        Payload payload = this.payload;
        if (payload != null) {
            return payload.getSub();
        }
        return null;
    }

    public final boolean isExpired(int bufferSeconds, long nowMillis) {
        Long expiration = getExpiration();
        if (expiration != null) {
            return nowMillis + ((long) (bufferSeconds * C4Constants.WebSocketError.NORMAL)) >= expiration.longValue() * ((long) C4Constants.WebSocketError.NORMAL);
        }
        return true;
    }

    public /* synthetic */ JWT(Payload payload, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payload, (i & 2) != 0 ? null : str);
    }
}
