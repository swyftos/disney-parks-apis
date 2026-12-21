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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeResponse$$serializer implements GeneratedSerializer<AFARegistrationChallengeResponse> {
    public static final AFARegistrationChallengeResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽѽ047D, reason: contains not printable characters */
    public static int f409047D047D047D = 1;

    /* JADX INFO: renamed from: ѽѽ047Dѽѽѽ047D, reason: contains not printable characters */
    public static int f410047D047D = 2;

    /* JADX INFO: renamed from: ѽѽѽ047Dѽѽ047D, reason: contains not printable characters */
    public static int f411047D047D = 0;

    /* JADX INFO: renamed from: ѽѽѽѽѽѽ047D, reason: contains not printable characters */
    public static int f412047D = 21;

    static {
        AFARegistrationChallengeResponse$$serializer aFARegistrationChallengeResponse$$serializer = new AFARegistrationChallengeResponse$$serializer();
        int i = f412047D;
        int i2 = f409047D047D047D;
        int i3 = f410047D047D;
        if (((i + i2) * i) % i3 != f411047D047D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f412047D = 68;
                f411047D047D = 5;
            }
            f412047D = m502047D047D047D();
            f411047D047D = m502047D047D047D();
        }
        INSTANCE = aFARegistrationChallengeResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_registration_challenge_response", aFARegistrationChallengeResponse$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement(EventKeys.DATA, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeResponse$$serializer() {
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽѽ047D, reason: contains not printable characters */
    public static int m501047D047D047D047D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽѽ047D, reason: contains not printable characters */
    public static int m502047D047D047D() {
        return 46;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽѽѽ047D, reason: contains not printable characters */
    public static int m503047D047D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽѽ047D047Dѽѽ047D, reason: contains not printable characters */
    public static int m504047D047D047D() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = {AFARegistrationChallengeResponse$Data$$serializer.INSTANCE};
        int i = f412047D;
        int i2 = f409047D047D047D;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f410047D047D != 0) {
            f412047D = m502047D047D047D();
            f411047D047D = m502047D047D047D();
        }
        if (i3 % m504047D047D047D() != f411047D047D) {
            f412047D = 47;
            f411047D047D = m502047D047D047D();
        }
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AFARegistrationChallengeResponse deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE, (Object) null);
            int i2 = f412047D;
            if ((i2 * (f409047D047D047D + i2)) % f410047D047D != 0) {
                f412047D = 27;
                f411047D047D = m502047D047D047D();
            }
        } else {
            objDecodeSerializableElement = null;
            boolean z = true;
            int i3 = 0;
            while (z) {
                int i4 = f412047D;
                if (((f409047D047D047D + i4) * i4) % f410047D047D != m501047D047D047D047D()) {
                    f412047D = 80;
                    f411047D047D = 3;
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
        return new AFARegistrationChallengeResponse(i, (AFARegistrationChallengeResponse.Data) objDecodeSerializableElement, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m505deserialize(Decoder decoder) throws UnknownFieldException {
        if (((f412047D + m503047D047D()) * f412047D) % f410047D047D != f411047D047D) {
            f412047D = m502047D047D047D();
            f411047D047D = m502047D047D047D();
        }
        AFARegistrationChallengeResponse aFARegistrationChallengeResponseDeserialize = deserialize(decoder);
        int i = f412047D;
        if ((i * (f409047D047D047D + i)) % f410047D047D != 0) {
            f412047D = m502047D047D047D();
            f411047D047D = m502047D047D047D();
        }
        return aFARegistrationChallengeResponseDeserialize;
    }

    public SerialDescriptor getDescriptor() {
        if (((f412047D + m503047D047D()) * f412047D) % f410047D047D != f411047D047D) {
            int iM502047D047D047D = m502047D047D047D();
            f412047D = iM502047D047D047D;
            f411047D047D = 99;
            if ((iM502047D047D047D * (f409047D047D047D + iM502047D047D047D)) % f410047D047D != 0) {
                f412047D = 8;
                f411047D047D = 51;
            }
        }
        return descriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationChallengeResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        int i = f412047D;
        if (((f409047D047D047D + i) * i) % f410047D047D != f411047D047D) {
            f412047D = 39;
            f411047D047D = 85;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i2 = f412047D;
        if ((i2 * (m503047D047D() + i2)) % f410047D047D != 0) {
            f412047D = 29;
            f411047D047D = m502047D047D047D();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f412047D;
        int i2 = f409047D047D047D;
        int i3 = i * (i + i2);
        int i4 = f410047D047D;
        if (i3 % i4 != 0) {
            f412047D = 71;
            f411047D047D = 48;
        }
        int i5 = f412047D;
        if (((i2 + i5) * i5) % i4 != f411047D047D) {
            f412047D = m502047D047D047D();
            f411047D047D = 34;
        }
        serialize(encoder, (AFARegistrationChallengeResponse) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f412047D;
        if ((i * (m503047D047D() + i)) % f410047D047D != 0) {
            int iM502047D047D047D = m502047D047D047D();
            f412047D = iM502047D047D047D;
            f410047D047D = 35;
            if ((iM502047D047D047D * (m503047D047D() + iM502047D047D047D)) % f410047D047D != 0) {
                f412047D = m502047D047D047D();
                f410047D047D = m502047D047D047D();
            }
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
