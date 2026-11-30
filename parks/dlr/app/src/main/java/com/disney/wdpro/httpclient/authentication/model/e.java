package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.httpclient.i0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0004\u001d\"\u001f\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010!\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010#\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0013\u0010%\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0013\u0010)\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0011\u0010+\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0012R\u0011\u0010-\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010\u0012R\u0011\u0010/\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010\u0012R\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010\u0012R\u0011\u00103\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b2\u0010\u0012R\u0011\u00105\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b4\u0010\u0012R\u0011\u00107\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b6\u0010\u0012R\u0011\u00109\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b8\u0010\u0012R\u0011\u0010;\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b:\u0010\u0012R\u0011\u0010=\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b<\u0010\u0012R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/e;", "Lcom/disney/wdpro/httpclient/i0;", "Ljava/io/Serializable;", "<init>", "()V", "", "code", "", "j", "(Ljava/lang/String;)Z", "", "Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "a", "(Ljava/lang/String;)Ljava/util/List;", "inputName", "k", "(Ljava/lang/String;Ljava/lang/String;)Z", "l", "()Z", "getErrorByCode", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "Lcom/disney/wdpro/httpclient/authentication/model/e$b;", "data", "Lcom/disney/wdpro/httpclient/authentication/model/e$b;", "Lcom/disney/wdpro/httpclient/authentication/model/f;", "error", "Lcom/disney/wdpro/httpclient/authentication/model/f;", "d", "()Lcom/disney/wdpro/httpclient/authentication/model/f;", "b", "()Ljava/lang/String;", "accessToken", "c", "accessTokenTTL", "h", "refreshToken", "i", "swid", "f", "jwt", "p", "isAuthenticated", "m", "isAccountLocked", "n", "isAccountSecurityLocked", "w", "isPasswordUpgradeNeeded", "v", "isLegalAcceptanceMissing", "s", "isFirstNameMissing", "t", "isLastNameMissing", "r", "isDOBMissing", "o", "isAddressMissing", "q", "isBillingAddressMissing", "g", "()Ljava/util/List;", "marketingOptInErrors", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginResponse.kt\ncom/disney/wdpro/httpclient/authentication/model/LoginResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n774#2:296\n865#2,2:297\n*S KotlinDebug\n*F\n+ 1 LoginResponse.kt\ncom/disney/wdpro/httpclient/authentication/model/LoginResponse\n*L\n179#1:296\n179#1:297,2\n*E\n"})
public final class e extends i0 implements Serializable {

    @NotNull
    private static final String ACCOUNT_LOCKED_OUT = "AUTHORIZATION_ACCOUNT_LOCKED_OUT";

    @NotNull
    private static final String ACCOUNT_SECURITY_LOCKED_OUT = "AUTHORIZATION_ACCOUNT_SECURITY_LOCKED_OUT";

    @NotNull
    public static final String ADDRESSES_VALUE = "profile.addresses";

    @NotNull
    private static final String ADULT = "ADULT";

    @NotNull
    private static final String AUTHORIZATION_CREDENTIALS = "AUTHORIZATION_CREDENTIALS";

    @NotNull
    public static final String BILLING_ADDRESS_VALUE = "profile.addresses.type.BILLING";

    @NotNull
    public static final String DATE_OF_BIRTH_VALUE = "profile.dateOfBirth";

    @NotNull
    public static final String FIRST_NAME_VALUE = "profile.firstName";

    @NotNull
    private static final String GUEST_GATED_AGEBAND = "GUEST_GATED_AGEBAND";

    @NotNull
    private static final String INPUT_PASSWORD_MISSING_CHARS_CODE = "INVALID_VALUE_PASSWORD_MISSING_EXPECTED_CHARS";

    @NotNull
    private static final String INVALID_VALUE_PASSWORD_SIZE = "INVALID_VALUE_PASSWORD_SIZE";

    @NotNull
    private static final String INVALID_VALUE_PASSWORD_TOO_COMMON = "INVALID_VALUE_PASSWORD_TOO_COMMON";

    @NotNull
    public static final String LAST_NAME_VALUE = "profile.lastName";

    @NotNull
    private static final String LEGAL_CODE = "PPU_LEGAL";

    @NotNull
    private static final String MISSING_VALUE = "MISSING_VALUE";

    @NotNull
    private static final String PPU_MARKETING_ERROR = "PPU_MARKETING";

    @NotNull
    private static final String PPU_SECURITY_ERROR = "PPU_SECURITY";
    private static final long serialVersionUID = 1;

    @Nullable
    private final b data;

    @Nullable
    private final f error;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/e$b;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/httpclient/authentication/model/e$d;", "token", "Lcom/disney/wdpro/httpclient/authentication/model/e$d;", "Lcom/disney/wdpro/httpclient/authentication/model/e$c;", "profile", "Lcom/disney/wdpro/httpclient/authentication/model/e$c;", "", "jwt", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "a", "accessToken", "c", "refreshToken", "e", "tTL", "d", "swid", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Serializable {
        private static final long serialVersionUID = 1;

