package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 +2\u00020\u0001:\u0002*+Bi\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\r\u0012\u000e\u0010\u000e\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013B[\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010¢\u0006\u0002\u0010\u0014J!\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)HÇ\u0001R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000e\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0019\u0010\f\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001e¨\u0006,\u0080å\b\u0004\u0080å\b\u0006\u0080å\b\u0007\u0080å\b\t\u0080å\b\f\u0080å\b\u000e"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "challenge", MMEConstants.EMPTY, "timeout", "rpId", MMEConstants.EMPTY, "allowCredentials", MMEConstants.EMPTY, "Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor;", "userVerification", "Lcom/inmobile/auth/webauthn/UserVerificationRequirement;", "inputs", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientInputs;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[BLjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "([BLjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getAllowCredentials", "()Ljava/util/List;", "getChallenge$annotations", "()V", "getChallenge", "()[B", "getInputs", "()Lkotlinx/serialization/json/JsonObject;", "getRpId", "()Ljava/lang/String;", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserVerification", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public class PublicKeyCredentialRequestOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: г0433г0433г0433г, reason: contains not printable characters */
    public static int f624043304330433 = 83;

    /* JADX INFO: renamed from: гг04330433г0433г, reason: contains not printable characters */
    public static int f625043304330433 = 0;

    /* JADX INFO: renamed from: гг0433г04330433г, reason: contains not printable characters */
    public static int f626043304330433 = 1;

    /* JADX INFO: renamed from: гггг04330433г, reason: contains not printable characters */
    public static int f62704330433 = 2;
    private final List<PublicKeyCredentialDescriptor> allowCredentials;
    private final byte[] challenge;
    private final JsonObject inputs;
    private final String rpId;
    private final Integer timeout;
    private final String userVerification;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: г043304330433гг0433, reason: contains not printable characters */
        public static int f6320433043304330433 = 2;

        /* JADX INFO: renamed from: гг04330433гг0433, reason: contains not printable characters */
        public static int f633043304330433 = 1;

        /* JADX INFO: renamed from: ггг0433гг0433, reason: contains not printable characters */
        public static int f63404330433 = 5;

        private Companion() {
        }

        /* JADX INFO: renamed from: г0433г0433гг0433, reason: contains not printable characters */
        public static int m710043304330433() {
            return 0;
        }

        /* JADX INFO: renamed from: г0433гг0433г0433, reason: contains not printable characters */
        public static int m711043304330433() {
            return 25;
        }

        /* JADX INFO: renamed from: гггг0433г0433, reason: contains not printable characters */
        public static int m71204330433() {
            return 1;
        }

        public final KSerializer<PublicKeyCredentialRequestOptions> serializer() {
            int i = f63404330433;
            if (((f633043304330433 + i) * i) % f6320433043304330433 != m710043304330433()) {
                f63404330433 = 62;
                f633043304330433 = 62;
            }
            PublicKeyCredentialRequestOptions$$serializer publicKeyCredentialRequestOptions$$serializer = PublicKeyCredentialRequestOptions$$serializer.INSTANCE;
            int i2 = f63404330433;
            if ((i2 * (m71204330433() + i2)) % f6320433043304330433 != 0) {
                f63404330433 = m711043304330433();
                f633043304330433 = 8;
            }
            return publicKeyCredentialRequestOptions$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        int iM704043304330433 = (m704043304330433() + f626043304330433) * m704043304330433();
        int i = f62704330433;
        if (iM704043304330433 % i != f625043304330433) {
            int i2 = f624043304330433;
            if ((i2 * (f626043304330433 + i2)) % i != 0) {
                f624043304330433 = m704043304330433();
                f625043304330433 = 98;
            }
            f624043304330433 = m704043304330433();
            f625043304330433 = m704043304330433();
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ PublicKeyCredentialRequestOptions(int i, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, Integer num, String str, List list, String str2, JsonObject jsonObject, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE.getDescriptor());
        }
        this.challenge = bArr;
        if ((i & 2) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i & 4) == 0) {
            this.rpId = null;
        } else {
            this.rpId = str;
        }
        if ((i & 8) == 0) {
            this.allowCredentials = CollectionsKt.emptyList();
        } else {
            this.allowCredentials = list;
        }
        if ((i & 16) == 0) {
            this.userVerification = "preferred";
        } else {
            this.userVerification = str2;
        }
        if ((i & 32) == 0) {
            this.inputs = null;
        } else {
            this.inputs = jsonObject;
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getChallenge$annotations() {
    }

    @JvmStatic
    public static final void write$Self(PublicKeyCredentialRequestOptions self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        int i = f624043304330433;
        if ((i * (f626043304330433 + i)) % f62704330433 != 0) {
            f624043304330433 = m704043304330433();
            f625043304330433 = m704043304330433();
        }
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, BytesAsBase64Serializer.INSTANCE, self.challenge);
        if (output.shouldEncodeElementDefault(serialDesc, 1)) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.timeout);
        } else if (self.timeout != null) {
            int i2 = f624043304330433;
            if ((i2 * (f626043304330433 + i2)) % f62704330433 != 0) {
                f624043304330433 = 54;
                f625043304330433 = 84;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.timeout);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.rpId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.rpId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.allowCredentials, CollectionsKt.emptyList())) {
            output.encodeNullableSerializableElement(serialDesc, 3, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), self.allowCredentials);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.userVerification, "preferred")) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.userVerification);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.inputs == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, JsonObjectSerializer.INSTANCE, self.inputs);
    }

    /* JADX INFO: renamed from: г043304330433г0433г, reason: contains not printable characters */
    public static int m7020433043304330433() {
        return 1;
    }

    /* JADX INFO: renamed from: г04330433г04330433г, reason: contains not printable characters */
    public static int m7030433043304330433() {
        return 2;
    }

    /* JADX INFO: renamed from: г0433гг04330433г, reason: contains not printable characters */
    public static int m704043304330433() {
        return 91;
    }

    public final List<PublicKeyCredentialDescriptor> getAllowCredentials() {
        int i = f624043304330433;
        if ((i * (f626043304330433 + i)) % m7030433043304330433() != 0) {
            f624043304330433 = 9;
            f625043304330433 = 40;
        }
        return this.allowCredentials;
    }

    public final byte[] getChallenge() {
        byte[] bArr = this.challenge;
        if (((f624043304330433 + m7020433043304330433()) * f624043304330433) % f62704330433 != f625043304330433) {
            f624043304330433 = m704043304330433();
            f625043304330433 = 70;
        }
        return bArr;
    }

    public final JsonObject getInputs() {
        int i = f624043304330433;
        if (((f626043304330433 + i) * i) % f62704330433 != f625043304330433) {
            f624043304330433 = 50;
            f625043304330433 = 43;
        }
        JsonObject jsonObject = this.inputs;
        if (((m704043304330433() + f626043304330433) * m704043304330433()) % m7030433043304330433() != f625043304330433) {
            f624043304330433 = m704043304330433();
            f625043304330433 = m704043304330433();
        }
        return jsonObject;
    }

    public final String getRpId() {
        String str = this.rpId;
        if (((m704043304330433() + f626043304330433) * m704043304330433()) % f62704330433 != f625043304330433) {
            f624043304330433 = m704043304330433();
            f625043304330433 = m704043304330433();
            int i = f624043304330433;
            if ((i * (f626043304330433 + i)) % f62704330433 != 0) {
                f624043304330433 = m704043304330433();
                f625043304330433 = m704043304330433();
            }
        }
        return str;
    }

    public final Integer getTimeout() {
        int i = f624043304330433;
        if (((f626043304330433 + i) * i) % f62704330433 != f625043304330433) {
            f624043304330433 = 51;
            f625043304330433 = 29;
        }
        return this.timeout;
    }

    public final String getUserVerification() {
        return this.userVerification;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublicKeyCredentialRequestOptions(byte[] bArr, Integer num, String str, List<? extends PublicKeyCredentialDescriptor> list, String str2, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(bArr, "challenge");
        this.challenge = bArr;
        this.timeout = num;
        this.rpId = str;
        this.allowCredentials = list;
        this.userVerification = str2;
        this.inputs = jsonObject;
    }

    public /* synthetic */ PublicKeyCredentialRequestOptions(byte[] bArr, Integer num, String str, List list, String str2, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? "preferred" : str2, (i & 32) != 0 ? null : jsonObject);
    }
}
