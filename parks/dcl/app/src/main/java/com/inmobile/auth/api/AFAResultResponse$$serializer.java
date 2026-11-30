package com.inmobile.auth.api;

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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAResultResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAResultResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAResultResponse$$serializer implements GeneratedSerializer<AFAResultResponse> {
    public static final AFAResultResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѐ0450045004500450ѐѐ, reason: contains not printable characters */
    public static int f5120450045004500450 = 2;

    /* JADX INFO: renamed from: ѐ0450ѐѐѐ0450ѐ, reason: contains not printable characters */
    public static int f51304500450 = 0;

    /* JADX INFO: renamed from: ѐѐ0450ѐѐ0450ѐ, reason: contains not printable characters */
    public static int f51404500450 = 1;

    /* JADX INFO: renamed from: ѐѐѐѐѐ0450ѐ, reason: contains not printable characters */
    public static int f5150450 = 12;

    static {
        AFAResultResponse$$serializer aFAResultResponse$$serializer = new AFAResultResponse$$serializer();
        int i = f5150450;
        if (((f51404500450 + i) * i) % m537804500450() != f51304500450) {
            int iM5376045004500450 = m5376045004500450();
            f5150450 = iM5376045004500450;
            if (((f51404500450 + iM5376045004500450) * iM5376045004500450) % f5120450045004500450 != f51304500450) {
                f5150450 = m5376045004500450();
                f51304500450 = m5376045004500450();
            }
            f51304500450 = 90;
        }
        INSTANCE = aFAResultResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_result_response", aFAResultResponse$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAResultResponse$$serializer() {
    }

    /* JADX INFO: renamed from: ѐ04500450ѐѐ0450ѐ, reason: contains not printable characters */
    public static int m5375045004500450() {
        return 0;
    }

    /* JADX INFO: renamed from: ѐ0450ѐ04500450ѐѐ, reason: contains not printable characters */
    public static int m5376045004500450() {
        return 35;
    }

    /* JADX INFO: renamed from: ѐѐ045004500450ѐѐ, reason: contains not printable characters */
    public static int m5377045004500450() {
        return 1;
    }

    /* JADX INFO: renamed from: ѐѐѐ0450ѐ0450ѐ, reason: contains not printable characters */
    public static int m537804500450() {
        return 2;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        int i = f5150450;
        if ((i * (m5377045004500450() + i)) % f5120450045004500450 != 0) {
            f5150450 = m5376045004500450();
            f51304500450 = m5376045004500450();
        }
        return new KSerializer[]{AFAResultResponse$Data$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFAResultResponse deserialize(Decoder decoder) {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        SerializationConstructorMarker serializationConstructorMarker = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAResultResponse$Data$$serializer.INSTANCE, null);
        } else {
            boolean z = true;
            int i2 = 0;
            objDecodeSerializableElement = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAResultResponse$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    i2 = 1;
                }
            }
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        AFAResultResponse aFAResultResponse = new AFAResultResponse(i, (AFAResultResponse.Data) objDecodeSerializableElement, serializationConstructorMarker);
        int i3 = f5150450;
        if ((i3 * (m5377045004500450() + i3)) % f5120450045004500450 != 0) {
            f5150450 = 16;
            f51304500450 = 50;
        }
        return aFAResultResponse;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i = f5150450;
        if (((f51404500450 + i) * i) % f5120450045004500450 != m5375045004500450()) {
            f5150450 = 98;
            f51304500450 = m5376045004500450();
            int i2 = f5150450;
            if ((i2 * (f51404500450 + i2)) % f5120450045004500450 != 0) {
                f5150450 = m5376045004500450();
                f51304500450 = m5376045004500450();
            }
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f5150450;
        if (((f51404500450 + i) * i) % f5120450045004500450 != f51304500450) {
            f5150450 = m5376045004500450();
            f51304500450 = 39;
        }
        int i2 = f5150450;
        if ((i2 * (f51404500450 + i2)) % f5120450045004500450 != 0) {
            f5150450 = m5376045004500450();
            f51304500450 = m5376045004500450();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAResultResponse value) {
        if (((m5376045004500450() + f51404500450) * m5376045004500450()) % f5120450045004500450 != f51304500450) {
            f5150450 = m5376045004500450();
            f51304500450 = m5376045004500450();
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (((m5376045004500450() + f51404500450) * m5376045004500450()) % f5120450045004500450 != f51304500450) {
            f5150450 = m5376045004500450();
            f51304500450 = 7;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAResultResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f5150450;
        if (((f51404500450 + i) * i) % f5120450045004500450 != m5375045004500450()) {
            f5150450 = 29;
            f51304500450 = m5376045004500450();
        }
        serialize(encoder, (AFAResultResponse) obj);
        int i2 = f5150450;
        if ((i2 * (f51404500450 + i2)) % m537804500450() != 0) {
            f5150450 = m5376045004500450();
            f51304500450 = 76;
        }
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int iM5376045004500450 = m5376045004500450();
        if (((f5150450 + m5377045004500450()) * f5150450) % f5120450045004500450 != f51304500450) {
            f5150450 = 90;
            f51304500450 = m5376045004500450();
        }
        if ((iM5376045004500450 * (m5377045004500450() + iM5376045004500450)) % f5120450045004500450 != 0) {
            f5120450045004500450 = m5376045004500450();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
