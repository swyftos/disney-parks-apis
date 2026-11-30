package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 *2\u00020\u0001:\u0002)*BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u0011J!\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(HÇ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006+"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "Lcom/inmobile/auth/webauthn/PublicKeyCredential;", "seen1", MMEConstants.EMPTY, "id", MMEConstants.EMPTY, "type", "conditionalMediationAvailable", MMEConstants.EMPTY, "getClientExtensionResults", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientOutputs;", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;)V", "getConditionalMediationAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGetClientExtensionResults", "()Lkotlinx/serialization/json/JsonObject;", "getId", "()Ljava/lang/String;", "rawId", MMEConstants.EMPTY, "getRawId", "()[B", "rawId$delegate", "Lkotlin/Lazy;", "getResponse", "()Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "getType", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final class PublicKeyCredentialForAttestation implements PublicKeyCredential {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: п043F043F043Fпп043F, reason: contains not printable characters */
    public static int f601043F043F043F043F = 0;

    /* JADX INFO: renamed from: п043Fпп043Fп043F, reason: contains not printable characters */
    public static int f602043F043F043F = 2;

    /* JADX INFO: renamed from: пп043F043Fпп043F, reason: contains not printable characters */
    public static int f603043F043F043F = 73;

    /* JADX INFO: renamed from: пппп043Fп043F, reason: contains not printable characters */
    public static int f604043F043F = 1;
    private final Boolean conditionalMediationAvailable;
    private final JsonObject getClientExtensionResults;
    private final String id;

    /* JADX INFO: renamed from: rawId$delegate, reason: from kotlin metadata */
    private final Lazy rawId;
    private final AuthenticatorAttestationResponse response;
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: п043F043Fп043F043F043F, reason: contains not printable characters */
        public static int f609043F043F043F043F043F = 19;

        /* JADX INFO: renamed from: п043Fпп043F043F043F, reason: contains not printable characters */
        public static int f610043F043F043F043F = 1;

        /* JADX INFO: renamed from: пп043Fп043F043F043F, reason: contains not printable characters */
        public static int f611043F043F043F043F = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: пппп043F043F043F, reason: contains not printable characters */
        public static int m688043F043F043F() {
            return 89;
        }

        public final KSerializer<PublicKeyCredentialForAttestation> serializer() {
            PublicKeyCredentialForAttestation$$serializer publicKeyCredentialForAttestation$$serializer = PublicKeyCredentialForAttestation$$serializer.INSTANCE;
            int i = f609043F043F043F043F043F;
            if ((i * (f610043F043F043F043F + i)) % f611043F043F043F043F != 0) {
                f609043F043F043F043F043F = 85;
                f610043F043F043F043F = m688043F043F043F();
            }
            int iM688043F043F043F = m688043F043F043F();
            if ((iM688043F043F043F * (f610043F043F043F043F + iM688043F043F043F)) % f611043F043F043F043F != 0) {
                f610043F043F043F043F = 52;
            }
            return publicKeyCredentialForAttestation$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f603043F043F043F;
        if (((f604043F043F + i) * i) % f602043F043F043F != f601043F043F043F043F) {
            if (((m677043F043F043F() + f604043F043F) * m677043F043F043F()) % f602043F043F043F != f601043F043F043F043F) {
                f603043F043F043F = m677043F043F043F();
                f601043F043F043F043F = 7;
            }
            f603043F043F043F = 93;
            f601043F043F043F043F = m677043F043F043F();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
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
            public static int m683043F043F043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: п043Fп043Fп043F043F, reason: contains not printable characters */
            public static int m684043F043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: пп043F043Fп043F043F, reason: contains not printable characters */
            public static int m685043F043F043F043F() {
                return 1;
            }

            /* JADX INFO: renamed from: ппп043Fп043F043F, reason: contains not printable characters */
            public static int m686043F043F043F() {
                return 6;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                byte[] bArrM687invoke = m687invoke();
                if (((m686043F043F043F() + m685043F043F043F043F()) * m686043F043F043F()) % m683043F043F043F043F043F() != m684043F043F043F043F()) {
                    int iM686043F043F043F = ((m686043F043F043F() + m685043F043F043F043F()) * m686043F043F043F()) % m683043F043F043F043F043F();
                    m684043F043F043F043F();
                }
                return bArrM687invoke;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m687invoke() {
                Base64.Decoder urlDecoder = Base64.getUrlDecoder();
                PublicKeyCredentialForAttestation publicKeyCredentialForAttestation = PublicKeyCredentialForAttestation.this;
                int iM686043F043F043F = m686043F043F043F() + m685043F043F043F043F();
                int iM686043F043F043F2 = m686043F043F043F();
                int iM686043F043F043F3 = ((m686043F043F043F() + m685043F043F043F043F()) * m686043F043F043F()) % m683043F043F043F043F043F();
                m684043F043F043F043F();
                int iM683043F043F043F043F043F = (iM686043F043F043F * iM686043F043F043F2) % m683043F043F043F043F043F();
                m684043F043F043F043F();
                return urlDecoder.decode(publicKeyCredentialForAttestation.getId());
            }
        });
    }

    @JvmStatic
    public static final void write$Self(PublicKeyCredentialForAttestation self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f603043F043F043F;
        if (((f604043F043F + i) * i) % f602043F043F043F != f601043F043F043F043F) {
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = m677043F043F043F();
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
    public static int m676043F043F043F043F() {
        return 0;
    }

    /* JADX INFO: renamed from: пп043Fп043Fп043F, reason: contains not printable characters */
    public static int m677043F043F043F() {
        return 49;
    }

    /* JADX INFO: renamed from: ппп043F043Fп043F, reason: contains not printable characters */
    public static int m678043F043F043F() {
        return 2;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public Boolean getConditionalMediationAvailable() {
        Boolean bool = this.conditionalMediationAvailable;
        int i = f603043F043F043F;
        int i2 = f604043F043F;
        int i3 = f602043F043F043F;
        if (((i + i2) * i) % i3 != f601043F043F043F043F) {
            if ((i * (i2 + i)) % i3 != 0) {
                f603043F043F043F = m677043F043F043F();
                f601043F043F043F043F = 60;
            }
            f603043F043F043F = 11;
            f601043F043F043F043F = m677043F043F043F();
        }
        return bool;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public JsonObject getGetClientExtensionResults() {
        int i = f603043F043F043F;
        if (((f604043F043F + i) * i) % f602043F043F043F != f601043F043F043F043F) {
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = m677043F043F043F();
        }
        return this.getClientExtensionResults;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public String getId() {
        String str = this.id;
        int i = f603043F043F043F;
        if (((f604043F043F + i) * i) % f602043F043F043F != f601043F043F043F043F) {
            f603043F043F043F = 32;
            f601043F043F043F043F = 31;
        }
        return str;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public byte[] getRawId() {
        int i = f603043F043F043F;
        int i2 = f604043F043F;
        if (((i + i2) * i) % f602043F043F043F != f601043F043F043F043F) {
            f603043F043F043F = 51;
            f601043F043F043F043F = 50;
        }
        Lazy lazy = this.rawId;
        int i3 = f603043F043F043F;
        if (((i2 + i3) * i3) % m678043F043F043F() != f601043F043F043F043F) {
            f603043F043F043F = 79;
            f601043F043F043F043F = m677043F043F043F();
        }
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rawId>(...)");
        return (byte[]) value;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public AuthenticatorAttestationResponse getResponse() {
        int i = f603043F043F043F;
        if (((f604043F043F + i) * i) % f602043F043F043F != m676043F043F043F043F()) {
            int i2 = f603043F043F043F;
            if (((f604043F043F + i2) * i2) % f602043F043F043F != f601043F043F043F043F) {
                f603043F043F043F = m677043F043F043F();
                f601043F043F043F043F = m677043F043F043F();
            }
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = m677043F043F043F();
        }
        return this.response;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public String getType() {
        int i = f603043F043F043F;
        if ((i * (f604043F043F + i)) % f602043F043F043F != 0) {
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = 39;
        }
        String str = this.type;
        int i2 = f603043F043F043F;
        if (((f604043F043F + i2) * i2) % f602043F043F043F != f601043F043F043F043F) {
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = m677043F043F043F();
        }
        return str;
    }

    public PublicKeyCredentialForAttestation(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAttestationResponse authenticatorAttestationResponse) {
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
            public static int m6890433() {
                return 0;
            }

            /* JADX INFO: renamed from: п043Fп043F043F043F043F, reason: contains not printable characters */
            public static int m690043F043F043F043F043F() {
                return 1;
            }

            /* JADX INFO: renamed from: пп043F043F043F043F043F, reason: contains not printable characters */
            public static int m691043F043F043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: ппп043F043F043F043F, reason: contains not printable characters */
            public static int m692043F043F043F043F() {
                return 5;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                if (((m692043F043F043F043F() + m690043F043F043F043F043F()) * m692043F043F043F043F()) % m691043F043F043F043F043F() != m6890433()) {
                    int iM692043F043F043F043F = m692043F043F043F043F();
                    int iM690043F043F043F043F043F = (iM692043F043F043F043F * (m690043F043F043F043F043F() + iM692043F043F043F043F)) % m691043F043F043F043F043F();
                }
                return m693invoke();
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m693invoke() {
                return Base64.getUrlDecoder().decode(this.this$0.getId());
            }
        });
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    public /* bridge */ /* synthetic */ AuthenticatorResponse getResponse() {
        AuthenticatorAttestationResponse response = getResponse();
        if (((m677043F043F043F() + f604043F043F) * m677043F043F043F()) % f602043F043F043F != m676043F043F043F043F()) {
            f603043F043F043F = m677043F043F043F();
            f601043F043F043F043F = m677043F043F043F();
            int i = f603043F043F043F;
            if ((i * (f604043F043F + i)) % f602043F043F043F != 0) {
                f603043F043F043F = m677043F043F043F();
                f601043F043F043F043F = 38;
            }
        }
        return response;
    }

    public /* synthetic */ PublicKeyCredentialForAttestation(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAttestationResponse authenticatorAttestationResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? Boolean.FALSE : bool, jsonObject, authenticatorAttestationResponse);
    }
}
