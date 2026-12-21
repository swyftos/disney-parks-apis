package com.disney.ix.disneyme.core.models.item;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: AvatarManifestItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b+\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b\f\u0010/R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b0\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b2\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b3\u0010\u001f¨\u00066"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "", "", "seen0", "", "assetName", "description", "", "excludeIn", FeatureFlag.ID, "index", "", "isDefault", "name", "status", "type", "altText", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_disneyme_core_release", "(Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAssetName", "getDescription", "Ljava/util/List;", "getExcludeIn", "()Ljava/util/List;", "getId", "I", "getIndex", "Z", "()Z", "getName", "getStatus", "getType", "getAltText", "Companion", "$serializer", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class AvatarManifestItem {
    private final String altText;
    private final String assetName;
    private final String description;
    private final List<String> excludeIn;
    private final String id;
    private final int index;
    private final boolean isDefault;
    private final String name;
    private final String status;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer<>(StringSerializer.INSTANCE), null, null, null, null, null, null, null};

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarManifestItem)) {
            return false;
        }
        AvatarManifestItem avatarManifestItem = (AvatarManifestItem) other;
        return Intrinsics.areEqual(this.assetName, avatarManifestItem.assetName) && Intrinsics.areEqual(this.description, avatarManifestItem.description) && Intrinsics.areEqual(this.excludeIn, avatarManifestItem.excludeIn) && Intrinsics.areEqual(this.id, avatarManifestItem.id) && this.index == avatarManifestItem.index && this.isDefault == avatarManifestItem.isDefault && Intrinsics.areEqual(this.name, avatarManifestItem.name) && Intrinsics.areEqual(this.status, avatarManifestItem.status) && Intrinsics.areEqual(this.type, avatarManifestItem.type) && Intrinsics.areEqual(this.altText, avatarManifestItem.altText);
    }

    public int hashCode() {
        int iHashCode = ((this.assetName.hashCode() * 31) + this.description.hashCode()) * 31;
        List<String> list = this.excludeIn;
        return ((((((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.id.hashCode()) * 31) + Integer.hashCode(this.index)) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.name.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + this.altText.hashCode();
    }

    public String toString() {
        return "AvatarManifestItem(assetName=" + this.assetName + ", description=" + this.description + ", excludeIn=" + this.excludeIn + ", id=" + this.id + ", index=" + this.index + ", isDefault=" + this.isDefault + ", name=" + this.name + ", status=" + this.status + ", type=" + this.type + ", altText=" + this.altText + ")";
    }

    /* JADX INFO: compiled from: AvatarManifestItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<AvatarManifestItem> serializer() {
            return AvatarManifestItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AvatarManifestItem(int i, String str, String str2, List list, String str3, int i2, boolean z, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if (1019 != (i & 1019)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1019, AvatarManifestItem$$serializer.INSTANCE.getDescriptor());
        }
        this.assetName = str;
        this.description = str2;
        if ((i & 4) == 0) {
            this.excludeIn = null;
        } else {
            this.excludeIn = list;
        }
        this.id = str3;
        this.index = i2;
        this.isDefault = z;
        this.name = str4;
        this.status = str5;
        this.type = str6;
        this.altText = str7;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_disneyme_core_release(AvatarManifestItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        SerializationStrategy[] serializationStrategyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.assetName);
        output.encodeStringElement(serialDesc, 1, self.description);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.excludeIn != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.excludeIn);
        }
        output.encodeStringElement(serialDesc, 3, self.id);
        output.encodeIntElement(serialDesc, 4, self.index);
        output.encodeBooleanElement(serialDesc, 5, self.isDefault);
        output.encodeStringElement(serialDesc, 6, self.name);
        output.encodeStringElement(serialDesc, 7, self.status);
        output.encodeStringElement(serialDesc, 8, self.type);
        output.encodeStringElement(serialDesc, 9, self.altText);
    }

    public final String getAssetName() {
        return this.assetName;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: isDefault, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getAltText() {
        return this.altText;
    }
}
