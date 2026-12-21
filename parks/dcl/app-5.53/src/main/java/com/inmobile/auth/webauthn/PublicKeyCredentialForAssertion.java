package com.inmobile.auth.webauthn;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 *2\u00020\u0001:\u0002)*BQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u0011J!\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(HÇ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006+"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "Lcom/inmobile/auth/webauthn/PublicKeyCredential;", "seen1", "", DistributedTracing.NR_ID_ATTRIBUTE, "", AnalyticsAttribute.TYPE_ATTRIBUTE, "conditionalMediationAvailable", "", "getClientExtensionResults", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientOutputs;", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/json/JsonObject;Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;)V", "getConditionalMediationAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGetClientExtensionResults", "()Lkotlinx/serialization/json/JsonObject;", "getId", "()Ljava/lang/String;", "rawId", "", "getRawId", "()[B", "rawId$delegate", "Lkotlin/Lazy;", "getResponse", "()Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "getType", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final class PublicKeyCredentialForAssertion implements PublicKeyCredential {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: п043F043F043Fппп, reason: contains not printable characters */
    public static int f590043F043F043F = 6;

    /* JADX INFO: renamed from: п043F043Fп043Fпп, reason: contains not printable characters */
    public static int f591043F043F043F = 0;

    /* JADX INFO: renamed from: п043Fпп043Fпп, reason: contains not printable characters */
    public static int f592043F043F = 2;

    /* JADX INFO: renamed from: пппп043Fпп, reason: contains not printable characters */
    public static int f593043F = 1;
    private final Boolean conditionalMediationAvailable;
    private final JsonObject getClientExtensionResults;
    private final String id;

    /* JADX INFO: renamed from: rawId$delegate, reason: from kotlin metadata */
    private final Lazy rawId;
    private final AuthenticatorAssertionResponse response;
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: п043F043Fп043F043Fп, reason: contains not printable characters */
        public static int f598043F043F043F043F = 77;

        /* JADX INFO: renamed from: п043Fпппп043F, reason: contains not printable characters */
        public static int f599043F043F = 2;

        /* JADX INFO: renamed from: ппп043F043F043Fп, reason: contains not printable characters */
        public static int f600043F043F043F = 1;

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: п043F043F043F043F043Fп, reason: contains not printable characters */
        public static int m694043F043F043F043F043F() {
            return 0;
        }

        /* JADX INFO: renamed from: п043Fп043F043F043Fп, reason: contains not printable characters */
        public static int m695043F043F043F043F() {
            return 2;
        }

        /* JADX INFO: renamed from: пп043F043F043F043Fп, reason: contains not printable characters */
        public static int m696043F043F043F043F() {
            return 68;
        }

        /* JADX INFO: renamed from: пппппп043F, reason: contains not printable characters */
        public static int m697043F() {
            return 1;
        }

        public final KSerializer<PublicKeyCredentialForAssertion> serializer() {
            return PublicKeyCredentialForAssertion$$serializer.INSTANCE;
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f590043F043F043F;
        if ((i * (m680043F043F043F() + i)) % m683043F043F() != 0) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = m682043F043F();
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
            public static int m689043F043F043F043F() {
                return 22;
            }

            /* JADX INFO: renamed from: п043Fпп043F043Fп, reason: contains not printable characters */
            public static int m690043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: пп043Fп043F043Fп, reason: contains not printable characters */
            public static int m691043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: пппп043F043Fп, reason: contains not printable characters */
            public static int m692043F043F() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                int iM689043F043F043F043F = ((m689043F043F043F043F() + m692043F043F()) * m689043F043F043F043F()) % m690043F043F043F();
                m691043F043F043F();
                return m693invoke();
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m693invoke() {
                int iM689043F043F043F043F = m689043F043F043F043F();
                int iM692043F043F = (iM689043F043F043F043F * (m692043F043F() + iM689043F043F043F043F)) % m690043F043F043F();
                return Base64.getUrlDecoder().decode(PublicKeyCredentialForAssertion.this.getId());
            }
        });
    }

    public PublicKeyCredentialForAssertion(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAssertionResponse authenticatorAssertionResponse) {
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.TYPE_ATTRIBUTE);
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
            public static int m698043F043F043F() {
                return 0;
            }

            /* JADX INFO: renamed from: п043Fп043Fпп043F, reason: contains not printable characters */
            public static int m699043F043F043F() {
                return 2;
            }

            /* JADX INFO: renamed from: пп043Fппп043F, reason: contains not printable characters */
            public static int m700043F043F() {
                return 60;
            }

            /* JADX INFO: renamed from: ппп043Fпп043F, reason: contains not printable characters */
            public static int m701043F043F() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                byte[] bArrM702invoke = m702invoke();
                int iM700043F043F = m700043F043F();
                int iM701043F043F = (iM700043F043F * (m701043F043F() + iM700043F043F)) % m699043F043F043F();
                return bArrM702invoke;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final byte[] m702invoke() {
                int iM700043F043F = ((m700043F043F() + m701043F043F()) * m700043F043F()) % m699043F043F043F();
                m698043F043F043F();
                Base64.Decoder urlDecoder = Base64.getUrlDecoder();
                PublicKeyCredentialForAssertion publicKeyCredentialForAssertion = this.this$0;
                int iM700043F043F2 = m700043F043F();
                int iM701043F043F = (iM700043F043F2 * (m701043F043F() + iM700043F043F2)) % m699043F043F043F();
                return urlDecoder.decode(publicKeyCredentialForAssertion.getId());
            }
        });
    }

    public /* synthetic */ PublicKeyCredentialForAssertion(String str, String str2, Boolean bool, JsonObject jsonObject, AuthenticatorAssertionResponse authenticatorAssertionResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? Boolean.FALSE : bool, jsonObject, authenticatorAssertionResponse);
    }

    @JvmStatic
    public static final void write$Self(PublicKeyCredentialForAssertion self, CompositeEncoder output, SerialDescriptor serialDesc) {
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
        } else if (((m682043F043F() + f593043F) * m682043F043F()) % f592043F043F != m681043F043F043F()) {
            int iM682043F043F = m682043F043F();
            if ((iM682043F043F * (f593043F + iM682043F043F)) % f592043F043F != 0) {
                f590043F043F043F = m682043F043F();
                f591043F043F043F = m682043F043F();
            }
            f590043F043F043F = m682043F043F();
            f591043F043F043F = 60;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, BooleanSerializer.INSTANCE, self.getConditionalMediationAvailable());
        output.encodeNullableSerializableElement(serialDesc, 3, JsonObjectSerializer.INSTANCE, self.getGetClientExtensionResults());
        output.encodeSerializableElement(serialDesc, 4, AuthenticatorAssertionResponse$$serializer.INSTANCE, self.getResponse());
    }

    /* JADX INFO: renamed from: п043Fп043F043Fпп, reason: contains not printable characters */
    public static int m680043F043F043F() {
        return 1;
    }

    /* JADX INFO: renamed from: пп043F043F043Fпп, reason: contains not printable characters */
    public static int m681043F043F043F() {
        return 0;
    }

    /* JADX INFO: renamed from: пп043Fп043Fпп, reason: contains not printable characters */
    public static int m682043F043F() {
        return 63;
    }

    /* JADX INFO: renamed from: ппп043F043Fпп, reason: contains not printable characters */
    public static int m683043F043F() {
        return 2;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public Boolean getConditionalMediationAvailable() {
        Boolean bool = this.conditionalMediationAvailable;
        int i = f590043F043F043F;
        int i2 = f593043F;
        int i3 = f592043F043F;
        if (((i + i2) * i) % i3 != 0) {
            f590043F043F043F = 55;
            f591043F043F043F = 99;
        }
        if (((i + i2) * f590043F043F043F) % i3 != f591043F043F043F) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = m682043F043F();
        }
        return bool;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public JsonObject getGetClientExtensionResults() {
        JsonObject jsonObject = this.getClientExtensionResults;
        int i = f590043F043F043F;
        int i2 = f593043F + i;
        if (((m682043F043F() + f593043F) * m682043F043F()) % m683043F043F() != f591043F043F043F) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = 62;
        }
        if ((i * i2) % m683043F043F() != 0) {
            f590043F043F043F = 6;
            f591043F043F043F = m682043F043F();
        }
        return jsonObject;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public String getId() {
        String str = this.id;
        int i = f590043F043F043F;
        if ((i * (f593043F + i)) % f592043F043F != 0) {
            f590043F043F043F = m682043F043F();
            f593043F = 86;
        }
        return str;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public byte[] getRawId() {
        Object value = this.rawId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-rawId>(...)");
        byte[] bArr = (byte[]) value;
        int iM680043F043F043F = f590043F043F043F + m680043F043F043F();
        int i = f590043F043F043F;
        int i2 = f592043F043F;
        if ((iM680043F043F043F * i) % i2 != f591043F043F043F) {
            if ((i * (f593043F + i)) % i2 != 0) {
                f590043F043F043F = 83;
                f591043F043F043F = m682043F043F();
            }
            f590043F043F043F = 82;
            f591043F043F043F = 49;
        }
        return bArr;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public AuthenticatorAssertionResponse getResponse() {
        if (((f590043F043F043F + m680043F043F043F()) * f590043F043F043F) % f592043F043F != f591043F043F043F) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = m682043F043F();
        }
        return this.response;
    }

    @Override // com.inmobile.auth.webauthn.PublicKeyCredential
    public String getType() {
        int i = f590043F043F043F;
        if ((i * (f593043F + i)) % f592043F043F != 0) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = m682043F043F();
        }
        int i2 = f590043F043F043F;
        if (((f593043F + i2) * i2) % f592043F043F != f591043F043F043F) {
            f590043F043F043F = m682043F043F();
            f591043F043F043F = m682043F043F();
        }
        return this.type;
    }
}
