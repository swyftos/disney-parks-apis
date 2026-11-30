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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 *2\u00020\u0001:\u0002)*BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u0011J!\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(HÇ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006+"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "Lcom/inmobile/auth/webauthn/PublicKeyCredential;", "seen1", "", "id", "", "type", "conditionalMediationAvailable", "", "getClientExtensionResults", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientOutputs;", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;)V", "getConditionalMediationAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGetClientExtensionResults", "()Lkotlinx/serialization/json/JsonObject;", "getId", "()Ljava/lang/String;", "rawId", "", "getRawId", "()[B", "rawId$delegate", "Lkotlin/Lazy;", "getResponse", "()Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "getType", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final class PublicKeyCredentialForAssertion implements PublicKeyCredential {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: п043F043F043Fппп, reason: contains not printable characters */
    public static int f631043F043F043F = 6;

    /* JADX INFO: renamed from: п043F043Fп043Fпп, reason: contains not printable characters */
    public static int f632043F043F043F = 0;

    /* JADX INFO: renamed from: п043Fпп043Fпп, reason: contains not printable characters */
    public static int f633043F043F = 2;

    /* JADX INFO: renamed from: пппп043Fпп, reason: contains not printable characters */
    public static int f634043F = 1;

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
    private final AuthenticatorAssertionResponse response;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: п043F043Fп043F043Fп, reason: contains not printable characters */
        public static int f639043F043F043F043F = 77;

        /* JADX INFO: renamed from: п043Fпппп043F, reason: contains not printable characters */
        public static int f640043F043F = 2;

        /* JADX INFO: renamed from: ппп043F043F043Fп, reason: contains not printable characters */
        public static int f641043F043F043F = 1;

        private Companion() {
        }

        /* JADX INFO: renamed from: п043F043F043F043F043Fп, reason: contains not printable characters */
        public static int m1105043F043F043F043F043F() {
            return 0;
        }

        /* JADX INFO: renamed from: п043Fп043F043F043Fп, reason: contains not printable characters */
        public static int m1106043F043F043F043F() {
            return 2;
        }

        /* JADX INFO: renamed from: пп043F043F043F043Fп, reason: contains not printable characters */
        public static int m1107043F043F043F043F() {
            return 68;
        }

        /* JADX INFO: renamed from: пппппп043F, reason: contains not printable characters */
        public static int m1108043F() {
            return 1;
        }

        @NotNull
        public final KSerializer<PublicKeyCredentialForAssertion> serializer() {
            return PublicKeyCredentialForAssertion$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f631043F043F043F;
        if ((i * (m1091043F043F043F() + i)) % m1094043F043F() != 0) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = m1093043F043F();
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ PublicKeyCredentialForAssertion(int i, String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAssertionResponse authenticatorAssertionResponse, SerializationConstructorMarker serializationConstructorMarker) {
        if (27 != (i & 27)) {
            PluginExceptionsKt.throwMissingFieldException(i, 27, PublicKeyCredentialForAssertion$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = str2;
        if ((i & 4) == 0) {
            this.conditionalMediationAvailable = Boolean.FALSE;
        } else {
            this.conditionalMediationAvailable = bool;
        }
        this.getClientExtensionResults = jsonObject;
        this.response = authenticatorAssertionResponse;
        this.rawId = LazyKt.lazy(new Function0<byte[]>() { // from class: com.inmobile.auth.webauthn.PublicKeyCredentialForAssertion.1
            {
                super(0);
            }

            /* JADX INFO: renamed from: п043F043F043Fп043Fп, reason: contains not printable characters */
            public static int m1100043F043F043F043F() {
                return 22;
            }

            /* JADX INFO: renamed from: п043Fпп043F043Fп, reason: contains not printable characters */
            public static int m1101043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: пп043Fп043F043Fп, reason: contains not printable characters */
            public static int m1102043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: пппп043F043Fп, reason: contains not printable characters */
            public static int m1103043F043F() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM1100043F043F043F043F = ((m1100043F043F043F043F() + m1103043F043F()) * m1100043F043F043F043F()) % m1101043F043F043F();
                m1102043F043F043F();
                return m1104invoke();
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m1104invoke() {
                int iM1100043F043F043F043F = m1100043F043F043F043F();
                int iM1103043F043F = (iM1100043F043F043F043F * (m1103043F043F() + iM1100043F043F043F043F)) % m1101043F043F043F();
                return Base64.getUrlDecoder().decode(PublicKeyCredentialForAssertion.this.getId());
            }
        });
    }

    @JvmStatic
    public static final void write$Self(@NotNull PublicKeyCredentialForAssertion self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.getId());
        output.encodeStringElement(serialDesc, 1, self.getType());
        if (!output.shouldEncodeElementDefault(serialDesc, 2)) {
            if (!Intrinsics.areEqual(self.getConditionalMediationAvailable(), Boolean.FALSE)) {
            }
            output.encodeNullableSerializableElement(serialDesc, 3, JsonObjectSerializer.INSTANCE, self.getGetClientExtensionResults());
            output.encodeSerializableElement(serialDesc, 4, AuthenticatorAssertionResponse$$serializer.INSTANCE, self.getResponse());
        } else if (((m1093043F043F() + f634043F) * m1093043F043F()) % f633043F043F != m1092043F043F043F()) {
            int iM1093043F043F = m1093043F043F();
            if ((iM1093043F043F * (f634043F + iM1093043F043F)) % f633043F043F != 0) {
                f631043F043F043F = m1093043F043F();
                f632043F043F043F = m1093043F043F();
            }
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = 60;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, BooleanSerializer.INSTANCE, self.getConditionalMediationAvailable());
        output.encodeNullableSerializableElement(serialDesc, 3, JsonObjectSerializer.INSTANCE, self.getGetClientExtensionResults());
        output.encodeSerializableElement(serialDesc, 4, AuthenticatorAssertionResponse$$serializer.INSTANCE, self.getResponse());
    }

    /* JADX INFO: renamed from: п043Fп043F043Fпп, reason: contains not printable characters */
    public static int m1091043F043F043F() {
        return 1;
    }

    /* JADX INFO: renamed from: пп043F043F043Fпп, reason: contains not printable characters */
    public static int m1092043F043F043F() {
        return 0;
    }

    /* JADX INFO: renamed from: пп043Fп043Fпп, reason: contains not printable characters */
    public static int m1093043F043F() {
        return 63;
    }

    /* JADX INFO: renamed from: ппп043F043Fпп, reason: contains not printable characters */
    public static int m1094043F043F() {
        return 2;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @Nullable
    public Boolean getConditionalMediationAvailable() {
        Boolean bool = this.conditionalMediationAvailable;
        int i = f631043F043F043F;
        int i2 = f634043F;
        int i3 = f633043F043F;
        if (((i + i2) * i) % i3 != 0) {
            f631043F043F043F = 55;
            f632043F043F043F = 99;
        }
        if (((i + i2) * f631043F043F043F) % i3 != f632043F043F043F) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = m1093043F043F();
        }
        return bool;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @Nullable
    public JsonObject getGetClientExtensionResults() {
        JsonObject jsonObject = this.getClientExtensionResults;
        int i = f631043F043F043F;
        int i2 = f634043F + i;
        if (((m1093043F043F() + f634043F) * m1093043F043F()) % m1094043F043F() != f632043F043F043F) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = 62;
        }
        if ((i * i2) % m1094043F043F() != 0) {
            f631043F043F043F = 6;
            f632043F043F043F = m1093043F043F();
        }
        return jsonObject;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public String getId() {
        String str = this.id;
        int i = f631043F043F043F;
        if ((i * (f634043F + i)) % f633043F043F != 0) {
            f631043F043F043F = m1093043F043F();
            f634043F = 86;
        }
        return str;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public byte[] getRawId() {
        Object value = this.rawId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rawId>(...)");
        byte[] bArr = (byte[]) value;
        int iM1091043F043F043F = f631043F043F043F + m1091043F043F043F();
        int i = f631043F043F043F;
        int i2 = f633043F043F;
        if ((iM1091043F043F043F * i) % i2 != f632043F043F043F) {
            if ((i * (f634043F + i)) % i2 != 0) {
                f631043F043F043F = 83;
                f632043F043F043F = m1093043F043F();
            }
            f631043F043F043F = 82;
            f632043F043F043F = 49;
        }
        return bArr;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public AuthenticatorAssertionResponse getResponse() {
        if (((f631043F043F043F + m1091043F043F043F()) * f631043F043F043F) % f633043F043F != f632043F043F043F) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = m1093043F043F();
        }
        return this.response;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredential
    @NotNull
    public String getType() {
        int i = f631043F043F043F;
        if ((i * (f634043F + i)) % f633043F043F != 0) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = m1093043F043F();
        }
        int i2 = f631043F043F043F;
        if (((f634043F + i2) * i2) % f633043F043F != f632043F043F043F) {
            f631043F043F043F = m1093043F043F();
            f632043F043F043F = m1093043F043F();
        }
        return this.type;
    }

    public PublicKeyCredentialForAssertion(@NotNull String str, @NotNull String str2, @Nullable Boolean bool, @Nullable JsonObject jsonObject, @NotNull AuthenticatorAssertionResponse authenticatorAssertionResponse) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(authenticatorAssertionResponse, "response");
        this.id = str;
        this.type = str2;
        this.conditionalMediationAvailable = bool;
        this.getClientExtensionResults = jsonObject;
        this.response = authenticatorAssertionResponse;
        this.rawId = LazyKt.lazy(new Function0<byte[]>() { // from class: com.inmobile.auth.webauthn.PublicKeyCredentialForAssertion$rawId$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: п043F043Fппп043F, reason: contains not printable characters */
            public static int m1109043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: п043Fп043Fпп043F, reason: contains not printable characters */
            public static int m1110043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: пп043Fппп043F, reason: contains not printable characters */
            public static int m1111043F043F() {
                return 60;
            }

            /* JADX INFO: renamed from: ппп043Fпп043F, reason: contains not printable characters */
            public static int m1112043F043F() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                byte[] bArrM1113invoke = m1113invoke();
                int iM1111043F043F = m1111043F043F();
                int iM1112043F043F = (iM1111043F043F * (m1112043F043F() + iM1111043F043F)) % m1110043F043F043F();
                return bArrM1113invoke;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m1113invoke() {
                int iM1111043F043F = ((m1111043F043F() + m1112043F043F()) * m1111043F043F()) % m1110043F043F043F();
                m1109043F043F043F();
                Base64.Decoder urlDecoder = Base64.getUrlDecoder();
                PublicKeyCredentialForAssertion publicKeyCredentialForAssertion = this.this$0;
                int iM1111043F043F2 = m1111043F043F();
                int iM1112043F043F = (iM1111043F043F2 * (m1112043F043F() + iM1111043F043F2)) % m1110043F043F043F();
                return urlDecoder.decode(publicKeyCredentialForAssertion.getId());
            }
        });
    }

    public /* synthetic */ PublicKeyCredentialForAssertion(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAssertionResponse authenticatorAssertionResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? Boolean.FALSE : bool, jsonObject, authenticatorAssertionResponse);
    }
}
