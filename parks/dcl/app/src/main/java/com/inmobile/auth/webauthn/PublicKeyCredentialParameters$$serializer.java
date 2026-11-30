package com.inmobile.auth.webauthn;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialParameters.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialParameters;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialParameters$$serializer implements GeneratedSerializer<PublicKeyCredentialParameters> {
    public static final PublicKeyCredentialParameters$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: г04330433г0433гг, reason: contains not printable characters */
    public static int f657043304330433 = 0;

    /* JADX INFO: renamed from: г0433г04330433гг, reason: contains not printable characters */
    public static int f658043304330433 = 2;

    /* JADX INFO: renamed from: гг0433г0433гг, reason: contains not printable characters */
    public static int f65904330433 = 81;

    /* JADX INFO: renamed from: ггг04330433гг, reason: contains not printable characters */
    public static int f66004330433 = 1;

    static {
        PublicKeyCredentialParameters$$serializer publicKeyCredentialParameters$$serializer = new PublicKeyCredentialParameters$$serializer();
        INSTANCE = publicKeyCredentialParameters$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialParameters", publicKeyCredentialParameters$$serializer, 2);
        int i = f65904330433;
        if (((f66004330433 + i) * i) % f658043304330433 != f657043304330433) {
            f65904330433 = 57;
            f657043304330433 = 45;
        }
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("alg", false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i2 = f65904330433;
        if ((i2 * (f66004330433 + i2)) % f658043304330433 != 0) {
            f65904330433 = 75;
            f657043304330433 = m5538043304330433();
        }
    }

    private PublicKeyCredentialParameters$$serializer() {
    }

    /* JADX INFO: renamed from: г0433043304330433гг, reason: contains not printable characters */
    public static int m55370433043304330433() {
        return 2;
    }

    /* JADX INFO: renamed from: гг043304330433гг, reason: contains not printable characters */
    public static int m5538043304330433() {
        return 16;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        int i = f65904330433;
        if (((f66004330433 + i) * i) % f658043304330433 != f657043304330433) {
            f65904330433 = 11;
            f657043304330433 = m5538043304330433();
        }
        KSerializer<?>[] kSerializerArr = {StringSerializer.INSTANCE, IntSerializer.INSTANCE};
        int i2 = f65904330433;
        if ((i2 * (f66004330433 + i2)) % f658043304330433 != 0) {
            f65904330433 = 31;
            f657043304330433 = m5538043304330433();
        }
        return kSerializerArr;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public PublicKeyCredentialParameters deserialize(Decoder decoder) {
        String strDecodeStringElement;
        int iDecodeIntElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int i2 = f65904330433;
        if (((f66004330433 + i2) * i2) % m55370433043304330433() != f657043304330433) {
            f65904330433 = m5538043304330433();
            f657043304330433 = m5538043304330433();
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        SerializationConstructorMarker serializationConstructorMarker = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 1);
            i = 3;
        } else {
            strDecodeStringElement = null;
            int iDecodeIntElement2 = 0;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    int i4 = f65904330433;
                    if (((f66004330433 + i4) * i4) % f658043304330433 != f657043304330433) {
                        f65904330433 = 27;
                        f657043304330433 = m5538043304330433();
                    }
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i3 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 1);
                    i3 |= 2;
                }
            }
            iDecodeIntElement = iDecodeIntElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialParameters(i, strDecodeStringElement, iDecodeIntElement, serializationConstructorMarker);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int iM5538043304330433 = m5538043304330433();
        if ((iM5538043304330433 * (f66004330433 + iM5538043304330433)) % f658043304330433 != 0) {
            f65904330433 = 80;
            f657043304330433 = 88;
        }
        PublicKeyCredentialParameters publicKeyCredentialParametersDeserialize = deserialize(decoder);
        int i = f65904330433;
        if (((f66004330433 + i) * i) % f658043304330433 != f657043304330433) {
            f65904330433 = m5538043304330433();
            f657043304330433 = m5538043304330433();
        }
        return publicKeyCredentialParametersDeserialize;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f65904330433;
        if (((f66004330433 + i) * i) % m55370433043304330433() != f657043304330433) {
            int i2 = f65904330433;
            if ((i2 * (f66004330433 + i2)) % f658043304330433 != 0) {
                f65904330433 = 25;
                f657043304330433 = m5538043304330433();
            }
            f65904330433 = 94;
            f657043304330433 = 56;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, PublicKeyCredentialParameters value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialParameters.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i = f65904330433;
        if (((f66004330433 + i) * i) % f658043304330433 != f657043304330433) {
            f65904330433 = 59;
            f657043304330433 = 15;
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f65904330433;
        if ((i * (f66004330433 + i)) % f658043304330433 != 0) {
            int iM5538043304330433 = m5538043304330433();
            if ((iM5538043304330433 * (f66004330433 + iM5538043304330433)) % f658043304330433 != 0) {
                f65904330433 = m5538043304330433();
                f657043304330433 = m5538043304330433();
            }
            f65904330433 = 86;
            f657043304330433 = 90;
        }
        serialize(encoder, (PublicKeyCredentialParameters) obj);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f65904330433;
        if (((f66004330433 + i) * i) % f658043304330433 != f657043304330433) {
            f65904330433 = m5538043304330433();
            f657043304330433 = 6;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
