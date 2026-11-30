package com.disney.ix.disneyme.core.models.dna;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Equipment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/disney/ix/disneyme/core/models/dna/Equipment.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Equipment$$serializer implements GeneratedSerializer<Equipment> {
    public static final Equipment$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Equipment$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Equipment$$serializer equipment$$serializer = new Equipment$$serializer();
        INSTANCE = equipment$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.disneyme.core.models.dna.Equipment", equipment$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("top", false);
        pluginGeneratedSerialDescriptor.addElement(AnalyticsConstants.BACK_ACTION, true);
        pluginGeneratedSerialDescriptor.addElement("bottom", false);
        pluginGeneratedSerialDescriptor.addElement("eyeWear", true);
        pluginGeneratedSerialDescriptor.addElement("rightHandItem", true);
        pluginGeneratedSerialDescriptor.addElement("leftHandItem", true);
        pluginGeneratedSerialDescriptor.addElement("hat", true);
        pluginGeneratedSerialDescriptor.addElement("shoes", false);
        pluginGeneratedSerialDescriptor.addElement("costume", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
        return new KSerializer[]{dnaItemDefinition$$serializer, BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), dnaItemDefinition$$serializer, BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), dnaItemDefinition$$serializer, BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Equipment deserialize(Decoder decoder) {
        int i;
        DnaItemDefinition dnaItemDefinition;
        DnaItemDefinition dnaItemDefinition2;
        DnaItemDefinition dnaItemDefinition3;
        DnaItemDefinition dnaItemDefinition4;
        DnaItemDefinition dnaItemDefinition5;
        DnaItemDefinition dnaItemDefinition6;
        DnaItemDefinition dnaItemDefinition7;
        DnaItemDefinition dnaItemDefinition8;
        DnaItemDefinition dnaItemDefinition9;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 7;
        DnaItemDefinition dnaItemDefinition10 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
            DnaItemDefinition dnaItemDefinition11 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition12 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition13 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition14 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition15 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition16 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition17 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition18 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, dnaItemDefinition$$serializer, null);
            dnaItemDefinition2 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, dnaItemDefinition$$serializer, null);
            dnaItemDefinition = dnaItemDefinition18;
            dnaItemDefinition3 = dnaItemDefinition17;
            dnaItemDefinition4 = dnaItemDefinition16;
            dnaItemDefinition9 = dnaItemDefinition14;
            i = 511;
            dnaItemDefinition5 = dnaItemDefinition15;
            dnaItemDefinition8 = dnaItemDefinition13;
            dnaItemDefinition7 = dnaItemDefinition12;
            dnaItemDefinition6 = dnaItemDefinition11;
        } else {
            boolean z = true;
            int i3 = 0;
            DnaItemDefinition dnaItemDefinition19 = null;
            DnaItemDefinition dnaItemDefinition20 = null;
            DnaItemDefinition dnaItemDefinition21 = null;
            DnaItemDefinition dnaItemDefinition22 = null;
            DnaItemDefinition dnaItemDefinition23 = null;
            DnaItemDefinition dnaItemDefinition24 = null;
            DnaItemDefinition dnaItemDefinition25 = null;
            DnaItemDefinition dnaItemDefinition26 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        break;
                    case 0:
                        dnaItemDefinition10 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition10);
                        i3 |= 1;
                        i2 = 7;
                        break;
                    case 1:
                        dnaItemDefinition24 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition24);
                        i3 |= 2;
                        i2 = 7;
                        break;
                    case 2:
                        dnaItemDefinition25 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition25);
                        i3 |= 4;
                        i2 = 7;
                        break;
                    case 3:
                        dnaItemDefinition26 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition26);
                        i3 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        dnaItemDefinition23 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition23);
                        i3 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        dnaItemDefinition22 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition22);
                        i3 |= 32;
                        i2 = 7;
                        break;
                    case 6:
                        dnaItemDefinition21 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition21);
                        i3 |= 64;
                        break;
                    case 7:
                        dnaItemDefinition19 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition19);
                        i3 |= 128;
                        break;
                    case 8:
                        dnaItemDefinition20 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition20);
                        i3 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i3;
            dnaItemDefinition = dnaItemDefinition19;
            dnaItemDefinition2 = dnaItemDefinition20;
            dnaItemDefinition3 = dnaItemDefinition21;
            dnaItemDefinition4 = dnaItemDefinition22;
            dnaItemDefinition5 = dnaItemDefinition23;
            dnaItemDefinition6 = dnaItemDefinition10;
            dnaItemDefinition7 = dnaItemDefinition24;
            dnaItemDefinition8 = dnaItemDefinition25;
            dnaItemDefinition9 = dnaItemDefinition26;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Equipment(i, dnaItemDefinition6, dnaItemDefinition7, dnaItemDefinition8, dnaItemDefinition9, dnaItemDefinition5, dnaItemDefinition4, dnaItemDefinition3, dnaItemDefinition, dnaItemDefinition2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Equipment value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Equipment.write$Self$ix_disneyme_core_release(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
