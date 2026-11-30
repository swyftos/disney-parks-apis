package com.disney.wdpro.httpclient.authentication.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0015\b\u0004\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "title", "getTitle", "firstName", "getFirstName", "middleName", "getMiddleName", "lastName", "getLastName", "suffix", "getSuffix", "isAdult", "", "()Z", "characterVal", "getCharacterVal", "Builder", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UserBaseProfile implements Serializable {
    private static final long serialVersionUID = -4354145722084044556L;

    @Nullable
    private final String characterVal;

    @NotNull
    private final String firstName;
    private final boolean isAdult;

    @NotNull
    private final String lastName;

    @Nullable
    private final String middleName;

    @Nullable
    private final String suffix;

    @NotNull
    private final String swid;

    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00028\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0015\u0010\u000b\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0015\u0010\u000e\u001a\u00028\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0015\u0010\u0011\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0015\u0010\u0014\u001a\u00028\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0015\u0010\u0017\u001a\u00028\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\u0013\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010$J\u0015\u0010 \u001a\u00028\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010#J\b\u0010%\u001a\u00020&H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\n¨\u0006'"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;", "B", "", "<init>", "()V", "swid", "", "getSwid$oauth_http_client_release", "()Ljava/lang/String;", "setSwid$oauth_http_client_release", "(Ljava/lang/String;)V", "title", "getTitle$oauth_http_client_release", "setTitle$oauth_http_client_release", "firstName", "getFirstName$oauth_http_client_release", "setFirstName$oauth_http_client_release", "middleName", "getMiddleName$oauth_http_client_release", "setMiddleName$oauth_http_client_release", "lastName", "getLastName$oauth_http_client_release", "setLastName$oauth_http_client_release", "suffix", "getSuffix$oauth_http_client_release", "setSuffix$oauth_http_client_release", "adult", "", "getAdult$oauth_http_client_release", "()Z", "setAdult$oauth_http_client_release", "(Z)V", "characterVal", "getCharacterVal$oauth_http_client_release", "setCharacterVal$oauth_http_client_release", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;", "(Z)Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;", "build", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUserBaseProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserBaseProfile.kt\ncom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
    public static class Builder<B extends Builder<B>> {
        private boolean adult;

        @Nullable
        private String characterVal;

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

        @NotNull
        public final B adult(boolean adult) {
            this.adult = adult;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        @NotNull
        public UserBaseProfile build() {
            return new UserBaseProfile(this);
        }

        @NotNull
        public final B characterVal(@Nullable String characterVal) {
            this.characterVal = characterVal;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        @NotNull
        public final B firstName(@Nullable String firstName) {
            this.firstName = firstName;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        /* JADX INFO: renamed from: getAdult$oauth_http_client_release, reason: from getter */
        public final boolean getAdult() {
            return this.adult;
        }

        @Nullable
        /* JADX INFO: renamed from: getCharacterVal$oauth_http_client_release, reason: from getter */
        public final String getCharacterVal() {
            return this.characterVal;
        }

        @Nullable
        /* JADX INFO: renamed from: getFirstName$oauth_http_client_release, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        /* JADX INFO: renamed from: getLastName$oauth_http_client_release, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        /* JADX INFO: renamed from: getMiddleName$oauth_http_client_release, reason: from getter */
        public final String getMiddleName() {
            return this.middleName;
        }

        @Nullable
        /* JADX INFO: renamed from: getSuffix$oauth_http_client_release, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        /* JADX INFO: renamed from: getSwid$oauth_http_client_release, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @Nullable
        /* JADX INFO: renamed from: getTitle$oauth_http_client_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final B lastName(@Nullable String lastName) {
            this.lastName = lastName;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        @NotNull
        public final B middleName(@Nullable String middleName) {
            this.middleName = middleName;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        public final void setAdult$oauth_http_client_release(boolean z) {
            this.adult = z;
        }

        public final void setCharacterVal$oauth_http_client_release(@Nullable String str) {
            this.characterVal = str;
        }

        public final void setFirstName$oauth_http_client_release(@Nullable String str) {
            this.firstName = str;
        }

        public final void setLastName$oauth_http_client_release(@Nullable String str) {
            this.lastName = str;
        }

        public final void setMiddleName$oauth_http_client_release(@Nullable String str) {
            this.middleName = str;
        }

        public final void setSuffix$oauth_http_client_release(@Nullable String str) {
            this.suffix = str;
        }

        public final void setSwid$oauth_http_client_release(@Nullable String str) {
            this.swid = str;
        }

        public final void setTitle$oauth_http_client_release(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final B suffix(@Nullable String suffix) {
            this.suffix = suffix;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        @NotNull
        public final B swid(@Nullable String swid) {
            this.swid = swid;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }

        @NotNull
        public final B title(@Nullable String title) {
            this.title = title;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder");
            return this;
        }
    }

    protected UserBaseProfile(@NotNull Builder<?> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String swid = builder.getSwid();
        this.swid = swid == null ? "" : swid;
        this.title = builder.getTitle();
        String firstName = builder.getFirstName();
        this.firstName = firstName == null ? "" : firstName;
        this.middleName = builder.getMiddleName();
        String lastName = builder.getLastName();
        this.lastName = lastName == null ? "" : lastName;
        this.suffix = builder.getSuffix();
        this.isAdult = builder.getAdult();
        String characterVal = builder.getCharacterVal();
        this.characterVal = characterVal != null ? characterVal : "";
    }

    @Nullable
    public final String getCharacterVal() {
        return this.characterVal;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isAdult, reason: from getter */
    public final boolean getIsAdult() {
        return this.isAdult;
    }
}
