package com.coroutines.auth.api;

import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions$$serializer;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeResponse.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeResponse$Data$$serializer implements GeneratedSerializer<AFARegistrationChallengeResponse.Data> {

    @NotNull
    public static final AFARegistrationChallengeResponse$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽ047D047D, reason: contains not printable characters */
    public static int f431047D047D047D047D = 11;

    /* JADX INFO: renamed from: ѽѽ047D047Dѽ047D047D, reason: contains not printable characters */
    public static int f432047D047D047D047D = 0;

    /* JADX INFO: renamed from: ѽѽ047Dѽ047D047D047D, reason: contains not printable characters */
    public static int f433047D047D047D047D = 1;

    /* JADX INFO: renamed from: ѽѽѽѽ047D047D047D, reason: contains not printable characters */
    public static int f434047D047D047D = 2;

    static {
        AFARegistrationChallengeResponse$Data$$serializer aFARegistrationChallengeResponse$Data$$serializer = new AFARegistrationChallengeResponse$Data$$serializer();
        INSTANCE = aFARegistrationChallengeResponse$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFARegistrationChallengeResponse.Data", aFARegistrationChallengeResponse$Data$$serializer, 2);
        if (((m821047D047D047D047D047D() + m820047D047D047D047D047D()) * m821047D047D047D047D047D()) % f434047D047D047D != f432047D047D047D047D) {
            f431047D047D047D047D = 61;
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        int i = f431047D047D047D047D;
        if (((f433047D047D047D047D + i) * i) % f434047D047D047D != m822047D047D047D047D()) {
            f431047D047D047D047D = 40;
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        pluginGeneratedSerialDescriptor.addElement("createCredOptions", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeResponse$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽ047D047D, reason: contains not printable characters */
    public static int m820047D047D047D047D047D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽ047D047D047D, reason: contains not printable characters */
    public static int m821047D047D047D047D047D() {
        return 48;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽ047D047D047D, reason: contains not printable characters */
    public static int m822047D047D047D047D() {
        return 0;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        if (((m821047D047D047D047D047D() + f433047D047D047D047D) * m821047D047D047D047D047D()) % f434047D047D047D != m822047D047D047D047D()) {
            int i = f431047D047D047D047D;
            if (((f433047D047D047D047D + i) * i) % f434047D047D047D != f432047D047D047D047D) {
                f431047D047D047D047D = m821047D047D047D047D047D();
                f432047D047D047D047D = 92;
            }
            f431047D047D047D047D = 15;
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        return new KSerializer[]{StringSerializer.INSTANCE, PublicKeyCredentialCreationOptions$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFARegistrationChallengeResponse.Data deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        String strDecodeStringElement;
        Object objDecodeSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        int i2 = f431047D047D047D047D;
        if (((f433047D047D047D047D + i2) * i2) % f434047D047D047D != m822047D047D047D047D()) {
            if (((f431047D047D047D047D + m820047D047D047D047D047D()) * f431047D047D047D047D) % f434047D047D047D != f432047D047D047D047D) {
                f431047D047D047D047D = 32;
                f432047D047D047D047D = 97;
            }
            f431047D047D047D047D = 86;
            f432047D047D047D047D = 92;
        }
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialCreationOptions$$serializer.INSTANCE, (Object) null);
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

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f431047D047D047D047D;
        int i2 = f433047D047D047D047D;
        int i3 = f434047D047D047D;
        if (((i + i2) * i) % i3 != f432047D047D047D047D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f431047D047D047D047D = 49;
                f432047D047D047D047D = 2;
            }
            f431047D047D047D047D = 25;
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFARegistrationChallengeResponse.Data value) {
        int iM821047D047D047D047D047D = m821047D047D047D047D047D();
        if ((iM821047D047D047D047D047D * (f433047D047D047D047D + iM821047D047D047D047D047D)) % f434047D047D047D != 0) {
            f431047D047D047D047D = 81;
            f432047D047D047D047D = 25;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        if (((m821047D047D047D047D047D() + f433047D047D047D047D) * m821047D047D047D047D047D()) % f434047D047D047D != f432047D047D047D047D) {
            f431047D047D047D047D = 44;
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeResponse.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f431047D047D047D047D;
        if (((f433047D047D047D047D + i) * i) % f434047D047D047D != m822047D047D047D047D()) {
            f431047D047D047D047D = m821047D047D047D047D047D();
            f432047D047D047D047D = m821047D047D047D047D047D();
        }
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        if (((f431047D047D047D047D + m820047D047D047D047D047D()) * f431047D047D047D047D) % f434047D047D047D != f432047D047D047D047D) {
            f431047D047D047D047D = 97;
            f432047D047D047D047D = 92;
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m823deserialize(Decoder decoder) {
        int iM821047D047D047D047D047D = m821047D047D047D047D047D();
        int i = f431047D047D047D047D;
        int i2 = f433047D047D047D047D;
        int i3 = (i + i2) * i;
        int i4 = f434047D047D047D;
        if (i3 % i4 != f432047D047D047D047D) {
            f431047D047D047D047D = 80;
            f432047D047D047D047D = 18;
        }
        if ((iM821047D047D047D047D047D * (i2 + iM821047D047D047D047D047D)) % i4 != 0) {
            f431047D047D047D047D = 21;
            f432047D047D047D047D = 44;
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM821047D047D047D047D047D = (m821047D047D047D047D047D() + f433047D047D047D047D) * m821047D047D047D047D047D();
        int i = f434047D047D047D;
        if (iM821047D047D047D047D047D % i != f432047D047D047D047D) {
            f431047D047D047D047D = 3;
            f432047D047D047D047D = 55;
            if (((f433047D047D047D047D + 3) * 3) % i != 55) {
                f431047D047D047D047D = m821047D047D047D047D047D();
                f432047D047D047D047D = 15;
            }
        }
        serialize(encoder, (AFARegistrationChallengeResponse.Data) obj);
    }
}
