package com.coroutines.auth.webauthn;

import com.coroutines.auth.api.BytesAsBase64Serializer;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialUserEntity.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialUserEntity$$serializer implements GeneratedSerializer<PublicKeyCredentialUserEntity> {

    @NotNull
    public static final PublicKeyCredentialUserEntity$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Љ040904090409ЉЉЉ, reason: contains not printable characters */
    public static int f692040904090409 = 92;

    /* JADX INFO: renamed from: Љ0409ЉЉ0409ЉЉ, reason: contains not printable characters */
    public static int f69304090409 = 1;

    /* JADX INFO: renamed from: ЉЉ0409Љ0409ЉЉ, reason: contains not printable characters */
    public static int f69404090409 = 2;

    /* JADX INFO: renamed from: ЉЉЉЉ0409ЉЉ, reason: contains not printable characters */
    public static int f6950409;

    static {
        PublicKeyCredentialUserEntity$$serializer publicKeyCredentialUserEntity$$serializer = new PublicKeyCredentialUserEntity$$serializer();
        INSTANCE = publicKeyCredentialUserEntity$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialUserEntity", publicKeyCredentialUserEntity$$serializer, 3);
        int i = f692040904090409;
        int i2 = f69304090409;
        int i3 = (i + i2) * i;
        int i4 = f69404090409;
        if (i3 % i4 != f6950409) {
            f692040904090409 = 15;
            f6950409 = 63;
        }
        int i5 = f692040904090409;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f692040904090409 = 57;
            f6950409 = m1163040904090409();
        }
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement(LinkBandReceiver.DISPLAY_NAME, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialUserEntity$$serializer() {
    }

    /* JADX INFO: renamed from: Љ04090409Љ0409ЉЉ, reason: contains not printable characters */
    public static int m1163040904090409() {
        return 5;
    }

    /* JADX INFO: renamed from: Љ0409Љ04090409ЉЉ, reason: contains not printable characters */
    public static int m1164040904090409() {
        return 0;
    }

    /* JADX INFO: renamed from: ЉЉЉ04090409ЉЉ, reason: contains not printable characters */
    public static int m116504090409() {
        return 1;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = new KSerializer[3];
        int i = f692040904090409;
        if (((f69304090409 + i) * i) % f69404090409 != f6950409) {
            f692040904090409 = 83;
            f6950409 = m1163040904090409();
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        kSerializerArr[0] = stringSerializer;
        if (((f692040904090409 + m116504090409()) * f692040904090409) % f69404090409 != f6950409) {
            f692040904090409 = m1163040904090409();
            f6950409 = m1163040904090409();
        }
        kSerializerArr[1] = BytesAsBase64Serializer.INSTANCE;
        kSerializerArr[2] = stringSerializer;
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public PublicKeyCredentialUserEntity deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        String strDecodeStringElement;
        String str;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, (Object) null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
            int i2 = f692040904090409;
            if (((f69304090409 + i2) * i2) % f69404090409 != f6950409) {
                int iM1163040904090409 = m1163040904090409();
                if ((iM1163040904090409 * (f69304090409 + iM1163040904090409)) % f69404090409 != 0) {
                    f692040904090409 = m1163040904090409();
                    f6950409 = m1163040904090409();
                }
                f692040904090409 = 4;
                f6950409 = m1163040904090409();
            }
            str = strDecodeStringElement2;
            i = 7;
        } else {
            strDecodeStringElement = null;
            String strDecodeStringElement3 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i3 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement);
                    i3 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                    i3 |= 4;
                }
            }
            str = strDecodeStringElement3;
            i = i3;
        }
        String str2 = strDecodeStringElement;
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialUserEntity(i, str2, (byte[]) objDecodeSerializableElement, str, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        int i = f692040904090409;
        if (((f69304090409 + i) * i) % f69404090409 != f6950409) {
            f692040904090409 = 15;
            f6950409 = m1163040904090409();
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i2 = f692040904090409;
        if ((i2 * (f69304090409 + i2)) % f69404090409 != 0) {
            f692040904090409 = m1163040904090409();
            f6950409 = 54;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull PublicKeyCredentialUserEntity value) {
        int i = f692040904090409;
        if ((i * (f69304090409 + i)) % f69404090409 != 0) {
            f692040904090409 = m1163040904090409();
            f6950409 = m1163040904090409();
        }
        int i2 = f692040904090409;
        if ((i2 * (m116504090409() + i2)) % f69404090409 != 0) {
            f692040904090409 = m1163040904090409();
            f6950409 = 99;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialUserEntity.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f692040904090409;
        int i2 = f69304090409;
        int i3 = f69404090409;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f6950409;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f692040904090409 = m1163040904090409();
                f6950409 = 7;
            }
            f692040904090409 = 43;
            f6950409 = 40;
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1166deserialize(Decoder decoder) throws UnknownFieldException {
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntityDeserialize = deserialize(decoder);
        int i = f692040904090409;
        if (((f69304090409 + i) * i) % f69404090409 != m1164040904090409()) {
            f692040904090409 = 57;
            f6950409 = m1163040904090409();
        }
        return publicKeyCredentialUserEntityDeserialize;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f692040904090409;
        if (((f69304090409 + i) * i) % f69404090409 != f6950409) {
            int iM1163040904090409 = m1163040904090409();
            f692040904090409 = iM1163040904090409;
            if (((f69304090409 + iM1163040904090409) * iM1163040904090409) % f69404090409 != f6950409) {
                f692040904090409 = 33;
                f6950409 = 66;
            }
            f6950409 = 40;
        }
        serialize(encoder, (PublicKeyCredentialUserEntity) obj);
    }
}
