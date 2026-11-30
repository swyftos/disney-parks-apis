package com.coroutines.auth.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/inmobile/auth/api/AuthenticatorSiteConfig;", "", "registrationURL", "", "authenticationURL", "relyingPartyDomain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthenticationURL", "()Ljava/lang/String;", "getRegistrationURL", "getRelyingPartyDomain", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AuthenticatorSiteConfig {

    /* JADX INFO: renamed from: ѻ047B047B047B047Bѻ047B, reason: contains not printable characters */
    public static int f548047B047B047B047B047B = 30;

    /* JADX INFO: renamed from: ѻ047B047Bѻѻ047B047B, reason: contains not printable characters */
    public static int f549047B047B047B047B = 1;

    /* JADX INFO: renamed from: ѻ047Bѻ047Bѻ047B047B, reason: contains not printable characters */
    public static int f550047B047B047B047B = 2;

    /* JADX INFO: renamed from: ѻѻѻѻѻ047B047B, reason: contains not printable characters */
    public static int f551047B047B;

    @NotNull
    private final String authenticationURL;

    @NotNull
    private final String registrationURL;

    @NotNull
    private final String relyingPartyDomain;

    public AuthenticatorSiteConfig(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "registrationURL");
        Intrinsics.checkNotNullParameter(str2, "authenticationURL");
        Intrinsics.checkNotNullParameter(str3, "relyingPartyDomain");
        this.registrationURL = str;
        this.authenticationURL = str2;
        this.relyingPartyDomain = str3;
    }

    /* JADX INFO: renamed from: ѻ047Bѻѻѻ047B047B, reason: contains not printable characters */
    public static int m1021047B047B047B() {
        return 1;
    }

    /* JADX INFO: renamed from: ѻѻ047Bѻѻ047B047B, reason: contains not printable characters */
    public static int m1022047B047B047B() {
        return 2;
    }

    /* JADX INFO: renamed from: ѻѻѻ047Bѻ047B047B, reason: contains not printable characters */
    public static int m1023047B047B047B() {
        return 18;
    }

    @NotNull
    public final String getAuthenticationURL() {
        int i = f548047B047B047B047B047B;
        if (((f549047B047B047B047B + i) * i) % f550047B047B047B047B != f551047B047B) {
            f548047B047B047B047B047B = 44;
            f551047B047B = m1023047B047B047B();
        }
        String str = this.authenticationURL;
        int i2 = f548047B047B047B047B047B;
        if (((f549047B047B047B047B + i2) * i2) % m1022047B047B047B() != f551047B047B) {
            f548047B047B047B047B047B = 1;
            f551047B047B = m1023047B047B047B();
        }
        return str;
    }

    @NotNull
    public final String getRegistrationURL() {
        String str = this.registrationURL;
        int i = f548047B047B047B047B047B;
        if (((f549047B047B047B047B + i) * i) % m1022047B047B047B() != f551047B047B) {
            f548047B047B047B047B047B = 50;
            f551047B047B = m1023047B047B047B();
        }
        return str;
    }

    @NotNull
    public final String getRelyingPartyDomain() {
        String str = this.relyingPartyDomain;
        int iM1021047B047B047B = (f548047B047B047B047B047B + m1021047B047B047B()) * f548047B047B047B047B047B;
        int i = f550047B047B047B047B;
        if (iM1021047B047B047B % i != f551047B047B) {
            f548047B047B047B047B047B = 14;
            f551047B047B = 76;
            if (((f549047B047B047B047B + 14) * 14) % i != 76) {
                f548047B047B047B047B047B = 84;
                f551047B047B = m1023047B047B047B();
            }
        }
        return str;
    }
}
