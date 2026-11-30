package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/AuthenticatorAttestationResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", MMEConstants.EMPTY, "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", MMEConstants.EMPTY, "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
public final class AuthenticatorAttestationResponse$$serializer implements GeneratedSerializer<AuthenticatorAttestationResponse> {
    public static final AuthenticatorAttestationResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Ќ040C040C040C040C040CЌ, reason: contains not printable characters */
    public static int f531040C040C040C040C040C = 1;

    /* JADX INFO: renamed from: Ќ040CЌ040C040C040CЌ, reason: contains not printable characters */
    public static int f532040C040C040C040C = 28;

    /* JADX INFO: renamed from: ЌЌ040C040C040C040CЌ, reason: contains not printable characters */
    public static int f533040C040C040C040C = 0;

    /* JADX INFO: renamed from: ЌЌЌЌЌЌ040C, reason: contains not printable characters */
    public static int f534040C = 2;

    static {
        AuthenticatorAttestationResponse$$serializer authenticatorAttestationResponse$$serializer = new AuthenticatorAttestationResponse$$serializer();
        INSTANCE = authenticatorAttestationResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.AuthenticatorAttestationResponse", authenticatorAttestationResponse$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("clientDataJSON", false);
        if (((f532040C040C040C040C + m607040C040C()) * f532040C040C040C040C) % f534040C != f533040C040C040C040C) {
            f532040C040C040C040C = 73;
            f533040C040C040C040C = m606040C040C();
        }
        pluginGeneratedSerialDescriptor.addElement("attestationObject", false);
        int i = f532040C040C040C040C;
        if ((i * (f531040C040C040C040C040C + i)) % f534040C != 0) {
            f532040C040C040C040C = m606040C040C();
            f533040C040C040C040C = 95;
        }
        pluginGeneratedSerialDescriptor.addElement("transports", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AuthenticatorAttestationResponse$$serializer() {
    }

    /* JADX INFO: renamed from: Ќ040C040CЌЌЌ040C, reason: contains not printable characters */
    public static int m605040C040C040C() {
        return 0;
    }

    /* JADX INFO: renamed from: Ќ040CЌЌЌЌ040C, reason: contains not printable characters */
    public static int m606040C040C() {
        return 77;
    }

    /* JADX INFO: renamed from: ЌЌ040CЌЌЌ040C, reason: contains not printable characters */
    public static int m607040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: ЌЌЌ040CЌЌ040C, reason: contains not printable characters */
    public static int m608040C040C() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?> arrayListSerializer = new ArrayListSerializer<>(StringSerializer.INSTANCE);
        int i = f532040C040C040C040C;
        int i2 = f531040C040C040C040C040C;
        int i3 = i + i2;
        if ((i * (i2 + i)) % f534040C != 0) {
            f532040C040C040C040C = m606040C040C();
            f533040C040C040C040C = 81;
        }
        if ((i3 * f532040C040C040C040C) % f534040C != f533040C040C040C040C) {
            f532040C040C040C040C = 77;
            f533040C040C040C040C = m606040C040C();
        }
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        return new KSerializer[]{bytesAsBase64Serializer, bytesAsBase64Serializer, arrayListSerializer};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AuthenticatorAttestationResponse deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        int i;
        Object objDecodeSerializableElement2;
        Object objDecodeSerializableElement3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement4 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
            Object objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, bytesAsBase64Serializer, (Object) null);
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, bytesAsBase64Serializer, (Object) null);
            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, new ArrayListSerializer(StringSerializer.INSTANCE), (Object) null);
            objDecodeSerializableElement = objDecodeSerializableElement5;
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objDecodeSerializableElement6 = null;
            objDecodeSerializableElement = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int i3 = f532040C040C040C040C;
                    if (((f531040C040C040C040C040C + i3) * i3) % f534040C != f533040C040C040C040C) {
                        f532040C040C040C040C = 1;
                        f533040C040C040C040C = m606040C040C();
                    }
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement4);
                    i2 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    if (((m606040C040C() + f531040C040C040C040C040C) * m606040C040C()) % f534040C != f533040C040C040C040C) {
                        f532040C040C040C040C = 98;
                        f533040C040C040C040C = 38;
                    }
                    objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, new ArrayListSerializer(StringSerializer.INSTANCE), objDecodeSerializableElement6);
                    i2 |= 4;
                }
            }
            i = i2;
            objDecodeSerializableElement2 = objDecodeSerializableElement4;
            objDecodeSerializableElement3 = objDecodeSerializableElement6;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AuthenticatorAttestationResponse(i, (byte[]) objDecodeSerializableElement, (byte[]) objDecodeSerializableElement2, (List) objDecodeSerializableElement3, (SerializationConstructorMarker) null);
    }

    public SerialDescriptor getDescriptor() {
        int i = f532040C040C040C040C;
        if (((f531040C040C040C040C040C + i) * i) % f534040C != f533040C040C040C040C) {
            f532040C040C040C040C = m606040C040C();
            f533040C040C040C040C = 17;
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i2 = f532040C040C040C040C;
        if ((i2 * (m607040C040C() + i2)) % f534040C != 0) {
            f532040C040C040C040C = 36;
            f533040C040C040C040C = m606040C040C();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AuthenticatorAttestationResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AuthenticatorAttestationResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
        int i = f532040C040C040C040C;
        if (((f531040C040C040C040C040C + i) * i) % f534040C != m605040C040C040C()) {
            f532040C040C040C040C = 56;
            f533040C040C040C040C = m606040C040C();
            int i2 = f532040C040C040C040C;
            if ((i2 * (f531040C040C040C040C040C + i2)) % f534040C != 0) {
                f532040C040C040C040C = m606040C040C();
                f533040C040C040C040C = 51;
            }
        }
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f532040C040C040C040C;
        if (((f531040C040C040C040C040C + i) * i) % f534040C != f533040C040C040C040C) {
            f532040C040C040C040C = m606040C040C();
            f533040C040C040C040C = 46;
        }
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i2 = f532040C040C040C040C;
        if ((i2 * (f531040C040C040C040C040C + i2)) % f534040C != 0) {
            f532040C040C040C040C = 24;
            f533040C040C040C040C = m606040C040C();
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m609deserialize(Decoder decoder) throws UnknownFieldException {
        AuthenticatorAttestationResponse authenticatorAttestationResponseDeserialize = deserialize(decoder);
        int i = f532040C040C040C040C;
        if (((f531040C040C040C040C040C + i) * i) % f534040C != f533040C040C040C040C) {
            f532040C040C040C040C = 64;
            f533040C040C040C040C = m606040C040C();
        }
        return authenticatorAttestationResponseDeserialize;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f532040C040C040C040C;
        int i2 = f531040C040C040C040C040C;
        int i3 = f534040C;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f533040C040C040C040C) {
                f532040C040C040C040C = 12;
                f533040C040C040C040C = m606040C040C();
            }
            f532040C040C040C040C = 71;
            f533040C040C040C040C = 67;
        }
        serialize(encoder, (AuthenticatorAttestationResponse) obj);
    }
}