        @Nullable
        private final String jwt;

        @Nullable
        private final c profile;

        @Nullable
        private final d token;

        @Nullable
        public final String a() {
            d dVar = this.token;
            if (dVar != null) {
                return dVar.getAccessToken();
            }
            return null;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getJwt() {
            return this.jwt;
        }

        @Nullable
        public final String c() {
            d dVar = this.token;
            if (dVar != null) {
                return dVar.getRefreshToken();
            }
            return null;
        }

        @Nullable
        public final String d() {
            c cVar = this.profile;
            if (cVar != null) {
                return cVar.getSwid();
            }
            return null;
        }

        @Nullable
        public final String e() {
            d dVar = this.token;
            if (dVar != null) {
                return dVar.getTtl();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/e$c;", "Ljava/io/Serializable;", "", "swid", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", "email", "getEmail", "setEmail", "title", "getTitle", "setTitle", "firstName", "getFirstName", "setFirstName", "middleName", "getMiddleName", "setMiddleName", "lastName", "getLastName", "setLastName", "suffix", "getSuffix", "setSuffix", "ageBand", "getAgeBand", "setAgeBand", "characterVal", "getCharacterVal", "setCharacterVal", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Serializable {
        private static final long serialVersionUID = 1;

        @Nullable
        private String ageBand;

        @Nullable
        private String characterVal;

        @Nullable
        private String email;

        @Nullable
        private String firstName;

        @Nullable
        private String lastName;

        @Nullable
        private String middleName;

        @Nullable
        private String suffix;

        @Nullable
        private String swid;

        @Nullable
        private String title;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/e$d;", "Ljava/io/Serializable;", "", "accessToken", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "refreshToken", "b", "setRefreshToken", "ttl", "c", "setTtl", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName(alternate = {"accessToken"}, value = "access_token")
        @Nullable
        private String accessToken;

        @SerializedName(alternate = {"refreshToken"}, value = "refresh_token")
        @Nullable
        private String refreshToken;

        @Nullable
        private String ttl;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTtl() {
            return this.ttl;
        }
    }

    private final List<f.b> a(String code) {
        List<f.b> listC;
        f fVar = this.error;
        if (fVar == null || (listC = fVar.c()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (Intrinsics.areEqual(((f.b) obj).getCode(), code)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean j(String code) {
        return getErrorByCode(code) != null;
    }

    private final boolean k(String code, String inputName) {
        return e(code, inputName) != null;
    }

    @Nullable
    public final String b() {
        b bVar = this.data;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Nullable
    public final String c() {
        b bVar = this.data;
        if (bVar != null) {
            return bVar.e();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final f getError() {
        return this.error;
    }

    @Nullable
    public final f.b e(@NotNull String code, @NotNull String inputName) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        f fVar = this.error;
        if (fVar != null) {
            return fVar.b(code, inputName);
        }
        return null;
    }

    @Nullable
    public final String f() {
        b bVar = this.data;
        if (bVar != null) {
            return bVar.getJwt();
        }
        return null;
    }

    @NotNull
    public final List<f.b> g() {
        return a(PPU_MARKETING_ERROR);
    }

    @Nullable
    public final f.b getErrorByCode(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        f fVar = this.error;
        if (fVar != null) {
            return fVar.a(code);
        }
        return null;
    }

    @Nullable
    public final String h() {
        b bVar = this.data;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    @NotNull
    public final String i() {
        String strD;
        b bVar = this.data;
        return (bVar == null || (strD = bVar.d()) == null) ? "" : strD;
    }

    public final boolean l() {
        return j(AUTHORIZATION_CREDENTIALS);
    }

    public final boolean m() {
        return j(ACCOUNT_LOCKED_OUT);
    }

    public final boolean n() {
        return j(ACCOUNT_SECURITY_LOCKED_OUT);
    }

    public final boolean o() {
        return k(MISSING_VALUE, ADDRESSES_VALUE);
    }

    public final boolean p() {
        return (b() == null || h() == null || i() == null) ? false : true;
    }

    public final boolean q() {
        return k(MISSING_VALUE, BILLING_ADDRESS_VALUE);
    }

    public final boolean r() {
        return k(MISSING_VALUE, DATE_OF_BIRTH_VALUE);
    }

    public final boolean s() {
        return k(MISSING_VALUE, FIRST_NAME_VALUE);
    }

    public final boolean t() {
        return k(MISSING_VALUE, LAST_NAME_VALUE);
    }

    public final boolean v() {
        return j(LEGAL_CODE);
    }

    public final boolean w() {
        return j(PPU_SECURITY_ERROR) || j(INPUT_PASSWORD_MISSING_CHARS_CODE) || j(INVALID_VALUE_PASSWORD_TOO_COMMON) || j(INVALID_VALUE_PASSWORD_SIZE);
    }
}
