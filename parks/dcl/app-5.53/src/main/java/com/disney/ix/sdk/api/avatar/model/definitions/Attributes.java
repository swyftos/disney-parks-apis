package com.disney.ix.sdk.api.avatar.model.definitions;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u009d\u0001\b\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J(\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aHÁ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b.\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b/\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b0\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b1\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b2\u0010+R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b3\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b4\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b5\u0010+R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b6\u0010+R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b7\u0010+¨\u0006:"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;", "", "Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "eyeColor", "eyeStyle", "eyebrowColor", "eyebrowStyle", "faceStyle", "facialHairColor", "facialHairStyle", "hairColor", "hairStyle", "lipColor", "mouth", "nose", "skinColor", "<init>", "(Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;)V", "", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_container_sdk_release", "(Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "getEyeColor", "()Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "getEyeStyle", "getEyebrowColor", "getEyebrowStyle", "getFaceStyle", "getFacialHairColor", "getFacialHairStyle", "getHairColor", "getHairStyle", "getLipColor", "getMouth", "getNose", "getSkinColor", "Companion", "$serializer", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class Attributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ItemDefinition eyeColor;
    private final ItemDefinition eyeStyle;
    private final ItemDefinition eyebrowColor;
    private final ItemDefinition eyebrowStyle;
    private final ItemDefinition faceStyle;
    private final ItemDefinition facialHairColor;
    private final ItemDefinition facialHairStyle;
    private final ItemDefinition hairColor;
    private final ItemDefinition hairStyle;
    private final ItemDefinition lipColor;
    private final ItemDefinition mouth;
    private final ItemDefinition nose;
    private final ItemDefinition skinColor;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attributes)) {
            return false;
        }
        Attributes attributes = (Attributes) other;
        return Intrinsics.areEqual(this.eyeColor, attributes.eyeColor) && Intrinsics.areEqual(this.eyeStyle, attributes.eyeStyle) && Intrinsics.areEqual(this.eyebrowColor, attributes.eyebrowColor) && Intrinsics.areEqual(this.eyebrowStyle, attributes.eyebrowStyle) && Intrinsics.areEqual(this.faceStyle, attributes.faceStyle) && Intrinsics.areEqual(this.facialHairColor, attributes.facialHairColor) && Intrinsics.areEqual(this.facialHairStyle, attributes.facialHairStyle) && Intrinsics.areEqual(this.hairColor, attributes.hairColor) && Intrinsics.areEqual(this.hairStyle, attributes.hairStyle) && Intrinsics.areEqual(this.lipColor, attributes.lipColor) && Intrinsics.areEqual(this.mouth, attributes.mouth) && Intrinsics.areEqual(this.nose, attributes.nose) && Intrinsics.areEqual(this.skinColor, attributes.skinColor);
    }

    public int hashCode() {
        int iHashCode = ((this.eyeColor.hashCode() * 31) + this.eyeStyle.hashCode()) * 31;
        ItemDefinition itemDefinition = this.eyebrowColor;
        int iHashCode2 = (iHashCode + (itemDefinition == null ? 0 : itemDefinition.hashCode())) * 31;
        ItemDefinition itemDefinition2 = this.eyebrowStyle;
        int iHashCode3 = (iHashCode2 + (itemDefinition2 == null ? 0 : itemDefinition2.hashCode())) * 31;
        ItemDefinition itemDefinition3 = this.faceStyle;
        int iHashCode4 = (iHashCode3 + (itemDefinition3 == null ? 0 : itemDefinition3.hashCode())) * 31;
        ItemDefinition itemDefinition4 = this.facialHairColor;
        int iHashCode5 = (iHashCode4 + (itemDefinition4 == null ? 0 : itemDefinition4.hashCode())) * 31;
        ItemDefinition itemDefinition5 = this.facialHairStyle;
        int iHashCode6 = (((((iHashCode5 + (itemDefinition5 == null ? 0 : itemDefinition5.hashCode())) * 31) + this.hairColor.hashCode()) * 31) + this.hairStyle.hashCode()) * 31;
        ItemDefinition itemDefinition6 = this.lipColor;
        return ((((((iHashCode6 + (itemDefinition6 != null ? itemDefinition6.hashCode() : 0)) * 31) + this.mouth.hashCode()) * 31) + this.nose.hashCode()) * 31) + this.skinColor.hashCode();
    }

    public String toString() {
        return "Attributes(eyeColor=" + this.eyeColor + ", eyeStyle=" + this.eyeStyle + ", eyebrowColor=" + this.eyebrowColor + ", eyebrowStyle=" + this.eyebrowStyle + ", faceStyle=" + this.faceStyle + ", facialHairColor=" + this.facialHairColor + ", facialHairStyle=" + this.facialHairStyle + ", hairColor=" + this.hairColor + ", hairStyle=" + this.hairStyle + ", lipColor=" + this.lipColor + ", mouth=" + this.mouth + ", nose=" + this.nose + ", skinColor=" + this.skinColor + ")";
    }

    /* JADX INFO: compiled from: Attributes.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Attributes;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Attributes> serializer() {
            return Attributes$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ Attributes(int i, ItemDefinition itemDefinition, ItemDefinition itemDefinition2, ItemDefinition itemDefinition3, ItemDefinition itemDefinition4, ItemDefinition itemDefinition5, ItemDefinition itemDefinition6, ItemDefinition itemDefinition7, ItemDefinition itemDefinition8, ItemDefinition itemDefinition9, ItemDefinition itemDefinition10, ItemDefinition itemDefinition11, ItemDefinition itemDefinition12, ItemDefinition itemDefinition13, SerializationConstructorMarker serializationConstructorMarker) {
        if (7555 != (i & 7555)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7555, Attributes$$serializer.INSTANCE.getDescriptor());
        }
        this.eyeColor = itemDefinition;
        this.eyeStyle = itemDefinition2;
        if ((i & 4) == 0) {
            this.eyebrowColor = null;
        } else {
            this.eyebrowColor = itemDefinition3;
        }
        if ((i & 8) == 0) {
            this.eyebrowStyle = null;
        } else {
            this.eyebrowStyle = itemDefinition4;
        }
        if ((i & 16) == 0) {
            this.faceStyle = null;
        } else {
            this.faceStyle = itemDefinition5;
        }
        if ((i & 32) == 0) {
            this.facialHairColor = null;
        } else {
            this.facialHairColor = itemDefinition6;
        }
        if ((i & 64) == 0) {
            this.facialHairStyle = null;
        } else {
            this.facialHairStyle = itemDefinition7;
        }
        this.hairColor = itemDefinition8;
        this.hairStyle = itemDefinition9;
        if ((i & 512) == 0) {
            this.lipColor = null;
        } else {
            this.lipColor = itemDefinition10;
        }
        this.mouth = itemDefinition11;
        this.nose = itemDefinition12;
        this.skinColor = itemDefinition13;
    }

    public Attributes(ItemDefinition itemDefinition, ItemDefinition itemDefinition2, ItemDefinition itemDefinition3, ItemDefinition itemDefinition4, ItemDefinition itemDefinition5, ItemDefinition itemDefinition6, ItemDefinition itemDefinition7, ItemDefinition itemDefinition8, ItemDefinition itemDefinition9, ItemDefinition itemDefinition10, ItemDefinition itemDefinition11, ItemDefinition itemDefinition12, ItemDefinition itemDefinition13) {
        Intrinsics.checkNotNullParameter(itemDefinition, "eyeColor");
        Intrinsics.checkNotNullParameter(itemDefinition2, "eyeStyle");
        Intrinsics.checkNotNullParameter(itemDefinition8, "hairColor");
        Intrinsics.checkNotNullParameter(itemDefinition9, "hairStyle");
        Intrinsics.checkNotNullParameter(itemDefinition11, "mouth");
        Intrinsics.checkNotNullParameter(itemDefinition12, "nose");
        Intrinsics.checkNotNullParameter(itemDefinition13, "skinColor");
        this.eyeColor = itemDefinition;
        this.eyeStyle = itemDefinition2;
        this.eyebrowColor = itemDefinition3;
        this.eyebrowStyle = itemDefinition4;
        this.faceStyle = itemDefinition5;
        this.facialHairColor = itemDefinition6;
        this.facialHairStyle = itemDefinition7;
        this.hairColor = itemDefinition8;
        this.hairStyle = itemDefinition9;
        this.lipColor = itemDefinition10;
        this.mouth = itemDefinition11;
        this.nose = itemDefinition12;
        this.skinColor = itemDefinition13;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_container_sdk_release(Attributes self, CompositeEncoder output, SerialDescriptor serialDesc) {
        ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 0, itemDefinition$$serializer, self.eyeColor);
        output.encodeSerializableElement(serialDesc, 1, itemDefinition$$serializer, self.eyeStyle);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.eyebrowColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, itemDefinition$$serializer, self.eyebrowColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.eyebrowStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, itemDefinition$$serializer, self.eyebrowStyle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.faceStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, itemDefinition$$serializer, self.faceStyle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.facialHairColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, itemDefinition$$serializer, self.facialHairColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.facialHairStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, itemDefinition$$serializer, self.facialHairStyle);
        }
        output.encodeSerializableElement(serialDesc, 7, itemDefinition$$serializer, self.hairColor);
        output.encodeSerializableElement(serialDesc, 8, itemDefinition$$serializer, self.hairStyle);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.lipColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, itemDefinition$$serializer, self.lipColor);
        }
        output.encodeSerializableElement(serialDesc, 10, itemDefinition$$serializer, self.mouth);
        output.encodeSerializableElement(serialDesc, 11, itemDefinition$$serializer, self.nose);
        output.encodeSerializableElement(serialDesc, 12, itemDefinition$$serializer, self.skinColor);
    }

    public final ItemDefinition getEyeColor() {
        return this.eyeColor;
    }

    public final ItemDefinition getEyeStyle() {
        return this.eyeStyle;
    }

    public final ItemDefinition getEyebrowColor() {
        return this.eyebrowColor;
    }

    public final ItemDefinition getEyebrowStyle() {
        return this.eyebrowStyle;
    }

    public final ItemDefinition getFaceStyle() {
        return this.faceStyle;
    }

    public final ItemDefinition getFacialHairColor() {
        return this.facialHairColor;
    }

    public final ItemDefinition getFacialHairStyle() {
        return this.facialHairStyle;
    }

    public final ItemDefinition getHairColor() {
        return this.hairColor;
    }

    public final ItemDefinition getHairStyle() {
        return this.hairStyle;
    }

    public final ItemDefinition getLipColor() {
        return this.lipColor;
    }

    public final ItemDefinition getMouth() {
        return this.mouth;
    }

    public final ItemDefinition getNose() {
        return this.nose;
    }

    public final ItemDefinition getSkinColor() {
        return this.skinColor;
    }
}
