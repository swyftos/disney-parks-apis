package com.inmobile.auth.api;

import com.inmobile.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.inmobile.auth.webauthn.PublicKeyCredentialCreationOptions$$serializer;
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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeResponse.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeResponse$Data$$serializer implements GeneratedSerializer<AFARegistrationChallengeResponse.Data> {
    public static final AFARegistrationChallengeResponse$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽ047D047D, reason: contains not printable characters */
    public static int f462047D047D047D047D = 11;

    /* JADX INFO: renamed from: ѽѽ047D047Dѽ047D047D, reason: contains not printable characters */
    public static int f463047D047D047D047D = 0;

    /* JADX INFO: renamed from: ѽѽ047Dѽ047D047D047D, reason: contains not printable characters */
    public static int f464047D047D047D047D = 1;

    /* JADX INFO: renamed from: ѽѽѽѽ047D047D047D, reason: contains not printable characters */
    public static int f465047D047D047D = 2;

    static {
        AFARegistrationChallengeResponse$Data$$serializer aFARegistrationChallengeResponse$Data$$serializer = new AFARegistrationChallengeResponse$Data$$serializer();
        INSTANCE = aFARegistrationChallengeResponse$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFARegistrationChallengeResponse.Data", aFARegistrationChallengeResponse$Data$$serializer, 2);
        if (((m5342047D047D047D047D047D() + m5341047D047D047D047D047D()) * m5342047D047D047D047D047D()) % f465047D047D047D != f463047D047D047D047D) {
            f462047D047D047D047D = 61;
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        int i = f462047D047D047D047D;
        if (((f464047D047D047D047D + i) * i) % f465047D047D047D != m5343047D047D047D047D()) {
            f462047D047D047D047D = 40;
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        pluginGeneratedSerialDescriptor.addElement("createCredOptions", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeResponse$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽ047D047D, reason: contains not printable characters */
    public static int m5341047D047D047D047D047D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽ047D047D047D, reason: contains not printable characters */
    public static int m5342047D047D047D047D047D() {
        return 48;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽ047D047D047D, reason: contains not printable characters */
    public static int m5343047D047D047D047D() {
        return 0;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        if (((m5342047D047D047D047D047D() + f464047D047D047D047D) * m5342047D047D047D047D047D()) % f465047D047D047D != m5343047D047D047D047D()) {
            int i = f462047D047D047D047D;
            if (((f464047D047D047D047D + i) * i) % f465047D047D047D != f463047D047D047D047D) {
                f462047D047D047D047D = m5342047D047D047D047D047D();
                f463047D047D047D047D = 92;
            }
            f462047D047D047D047D = 15;
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        return new KSerializer[]{StringSerializer.INSTANCE, PublicKeyCredentialCreationOptions$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFARegistrationChallengeResponse.Data deserialize(Decoder decoder) {
        String strDecodeStringElement;
        Object objDecodeSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        int i2 = f462047D047D047D047D;
        if (((f464047D047D047D047D + i2) * i2) % f465047D047D047D != m5343047D047D047D047D()) {
            if (((f462047D047D047D047D + m5341047D047D047D047D047D()) * f462047D047D047D047D) % f465047D047D047D != f463047D047D047D047D) {
                f462047D047D047D047D = 32;
                f463047D047D047D047D = 97;
            }
            f462047D047D047D047D = 86;
            f463047D047D047D047D = 92;
        }
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialCreationOptions$$serializer.INSTANCE, null);
            i = 3;
        } else {
            strDecodeStringElement = null;
            Object objDecodeSerializableElement2 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i3 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialCreationOptions$$serializer.INSTANCE, objDecodeSerializableElement2);
                    i3 |= 2;
                }
            }
            objDecodeSerializableElement = objDecodeSerializableElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationChallengeResponse.Data(i, strDecodeStringElement, (PublicKeyCredentialCreationOptions) objDecodeSerializableElement, null);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int iM5342047D047D047D047D047D = m5342047D047D047D047D047D();
        int i = f462047D047D047D047D;
        int i2 = f464047D047D047D047D;
        int i3 = (i + i2) * i;
        int i4 = f465047D047D047D;
        if (i3 % i4 != f463047D047D047D047D) {
            f462047D047D047D047D = 80;
            f463047D047D047D047D = 18;
        }
        if ((iM5342047D047D047D047D047D * (i2 + iM5342047D047D047D047D047D)) % i4 != 0) {
            f462047D047D047D047D = 21;
            f463047D047D047D047D = 44;
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f462047D047D047D047D;
        int i2 = f464047D047D047D047D;
        int i3 = f465047D047D047D;
        if (((i + i2) * i) % i3 != f463047D047D047D047D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f462047D047D047D047D = 49;
                f463047D047D047D047D = 2;
            }
            f462047D047D047D047D = 25;
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationChallengeResponse.Data value) {
        int iM5342047D047D047D047D047D = m5342047D047D047D047D047D();
        if ((iM5342047D047D047D047D047D * (f464047D047D047D047D + iM5342047D047D047D047D047D)) % f465047D047D047D != 0) {
            f462047D047D047D047D = 81;
            f463047D047D047D047D = 25;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        if (((m5342047D047D047D047D047D() + f464047D047D047D047D) * m5342047D047D047D047D047D()) % f465047D047D047D != f463047D047D047D047D) {
            f462047D047D047D047D = 44;
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeResponse.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM5342047D047D047D047D047D = (m5342047D047D047D047D047D() + f464047D047D047D047D) * m5342047D047D047D047D047D();
        int i = f465047D047D047D;
        if (iM5342047D047D047D047D047D % i != f463047D047D047D047D) {
            f462047D047D047D047D = 3;
            f463047D047D047D047D = 55;
            if (((f464047D047D047D047D + 3) * 3) % i != 55) {
                f462047D047D047D047D = m5342047D047D047D047D047D();
                f463047D047D047D047D = 15;
            }
        }
        serialize(encoder, (AFARegistrationChallengeResponse.Data) obj);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f462047D047D047D047D;
        if (((f464047D047D047D047D + i) * i) % f465047D047D047D != m5343047D047D047D047D()) {
            f462047D047D047D047D = m5342047D047D047D047D047D();
            f463047D047D047D047D = m5342047D047D047D047D047D();
        }
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        if (((f462047D047D047D047D + m5341047D047D047D047D047D()) * f462047D047D047D047D) % f465047D047D047D != f463047D047D047D047D) {
            f462047D047D047D047D = 97;
            f463047D047D047D047D = 92;
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
