package com.coroutines.auth.api;

import com.coroutines.auth.webauthn.PublicKeyCredentialRequestOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialRequestOptions$$serializer;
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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@SerialName("afa_authentication_challenge_response")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "Lcom/inmobile/auth/api/AFAResponse;", "seen1", "", "data", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class AFAAuthenticationChallengeResponse implements AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ѩ04690469ѩѩѩ0469, reason: contains not printable characters */
    public static int f345046904690469 = 2;

    /* JADX INFO: renamed from: ѩ0469ѩѩѩѩ0469, reason: contains not printable characters */
    public static int f34604690469 = 0;

    /* JADX INFO: renamed from: ѩѩ0469ѩѩѩ0469, reason: contains not printable characters */
    public static int f34704690469 = 1;

    /* JADX INFO: renamed from: ѩѩѩѩѩѩ0469, reason: contains not printable characters */
    public static int f3480469 = 92;

    @NotNull
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѩ0469ѩѩѩ04690469, reason: contains not printable characters */
        public static int f353046904690469 = 1;

        /* JADX INFO: renamed from: ѩѩ0469ѩѩ04690469, reason: contains not printable characters */
        public static int f354046904690469 = 2;

        /* JADX INFO: renamed from: ѩѩѩѩѩ04690469, reason: contains not printable characters */
        public static int f35504690469 = 63;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѩ04690469ѩѩ04690469, reason: contains not printable characters */
        public static int m7630469046904690469() {
            return 43;
        }

        @NotNull
        public final KSerializer<AFAAuthenticationChallengeResponse> serializer() {
            int iM7630469046904690469 = m7630469046904690469();
            if ((iM7630469046904690469 * (f353046904690469 + iM7630469046904690469)) % f354046904690469 != 0) {
                f35504690469 = m7630469046904690469();
                f353046904690469 = m7630469046904690469();
            }
            return AFAAuthenticationChallengeResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0019\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016HÇ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "", "seen1", "", "userAccountId", "", "getCredOptions", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;)V", "getGetCredOptions", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "getUserAccountId", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѩ046904690469ѩ04690469, reason: contains not printable characters */
        public static int f35604690469046904690469 = 1;

        /* JADX INFO: renamed from: ѩ0469ѩѩ046904690469, reason: contains not printable characters */
        public static int f3570469046904690469 = 0;

        /* JADX INFO: renamed from: ѩѩ0469ѩ046904690469, reason: contains not printable characters */
        public static int f3580469046904690469 = 2;

        /* JADX INFO: renamed from: ѩѩѩ0469ѩ04690469, reason: contains not printable characters */
        public static int f359046904690469 = 25;

        @NotNull
        private final PublicKeyCredentialRequestOptions getCredOptions;

        @Nullable
        private final String userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: Я042F042F042FЯЯЯ, reason: contains not printable characters */
            public static int f364042F042F042F = 1;

            /* JADX INFO: renamed from: Я042FЯЯ042FЯЯ, reason: contains not printable characters */
            public static int f365042F042F = 82;

            /* JADX INFO: renamed from: ЯЯ042F042FЯЯЯ, reason: contains not printable characters */
            public static int f366042F042F = 0;

            /* JADX INFO: renamed from: ЯЯЯЯ042FЯЯ, reason: contains not printable characters */
            public static int f367042F = 2;

            private Companion() {
            }

            /* JADX INFO: renamed from: Я042FЯ042FЯЯЯ, reason: contains not printable characters */
            public static int m772042F042F() {
                return 35;
            }

            @NotNull
            public final KSerializer<Data> serializer() {
                AFAAuthenticationChallengeResponse$Data$$serializer aFAAuthenticationChallengeResponse$Data$$serializer = AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE;
                int i = f365042F042F;
                if (((f364042F042F042F + i) * i) % f367042F != f366042F042F) {
                    f365042F042F = m772042F042F();
                    f366042F042F = m772042F042F();
                }
                return aFAAuthenticationChallengeResponse$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int iM766046904690469 = m766046904690469();
            if ((iM766046904690469 * (f35604690469046904690469 + iM766046904690469)) % f3580469046904690469 != 0) {
                int iM7660469046904610 = m766046904690469();
                int i = f359046904690469;
                if ((i * (f35604690469046904690469 + i)) % f3580469046904690469 != 0) {
                    f359046904690469 = m766046904690469();
                    f3570469046904690469 = 9;
                }
                f359046904690469 = iM7660469046904610;
                f3570469046904690469 = m766046904690469();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ Data(int i, String str, PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, SerializationConstructorMarker serializationConstructorMarker) {
            if (2 != (i & 2)) {
                PluginExceptionsKt.throwMissingFieldException(i, 2, AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.userAccountId = null;
            } else {
                this.userAccountId = str;
            }
            this.getCredOptions = publicKeyCredentialRequestOptions;
        }

        @JvmStatic
        public static final void write$Self(@NotNull Data self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            int i = f359046904690469;
            if (((f35604690469046904690469 + i) * i) % f3580469046904690469 != f3570469046904690469) {
                f359046904690469 = 75;
                f3570469046904690469 = 60;
            }
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            int i2 = f359046904690469;
            if (((f35604690469046904690469 + i2) * i2) % f3580469046904690469 != f3570469046904690469) {
                f359046904690469 = 1;
                f3570469046904690469 = 78;
            }
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.userAccountId != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.userAccountId);
            }
            output.encodeSerializableElement(serialDesc, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE, self.getCredOptions);
        }

        /* JADX INFO: renamed from: ѩ0469ѩ0469ѩ04690469, reason: contains not printable characters */
        public static int m7640469046904690469() {
            return 1;
        }

        /* JADX INFO: renamed from: ѩѩ04690469ѩ04690469, reason: contains not printable characters */
        public static int m7650469046904690469() {
            return 2;
        }

        /* JADX INFO: renamed from: ѩѩѩѩ046904690469, reason: contains not printable characters */
        public static int m766046904690469() {
            return 46;
        }

        @NotNull
        public final PublicKeyCredentialRequestOptions getGetCredOptions() {
            int i = f359046904690469;
            if ((i * (f35604690469046904690469 + i)) % m7650469046904690469() != 0) {
                f359046904690469 = 54;
                f35604690469046904690469 = 58;
                if ((54 * (58 + 54)) % m7650469046904690469() != 0) {
                    f359046904690469 = m766046904690469();
                    f35604690469046904690469 = 18;
                }
            }
            return this.getCredOptions;
        }

        @Nullable
        public final String getUserAccountId() {
            String str = this.userAccountId;
            int i = f359046904690469;
            if ((i * (m7640469046904690469() + i)) % m7650469046904690469() != 0) {
                f359046904690469 = 61;
            }
            return str;
        }

        public Data(@Nullable String str, @NotNull PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
            Intrinsics.checkNotNullParameter(publicKeyCredentialRequestOptions, "getCredOptions");
            this.userAccountId = str;
            this.getCredOptions = publicKeyCredentialRequestOptions;
        }

        public /* synthetic */ Data(String str, PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, publicKeyCredentialRequestOptions);
        }
    }

    static {
        int iM75704690469 = (m75704690469() + f34704690469) * m75704690469();
        int i = f345046904690469;
        if (iM75704690469 % i != f34604690469) {
            int i2 = f3480469;
            if (((f34704690469 + i2) * i2) % i != m7540469046904690469()) {
                f3480469 = 48;
                f34604690469 = m75704690469();
            }
            f3480469 = 13;
            f34604690469 = m75704690469();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AFAAuthenticationChallengeResponse(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFAAuthenticationChallengeResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    public static /* synthetic */ AFAAuthenticationChallengeResponse copy$default(AFAAuthenticationChallengeResponse aFAAuthenticationChallengeResponse, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            data = aFAAuthenticationChallengeResponse.data;
        }
        if (((m75704690469() + f34704690469) * m75704690469()) % f345046904690469 != f34604690469) {
            if (((f3480469 + m755046904690469()) * f3480469) % f345046904690469 != f34604690469) {
                f3480469 = m75704690469();
                f34604690469 = 42;
            }
            f3480469 = m75704690469();
            f34604690469 = 36;
        }
        return aFAAuthenticationChallengeResponse.copy(data);
    }

    @JvmStatic
    public static final void write$Self(@NotNull AFAAuthenticationChallengeResponse self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        if (((m75704690469() + f34704690469) * m75704690469()) % f345046904690469 != f34604690469) {
            f3480469 = 53;
            int iM75704690469 = m75704690469();
            f34604690469 = iM75704690469;
            int i = f3480469;
            if (((f34704690469 + i) * i) % f345046904690469 != iM75704690469) {
                f3480469 = 83;
                f34604690469 = m75704690469();
            }
        }
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ѩ046904690469ѩѩ0469, reason: contains not printable characters */
    public static int m7540469046904690469() {
        return 0;
    }

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩѩ0469, reason: contains not printable characters */
    public static int m755046904690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩѩ04690469ѩѩ0469, reason: contains not printable characters */
    public static int m756046904690469() {
        return 2;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469ѩѩ0469, reason: contains not printable characters */
    public static int m75704690469() {
        return 7;
    }

    @NotNull
    public final Data component1() {
        Data data = this.data;
        int i = f3480469;
        if (((f34704690469 + i) * i) % f345046904690469 != 0) {
            if ((i * (m755046904690469() + i)) % f345046904690469 != 0) {
                f3480469 = m75704690469();
                f34604690469 = m75704690469();
            }
            f3480469 = 14;
            f34604690469 = m75704690469();
        }
        return data;
    }

    @NotNull
    public final AFAAuthenticationChallengeResponse copy(@NotNull Data data) {
        int i = f3480469;
        if (((f34704690469 + i) * i) % f345046904690469 != f34604690469) {
            int iM75704690469 = m75704690469();
            int i2 = f3480469;
            if (((f34704690469 + i2) * i2) % m756046904690469() != f34604690469) {
                f3480469 = 96;
                f34604690469 = 7;
            }
            f3480469 = iM75704690469;
            f34604690469 = 79;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        return new AFAAuthenticationChallengeResponse(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFAAuthenticationChallengeResponse) || !Intrinsics.areEqual(this.data, ((AFAAuthenticationChallengeResponse) other).data)) {
            return false;
        }
        int i = f3480469;
        if (((f34704690469 + i) * i) % f345046904690469 != f34604690469) {
            f3480469 = m75704690469();
            f34604690469 = m75704690469();
            int i2 = f3480469;
            if (((f34704690469 + i2) * i2) % f345046904690469 != m7540469046904690469()) {
                f3480469 = m75704690469();
                f34604690469 = 18;
            }
        }
        return true;
    }

    @NotNull
    public final Data getData() {
        int i = f3480469;
        if (((f34704690469 + i) * i) % f345046904690469 != f34604690469) {
            f3480469 = m75704690469();
            f34604690469 = 86;
        }
        if (((f3480469 + m755046904690469()) * f3480469) % f345046904690469 != f34604690469) {
            f3480469 = 98;
            f34604690469 = 7;
        }
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        int i = f3480469;
        if (((f34704690469 + i) * i) % f345046904690469 != f34604690469) {
            f3480469 = m75704690469();
            f34604690469 = m75704690469();
        }
        return "AFAAuthenticationChallengeResponse(data=" + this.data + ")";
    }

    public AFAAuthenticationChallengeResponse(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
