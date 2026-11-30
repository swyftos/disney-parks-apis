package com.salesforce.android.smi.network.data.domain.auth;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwsHeader;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SigningKeyResolverAdapter;
import java.security.Key;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BE\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007J\b\u0010 \u001a\u0004\u0018\u00010\u0007J\b\u0010!\u001a\u00020\u0007H\u0016J\r\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003JS\u0010)\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019¨\u0006/"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "", "header", "Lio/jsonwebtoken/JwsHeader;", "claims", "Lio/jsonwebtoken/Claims;", "rawJwt", "", "refreshToken", "lastEventId", "isAuthenticated", "", "isPersisted", "<init>", "(Lio/jsonwebtoken/JwsHeader;Lio/jsonwebtoken/Claims;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getHeader", "()Lio/jsonwebtoken/JwsHeader;", "getClaims", "()Lio/jsonwebtoken/Claims;", "getRawJwt", "()Ljava/lang/String;", "getRefreshToken", "getLastEventId", "setLastEventId", "(Ljava/lang/String;)V", "()Z", "isExpired", "isVersionEqual", "version", "getDeveloperName", "getChannelAddressId", "getClientId", "getCapabilitiesVersion", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Auth {

    @NotNull
    public static final String CAPABILITIES_KEY = "capabilitiesVersion";

    @NotNull
    public static final String CHANNEL_ADD_ID = "channelAddId";

    @NotNull
    public static final String CLIENT_ID = "clientId";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEVELOPER_NAME = "clientId";

    @NotNull
    private final Claims claims;

    @NotNull
    private final JwsHeader<?> header;
    private final boolean isAuthenticated;
    private final boolean isPersisted;

    @NotNull
    private String lastEventId;

    @NotNull
    private final String rawJwt;

    @NotNull
    private final String refreshToken;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u001a\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/auth/Auth$Companion;", "", "<init>", "()V", "parseJwt", "Lcom/salesforce/android/smi/network/data/domain/auth/Auth;", "jwt", "", "refreshToken", "lastEventId", "isAuthenticated", "", "isPersisted", "validateHeader", "Lio/jsonwebtoken/JwsHeader;", "header", "validateClaims", "Lio/jsonwebtoken/Claims;", "claims", "CAPABILITIES_KEY", "DEVELOPER_NAME", "CHANNEL_ADD_ID", "CLIENT_ID", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAuth.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Auth.kt\ncom/salesforce/android/smi/network/data/domain/auth/Auth$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Auth parseJwt$default(Companion companion, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = "0";
            }
            String str4 = str3;
            if ((i & 16) != 0) {
                z2 = true;
            }
            return companion.parseJwt(str, str2, str4, z, z2);
        }

        private final Claims validateClaims(Claims claims) {
            if (claims == null) {
                throw new IllegalStateException("Failed to parse claims");
            }
            if (claims.getSubject() == null) {
                throw new IllegalStateException("Failed to parse subject");
            }
            String subject = claims.getSubject();
            Intrinsics.checkNotNullExpressionValue(subject, "getSubject(...)");
            if (subject.length() > 0) {
                return claims;
            }
            throw new IllegalStateException("Subject must not be empty");
        }

        private final JwsHeader<?> validateHeader(JwsHeader<?> header) {
            if (header != null) {
                return header;
            }
            throw new IllegalStateException("Failed to parse header");
        }

        @NotNull
        public final Auth parseJwt(@NotNull String jwt, @NotNull String refreshToken, @NotNull String lastEventId, boolean isAuthenticated, boolean isPersisted) throws Exception {
            Intrinsics.checkNotNullParameter(jwt, "jwt");
            Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
            Intrinsics.checkNotNullParameter(lastEventId, "lastEventId");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                Jwts.parserBuilder().setSigningKeyResolver(new SigningKeyResolverAdapter() { // from class: com.salesforce.android.smi.network.data.domain.auth.Auth$Companion$parseJwt$1
                    public Key resolveSigningKey(JwsHeader<?> parsedHeader, Claims parsedClaims) {
                        Intrinsics.checkNotNullParameter(parsedHeader, "parsedHeader");
                        objectRef.element = parsedHeader;
                        objectRef2.element = parsedClaims;
                        return null;
                    }
                }).build().parseClaimsJws(jwt);
            } catch (Exception e) {
                if (e instanceof MalformedJwtException) {
                    throw e;
                }
            }
            return new Auth(validateHeader((JwsHeader) objectRef.element), validateClaims((Claims) objectRef2.element), jwt, refreshToken, lastEventId, isAuthenticated, isPersisted);
        }

        private Companion() {
        }
    }

    public Auth(@NotNull JwsHeader<?> jwsHeader, @NotNull Claims claims, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(jwsHeader, "header");
        Intrinsics.checkNotNullParameter(claims, "claims");
        Intrinsics.checkNotNullParameter(str, "rawJwt");
        Intrinsics.checkNotNullParameter(str2, "refreshToken");
        Intrinsics.checkNotNullParameter(str3, "lastEventId");
        this.header = jwsHeader;
        this.claims = claims;
        this.rawJwt = str;
        this.refreshToken = str2;
        this.lastEventId = str3;
        this.isAuthenticated = z;
        this.isPersisted = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Auth copy$default(Auth auth, JwsHeader jwsHeader, Claims claims, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            jwsHeader = auth.header;
        }
        if ((i & 2) != 0) {
            claims = auth.claims;
        }
        if ((i & 4) != 0) {
            str = auth.rawJwt;
        }
        if ((i & 8) != 0) {
            str2 = auth.refreshToken;
        }
        if ((i & 16) != 0) {
            str3 = auth.lastEventId;
        }
        if ((i & 32) != 0) {
            z = auth.isAuthenticated;
        }
        if ((i & 64) != 0) {
            z2 = auth.isPersisted;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str4 = str3;
        String str5 = str;
        return auth.copy(jwsHeader, claims, str5, str2, str4, z3, z4);
    }

    @NotNull
    public final JwsHeader<?> component1() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Claims getClaims() {
        return this.claims;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRawJwt() {
        return this.rawJwt;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastEventId() {
        return this.lastEventId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAuthenticated() {
        return this.isAuthenticated;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPersisted() {
        return this.isPersisted;
    }

    @NotNull
    public final Auth copy(@NotNull JwsHeader<?> header, @NotNull Claims claims, @NotNull String rawJwt, @NotNull String refreshToken, @NotNull String lastEventId, boolean isAuthenticated, boolean isPersisted) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(claims, "claims");
        Intrinsics.checkNotNullParameter(rawJwt, "rawJwt");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(lastEventId, "lastEventId");
        return new Auth(header, claims, rawJwt, refreshToken, lastEventId, isAuthenticated, isPersisted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Auth)) {
            return false;
        }
        Auth auth = (Auth) other;
        return Intrinsics.areEqual(this.header, auth.header) && Intrinsics.areEqual(this.claims, auth.claims) && Intrinsics.areEqual(this.rawJwt, auth.rawJwt) && Intrinsics.areEqual(this.refreshToken, auth.refreshToken) && Intrinsics.areEqual(this.lastEventId, auth.lastEventId) && this.isAuthenticated == auth.isAuthenticated && this.isPersisted == auth.isPersisted;
    }

    @Nullable
    public final String getCapabilitiesVersion() {
        return (String) this.claims.get(CAPABILITIES_KEY, String.class);
    }

    @Nullable
    public final String getChannelAddressId() {
        return (String) this.claims.get(CHANNEL_ADD_ID, String.class);
    }

    @NotNull
    public final Claims getClaims() {
        return this.claims;
    }

    @Nullable
    public final String getClientId() {
        return (String) this.claims.get("clientId", String.class);
    }

    @NotNull
    public final String getDeveloperName() {
        List listSplit$default;
        String str;
        String str2 = (String) this.claims.get("clientId", String.class);
        return (str2 == null || (listSplit$default = StringsKt.split$default(str2, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) ? "Unknown" : str;
    }

    @NotNull
    public final JwsHeader<?> getHeader() {
        return this.header;
    }

    @NotNull
    public final String getLastEventId() {
        return this.lastEventId;
    }

    @NotNull
    public final String getRawJwt() {
        return this.rawJwt;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public int hashCode() {
        return (((((((((((this.header.hashCode() * 31) + this.claims.hashCode()) * 31) + this.rawJwt.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + this.lastEventId.hashCode()) * 31) + Boolean.hashCode(this.isAuthenticated)) * 31) + Boolean.hashCode(this.isPersisted);
    }

    public final boolean isAuthenticated() {
        return this.isAuthenticated;
    }

    public final boolean isExpired() {
        return this.claims.getExpiration().getTime() < new Date().getTime();
    }

    public final boolean isPersisted() {
        return this.isPersisted;
    }

    public final boolean isVersionEqual(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String capabilitiesVersion = getCapabilitiesVersion();
        if (capabilitiesVersion != null) {
            return capabilitiesVersion.equals(version);
        }
        return false;
    }

    public final void setLastEventId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastEventId = str;
    }

    @NotNull
    public String toString() {
        Date expiration = this.claims.getExpiration();
        long time = ((expiration != null ? expiration.getTime() : 0L) - new Date().getTime()) / ((long) ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE);
        return "Auth(isExpired=" + isExpired() + ", expiresIn=" + time + "s, isAuthenticated=" + this.isAuthenticated + ", isPersisted=" + this.isPersisted + ", capabilitiesVersion=" + getCapabilitiesVersion() + ")";
    }

    public /* synthetic */ Auth(JwsHeader jwsHeader, Claims claims, String str, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jwsHeader, claims, str, str2, str3, z, (i & 64) != 0 ? true : z2);
    }
}
