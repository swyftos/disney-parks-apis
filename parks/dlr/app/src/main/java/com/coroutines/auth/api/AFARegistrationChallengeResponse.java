package com.coroutines.auth.api;

import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@SerialName("afa_registration_challenge_response")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0003\u0013\u0014\u0015B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ!\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012HÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "Lcom/inmobile/auth/api/AFAResponse;", "seen1", "", "data", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final class AFARegistrationChallengeResponse implements AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: ѽ047D047Dѽ047D047Dѽ, reason: contains not printable characters */
    public static int f415047D047D047D047D = 0;

    /* JADX INFO: renamed from: ѽ047Dѽ047D047D047Dѽ, reason: contains not printable characters */
    public static int f416047D047D047D047D = 2;

    /* JADX INFO: renamed from: ѽѽ047Dѽ047D047Dѽ, reason: contains not printable characters */
    public static int f417047D047D047D = 74;

    /* JADX INFO: renamed from: ѽѽѽ047D047D047Dѽ, reason: contains not printable characters */
    public static int f418047D047D047D = 1;

    @NotNull
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѽ047Dѽ047D047Dѽ047D, reason: contains not printable characters */
        public static int f423047D047D047D047D = 2;

        /* JADX INFO: renamed from: ѽ047Dѽѽ047Dѽ047D, reason: contains not printable characters */
        public static int f424047D047D047D = 0;

        /* JADX INFO: renamed from: ѽѽ047Dѽ047Dѽ047D, reason: contains not printable characters */
        public static int f425047D047D047D = 1;

        /* JADX INFO: renamed from: ѽѽѽѽ047Dѽ047D, reason: contains not printable characters */
        public static int f426047D047D = 4;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѽ047D047Dѽ047Dѽ047D, reason: contains not printable characters */
        public static int m815047D047D047D047D() {
            return 2;
        }

        /* JADX INFO: renamed from: ѽѽѽ047D047Dѽ047D, reason: contains not printable characters */
        public static int m816047D047D047D() {
            return 36;
        }

        @NotNull
        public final KSerializer<AFARegistrationChallengeResponse> serializer() {
            AFARegistrationChallengeResponse$$serializer aFARegistrationChallengeResponse$$serializer = AFARegistrationChallengeResponse$$serializer.INSTANCE;
            int i = f426047D047D;
            if (((f425047D047D047D + i) * i) % m815047D047D047D047D() != f424047D047D047D) {
                f426047D047D = m816047D047D047D();
                f424047D047D047D = 56;
            }
            int i2 = f426047D047D;
            if (((f425047D047D047D + i2) * i2) % f423047D047D047D047D != f424047D047D047D) {
                f426047D047D = 23;
                f424047D047D047D = m816047D047D047D();
            }
            return aFARegistrationChallengeResponse$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eHÇ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "", "seen1", "", "userAccountId", "", "createCredOptions", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;)V", "getCreateCredOptions", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "getUserAccountId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѽ047D047D047D047Dѽ047D, reason: contains not printable characters */
        public static int f427047D047D047D047D047D = 0;

        /* JADX INFO: renamed from: ѽ047Dѽѽѽ047D047D, reason: contains not printable characters */
        public static int f428047D047D047D = 2;

        /* JADX INFO: renamed from: ѽѽ047D047D047Dѽ047D, reason: contains not printable characters */
        public static int f429047D047D047D047D = 61;

        /* JADX INFO: renamed from: ѽѽѽѽѽ047D047D, reason: contains not printable characters */
        public static int f430047D047D = 1;

        @NotNull
        private final PublicKeyCredentialCreationOptions createCredOptions;

        @NotNull
        private final String userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ю044Eююююю, reason: contains not printable characters */
            public static int f435044E = 0;

            /* JADX INFO: renamed from: ѽ047Dѽ047D047D047D047D, reason: contains not printable characters */
            public static int f436047D047D047D047D047D = 1;

            /* JADX INFO: renamed from: ѽѽ047D047D047D047D047D, reason: contains not printable characters */
            public static int f437047D047D047D047D047D = 2;

            /* JADX INFO: renamed from: ѽѽѽ047D047D047D047D, reason: contains not printable characters */
            public static int f438047D047D047D047D = 55;

            private Companion() {
            }

            /* JADX INFO: renamed from: ю044E044Eюююю, reason: contains not printable characters */
            public static int m824044E044E() {
                return 50;
            }

            /* JADX INFO: renamed from: юю044Eюююю, reason: contains not printable characters */
            public static int m825044E() {
                return 1;
            }

            @NotNull
            public final KSerializer<Data> serializer() {
                if (((f438047D047D047D047D + m825044E()) * f438047D047D047D047D) % f437047D047D047D047D047D != f435044E) {
                    f438047D047D047D047D = 26;
                    f435044E = m824044E044E();
                }
                AFARegistrationChallengeResponse$Data$$serializer aFARegistrationChallengeResponse$Data$$serializer = AFARegistrationChallengeResponse$Data$$serializer.INSTANCE;
                int i = f438047D047D047D047D;
                if ((i * (f436047D047D047D047D047D + i)) % f437047D047D047D047D047D != 0) {
                    f438047D047D047D047D = 57;
                    f436047D047D047D047D047D = 60;
                }
                return aFARegistrationChallengeResponse$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = f429047D047D047D047D;
            if ((i * (f430047D047D + i)) % f428047D047D047D != 0) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = m818047D047D047D();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ Data(int i, String str, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.userAccountId = str;
            this.createCredOptions = publicKeyCredentialCreationOptions;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, int i, Object obj) {
            int iM818047D047D047D = (m818047D047D047D() + f430047D047D) * m818047D047D047D();
            int i2 = f428047D047D047D;
            if (iM818047D047D047D % i2 != f427047D047D047D047D047D) {
                f429047D047D047D047D = 96;
                if ((96 * (f430047D047D + 96)) % i2 != 0) {
                    f429047D047D047D047D = m818047D047D047D();
                    f427047D047D047D047D047D = m818047D047D047D();
                }
                f427047D047D047D047D047D = 90;
            }
            if ((i & 1) != 0) {
                str = data.userAccountId;
            }
            if ((i & 2) != 0) {
                publicKeyCredentialCreationOptions = data.createCredOptions;
            }
            return data.copy(str, publicKeyCredentialCreationOptions);
        }

        @JvmStatic
        public static final void write$Self(@NotNull Data self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.userAccountId);
            int i = f429047D047D047D047D;
            int i2 = f430047D047D;
            int i3 = f428047D047D047D;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f427047D047D047D047D047D;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f429047D047D047D047D = 62;
                    f427047D047D047D047D047D = m818047D047D047D();
                }
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = m818047D047D047D();
            }
            output.encodeSerializableElement(serialDesc, 1, PublicKeyCredentialCreationOptions$$serializer.INSTANCE, self.createCredOptions);
        }

        /* JADX INFO: renamed from: ѽ047D047Dѽѽ047D047D, reason: contains not printable characters */
        public static int m817047D047D047D047D() {
            return 1;
        }

        /* JADX INFO: renamed from: ѽѽ047Dѽѽ047D047D, reason: contains not printable characters */
        public static int m818047D047D047D() {
            return 85;
        }

        /* JADX INFO: renamed from: ѽѽѽ047Dѽ047D047D, reason: contains not printable characters */
        public static int m819047D047D047D() {
            return 2;
        }

        @NotNull
        public final String component1() {
            int i = f429047D047D047D047D;
            int i2 = f430047D047D;
            int i3 = i + i2;
            int i4 = f428047D047D047D;
            if (((i2 + i) * i) % i4 != 0) {
                f429047D047D047D047D = 60;
                f427047D047D047D047D047D = 86;
            }
            if ((i3 * i) % i4 != f427047D047D047D047D047D) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = 43;
            }
            return this.userAccountId;
        }

        @NotNull
        public final PublicKeyCredentialCreationOptions component2() {
            int i = f429047D047D047D047D;
            if (((f430047D047D + i) * i) % f428047D047D047D != f427047D047D047D047D047D) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = m818047D047D047D();
            }
            return this.createCredOptions;
        }

        @NotNull
        public final Data copy(@NotNull String userAccountId, @NotNull PublicKeyCredentialCreationOptions createCredOptions) {
            Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
            Intrinsics.checkNotNullParameter(createCredOptions, "createCredOptions");
            Data data = new Data(userAccountId, createCredOptions);
            int iM818047D047D047D = m818047D047D047D();
            int i = f430047D047D;
            int i2 = iM818047D047D047D * (iM818047D047D047D + i);
            int i3 = f428047D047D047D;
            if (i2 % i3 != 0) {
                int i4 = f429047D047D047D047D;
                if ((i4 * (i + i4)) % i3 != 0) {
                    f429047D047D047D047D = m818047D047D047D();
                    f427047D047D047D047D047D = m818047D047D047D();
                }
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = 49;
            }
            return data;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                int i = f429047D047D047D047D;
                if ((i * (f430047D047D + i)) % m819047D047D047D() != 0) {
                    f429047D047D047D047D = 20;
                    f427047D047D047D047D047D = m818047D047D047D();
                }
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            if (((f429047D047D047D047D + m817047D047D047D047D()) * f429047D047D047D047D) % f428047D047D047D != f427047D047D047D047D047D) {
                f429047D047D047D047D = 94;
                f427047D047D047D047D047D = m818047D047D047D();
            }
            return Intrinsics.areEqual(this.userAccountId, data.userAccountId) && Intrinsics.areEqual(this.createCredOptions, data.createCredOptions);
        }

        @NotNull
        public final PublicKeyCredentialCreationOptions getCreateCredOptions() {
            return this.createCredOptions;
        }

        @NotNull
        public final String getUserAccountId() {
            int i = f429047D047D047D047D;
            if (((f430047D047D + i) * i) % f428047D047D047D != f427047D047D047D047D047D) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = 82;
            }
            return this.userAccountId;
        }

        public int hashCode() {
            int i = f429047D047D047D047D;
            if ((i * (f430047D047D + i)) % f428047D047D047D != 0) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = 65;
            }
            int iHashCode = this.userAccountId.hashCode();
            int i2 = f429047D047D047D047D;
            if ((i2 * (f430047D047D + i2)) % f428047D047D047D != 0) {
                f429047D047D047D047D = 37;
                f427047D047D047D047D047D = 7;
            }
            return (iHashCode * 31) + this.createCredOptions.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.userAccountId;
            int i = f429047D047D047D047D;
            if ((i * (m817047D047D047D047D() + i)) % f428047D047D047D != 0) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = m818047D047D047D();
            }
            String str2 = "Data(userAccountId=" + str + ", createCredOptions=" + this.createCredOptions + ")";
            int i2 = f429047D047D047D047D;
            if (((f430047D047D + i2) * i2) % f428047D047D047D != f427047D047D047D047D047D) {
                f429047D047D047D047D = m818047D047D047D();
                f427047D047D047D047D047D = 77;
            }
            return str2;
        }

        public Data(@NotNull String str, @NotNull PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions) {
            Intrinsics.checkNotNullParameter(str, "userAccountId");
            Intrinsics.checkNotNullParameter(publicKeyCredentialCreationOptions, "createCredOptions");
            this.userAccountId = str;
            this.createCredOptions = publicKeyCredentialCreationOptions;
        }
    }

    static {
        int i = f417047D047D047D;
        if ((i * (f418047D047D047D + i)) % f416047D047D047D047D != 0) {
            f417047D047D047D = m809047D047D047D047D();
            f415047D047D047D047D = m809047D047D047D047D();
        }
        Companion companion = new Companion(null);
        int i2 = f417047D047D047D;
        if (((f418047D047D047D + i2) * i2) % f416047D047D047D047D != m808047D047D047D047D047D()) {
            f417047D047D047D = m809047D047D047D047D();
            f415047D047D047D047D = 95;
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AFARegistrationChallengeResponse(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFARegistrationChallengeResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    @JvmStatic
    public static final void write$Self(@NotNull AFARegistrationChallengeResponse self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        int i = f417047D047D047D;
        if (((f418047D047D047D + i) * i) % f416047D047D047D047D != f415047D047D047D047D) {
            f417047D047D047D = m809047D047D047D047D();
            f415047D047D047D047D = m809047D047D047D047D();
            int i2 = f417047D047D047D;
            if (((f418047D047D047D + i2) * i2) % f416047D047D047D047D != m808047D047D047D047D047D()) {
                f417047D047D047D = m809047D047D047D047D();
                f415047D047D047D047D = m809047D047D047D047D();
            }
        }
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ѽ047D047D047D047D047Dѽ, reason: contains not printable characters */
    public static int m808047D047D047D047D047D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽѽ047D047D047D047Dѽ, reason: contains not printable characters */
    public static int m809047D047D047D047D() {
        return 94;
    }

    @NotNull
    public final Data getData() {
        int i = f417047D047D047D;
        int i2 = f418047D047D047D;
        int i3 = f416047D047D047D047D;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f415047D047D047D047D;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f417047D047D047D = 19;
                f415047D047D047D047D = m809047D047D047D047D();
            }
            f417047D047D047D = m809047D047D047D047D();
            f415047D047D047D047D = m809047D047D047D047D();
        }
        return this.data;
    }

    public AFARegistrationChallengeResponse(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
