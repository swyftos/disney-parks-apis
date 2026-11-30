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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeResponse$$serializer implements GeneratedSerializer<AFARegistrationChallengeResponse> {
    public static final AFARegistrationChallengeResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽѽ047D, reason: contains not printable characters */
    public static int f450047D047D047D = 1;

    /* JADX INFO: renamed from: ѽѽ047Dѽѽѽ047D, reason: contains not printable characters */
    public static int f451047D047D = 2;

    /* JADX INFO: renamed from: ѽѽѽ047Dѽѽ047D, reason: contains not printable characters */
    public static int f452047D047D = 0;

    /* JADX INFO: renamed from: ѽѽѽѽѽѽ047D, reason: contains not printable characters */
    public static int f453047D = 21;

    static {
        AFARegistrationChallengeResponse$$serializer aFARegistrationChallengeResponse$$serializer = new AFARegistrationChallengeResponse$$serializer();
        int i = f453047D;
        int i2 = f450047D047D047D;
        int i3 = f451047D047D;
        if (((i + i2) * i) % i3 != f452047D047D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f453047D = 68;
                f452047D047D = 5;
            }
            f453047D = m5333047D047D047D();
            f452047D047D = m5333047D047D047D();
        }
        INSTANCE = aFARegistrationChallengeResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_registration_challenge_response", aFARegistrationChallengeResponse$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeResponse$$serializer() {
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽѽ047D, reason: contains not printable characters */
    public static int m5332047D047D047D047D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽѽ047D, reason: contains not printable characters */
    public static int m5333047D047D047D() {
        return 46;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽѽѽ047D, reason: contains not printable characters */
    public static int m5334047D047D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽѽ047D047Dѽѽ047D, reason: contains not printable characters */
    public static int m5335047D047D047D() {
        return 2;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = {AFARegistrationChallengeResponse$Data$$serializer.INSTANCE};
        int i = f453047D;
        int i2 = f450047D047D047D;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f451047D047D != 0) {
            f453047D = m5333047D047D047D();
            f452047D047D = m5333047D047D047D();
        }
        if (i3 % m5335047D047D047D() != f452047D047D) {
            f453047D = 47;
            f452047D047D = m5333047D047D047D();
        }
        return kSerializerArr;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFARegistrationChallengeResponse deserialize(Decoder decoder) {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        SerializationConstructorMarker serializationConstructorMarker = null;
        int i = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE, null);
            int i2 = f453047D;
            if ((i2 * (f450047D047D047D + i2)) % f451047D047D != 0) {
                f453047D = 27;
                f452047D047D = m5333047D047D047D();
            }
        } else {
            objDecodeSerializableElement = null;
            boolean z = true;
            int i3 = 0;
            while (z) {
                int i4 = f453047D;
                if (((f450047D047D047D + i4) * i4) % f451047D047D != m5332047D047D047D047D()) {
                    f453047D = 80;
                    f452047D047D = 3;
                }
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    i3 = 1;
                }
            }
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationChallengeResponse(i, (AFARegistrationChallengeResponse.Data) objDecodeSerializableElement, serializationConstructorMarker);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        if (((f453047D + m5334047D047D()) * f453047D) % f451047D047D != f452047D047D) {
            f453047D = m5333047D047D047D();
            f452047D047D = m5333047D047D047D();
        }
        AFARegistrationChallengeResponse aFARegistrationChallengeResponseDeserialize = deserialize(decoder);
        int i = f453047D;
        if ((i * (f450047D047D047D + i)) % f451047D047D != 0) {
            f453047D = m5333047D047D047D();
            f452047D047D = m5333047D047D047D();
        }
        return aFARegistrationChallengeResponseDeserialize;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        if (((f453047D + m5334047D047D()) * f453047D) % f451047D047D != f452047D047D) {
            int iM5333047D047D047D = m5333047D047D047D();
            f453047D = iM5333047D047D047D;
            f452047D047D = 99;
            if ((iM5333047D047D047D * (f450047D047D047D + iM5333047D047D047D)) % f451047D047D != 0) {
                f453047D = 8;
                f452047D047D = 51;
            }
        }
        return descriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationChallengeResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = f453047D;
        if (((f450047D047D047D + i) * i) % f451047D047D != f452047D047D) {
            f453047D = 39;
            f452047D047D = 85;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i2 = f453047D;
        if ((i2 * (m5334047D047D() + i2)) % f451047D047D != 0) {
            f453047D = 29;
            f452047D047D = m5333047D047D047D();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f453047D;
        int i2 = f450047D047D047D;
        int i3 = i * (i + i2);
        int i4 = f451047D047D;
        if (i3 % i4 != 0) {
            f453047D = 71;
            f452047D047D = 48;
        }
        int i5 = f453047D;
        if (((i2 + i5) * i5) % i4 != f452047D047D) {
            f453047D = m5333047D047D047D();
            f452047D047D = 34;
        }
        serialize(encoder, (AFARegistrationChallengeResponse) obj);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f453047D;
        if ((i * (m5334047D047D() + i)) % f451047D047D != 0) {
            int iM5333047D047D047D = m5333047D047D047D();
            f453047D = iM5333047D047D047D;
            f451047D047D = 35;
            if ((iM5333047D047D047D * (m5334047D047D() + iM5333047D047D047D)) % f451047D047D != 0) {
                f453047D = m5333047D047D047D();
                f451047D047D = m5333047D047D047D();
            }
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
