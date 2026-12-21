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

/* JADX INFO: compiled from: Equipment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBu\b\u0011\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J(\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016HÁ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b(\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b*\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b+\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b.\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b/\u0010'¨\u00062"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "", "Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "back", "bottom", "eyeWear", "hat", "leftHandItem", "rightHandItem", "shoes", "top", "costume", "<init>", "(Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;)V", "", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_container_sdk_release", "(Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "getBack", "()Lcom/disney/ix/sdk/api/avatar/model/definitions/ItemDefinition;", "getBottom", "getEyeWear", "getHat", "getLeftHandItem", "getRightHandItem", "getShoes", "getTop", "getCostume", "Companion", "$serializer", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class Equipment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ItemDefinition back;
    private final ItemDefinition bottom;
    private final ItemDefinition costume;
    private final ItemDefinition eyeWear;
    private final ItemDefinition hat;
    private final ItemDefinition leftHandItem;
    private final ItemDefinition rightHandItem;
    private final ItemDefinition shoes;
    private final ItemDefinition top;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Equipment)) {
            return false;
        }
        Equipment equipment = (Equipment) other;
        return Intrinsics.areEqual(this.back, equipment.back) && Intrinsics.areEqual(this.bottom, equipment.bottom) && Intrinsics.areEqual(this.eyeWear, equipment.eyeWear) && Intrinsics.areEqual(this.hat, equipment.hat) && Intrinsics.areEqual(this.leftHandItem, equipment.leftHandItem) && Intrinsics.areEqual(this.rightHandItem, equipment.rightHandItem) && Intrinsics.areEqual(this.shoes, equipment.shoes) && Intrinsics.areEqual(this.top, equipment.top) && Intrinsics.areEqual(this.costume, equipment.costume);
    }

    public int hashCode() {
        ItemDefinition itemDefinition = this.back;
        int iHashCode = (((itemDefinition == null ? 0 : itemDefinition.hashCode()) * 31) + this.bottom.hashCode()) * 31;
        ItemDefinition itemDefinition2 = this.eyeWear;
        int iHashCode2 = (iHashCode + (itemDefinition2 == null ? 0 : itemDefinition2.hashCode())) * 31;
        ItemDefinition itemDefinition3 = this.hat;
        int iHashCode3 = (iHashCode2 + (itemDefinition3 == null ? 0 : itemDefinition3.hashCode())) * 31;
        ItemDefinition itemDefinition4 = this.leftHandItem;
        int iHashCode4 = (iHashCode3 + (itemDefinition4 == null ? 0 : itemDefinition4.hashCode())) * 31;
        ItemDefinition itemDefinition5 = this.rightHandItem;
        int iHashCode5 = (((((iHashCode4 + (itemDefinition5 == null ? 0 : itemDefinition5.hashCode())) * 31) + this.shoes.hashCode()) * 31) + this.top.hashCode()) * 31;
        ItemDefinition itemDefinition6 = this.costume;
        return iHashCode5 + (itemDefinition6 != null ? itemDefinition6.hashCode() : 0);
    }

    public String toString() {
        return "Equipment(back=" + this.back + ", bottom=" + this.bottom + ", eyeWear=" + this.eyeWear + ", hat=" + this.hat + ", leftHandItem=" + this.leftHandItem + ", rightHandItem=" + this.rightHandItem + ", shoes=" + this.shoes + ", top=" + this.top + ", costume=" + this.costume + ")";
    }

    /* JADX INFO: compiled from: Equipment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Equipment> serializer() {
            return Equipment$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ Equipment(int i, ItemDefinition itemDefinition, ItemDefinition itemDefinition2, ItemDefinition itemDefinition3, ItemDefinition itemDefinition4, ItemDefinition itemDefinition5, ItemDefinition itemDefinition6, ItemDefinition itemDefinition7, ItemDefinition itemDefinition8, ItemDefinition itemDefinition9, SerializationConstructorMarker serializationConstructorMarker) {
        if (194 != (i & 194)) {
            PluginExceptionsKt.throwMissingFieldException(i, 194, Equipment$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.back = null;
        } else {
            this.back = itemDefinition;
        }
        this.bottom = itemDefinition2;
        if ((i & 4) == 0) {
            this.eyeWear = null;
        } else {
            this.eyeWear = itemDefinition3;
        }
        if ((i & 8) == 0) {
            this.hat = null;
        } else {
            this.hat = itemDefinition4;
        }
        if ((i & 16) == 0) {
            this.leftHandItem = null;
        } else {
            this.leftHandItem = itemDefinition5;
        }
        if ((i & 32) == 0) {
            this.rightHandItem = null;
        } else {
            this.rightHandItem = itemDefinition6;
        }
        this.shoes = itemDefinition7;
        this.top = itemDefinition8;
        if ((i & 256) == 0) {
            this.costume = null;
        } else {
            this.costume = itemDefinition9;
        }
    }

    public Equipment(ItemDefinition itemDefinition, ItemDefinition itemDefinition2, ItemDefinition itemDefinition3, ItemDefinition itemDefinition4, ItemDefinition itemDefinition5, ItemDefinition itemDefinition6, ItemDefinition itemDefinition7, ItemDefinition itemDefinition8, ItemDefinition itemDefinition9) {
        Intrinsics.checkNotNullParameter(itemDefinition2, "bottom");
        Intrinsics.checkNotNullParameter(itemDefinition7, "shoes");
        Intrinsics.checkNotNullParameter(itemDefinition8, "top");
        this.back = itemDefinition;
        this.bottom = itemDefinition2;
        this.eyeWear = itemDefinition3;
        this.hat = itemDefinition4;
        this.leftHandItem = itemDefinition5;
        this.rightHandItem = itemDefinition6;
        this.shoes = itemDefinition7;
        this.top = itemDefinition8;
        this.costume = itemDefinition9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_container_sdk_release(Equipment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.back != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, ItemDefinition$$serializer.INSTANCE, self.back);
        }
        ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 1, itemDefinition$$serializer, self.bottom);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.eyeWear != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, itemDefinition$$serializer, self.eyeWear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.hat != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, itemDefinition$$serializer, self.hat);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.leftHandItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, itemDefinition$$serializer, self.leftHandItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.rightHandItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, itemDefinition$$serializer, self.rightHandItem);
        }
        output.encodeSerializableElement(serialDesc, 6, itemDefinition$$serializer, self.shoes);
        output.encodeSerializableElement(serialDesc, 7, itemDefinition$$serializer, self.top);
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.costume == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, itemDefinition$$serializer, self.costume);
    }

    public /* synthetic */ Equipment(ItemDefinition itemDefinition, ItemDefinition itemDefinition2, ItemDefinition itemDefinition3, ItemDefinition itemDefinition4, ItemDefinition itemDefinition5, ItemDefinition itemDefinition6, ItemDefinition itemDefinition7, ItemDefinition itemDefinition8, ItemDefinition itemDefinition9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : itemDefinition, itemDefinition2, (i & 4) != 0 ? null : itemDefinition3, (i & 8) != 0 ? null : itemDefinition4, (i & 16) != 0 ? null : itemDefinition5, (i & 32) != 0 ? null : itemDefinition6, itemDefinition7, itemDefinition8, (i & 256) != 0 ? null : itemDefinition9);
    }

    public final ItemDefinition getBack() {
        return this.back;
    }

    public final ItemDefinition getBottom() {
        return this.bottom;
    }

    public final ItemDefinition getEyeWear() {
        return this.eyeWear;
    }

    public final ItemDefinition getHat() {
        return this.hat;
    }

    public final ItemDefinition getLeftHandItem() {
        return this.leftHandItem;
    }

    public final ItemDefinition getRightHandItem() {
        return this.rightHandItem;
    }

    public final ItemDefinition getShoes() {
        return this.shoes;
    }

    public final ItemDefinition getTop() {
        return this.top;
    }
}
