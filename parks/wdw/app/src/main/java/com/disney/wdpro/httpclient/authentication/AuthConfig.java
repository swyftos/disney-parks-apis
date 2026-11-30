package com.disney.wdpro.httpclient.authentication;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "", "builder", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig$Builder;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthConfig$Builder;)V", "guestControllerVersion", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;", "getGuestControllerVersion", "()Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;", "isSSOEnabled", "", "()Z", "jwtValue", "", "getJwtValue", "()Ljava/lang/String;", "ProfileSecurityGuestController", "Builder", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthConfig {

    @Nullable
    private final ProfileSecurityGuestController guestControllerVersion;
    private final boolean isSSOEnabled;

    @Nullable
    private final String jwtValue;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0017\u001a\u00020\u0000J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthConfig$Builder;", "", "<init>", "()V", "guestControllerVersion", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;", "getGuestControllerVersion$oauth_http_client_release", "()Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;", "setGuestControllerVersion$oauth_http_client_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;)V", "ssoEnabled", "", "getSsoEnabled$oauth_http_client_release", "()Z", "setSsoEnabled$oauth_http_client_release", "(Z)V", "jwtValue", "", "getJwtValue$oauth_http_client_release", "()Ljava/lang/String;", "setJwtValue$oauth_http_client_release", "(Ljava/lang/String;)V", "withGuestControllerVersion", "withSSO", "withJwt", "jwt", "build", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAuthConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthConfig.kt\ncom/disney/wdpro/httpclient/authentication/AuthConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    public static final class Builder {

        @NotNull
        private ProfileSecurityGuestController guestControllerVersion = ProfileSecurityGuestController.VERSION_5;

        @Nullable
        private String jwtValue;
        private boolean ssoEnabled;

        @NotNull
        public final AuthConfig build() {
            return new AuthConfig(this, null);
        }

        @NotNull
        /* JADX INFO: renamed from: getGuestControllerVersion$oauth_http_client_release, reason: from getter */
        public final ProfileSecurityGuestController getGuestControllerVersion() {
            return this.guestControllerVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: getJwtValue$oauth_http_client_release, reason: from getter */
        public final String getJwtValue() {
            return this.jwtValue;
        }

        /* JADX INFO: renamed from: getSsoEnabled$oauth_http_client_release, reason: from getter */
        public final boolean getSsoEnabled() {
            return this.ssoEnabled;
        }

        public final void setGuestControllerVersion$oauth_http_client_release(@NotNull ProfileSecurityGuestController profileSecurityGuestController) {
            Intrinsics.checkNotNullParameter(profileSecurityGuestController, "<set-?>");
            this.guestControllerVersion = profileSecurityGuestController;
        }

        public final void setJwtValue$oauth_http_client_release(@Nullable String str) {
            this.jwtValue = str;
        }

        public final void setSsoEnabled$oauth_http_client_release(boolean z) {
            this.ssoEnabled = z;
        }

        @NotNull
        public final Builder withGuestControllerVersion(@Nullable ProfileSecurityGuestController guestControllerVersion) {
            if (guestControllerVersion == null) {
                guestControllerVersion = ProfileSecurityGuestController.VERSION_5;
            }
            this.guestControllerVersion = guestControllerVersion;
            return this;
        }

        @NotNull
        public final Builder withJwt(@Nullable String jwt) {
            this.jwtValue = jwt;
            return this;
        }

        @NotNull
        public final Builder withSSO() {
            this.ssoEnabled = true;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/AuthConfig$ProfileSecurityGuestController;", "", "<init>", "(Ljava/lang/String;I)V", "VERSION_5", "VERSION_4", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProfileSecurityGuestController {
        VERSION_5,
        VERSION_4;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProfileSecurityGuestController> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ AuthConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public final ProfileSecurityGuestController getGuestControllerVersion() {
        return this.guestControllerVersion;
    }

    @Nullable
    public final String getJwtValue() {
        return this.jwtValue;
    }

    /* JADX INFO: renamed from: isSSOEnabled, reason: from getter */
    public final boolean getIsSSOEnabled() {
        return this.isSSOEnabled;
    }

    private AuthConfig(Builder builder) {
        this.guestControllerVersion = builder.getGuestControllerVersion();
        this.isSSOEnabled = builder.getSsoEnabled();
        this.jwtValue = builder.getJwtValue();
    }
}
