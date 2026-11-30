package com.inmobile.auth.api;

import com.inmobile.auth.webauthn.PublicKeyCredentialForAttestation;
import com.inmobile.auth.webauthn.PublicKeyCredentialForAttestation$$serializer;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationResultRequest.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationResultRequest$Data$$serializer implements GeneratedSerializer<AFARegistrationResultRequest.Data> {
    public static final AFARegistrationResultRequest$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ю044E044E044Eюю044E, reason: contains not printable characters */
    public static int f485044E044E044E044E = 0;

    /* JADX INFO: renamed from: ю044E044Eююю044E, reason: contains not printable characters */
    public static int f486044E044E044E = 1;

    /* JADX INFO: renamed from: ю044Eюююю044E, reason: contains not printable characters */
    public static int f487044E044E = 98;

    /* JADX INFO: renamed from: ююю044Eюю044E, reason: contains not printable characters */
    public static int f488044E044E = 2;

    static {
        AFARegistrationResultRequest$Data$$serializer aFARegistrationResultRequest$Data$$serializer = new AFARegistrationResultRequest$Data$$serializer();
        INSTANCE = aFARegistrationResultRequest$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFARegistrationResultRequest.Data", aFARegistrationResultRequest$Data$$serializer, 3);
        int i = f487044E044E;
        if (((f486044E044E044E + i) * i) % f488044E044E != f485044E044E044E044E) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = 90;
        }
        pluginGeneratedSerialDescriptor.addElement("afaToken", false);
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        pluginGeneratedSerialDescriptor.addElement("createCredResult", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationResultRequest$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ю044Eю044Eюю044E, reason: contains not printable characters */
    public static int m5360044E044E044E() {
        return 46;
    }

    /* JADX INFO: renamed from: юю044E044Eюю044E, reason: contains not printable characters */
    public static int m5361044E044E044E() {
        return 1;
    }

    /* JADX INFO: renamed from: юю044Eююю044E, reason: contains not printable characters */
    public static int m5362044E044E() {
        return 0;
    }

    /* JADX INFO: renamed from: юююю044Eю044E, reason: contains not printable characters */
    public static int m5363044E044E() {
        return 2;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        int i = f487044E044E;
        if (((f486044E044E044E + i) * i) % f488044E044E != f485044E044E044E044E) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = m5360044E044E044E();
        }
        KSerializer<?>[] kSerializerArr = {StringSerializer.INSTANCE, BytesAsBase64Serializer.INSTANCE, PublicKeyCredentialForAttestation$$serializer.INSTANCE};
        int i2 = f487044E044E;
        if ((i2 * (f486044E044E044E + i2)) % f488044E044E != 0) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = m5360044E044E044E();
        }
        return kSerializerArr;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFARegistrationResultRequest.Data deserialize(Decoder decoder) {
        Object objDecodeSerializableElement;
        String str;
        int i;
        Object objDecodeSerializableElement2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, null);
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, PublicKeyCredentialForAttestation$$serializer.INSTANCE, null);
            str = strDecodeStringElement;
            i = 7;
        } else {
            Object objDecodeSerializableElement4 = null;
            String strDecodeStringElement2 = null;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement3);
                    i2 |= 2;
                    if (((f487044E044E + m5361044E044E044E()) * f487044E044E) % f488044E044E != f485044E044E044E044E) {
                        f487044E044E = m5360044E044E044E();
                        f485044E044E044E044E = m5360044E044E044E();
                        int i3 = f487044E044E;
                        if (((f486044E044E044E + i3) * i3) % f488044E044E != m5362044E044E()) {
                            f487044E044E = 66;
                            f485044E044E044E044E = 23;
                        }
                    }
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, PublicKeyCredentialForAttestation$$serializer.INSTANCE, objDecodeSerializableElement4);
                    i2 |= 4;
                }
            }
            objDecodeSerializableElement = objDecodeSerializableElement3;
            str = strDecodeStringElement2;
            i = i2;
            objDecodeSerializableElement2 = objDecodeSerializableElement4;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationResultRequest.Data(i, str, (byte[]) objDecodeSerializableElement, (PublicKeyCredentialForAttestation) objDecodeSerializableElement2, null);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int iM5361044E044E044E = (f487044E044E + m5361044E044E044E()) * f487044E044E;
        int i = f488044E044E;
        if (iM5361044E044E044E % i != f485044E044E044E044E) {
            f487044E044E = 46;
            if ((46 * (f486044E044E044E + 46)) % i != 0) {
                f487044E044E = m5360044E044E044E();
                f485044E044E044E044E = m5360044E044E044E();
            }
            f485044E044E044E044E = m5360044E044E044E();
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationResultRequest.Data value) {
        int i = f487044E044E;
        if (((f486044E044E044E + i) * i) % f488044E044E != f485044E044E044E044E) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = m5360044E044E044E();
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationResultRequest.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
        int i2 = f487044E044E;
        if ((i2 * (f486044E044E044E + i2)) % f488044E044E != 0) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = m5360044E044E044E();
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f487044E044E;
        if (((f486044E044E044E + i) * i) % m5363044E044E() != f485044E044E044E044E) {
            f487044E044E = 62;
            f485044E044E044E044E = m5360044E044E044E();
        }
        serialize(encoder, (AFARegistrationResultRequest.Data) obj);
        if (((m5360044E044E044E() + f486044E044E044E) * m5360044E044E044E()) % m5363044E044E() != f485044E044E044E044E) {
            f487044E044E = m5360044E044E044E();
            f485044E044E044E044E = 35;
        }
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f487044E044E;
        if (((f486044E044E044E + i) * i) % f488044E044E != m5362044E044E()) {
            f487044E044E = m5360044E044E044E();
            f486044E044E044E = m5360044E044E044E();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
