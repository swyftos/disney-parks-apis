package com.inmobile.auth.webauthn;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/CollectedClientData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/CollectedClientData;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class CollectedClientData$$serializer implements GeneratedSerializer<CollectedClientData> {
    public static final CollectedClientData$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: в0432043204320432вв, reason: contains not printable characters */
    public static int f5560432043204320432 = 92;

    /* JADX INFO: renamed from: в0432в04320432вв, reason: contains not printable characters */
    public static int f557043204320432 = 1;

    /* JADX INFO: renamed from: вв043204320432вв, reason: contains not printable characters */
    public static int f558043204320432 = 2;

    /* JADX INFO: renamed from: ввв04320432вв, reason: contains not printable characters */
    public static int f55904320432;

    static {
        CollectedClientData$$serializer collectedClientData$$serializer = new CollectedClientData$$serializer();
        INSTANCE = collectedClientData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.CollectedClientData", collectedClientData$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement(AnalyticsAttribute.TYPE_ATTRIBUTE, false);
        pluginGeneratedSerialDescriptor.addElement("challenge", false);
        pluginGeneratedSerialDescriptor.addElement("origin", false);
        pluginGeneratedSerialDescriptor.addElement("crossOrigin", false);
        int i = f5560432043204320432;
        if (((f557043204320432 + i) * i) % f558043204320432 != f55904320432) {
            int iM653043204320432 = m653043204320432();
            f5560432043204320432 = iM653043204320432;
            f55904320432 = 66;
            if (((iM653043204320432 + m65404320432()) * f5560432043204320432) % f558043204320432 != f55904320432) {
                f5560432043204320432 = m653043204320432();
                f55904320432 = m653043204320432();
            }
        }
        pluginGeneratedSerialDescriptor.addElement("tokenBinding", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private CollectedClientData$$serializer() {
    }

    /* JADX INFO: renamed from: в04320432в0432вв, reason: contains not printable characters */
    public static int m653043204320432() {
        return 23;
    }

    /* JADX INFO: renamed from: в0432ввв0432в, reason: contains not printable characters */
    public static int m65404320432() {
        return 1;
    }

    /* JADX INFO: renamed from: ввввв0432в, reason: contains not printable characters */
    public static int m6550432() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        if (((m653043204320432() + f557043204320432) * m653043204320432()) % m6550432() != f55904320432) {
            f5560432043204320432 = 6;
            f55904320432 = 61;
        }
        KSerializer<?>[] kSerializerArr = new KSerializer[5];
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        int i = f5560432043204320432;
        if (((f557043204320432 + i) * i) % f558043204320432 != f55904320432) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = m653043204320432();
        }
        kSerializerArr[0] = stringSerializer;
        kSerializerArr[1] = stringSerializer;
        kSerializerArr[2] = stringSerializer;
        kSerializerArr[3] = BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE);
        kSerializerArr[4] = TokenBinding$$serializer.INSTANCE;
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public CollectedClientData deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeNullableSerializableElement;
        Object objDecodeSerializableElement;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeNullableSerializableElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, BooleanSerializer.INSTANCE, (Object) null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, TokenBinding$$serializer.INSTANCE, (Object) null);
            str = strDecodeStringElement;
            str3 = strDecodeStringElement3;
            str2 = strDecodeStringElement2;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objDecodeSerializableElement2 = null;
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
                    strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                    i2 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, BooleanSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                    i2 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 4, TokenBinding$$serializer.INSTANCE, objDecodeSerializableElement2);
                    i2 |= 16;
                }
            }
            i = i2;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            str = strDecodeStringElement4;
            str2 = strDecodeStringElement5;
            str3 = strDecodeStringElement6;
        }
        int i3 = f5560432043204320432;
        if ((i3 * (f557043204320432 + i3)) % f558043204320432 != 0) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = 85;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new CollectedClientData(i, str, str2, str3, (Boolean) objDecodeNullableSerializableElement, (TokenBinding) objDecodeSerializableElement, null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m656deserialize(Decoder decoder) {
        int i = f5560432043204320432;
        int i2 = f557043204320432;
        int i3 = i + i2;
        if (((i2 + i) * i) % f558043204320432 != 0) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = m653043204320432();
        }
        if ((i3 * i) % f558043204320432 != f55904320432) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = 29;
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int iM653043204320432 = m653043204320432();
        if ((iM653043204320432 * (f557043204320432 + iM653043204320432)) % f558043204320432 != 0) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = m653043204320432();
        }
        int i = f5560432043204320432;
        if ((i * (f557043204320432 + i)) % f558043204320432 != 0) {
            f5560432043204320432 = 66;
            f55904320432 = 70;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, CollectedClientData value) {
        int i = f5560432043204320432;
        if (((f557043204320432 + i) * i) % f558043204320432 != f55904320432) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = 7;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        int i2 = f5560432043204320432;
        if (((f557043204320432 + i2) * i2) % f558043204320432 != f55904320432) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = m653043204320432();
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        CollectedClientData.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f5560432043204320432;
        if ((i * (f557043204320432 + i)) % f558043204320432 != 0) {
            f5560432043204320432 = m653043204320432();
            f55904320432 = 71;
        }
        int i2 = f5560432043204320432;
        if ((i2 * (f557043204320432 + i2)) % f558043204320432 != 0) {
            f5560432043204320432 = 28;
            f55904320432 = 44;
        }
        serialize(encoder, (CollectedClientData) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        if (((m653043204320432() + f557043204320432) * m653043204320432()) % f558043204320432 != f55904320432) {
            f55904320432 = 32;
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
