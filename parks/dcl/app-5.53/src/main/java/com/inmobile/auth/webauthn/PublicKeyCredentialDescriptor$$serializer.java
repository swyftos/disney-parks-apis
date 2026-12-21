package com.inmobile.auth.webauthn;

import com.inmobile.auth.api.BytesAsBase64Serializer;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.twilio.voice.EventKeys;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialDescriptor.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialDescriptor$$serializer implements GeneratedSerializer<PublicKeyCredentialDescriptor> {
    public static final PublicKeyCredentialDescriptor$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: в04320432в043204320432, reason: contains not printable characters */
    public static int f58204320432043204320432 = 2;

    /* JADX INFO: renamed from: в0432вв043204320432, reason: contains not printable characters */
    public static int f5830432043204320432 = 0;

    /* JADX INFO: renamed from: вв0432в043204320432, reason: contains not printable characters */
    public static int f5840432043204320432 = 1;

    /* JADX INFO: renamed from: вввв043204320432, reason: contains not printable characters */
    public static int f585043204320432 = 33;

    static {
        PublicKeyCredentialDescriptor$$serializer publicKeyCredentialDescriptor$$serializer = new PublicKeyCredentialDescriptor$$serializer();
        INSTANCE = publicKeyCredentialDescriptor$$serializer;
        int i = f585043204320432;
        if ((i * (m67504320432043204320432() + i)) % f58204320432043204320432 != 0) {
            f585043204320432 = m6760432043204320432();
            f5830432043204320432 = m6760432043204320432();
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialDescriptor", publicKeyCredentialDescriptor$$serializer, 3);
        int i2 = f585043204320432;
        if (((f5840432043204320432 + i2) * i2) % f58204320432043204320432 != f5830432043204320432) {
            f585043204320432 = m6760432043204320432();
            f5830432043204320432 = 10;
        }
        pluginGeneratedSerialDescriptor.addElement(AnalyticsAttribute.TYPE_ATTRIBUTE, false);
        pluginGeneratedSerialDescriptor.addElement(DistributedTracing.NR_ID_ATTRIBUTE, false);
        pluginGeneratedSerialDescriptor.addElement("transports", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialDescriptor$$serializer() {
    }

    /* JADX INFO: renamed from: в0432в0432043204320432, reason: contains not printable characters */
    public static int m67404320432043204320432() {
        return 2;
    }

    /* JADX INFO: renamed from: вв04320432043204320432, reason: contains not printable characters */
    public static int m67504320432043204320432() {
        return 1;
    }

    /* JADX INFO: renamed from: ввв0432043204320432, reason: contains not printable characters */
    public static int m6760432043204320432() {
        return 29;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?> kSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{kSerializer, BytesAsBase64Serializer.INSTANCE, BuiltinSerializersKt.getNullable(new ArrayListSerializer(kSerializer))};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public PublicKeyCredentialDescriptor deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, (Object) null);
            int i2 = f585043204320432;
            if (((f5840432043204320432 + i2) * i2) % f58204320432043204320432 != f5830432043204320432) {
                f585043204320432 = m6760432043204320432();
                f5830432043204320432 = 59;
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, new ArrayListSerializer(StringSerializer.INSTANCE), (Object) null);
            int i3 = f585043204320432;
            if (((f5840432043204320432 + i3) * i3) % f58204320432043204320432 != f5830432043204320432) {
                f585043204320432 = 95;
                f5830432043204320432 = 54;
            }
            str = strDecodeStringElement;
            i = 7;
        } else {
            boolean z = true;
            int i4 = 0;
            Object objDecodeNullableSerializableElement2 = null;
            String strDecodeStringElement2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i4 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement2);
                    i4 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, new ArrayListSerializer(StringSerializer.INSTANCE), objDecodeNullableSerializableElement2);
                    i4 |= 4;
                }
            }
            i = i4;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
            str = strDecodeStringElement2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialDescriptor(i, str, (byte[]) objDecodeSerializableElement, (List) objDecodeNullableSerializableElement, (SerializationConstructorMarker) null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m677deserialize(Decoder decoder) {
        if (((m6760432043204320432() + f5840432043204320432) * m6760432043204320432()) % f58204320432043204320432 != f5830432043204320432) {
            f585043204320432 = 67;
            f5830432043204320432 = 23;
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f585043204320432;
        if (((f5840432043204320432 + i) * i) % f58204320432043204320432 != f5830432043204320432) {
            f585043204320432 = 96;
            f5830432043204320432 = m6760432043204320432();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, PublicKeyCredentialDescriptor value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        int i = f585043204320432;
        if ((i * (f5840432043204320432 + i)) % f58204320432043204320432 != 0) {
            f585043204320432 = 33;
            f5830432043204320432 = 47;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialDescriptor.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f585043204320432;
        if ((i * (m67504320432043204320432() + i)) % f58204320432043204320432 != 0) {
            f585043204320432 = 92;
            f5830432043204320432 = m6760432043204320432();
        }
        serialize(encoder, (PublicKeyCredentialDescriptor) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f585043204320432;
        if (((f5840432043204320432 + i) * i) % f58204320432043204320432 != f5830432043204320432) {
            f585043204320432 = m6760432043204320432();
            f5830432043204320432 = 77;
        }
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i2 = f585043204320432;
        if (((f5840432043204320432 + i2) * i2) % f58204320432043204320432 != f5830432043204320432) {
            f585043204320432 = m6760432043204320432();
            f5830432043204320432 = m6760432043204320432();
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
