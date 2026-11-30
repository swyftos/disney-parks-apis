package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@SerialName("afa_authentication_challenge_response")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "Lcom/inmobile/auth/api/AFAResponse;", "seen1", MMEConstants.EMPTY, "data", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final /* data */ class AFAAuthenticationChallengeResponse implements AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ѩ04690469ѩѩѩ0469, reason: contains not printable characters */
    public static int f335046904690469 = 2;

    /* JADX INFO: renamed from: ѩ0469ѩѩѩѩ0469, reason: contains not printable characters */
    public static int f33604690469 = 0;

    /* JADX INFO: renamed from: ѩѩ0469ѩѩѩ0469, reason: contains not printable characters */
    public static int f33704690469 = 1;

    /* JADX INFO: renamed from: ѩѩѩѩѩѩ0469, reason: contains not printable characters */
    public static int f3380469 = 92;
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѩ0469ѩѩѩ04690469, reason: contains not printable characters */
        public static int f343046904690469 = 1;

        /* JADX INFO: renamed from: ѩѩ0469ѩѩ04690469, reason: contains not printable characters */
        public static int f344046904690469 = 2;

        /* JADX INFO: renamed from: ѩѩѩѩѩ04690469, reason: contains not printable characters */
        public static int f34504690469 = 63;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѩ04690469ѩѩ04690469, reason: contains not printable characters */
        public static int m4270469046904690469() {
            return 43;
        }

        public final KSerializer<AFAAuthenticationChallengeResponse> serializer() {
            int iM4270469046904690469 = m4270469046904690469();
            if ((iM4270469046904690469 * (f343046904690469 + iM4270469046904690469)) % f344046904690469 != 0) {
                f34504690469 = m4270469046904690469();
                f343046904690469 = m4270469046904690469();
            }
            return AFAAuthenticationChallengeResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0019\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016HÇ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "userAccountId", MMEConstants.EMPTY, "getCredOptions", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;)V", "getGetCredOptions", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "getUserAccountId", "()Ljava/lang/String;", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѩ046904690469ѩ04690469, reason: contains not printable characters */
        public static int f34604690469046904690469 = 1;

        /* JADX INFO: renamed from: ѩ0469ѩѩ046904690469, reason: contains not printable characters */
        public static int f3470469046904690469 = 0;

        /* JADX INFO: renamed from: ѩѩ0469ѩ046904690469, reason: contains not printable characters */
        public static int f3480469046904690469 = 2;

        /* JADX INFO: renamed from: ѩѩѩ0469ѩ04690469, reason: contains not printable characters */
        public static int f349046904690469 = 25;
        private final PublicKeyCredentialRequestOptions getCredOptions;
        private final String userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: Я042F042F042FЯЯЯ, reason: contains not printable characters */
            public static int f354042F042F042F = 1;

            /* JADX INFO: renamed from: Я042FЯЯ042FЯЯ, reason: contains not printable characters */
            public static int f355042F042F = 82;

            /* JADX INFO: renamed from: ЯЯ042F042FЯЯЯ, reason: contains not printable characters */
            public static int f356042F042F = 0;

            /* JADX INFO: renamed from: ЯЯЯЯ042FЯЯ, reason: contains not printable characters */
            public static int f357042F = 2;

            private Companion() {
            }

            /* JADX INFO: renamed from: Я042FЯ042FЯЯЯ, reason: contains not printable characters */
            public static int m436042F042F() {
                return 35;
            }

            public final KSerializer<Data> serializer() {
                AFAAuthenticationChallengeResponse$Data$$serializer aFAAuthenticationChallengeResponse$Data$$serializer = AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE;
                int i = f355042F042F;
                if (((f354042F042F042F + i) * i) % f357042F != f356042F042F) {
                    f355042F042F = m436042F042F();
                    f356042F042F = m436042F042F();
                }
                return aFAAuthenticationChallengeResponse$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int iM430046904690469 = m430046904690469();
            if ((iM430046904690469 * (f34604690469046904690469 + iM430046904690469)) % f3480469046904690469 != 0) {
                int iM4300469046904610 = m430046904690469();
                int i = f349046904690469;
                if ((i * (f34604690469046904690469 + i)) % f3480469046904690469 != 0) {
                    f349046904690469 = m430046904690469();
                    f3470469046904690469 = 9;
                }
                f349046904690469 = iM4300469046904610;
                f3470469046904690469 = m430046904690469();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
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
        public static final void write$Self(Data self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            int i = f349046904690469;
            if (((f34604690469046904690469 + i) * i) % f3480469046904690469 != f3470469046904690469) {
                f349046904690469 = 75;
                f3470469046904690469 = 60;
            }
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            int i2 = f349046904690469;
            if (((f34604690469046904690469 + i2) * i2) % f3480469046904690469 != f3470469046904690469) {
                f349046904690469 = 1;
                f3470469046904690469 = 78;
            }
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.userAccountId != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.userAccountId);
            }
            output.encodeSerializableElement(serialDesc, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE, self.getCredOptions);
        }

        /* JADX INFO: renamed from: ѩ0469ѩ0469ѩ04690469, reason: contains not printable characters */
        public static int m4280469046904690469() {
            return 1;
        }

        /* JADX INFO: renamed from: ѩѩ04690469ѩ04690469, reason: contains not printable characters */
        public static int m4290469046904690469() {
            return 2;
        }

        /* JADX INFO: renamed from: ѩѩѩѩ046904690469, reason: contains not printable characters */
        public static int m430046904690469() {
            return 46;
        }

        public final PublicKeyCredentialRequestOptions getGetCredOptions() {
            int i = f349046904690469;
            if ((i * (f34604690469046904690469 + i)) % m4290469046904690469() != 0) {
                f349046904690469 = 54;
                f34604690469046904690469 = 58;
                if ((54 * (58 + 54)) % m4290469046904690469() != 0) {
                    f349046904690469 = m430046904690469();
                    f34604690469046904690469 = 18;
                }
            }
            return this.getCredOptions;
        }

        public final String getUserAccountId() {
            String str = this.userAccountId;
            int i = f349046904690469;
            if ((i * (m4280469046904690469() + i)) % m4290469046904690469() != 0) {
                f349046904690469 = 61;
            }
            return str;
        }

        public Data(String str, PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions) {
            Intrinsics.checkNotNullParameter(publicKeyCredentialRequestOptions, "getCredOptions");
            this.userAccountId = str;
            this.getCredOptions = publicKeyCredentialRequestOptions;
        }

        public /* synthetic */ Data(String str, PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, publicKeyCredentialRequestOptions);
        }
    }

    static {
        int iM42104690469 = (m42104690469() + f33704690469) * m42104690469();
        int i = f335046904690469;
        if (iM42104690469 % i != f33604690469) {
            int i2 = f3380469;
            if (((f33704690469 + i2) * i2) % i != m4180469046904690469()) {
                f3380469 = 48;
                f33604690469 = m42104690469();
            }
            f3380469 = 13;
            f33604690469 = m42104690469();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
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
        if (((m42104690469() + f33704690469) * m42104690469()) % f335046904690469 != f33604690469) {
            if (((f3380469 + m419046904690469()) * f3380469) % f335046904690469 != f33604690469) {
                f3380469 = m42104690469();
                f33604690469 = 42;
            }
            f3380469 = m42104690469();
            f33604690469 = 36;
        }
        return aFAAuthenticationChallengeResponse.copy(data);
    }

    @JvmStatic
    public static final void write$Self(AFAAuthenticationChallengeResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        if (((m42104690469() + f33704690469) * m42104690469()) % f335046904690469 != f33604690469) {
            f3380469 = 53;
            int iM42104690469 = m42104690469();
            f33604690469 = iM42104690469;
            int i = f3380469;
            if (((f33704690469 + i) * i) % f335046904690469 != iM42104690469) {
                f3380469 = 83;
                f33604690469 = m42104690469();
            }
        }
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ѩ046904690469ѩѩ0469, reason: contains not printable characters */
    public static int m4180469046904690469() {
        return 0;
    }

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩѩ0469, reason: contains not printable characters */
    public static int m419046904690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩѩ04690469ѩѩ0469, reason: contains not printable characters */
    public static int m420046904690469() {
        return 2;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469ѩѩ0469, reason: contains not printable characters */
    public static int m42104690469() {
        return 7;
    }

    public final Data component1() {
        Data data = this.data;
        int i = f3380469;
        if (((f33704690469 + i) * i) % f335046904690469 != 0) {
            if ((i * (m419046904690469() + i)) % f335046904690469 != 0) {
                f3380469 = m42104690469();
                f33604690469 = m42104690469();
            }
            f3380469 = 14;
            f33604690469 = m42104690469();
        }
        return data;
    }

    public final AFAAuthenticationChallengeResponse copy(Data data) {
        int i = f3380469;
        if (((f33704690469 + i) * i) % f335046904690469 != f33604690469) {
            int iM42104690469 = m42104690469();
            int i2 = f3380469;
            if (((f33704690469 + i2) * i2) % m420046904690469() != f33604690469) {
                f3380469 = 96;
                f33604690469 = 7;
            }
            f3380469 = iM42104690469;
            f33604690469 = 79;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        return new AFAAuthenticationChallengeResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFAAuthenticationChallengeResponse) || !Intrinsics.areEqual(this.data, ((AFAAuthenticationChallengeResponse) other).data)) {
            return false;
        }
        int i = f3380469;
        if (((f33704690469 + i) * i) % f335046904690469 != f33604690469) {
            f3380469 = m42104690469();
            f33604690469 = m42104690469();
            int i2 = f3380469;
            if (((f33704690469 + i2) * i2) % f335046904690469 != m4180469046904690469()) {
                f3380469 = m42104690469();
                f33604690469 = 18;
            }
        }
        return true;
    }

    public final Data getData() {
        int i = f3380469;
        if (((f33704690469 + i) * i) % f335046904690469 != f33604690469) {
            f3380469 = m42104690469();
            f33604690469 = 86;
        }
        if (((f3380469 + m419046904690469()) * f3380469) % f335046904690469 != f33604690469) {
            f3380469 = 98;
            f33604690469 = 7;
        }
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        int i = f3380469;
        if (((f33704690469 + i) * i) % f335046904690469 != f33604690469) {
            f3380469 = m42104690469();
            f33604690469 = m42104690469();
        }
        return "AFAAuthenticationChallengeResponse(data=" + this.data + ")";
    }

    public AFAAuthenticationChallengeResponse(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
