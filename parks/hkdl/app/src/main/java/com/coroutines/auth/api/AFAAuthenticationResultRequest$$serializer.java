package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationResultRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", MMEConstants.EMPTY, "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", MMEConstants.EMPTY, "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
public final class AFAAuthenticationResultRequest$$serializer implements GeneratedSerializer<AFAAuthenticationResultRequest> {
    public static final AFAAuthenticationResultRequest$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Я042F042FЯЯ042FЯ, reason: contains not printable characters */
    public static int f362042F042F042F = 0;

    /* JADX INFO: renamed from: Я042FЯ042FЯ042FЯ, reason: contains not printable characters */
    public static int f363042F042F042F = 2;

    /* JADX INFO: renamed from: ЯЯ042FЯЯ042FЯ, reason: contains not printable characters */
    public static int f364042F042F = 91;

    /* JADX INFO: renamed from: ЯЯЯ042FЯ042FЯ, reason: contains not printable characters */
    public static int f365042F042F = 1;

    static {
        AFAAuthenticationResultRequest$$serializer aFAAuthenticationResultRequest$$serializer = new AFAAuthenticationResultRequest$$serializer();
        INSTANCE = aFAAuthenticationResultRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_authentication_result_request", aFAAuthenticationResultRequest$$serializer, 1);
        int i = f364042F042F;
        int i2 = f365042F042F;
        int i3 = f363042F042F042F;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f362042F042F042F;
        if (((i2 + i) * i) % i3 != i5) {
            f364042F042F = m443042F042F042F();
            f362042F042F042F = 9;
        }
        if (i4 != i5) {
            f364042F042F = m443042F042F042F();
            f362042F042F042F = m443042F042F042F();
        }
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationResultRequest$$serializer() {
    }

    /* JADX INFO: renamed from: Я042F042F042FЯ042FЯ, reason: contains not printable characters */
    public static int m441042F042F042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: Я042FЯЯ042F042FЯ, reason: contains not printable characters */
    public static int m442042F042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: ЯЯ042F042FЯ042FЯ, reason: contains not printable characters */
    public static int m443042F042F042F() {
        return 74;
    }

    /* JADX INFO: renamed from: ЯЯЯЯ042F042FЯ, reason: contains not printable characters */
    public static int m444042F042F() {
        return 1;
    }

    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{AFAAuthenticationResultRequest$Data$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public AFAAuthenticationResultRequest m445deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        int i = f364042F042F;
        if (((f365042F042F + i) * i) % f363042F042F042F != f362042F042F042F) {
            f364042F042F = 4;
            f362042F042F042F = m443042F042F042F();
        }
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        int i2 = f364042F042F;
        if (((f365042F042F + i2) * i2) % f363042F042F042F != f362042F042F042F) {
            f364042F042F = m443042F042F042F();
            f362042F042F042F = m443042F042F042F();
        }
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i3 = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationResultRequest$Data$$serializer.INSTANCE, (Object) null);
        } else {
            objDecodeSerializableElement = null;
            boolean z = true;
            int i4 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationResultRequest$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    i4 = 1;
                }
            }
            i3 = i4;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationResultRequest(i3, (AFAAuthenticationResultRequest.Data) objDecodeSerializableElement, null);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f364042F042F;
        if (((f365042F042F + i) * i) % f363042F042F042F != f362042F042F042F) {
            f364042F042F = 30;
            f362042F042F042F = 98;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAAuthenticationResultRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        int i = f364042F042F;
        if (((f365042F042F + i) * i) % m442042F042F042F() != f362042F042F042F) {
            f364042F042F = m443042F042F042F();
            f362042F042F042F = m443042F042F042F();
        }
        AFAAuthenticationResultRequest.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f364042F042F;
        if (((f365042F042F + i) * i) % f363042F042F042F != f362042F042F042F) {
            f364042F042F = 28;
            f362042F042F042F = m443042F042F042F();
            int i2 = f364042F042F;
            if (((f365042F042F + i2) * i2) % f363042F042F042F != m441042F042F042F042F()) {
                f364042F042F = 91;
                f362042F042F042F = m443042F042F042F();
            }
        }
        return kSerializerArrTypeParametersSerializers;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f364042F042F;
        if ((i * (f365042F042F + i)) % m442042F042F042F() != 0) {
            f364042F042F = 70;
            f362042F042F042F = m443042F042F042F();
            int i2 = f364042F042F;
            if ((i2 * (f365042F042F + i2)) % f363042F042F042F != 0) {
                f364042F042F = m443042F042F042F();
                f362042F042F042F = m443042F042F042F();
            }
        }
        serialize(encoder, (AFAAuthenticationResultRequest) obj);
    }
}
