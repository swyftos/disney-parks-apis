package com.inmobile.auth.api;

import com.twilio.voice.EventKeys;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAResultResponse.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAResultResponse$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAResultResponse$Data$$serializer implements GeneratedSerializer<AFAResultResponse.Data> {
    public static final AFAResultResponse$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѐ04500450ѐѐѐ0450, reason: contains not printable characters */
    public static int f483045004500450 = 1;

    /* JADX INFO: renamed from: ѐѐ04500450ѐѐ0450, reason: contains not printable characters */
    public static int f484045004500450 = 0;

    /* JADX INFO: renamed from: ѐѐ0450ѐѐѐ0450, reason: contains not printable characters */
    public static int f48504500450 = 30;

    /* JADX INFO: renamed from: ѐѐѐ0450ѐѐ0450, reason: contains not printable characters */
    public static int f48604500450 = 2;

    static {
        AFAResultResponse$Data$$serializer aFAResultResponse$Data$$serializer = new AFAResultResponse$Data$$serializer();
        int i = f48504500450;
        if (((f483045004500450 + i) * i) % f48604500450 != m560045004500450()) {
            f48504500450 = 76;
            f484045004500450 = 35;
        }
        INSTANCE = aFAResultResponse$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFAResultResponse.Data", aFAResultResponse$Data$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        pluginGeneratedSerialDescriptor.addElement("username", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAResultResponse$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ѐ045004500450ѐѐ0450, reason: contains not printable characters */
    public static int m5580450045004500450() {
        return 1;
    }

    /* JADX INFO: renamed from: ѐ0450ѐ0450ѐѐ0450, reason: contains not printable characters */
    public static int m559045004500450() {
        return 15;
    }

    /* JADX INFO: renamed from: ѐ0450ѐѐ0450ѐ0450, reason: contains not printable characters */
    public static int m560045004500450() {
        return 0;
    }

    /* JADX INFO: renamed from: ѐѐѐѐ0450ѐ0450, reason: contains not printable characters */
    public static int m56104500450() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BytesAsBase64Serializer.INSTANCE, StringSerializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AFAResultResponse.Data deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        String strDecodeStringElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, (Object) null);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            objDecodeSerializableElement = null;
            String strDecodeStringElement2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement);
                    i2 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                    i2 |= 2;
                    int i3 = f48504500450;
                    if (((f483045004500450 + i3) * i3) % m56104500450() != f484045004500450) {
                        f48504500450 = m559045004500450();
                        f484045004500450 = 12;
                    }
                }
            }
            strDecodeStringElement = strDecodeStringElement2;
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        AFAResultResponse.Data data = new AFAResultResponse.Data(i, (byte[]) objDecodeSerializableElement, strDecodeStringElement, null);
        if (((f48504500450 + m5580450045004500450()) * f48504500450) % m56104500450() != f484045004500450) {
            f48504500450 = m559045004500450();
            f484045004500450 = m559045004500450();
        }
        return data;
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m562deserialize(Decoder decoder) {
        int i = f48504500450;
        if (((f483045004500450 + i) * i) % f48604500450 != f484045004500450) {
            f48504500450 = 75;
            f484045004500450 = m559045004500450();
        }
        int i2 = f48504500450;
        if (((f483045004500450 + i2) * i2) % f48604500450 != f484045004500450) {
            f48504500450 = m559045004500450();
            f484045004500450 = m559045004500450();
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f48504500450;
        if ((i * (f483045004500450 + i)) % f48604500450 != 0) {
            f48504500450 = 95;
            int iM559045004500450 = m559045004500450();
            f483045004500450 = iM559045004500450;
            int i2 = f48504500450;
            if ((i2 * (iM559045004500450 + i2)) % f48604500450 != 0) {
                f48504500450 = m559045004500450();
                f483045004500450 = m559045004500450();
            }
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAResultResponse.Data value) {
        int i = f48504500450;
        if (((f483045004500450 + i) * i) % f48604500450 != f484045004500450) {
            f48504500450 = m559045004500450();
            f484045004500450 = m559045004500450();
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAResultResponse.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i2 = f48504500450;
        if ((i2 * (f483045004500450 + i2)) % f48604500450 != 0) {
            f48504500450 = m559045004500450();
            f484045004500450 = m559045004500450();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f48504500450;
        if ((i * (m5580450045004500450() + i)) % f48604500450 != 0) {
            f48504500450 = 38;
            f484045004500450 = m559045004500450();
        }
        AFAResultResponse.Data data = (AFAResultResponse.Data) obj;
        int iM559045004500450 = m559045004500450();
        if ((iM559045004500450 * (f483045004500450 + iM559045004500450)) % f48604500450 != 0) {
            f48504500450 = m559045004500450();
            f484045004500450 = 59;
        }
        serialize(encoder, data);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f48504500450;
        if ((i * (f483045004500450 + i)) % f48604500450 != 0) {
            f48504500450 = 34;
            f483045004500450 = m559045004500450();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
