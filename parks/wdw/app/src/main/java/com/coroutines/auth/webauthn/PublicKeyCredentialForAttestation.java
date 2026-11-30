package com.coroutines.auth.webauthn;

import java.util.Base64;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 *2\u00020\u0001:\u0002)*BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u0011J!\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(HÇ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006+"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "Lcom/inmobile/auth/webauthn/PublicKeyCredential;", "seen1", "", "id", "", "type", "conditionalMediationAvailable", "", "getClientExtensionResults", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientOutputs;", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;)V", "getConditionalMediationAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGetClientExtensionResults", "()Lkotlinx/serialization/json/JsonObject;", "getId", "()Ljava/lang/String;", "rawId", "", "getRawId", "()[B", "rawId$delegate", "Lkotlin/Lazy;", "getResponse", "()Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "getType", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final class PublicKeyCredentialForAttestation implements PublicKeyCredential {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: п043F043F043Fпп043F, reason: contains not printable characters */
    public static int f642043F043F043F043F = 0;

    /* JADX INFO: renamed from: п043Fпп043Fп043F, reason: contains not printable characters */
    public static int f643043F043F043F = 2;

    /* JADX INFO: renamed from: пп043F043Fпп043F, reason: contains not printable characters */
    public static int f644043F043F043F = 73;

    /* JADX INFO: renamed from: пппп043Fп043F, reason: contains not printable characters */
    public static int f645043F043F = 1;

    @Nullable
    private final Boolean conditionalMediationAvailable;

    @Nullable
    private final JsonObject getClientExtensionResults;

    @NotNull
    private final String id;

    /* JADX INFO: renamed from: rawId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy rawId;

    @NotNull
    private final AuthenticatorAttestationResponse response;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: п043F043Fп043F043F043F, reason: contains not printable characters */
        public static int f650043F043F043F043F043F = 19;

        /* JADX INFO: renamed from: п043Fпп043F043F043F, reason: contains not printable characters */
        public static int f651043F043F043F043F = 1;

        /* JADX INFO: renamed from: пп043Fп043F043F043F, reason: contains not printable characters */
        public static int f652043F043F043F043F = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: пппп043F043F043F, reason: contains not printable characters */
        public static int m1126043F043F043F() {
            return 89;
        }

        @NotNull
        public final KSerializer<PublicKeyCredentialForAttestation> serializer() {
            PublicKeyCredentialForAttestation$$serializer publicKeyCredentialForAttestation$$serializer = PublicKeyCredentialForAttestation$$serializer.INSTANCE;
            int i = f650043F043F043F043F043F;
            if ((i * (f651043F043F043F043F + i)) % f652043F043F043F043F != 0) {
                f650043F043F043F043F043F = 85;
                f651043F043F043F043F = m1126043F043F043F();
            }
            int iM1126043F043F043F = m1126043F043F043F();
            if ((iM1126043F043F043F * (f651043F043F043F043F + iM1126043F043F043F)) % f652043F043F043F043F != 0) {
                f651043F043F043F043F = 52;
            }
            return publicKeyCredentialForAttestation$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f644043F043F043F;
        if (((f645043F043F + i) * i) % f643043F043F043F != f642043F043F043F043F) {
            if (((m1115043F043F043F() + f645043F043F) * m1115043F043F043F()) % f643043F043F043F != f642043F043F043F043F) {
                f644043F043F043F = m1115043F043F043F();
                f642043F043F043F043F = 7;
            }
            f644043F043F043F = 93;
            f642043F043F043F043F = m1115043F043F043F();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ PublicKeyCredentialForAttestation(int i, String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAttestationResponse authenticatorAttestationResponse, SerializationConstructorMarker serializationConstructorMarker) {
        if (27 != (i & 27)) {
            PluginExceptionsKt.throwMissingFieldException(i, 27, PublicKeyCredentialForAttestation$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        if ((i & 4) == 0) {
            this.conditionalMediationAvailable = Boolean.FALSE;
        } else {
            this.conditionalMediationAvailable = bool;
        }
        this.getClientExtensionResults = jsonObject;
        this.response = authenticatorAttestationResponse;
        this.rawId = LazyKt.lazy(new Function0<byte[]>() { // from class: com.inmobile.auth.webauthn.PublicKeyCredentialForAttestation.1
            {
                super(0);
            }

            /* JADX INFO: renamed from: п043F043F043Fп043F043F, reason: contains not printable characters */
            public static int m1121043F043F043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: п043Fп043Fп043F043F, reason: contains not printable characters */
            public static int m1122043F043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: пп043F043Fп043F043F, reason: contains not printable characters */
            public static int m1123043F043F043F043F() {
                return 1;
            }

            /* JADX INFO: renamed from: ппп043Fп043F043F, reason: contains not printable characters */
            public static int m1124043F043F043F() {
                return 6;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                byte[] bArrM1125invoke = m1125invoke();
                if (((m1124043F043F043F() + m1123043F043F043F043F()) * m1124043F043F043F()) % m1121043F043F043F043F043F() != m1122043F043F043F043F()) {
                    int iM1124043F043F043F = ((m1124043F043F043F() + m1123043F043F043F043F()) * m1124043F043F043F()) % m1121043F043F043F043F043F();
                    m1122043F043F043F043F();
                }
                return bArrM1125invoke;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m1125invoke() {
                Base64.Decoder urlDecoder = Base64.getUrlDecoder();
                PublicKeyCredentialForAttestation publicKeyCredentialForAttestation = PublicKeyCredentialForAttestation.this;
                int iM1124043F043F043F = m1124043F043F043F() + m1123043F043F043F043F();
                int iM1124043F043F043F2 = m1124043F043F043F();
                int iM1124043F043F043F3 = ((m1124043F043F043F() + m1123043F043F043F043F()) * m1124043F043F043F()) % m1121043F043F043F043F043F();
                m1122043F043F043F043F();
                int iM1121043F043F043F043F043F = (iM1124043F043F043F * iM1124043F043F043F2) % m1121043F043F043F043F043F();
                m1122043F043F043F043F();
                return urlDecoder.decode(publicKeyCredentialForAttestation.getId());
            }
        });
    }

    @JvmStatic
    public static final void write$Self(@NotNull PublicKeyCredentialForAttestation self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f644043F043F043F;
        if (((f645043F043F + i) * i) % f643043F043F043F != f642043F043F043F043F) {
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = m1115043F043F043F();
        }
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.getConditionalMediationAvailable(), Boolean.FALSE)) {
            output.encodeNullableSerializableElement(serialDesc, 2, BooleanSerializer.INSTANCE, self.getConditionalMediationAvailable());
        }
        output.encodeNullableSerializableElement(serialDesc, 3, JsonObjectSerializer.INSTANCE, self.getGetClientExtensionResults());
        output.encodeSerializableElement(serialDesc, 4, AuthenticatorAttestationResponse$$serializer.INSTANCE, self.getResponse());
    }

    /* JADX INFO: renamed from: п043F043Fп043Fп043F, reason: contains not printable characters */
    public static int m1114043F043F043F043F() {
        return 0;
    }

    /* JADX INFO: renamed from: пп043Fп043Fп043F, reason: contains not printable characters */
    public static int m1115043F043F043F() {
        return 49;
    }

    /* JADX INFO: renamed from: ппп043F043Fп043F, reason: contains not printable characters */
    public static int m1116043F043F043F() {
        return 2;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @Nullable
    public Boolean getConditionalMediationAvailable() {
        Boolean bool = this.conditionalMediationAvailable;
        int i = f644043F043F043F;
        int i2 = f645043F043F;
        int i3 = f643043F043F043F;
        if (((i + i2) * i) % i3 != f642043F043F043F043F) {
            if ((i * (i2 + i)) % i3 != 0) {
                f644043F043F043F = m1115043F043F043F();
                f642043F043F043F043F = 60;
            }
            f644043F043F043F = 11;
            f642043F043F043F043F = m1115043F043F043F();
        }
        return bool;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @Nullable
    public JsonObject getGetClientExtensionResults() {
        int i = f644043F043F043F;
        if (((f645043F043F + i) * i) % f643043F043F043F != f642043F043F043F043F) {
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = m1115043F043F043F();
        }
        return this.getClientExtensionResults;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public String getId() {
        String str = this.id;
        int i = f644043F043F043F;
        if (((f645043F043F + i) * i) % f643043F043F043F != f642043F043F043F043F) {
            f644043F043F043F = 32;
            f642043F043F043F043F = 31;
        }
        return str;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public byte[] getRawId() {
        int i = f644043F043F043F;
        int i2 = f645043F043F;
        if (((i + i2) * i) % f643043F043F043F != f642043F043F043F043F) {
            f644043F043F043F = 51;
            f642043F043F043F043F = 50;
        }
        Lazy lazy = this.rawId;
        int i3 = f644043F043F043F;
        if (((i2 + i3) * i3) % m1116043F043F043F() != f642043F043F043F043F) {
            f644043F043F043F = 79;
            f642043F043F043F043F = m1115043F043F043F();
        }
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rawId>(...)");
        return (byte[]) value;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public AuthenticatorAttestationResponse getResponse() {
        int i = f644043F043F043F;
        if (((f645043F043F + i) * i) % f643043F043F043F != m1114043F043F043F043F()) {
            int i2 = f644043F043F043F;
            if (((f645043F043F + i2) * i2) % f643043F043F043F != f642043F043F043F043F) {
                f644043F043F043F = m1115043F043F043F();
                f642043F043F043F043F = m1115043F043F043F();
            }
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = m1115043F043F043F();
        }
        return this.response;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public String getType() {
        int i = f644043F043F043F;
        if ((i * (f645043F043F + i)) % f643043F043F043F != 0) {
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = 39;
        }
        String str = this.type;
        int i2 = f644043F043F043F;
        if (((f645043F043F + i2) * i2) % f643043F043F043F != f642043F043F043F043F) {
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = m1115043F043F043F();
        }
        return str;
    }

    public PublicKeyCredentialForAttestation(@NotNull String str, @NotNull String str2, @Nullable Boolean bool, @Nullable JsonObject jsonObject, @NotNull AuthenticatorAttestationResponse authenticatorAttestationResponse) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(authenticatorAttestationResponse, "response");
        this.id = str;
        this.type = str2;
        this.conditionalMediationAvailable = bool;
        this.getClientExtensionResults = jsonObject;
        this.response = authenticatorAttestationResponse;
        this.rawId = LazyKt.lazy(new Function0<byte[]>() { // from class: com.inmobile.auth.webauthn.PublicKeyCredentialForAttestation$rawId$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: г0433ггггг, reason: contains not printable characters */
            public static int m11270433() {
                return 0;
            }

            /* JADX INFO: renamed from: п043Fп043F043F043F043F, reason: contains not printable characters */
            public static int m1128043F043F043F043F043F() {
                return 1;
            }

            /* JADX INFO: renamed from: пп043F043F043F043F043F, reason: contains not printable characters */
            public static int m1129043F043F043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: ппп043F043F043F043F, reason: contains not printable characters */
            public static int m1130043F043F043F043F() {
                return 5;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                if (((m1130043F043F043F043F() + m1128043F043F043F043F043F()) * m1130043F043F043F043F()) % m1129043F043F043F043F043F() != m11270433()) {
                    int iM1130043F043F043F043F = m1130043F043F043F043F();
                    int iM1128043F043F043F043F043F = (iM1130043F043F043F043F * (m1128043F043F043F043F043F() + iM1130043F043F043F043F)) % m1129043F043F043F043F043F();
                }
                return m1131invoke();
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m1131invoke() {
                return Base64.getUrlDecoder().decode(this.this$0.getId());
            }
        });
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public /* bridge */ /* synthetic */ AuthenticatorResponse getResponse() {
        AuthenticatorAttestationResponse response = getResponse();
        if (((m1115043F043F043F() + f645043F043F) * m1115043F043F043F()) % f643043F043F043F != m1114043F043F043F043F()) {
            f644043F043F043F = m1115043F043F043F();
            f642043F043F043F043F = m1115043F043F043F();
            int i = f644043F043F043F;
            if ((i * (f645043F043F + i)) % f643043F043F043F != 0) {
                f644043F043F043F = m1115043F043F043F();
                f642043F043F043F043F = 38;
            }
        }
        return response;
    }

    public /* synthetic */ PublicKeyCredentialForAttestation(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAttestationResponse authenticatorAttestationResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? Boolean.FALSE : bool, jsonObject, authenticatorAttestationResponse);
    }
}
