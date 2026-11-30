package com.disney.wdpro.httpclient.authentication;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/a;", "", "Lcom/disney/wdpro/httpclient/authentication/a$a;", "builder", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/a$a;)V", "Lcom/disney/wdpro/httpclient/authentication/a$b;", "guestControllerVersion", "Lcom/disney/wdpro/httpclient/authentication/a$b;", "getGuestControllerVersion", "()Lcom/disney/wdpro/httpclient/authentication/a$b;", "", "isSSOEnabled", "Z", "()Z", "", "jwtValue", "Ljava/lang/String;", "getJwtValue", "()Ljava/lang/String;", "b", "a", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @Nullable
    private final b guestControllerVersion;
    private final boolean isSSOEnabled;

    @Nullable
    private final String jwtValue;

    /* JADX INFO: renamed from: com.disney.wdpro.httpclient.authentication.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/a$a;", "", "<init>", "()V", "f", "()Lcom/disney/wdpro/httpclient/authentication/a$a;", "", "jwt", "e", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/a$a;", "Lcom/disney/wdpro/httpclient/authentication/a;", "a", "()Lcom/disney/wdpro/httpclient/authentication/a;", "Lcom/disney/wdpro/httpclient/authentication/a$b;", "guestControllerVersion", "Lcom/disney/wdpro/httpclient/authentication/a$b;", "b", "()Lcom/disney/wdpro/httpclient/authentication/a$b;", "setGuestControllerVersion$oauth_http_client_release", "(Lcom/disney/wdpro/httpclient/authentication/a$b;)V", "", "ssoEnabled", "Z", "d", "()Z", "setSsoEnabled$oauth_http_client_release", "(Z)V", "jwtValue", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setJwtValue$oauth_http_client_release", "(Ljava/lang/String;)V", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAuthConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthConfig.kt\ncom/disney/wdpro/httpclient/authentication/AuthConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    public static final class C0114a {

        @NotNull
        private b guestControllerVersion = b.VERSION_5;

        @Nullable
        private String jwtValue;
        private boolean ssoEnabled;

        @NotNull
        public final a a() {
            return new a(this, null);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getGuestControllerVersion() {
            return this.guestControllerVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getJwtValue() {
            return this.jwtValue;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getSsoEnabled() {
            return this.ssoEnabled;
        }

        @NotNull
        public final C0114a e(@Nullable String jwt) {
            this.jwtValue = jwt;
            return this;
        }

        @NotNull
        public final C0114a f() {
            this.ssoEnabled = true;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "VERSION_5", "VERSION_4", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        VERSION_5,
        VERSION_4;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ a(C0114a c0114a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0114a);
    }

    private a(C0114a c0114a) {
        this.guestControllerVersion = c0114a.getGuestControllerVersion();
        this.isSSOEnabled = c0114a.getSsoEnabled();
        this.jwtValue = c0114a.getJwtValue();
    }
}
