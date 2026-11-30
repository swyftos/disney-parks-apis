package com.coroutines.auth.webauthn;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialForAttestation.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialForAttestation$$serializer implements GeneratedSerializer<PublicKeyCredentialForAttestation> {

    @NotNull
    public static final PublicKeyCredentialForAttestation$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: п043F043F043F043Fп043F, reason: contains not printable characters */
    public static int f615043F043F043F043F043F = 1;

    /* JADX INFO: renamed from: п043Fп043F043Fп043F, reason: contains not printable characters */
    public static int f616043F043F043F043F = 26;

    /* JADX INFO: renamed from: пп043Fпп043F043F, reason: contains not printable characters */
    public static int f617043F043F043F = 0;

    /* JADX INFO: renamed from: ппппп043F043F, reason: contains not printable characters */
    public static int f618043F043F = 2;

    static {
        PublicKeyCredentialForAttestation$$serializer publicKeyCredentialForAttestation$$serializer = new PublicKeyCredentialForAttestation$$serializer();
        INSTANCE = publicKeyCredentialForAttestation$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialForAttestation", publicKeyCredentialForAttestation$$serializer, 5);
        int i = f616043F043F043F043F;
        if (((f615043F043F043F043F043F + i) * i) % f618043F043F != f617043F043F043F) {
            f616043F043F043F043F = 80;
            f617043F043F043F = 17;
        }
        pluginGeneratedSerialDescriptor.addElement(DistributedTracing.NR_ID_ATTRIBUTE, false);
        pluginGeneratedSerialDescriptor.addElement(AnalyticsAttribute.TYPE_ATTRIBUTE, false);
        pluginGeneratedSerialDescriptor.addElement("conditionalMediationAvailable", true);
        pluginGeneratedSerialDescriptor.addElement("getClientExtensionResults", false);
        int i2 = f616043F043F043F043F;
        if (((f615043F043F043F043F043F + i2) * i2) % f618043F043F != m1017043F043F043F043F()) {
            f616043F043F043F043F = m1016043F043F043F();
            f617043F043F043F = m1016043F043F043F();
        }
        pluginGeneratedSerialDescriptor.addElement("response", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialForAttestation$$serializer() {
    }

    /* JADX INFO: renamed from: п043F043Fпп043F043F, reason: contains not printable characters */
    public static int m1015043F043F043F043F() {
        return 2;
    }

    /* JADX INFO: renamed from: п043Fппп043F043F, reason: contains not printable characters */
    public static int m1016043F043F043F() {
        return 88;
    }

    /* JADX INFO: renamed from: пп043F043F043Fп043F, reason: contains not printable characters */
    public static int m1017043F043F043F043F() {
        return 0;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int i = f616043F043F043F043F;
        int i2 = f615043F043F043F043F043F;
        int i3 = (i + i2) * i;
        int i4 = f618043F043F;
        if (i3 % i4 != f617043F043F043F) {
            f616043F043F043F043F = 22;
            f617043F043F043F = 80;
        }
        KSerializer<?>[] kSerializerArr = new KSerializer[5];
        int i5 = f616043F043F043F043F;
        if (((i2 + i5) * i5) % i4 != f617043F043F043F) {
            f616043F043F043F043F = 64;
            f617043F043F043F = m1016043F043F043F();
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        kSerializerArr[0] = stringSerializer;
        kSerializerArr[1] = stringSerializer;
        kSerializerArr[2] = BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE);
        kSerializerArr[3] = BuiltinSerializersKt.getNullable(JsonObjectSerializer.INSTANCE);
        kSerializerArr[4] = AuthenticatorAttestationResponse$$serializer.INSTANCE;
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public PublicKeyCredentialForAttestation deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeNullableSerializableElement;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, BooleanSerializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, (Object) null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, AuthenticatorAttestationResponse$$serializer.INSTANCE, (Object) null);
            int i2 = f616043F043F043F043F;
            if (((f615043F043F043F043F043F + i2) * i2) % f618043F043F != f617043F043F043F) {
                f616043F043F043F043F = m1016043F043F043F();
                f617043F043F043F = 60;
            }
            i = 31;
            str = strDecodeStringElement;
            str2 = strDecodeStringElement2;
        } else {
            Object objDecodeNullableSerializableElement3 = null;
            Object objDecodeSerializableElement2 = null;
            Object objDecodeNullableSerializableElement4 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            boolean z = true;
            i = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int i3 = f616043F043F043F043F;
                    if (((f615043F043F043F043F043F + i3) * i3) % f618043F043F != f617043F043F043F) {
                        f616043F043F043F043F = 48;
                        f617043F043F043F = 5;
                    }
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                    i |= 2;
                } else if (iDecodeElementIndex == 2) {
                    objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, BooleanSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                    i |= 4;
                } else if (iDecodeElementIndex == 3) {
                    objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, JsonObjectSerializer.INSTANCE, objDecodeNullableSerializableElement4);
                    i |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, AuthenticatorAttestationResponse$$serializer.INSTANCE, objDecodeSerializableElement2);
                    i |= 16;
                }
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement3;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement4;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
        }
        int i4 = i;
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialForAttestation(i4, str, str2, (Boolean) objDecodeNullableSerializableElement, (JsonObject) objDecodeNullableSerializableElement2, (AuthenticatorAttestationResponse) objDecodeSerializableElement, (SerializationConstructorMarker) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f616043F043F043F043F;
        int i2 = f615043F043F043F043F043F + i;
        if (((m1016043F043F043F() + f615043F043F043F043F043F) * m1016043F043F043F()) % f618043F043F != f617043F043F043F) {
            f616043F043F043F043F = m1016043F043F043F();
            f617043F043F043F = m1016043F043F043F();
        }
        if ((i2 * i) % m1015043F043F043F043F() != f617043F043F043F) {
            f616043F043F043F043F = 87;
            f617043F043F043F = 35;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull PublicKeyCredentialForAttestation value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (((m1016043F043F043F() + f615043F043F043F043F043F) * m1016043F043F043F()) % f618043F043F != f617043F043F043F) {
            f616043F043F043F043F = m1016043F043F043F();
            f617043F043F043F = m1016043F043F043F();
        }
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialForAttestation.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i = f616043F043F043F043F;
        if (((f615043F043F043F043F043F + i) * i) % f618043F043F != f617043F043F043F) {
            f616043F043F043F043F = m1016043F043F043F();
            f617043F043F043F = m1016043F043F043F();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f616043F043F043F043F;
        if ((i * (f615043F043F043F043F043F + i)) % f618043F043F != 0) {
            f616043F043F043F043F = m1016043F043F043F();
            f615043F043F043F043F043F = m1016043F043F043F();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1018deserialize(Decoder decoder) {
        int i = f616043F043F043F043F;
        if (((f615043F043F043F043F043F + i) * i) % f618043F043F != f617043F043F043F) {
            f616043F043F043F043F = m1016043F043F043F();
            f617043F043F043F = m1016043F043F043F();
            int i2 = f616043F043F043F043F;
            if (((f615043F043F043F043F043F + i2) * i2) % m1015043F043F043F043F() != f617043F043F043F) {
                f616043F043F043F043F = 24;
                f617043F043F043F = 90;
            }
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        PublicKeyCredentialForAttestation publicKeyCredentialForAttestation = (PublicKeyCredentialForAttestation) obj;
        int i = f616043F043F043F043F;
        if ((i * (f615043F043F043F043F043F + i)) % f618043F043F != 0) {
            f616043F043F043F043F = 11;
            f617043F043F043F = 0;
        }
        serialize(encoder, publicKeyCredentialForAttestation);
    }
}
