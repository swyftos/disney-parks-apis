package com.coroutines.auth.api;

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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAResultResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAResultResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAResultResponse$$serializer implements GeneratedSerializer<AFAResultResponse> {

    @NotNull
    public static final AFAResultResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѐ0450045004500450ѐѐ, reason: contains not printable characters */
    public static int f4810450045004500450 = 2;

    /* JADX INFO: renamed from: ѐ0450ѐѐѐ0450ѐ, reason: contains not printable characters */
    public static int f48204500450 = 0;

    /* JADX INFO: renamed from: ѐѐ0450ѐѐ0450ѐ, reason: contains not printable characters */
    public static int f48304500450 = 1;

    /* JADX INFO: renamed from: ѐѐѐѐѐ0450ѐ, reason: contains not printable characters */
    public static int f4840450 = 12;

    static {
        AFAResultResponse$$serializer aFAResultResponse$$serializer = new AFAResultResponse$$serializer();
        int i = f4840450;
        if (((f48304500450 + i) * i) % m86004500450() != f48204500450) {
            int iM858045004500450 = m858045004500450();
            f4840450 = iM858045004500450;
            if (((f48304500450 + iM858045004500450) * iM858045004500450) % f4810450045004500450 != f48204500450) {
                f4840450 = m858045004500450();
                f48204500450 = m858045004500450();
            }
            f48204500450 = 90;
        }
        INSTANCE = aFAResultResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_result_response", aFAResultResponse$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAResultResponse$$serializer() {
    }

    /* JADX INFO: renamed from: ѐ04500450ѐѐ0450ѐ, reason: contains not printable characters */
    public static int m857045004500450() {
        return 0;
    }

    /* JADX INFO: renamed from: ѐ0450ѐ04500450ѐѐ, reason: contains not printable characters */
    public static int m858045004500450() {
        return 35;
    }

    /* JADX INFO: renamed from: ѐѐ045004500450ѐѐ, reason: contains not printable characters */
    public static int m859045004500450() {
        return 1;
    }

    /* JADX INFO: renamed from: ѐѐѐ0450ѐ0450ѐ, reason: contains not printable characters */
    public static int m86004500450() {
        return 2;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int i = f4840450;
        if ((i * (m859045004500450() + i)) % f4810450045004500450 != 0) {
            f4840450 = m858045004500450();
            f48204500450 = m858045004500450();
        }
        return new KSerializer[]{AFAResultResponse$Data$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFAResultResponse deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAResultResponse$Data$$serializer.INSTANCE, (Object) null);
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
        AFAResultResponse aFAResultResponse = new AFAResultResponse(i, (AFAResultResponse.Data) objDecodeSerializableElement, null);
        int i3 = f4840450;
        if ((i3 * (m859045004500450() + i3)) % f4810450045004500450 != 0) {
            f4840450 = 16;
            f48204500450 = 50;
        }
        return aFAResultResponse;
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f4840450;
        if (((f48304500450 + i) * i) % f4810450045004500450 != f48204500450) {
            f4840450 = m858045004500450();
            f48204500450 = 39;
        }
        int i2 = f4840450;
        if ((i2 * (f48304500450 + i2)) % f4810450045004500450 != 0) {
            f4840450 = m858045004500450();
            f48204500450 = m858045004500450();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFAResultResponse value) {
        if (((m858045004500450() + f48304500450) * m858045004500450()) % f4810450045004500450 != f48204500450) {
            f4840450 = m858045004500450();
            f48204500450 = m858045004500450();
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (((m858045004500450() + f48304500450) * m858045004500450()) % f4810450045004500450 != f48204500450) {
            f4840450 = m858045004500450();
            f48204500450 = 7;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAResultResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int iM858045004500450 = m858045004500450();
        if (((f4840450 + m859045004500450()) * f4840450) % f4810450045004500450 != f48204500450) {
            f4840450 = 90;
            f48204500450 = m858045004500450();
        }
        if ((iM858045004500450 * (m859045004500450() + iM858045004500450)) % f4810450045004500450 != 0) {
            f4810450045004500450 = m858045004500450();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m861deserialize(Decoder decoder) {
        int i = f4840450;
        if (((f48304500450 + i) * i) % f4810450045004500450 != m857045004500450()) {
            f4840450 = 98;
            f48204500450 = m858045004500450();
            int i2 = f4840450;
            if ((i2 * (f48304500450 + i2)) % f4810450045004500450 != 0) {
                f4840450 = m858045004500450();
                f48204500450 = m858045004500450();
            }
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f4840450;
        if (((f48304500450 + i) * i) % f4810450045004500450 != m857045004500450()) {
            f4840450 = 29;
            f48204500450 = m858045004500450();
        }
        serialize(encoder, (AFAResultResponse) obj);
        int i2 = f4840450;
        if ((i2 * (f48304500450 + i2)) % m86004500450() != 0) {
            f4840450 = m858045004500450();
            f48204500450 = 76;
        }
    }
}
