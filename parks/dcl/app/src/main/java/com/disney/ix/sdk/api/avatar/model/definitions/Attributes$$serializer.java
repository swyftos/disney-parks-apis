package com.disney.ix.sdk.api.avatar.model.definitions;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/disney/ix/sdk/api/avatar/model/definitions/Attributes.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class Attributes$$serializer implements GeneratedSerializer<Attributes> {
    public static final Attributes$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Attributes$$serializer attributes$$serializer = new Attributes$$serializer();
        INSTANCE = attributes$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.sdk.api.avatar.model.definitions.Attributes", attributes$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("eyeColor", false);
        pluginGeneratedSerialDescriptor.addElement("eyeStyle", false);
        pluginGeneratedSerialDescriptor.addElement("eyebrowColor", true);
        pluginGeneratedSerialDescriptor.addElement("eyebrowStyle", true);
        pluginGeneratedSerialDescriptor.addElement("faceStyle", true);
        pluginGeneratedSerialDescriptor.addElement("facialHairColor", true);
        pluginGeneratedSerialDescriptor.addElement("facialHairStyle", true);
        pluginGeneratedSerialDescriptor.addElement("hairColor", false);
        pluginGeneratedSerialDescriptor.addElement("hairStyle", false);
        pluginGeneratedSerialDescriptor.addElement("lipColor", true);
        pluginGeneratedSerialDescriptor.addElement("mouth", false);
        pluginGeneratedSerialDescriptor.addElement("nose", false);
        pluginGeneratedSerialDescriptor.addElement("skinColor", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Attributes$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
        return new KSerializer[]{itemDefinition$$serializer, itemDefinition$$serializer, BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), itemDefinition$$serializer, itemDefinition$$serializer, BuiltinSerializersKt.getNullable(itemDefinition$$serializer), itemDefinition$$serializer, itemDefinition$$serializer, itemDefinition$$serializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Attributes deserialize(Decoder decoder) {
        ItemDefinition itemDefinition;
        ItemDefinition itemDefinition2;
        ItemDefinition itemDefinition3;
        ItemDefinition itemDefinition4;
        ItemDefinition itemDefinition5;
        ItemDefinition itemDefinition6;
        ItemDefinition itemDefinition7;
        ItemDefinition itemDefinition8;
        ItemDefinition itemDefinition9;
        ItemDefinition itemDefinition10;
        ItemDefinition itemDefinition11;
        ItemDefinition itemDefinition12;
        int i;
        ItemDefinition itemDefinition13;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
            ItemDefinition itemDefinition14 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition15 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition16 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition17 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition18 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition19 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition20 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition21 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 7, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition22 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 8, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition23 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition24 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 10, itemDefinition$$serializer, null);
            itemDefinition2 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 11, itemDefinition$$serializer, null);
            itemDefinition13 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 12, itemDefinition$$serializer, null);
            i = 8191;
            itemDefinition3 = itemDefinition24;
            itemDefinition8 = itemDefinition23;
            itemDefinition5 = itemDefinition21;
            itemDefinition6 = itemDefinition20;
            itemDefinition9 = itemDefinition19;
            itemDefinition10 = itemDefinition17;
            itemDefinition4 = itemDefinition22;
            itemDefinition7 = itemDefinition18;
            itemDefinition11 = itemDefinition16;
            itemDefinition12 = itemDefinition15;
            itemDefinition = itemDefinition14;
        } else {
            ItemDefinition itemDefinition25 = null;
            ItemDefinition itemDefinition26 = null;
            ItemDefinition itemDefinition27 = null;
            ItemDefinition itemDefinition28 = null;
            ItemDefinition itemDefinition29 = null;
            ItemDefinition itemDefinition30 = null;
            ItemDefinition itemDefinition31 = null;
            ItemDefinition itemDefinition32 = null;
            ItemDefinition itemDefinition33 = null;
            ItemDefinition itemDefinition34 = null;
            ItemDefinition itemDefinition35 = null;
            boolean z = true;
            ItemDefinition itemDefinition36 = null;
            int i2 = 0;
            ItemDefinition itemDefinition37 = null;
            while (z) {
                ItemDefinition itemDefinition38 = itemDefinition25;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        itemDefinition25 = itemDefinition38;
                        z = false;
                        i2 = i2;
                        itemDefinition26 = itemDefinition26;
                        break;
                    case 0:
                        itemDefinition25 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, ItemDefinition$$serializer.INSTANCE, itemDefinition38);
                        i2 |= 1;
                        itemDefinition26 = itemDefinition26;
                        break;
                    case 1:
                        itemDefinition37 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, ItemDefinition$$serializer.INSTANCE, itemDefinition37);
                        i2 |= 2;
                        itemDefinition25 = itemDefinition38;
                        break;
                    case 2:
                        itemDefinition36 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, ItemDefinition$$serializer.INSTANCE, itemDefinition36);
                        i2 |= 4;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 3:
                        itemDefinition35 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, ItemDefinition$$serializer.INSTANCE, itemDefinition35);
                        i2 |= 8;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 4:
                        itemDefinition32 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, ItemDefinition$$serializer.INSTANCE, itemDefinition32);
                        i2 |= 16;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 5:
                        itemDefinition34 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, ItemDefinition$$serializer.INSTANCE, itemDefinition34);
                        i2 |= 32;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 6:
                        itemDefinition31 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, ItemDefinition$$serializer.INSTANCE, itemDefinition31);
                        i2 |= 64;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 7:
                        itemDefinition30 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 7, ItemDefinition$$serializer.INSTANCE, itemDefinition30);
                        i2 |= 128;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 8:
                        itemDefinition29 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 8, ItemDefinition$$serializer.INSTANCE, itemDefinition29);
                        i2 |= 256;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 9:
                        itemDefinition33 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, ItemDefinition$$serializer.INSTANCE, itemDefinition33);
                        i2 |= 512;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 10:
                        itemDefinition28 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 10, ItemDefinition$$serializer.INSTANCE, itemDefinition28);
                        i2 |= 1024;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 11:
                        itemDefinition27 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 11, ItemDefinition$$serializer.INSTANCE, itemDefinition27);
                        i2 |= 2048;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    case 12:
                        itemDefinition26 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 12, ItemDefinition$$serializer.INSTANCE, itemDefinition26);
                        i2 |= 4096;
                        itemDefinition25 = itemDefinition38;
                        itemDefinition37 = itemDefinition37;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            itemDefinition = itemDefinition25;
            itemDefinition2 = itemDefinition27;
            itemDefinition3 = itemDefinition28;
            itemDefinition4 = itemDefinition29;
            itemDefinition5 = itemDefinition30;
            itemDefinition6 = itemDefinition31;
            itemDefinition7 = itemDefinition32;
            itemDefinition8 = itemDefinition33;
            itemDefinition9 = itemDefinition34;
            itemDefinition10 = itemDefinition35;
            itemDefinition11 = itemDefinition36;
            itemDefinition12 = itemDefinition37;
            i = i2;
            itemDefinition13 = itemDefinition26;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new Attributes(i, itemDefinition, itemDefinition12, itemDefinition11, itemDefinition10, itemDefinition7, itemDefinition9, itemDefinition6, itemDefinition5, itemDefinition4, itemDefinition8, itemDefinition3, itemDefinition2, itemDefinition13, null);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Attributes value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        Attributes.write$Self$ix_container_sdk_release(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
