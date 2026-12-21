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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeRequest.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeRequest$Data$$serializer implements GeneratedSerializer<AFARegistrationChallengeRequest.Data> {
    public static final AFARegistrationChallengeRequest$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѽ047D047D047D047Dѽѽ, reason: contains not printable characters */
    public static int f398047D047D047D047D = 1;

    /* JADX INFO: renamed from: ѽ047Dѽѽѽ047Dѽ, reason: contains not printable characters */
    public static int f399047D047D = 1;

    /* JADX INFO: renamed from: ѽѽ047Dѽѽ047Dѽ, reason: contains not printable characters */
    public static int f400047D047D = 2;

    /* JADX INFO: renamed from: ѽѽѽѽѽ047Dѽ, reason: contains not printable characters */
    public static int f401047D;

    static {
        AFARegistrationChallengeRequest$Data$$serializer aFARegistrationChallengeRequest$Data$$serializer = new AFARegistrationChallengeRequest$Data$$serializer();
        INSTANCE = aFARegistrationChallengeRequest$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFARegistrationChallengeRequest.Data", aFARegistrationChallengeRequest$Data$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("afaToken", false);
        int i = f398047D047D047D047D;
        if ((i * (f399047D047D + i)) % f400047D047D != 0) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = 47;
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        pluginGeneratedSerialDescriptor.addElement("username", false);
        pluginGeneratedSerialDescriptor.addElement("displayName", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeRequest$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽ047Dѽ, reason: contains not printable characters */
    public static int m494047D047D047D() {
        return 68;
    }

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽ047Dѽ, reason: contains not printable characters */
    public static int m495047D047D047D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽѽѽ047Dѽ047Dѽ, reason: contains not printable characters */
    public static int m496047D047D() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        int i = f398047D047D047D047D;
        if (((f399047D047D + i) * i) % f400047D047D != f401047D) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = 87;
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, BytesAsBase64Serializer.INSTANCE, stringSerializer, stringSerializer};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AFARegistrationChallengeRequest.Data deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeSerializableElement;
        String str;
        String str2;
        String strDecodeStringElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            if (((m494047D047D047D() + f399047D047D) * m494047D047D047D()) % m496047D047D() != f401047D) {
                f398047D047D047D047D = m494047D047D047D();
                f401047D = m494047D047D047D();
            }
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, (Object) null);
            if (((f398047D047D047D047D + m495047D047D047D()) * f398047D047D047D047D) % f400047D047D != f401047D) {
                f398047D047D047D047D = m494047D047D047D();
                f401047D = 34;
            }
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
            str = strDecodeStringElement2;
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 3);
            str2 = strDecodeStringElement3;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement2);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                    i2 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 3);
                    i2 |= 8;
                }
            }
            i = i2;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            str = strDecodeStringElement4;
            str2 = strDecodeStringElement5;
            strDecodeStringElement = strDecodeStringElement6;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationChallengeRequest.Data(i, str, (byte[]) objDecodeSerializableElement, str2, strDecodeStringElement, null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m497deserialize(Decoder decoder) {
        int i = f398047D047D047D047D;
        if (((f399047D047D + i) * i) % m496047D047D() != f401047D) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = m494047D047D047D();
        }
        int i2 = f398047D047D047D047D;
        if ((i2 * (f399047D047D + i2)) % f400047D047D != 0) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = 50;
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f398047D047D047D047D;
        if ((i * (f399047D047D + i)) % f400047D047D != 0) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = m494047D047D047D();
        }
        if (((m494047D047D047D() + m495047D047D047D()) * m494047D047D047D()) % f400047D047D != f401047D) {
            f398047D047D047D047D = 78;
            f401047D = m494047D047D047D();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationChallengeRequest.Data value) {
        int i = f398047D047D047D047D;
        int i2 = f399047D047D;
        int i3 = i + i2;
        if (((i2 + i) * i) % f400047D047D != f401047D) {
            f398047D047D047D047D = 44;
            f401047D = m494047D047D047D();
        }
        if ((i3 * f398047D047D047D047D) % f400047D047D != f401047D) {
            f398047D047D047D047D = 12;
            f401047D = m494047D047D047D();
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeRequest.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f398047D047D047D047D;
        if (((f399047D047D + i) * i) % f400047D047D != f401047D) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = 56;
        }
        serialize(encoder, (AFARegistrationChallengeRequest.Data) obj);
        int i2 = f398047D047D047D047D;
        if ((i2 * (f399047D047D + i2)) % m496047D047D() != 0) {
            f398047D047D047D047D = 1;
            f401047D = 85;
        }
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f398047D047D047D047D;
        int i2 = f399047D047D;
        if (((i + i2) * i) % m496047D047D() != f401047D) {
            f398047D047D047D047D = m494047D047D047D();
            f401047D = m494047D047D047D();
        }
        if (((i + i2) * f398047D047D047D047D) % f400047D047D != f401047D) {
            f398047D047D047D047D = 36;
            f401047D = m494047D047D047D();
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
