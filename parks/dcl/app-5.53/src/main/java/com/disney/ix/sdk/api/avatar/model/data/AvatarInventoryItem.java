package com.disney.ix.sdk.api.avatar.model.data;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import java.time.ZonedDateTime;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.Contextual;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: AvatarInventoryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010Bs\b\u0011\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J(\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018HÁ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u00101\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/data/AvatarInventoryItem;", "", "", "assetName", "description", FeatureFlag.ID, "", "index", "name", "type", "altText", "", "seen", "Ljava/time/ZonedDateTime;", "awardedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/time/ZonedDateTime;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/time/ZonedDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_container_sdk_release", "(Lcom/disney/ix/sdk/api/avatar/model/data/AvatarInventoryItem;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAssetName", "getDescription", "getId", "I", "getIndex", "getName", "getType", "getAltText", "Z", "getSeen", "()Z", "Ljava/time/ZonedDateTime;", "getAwardedAt", "()Ljava/time/ZonedDateTime;", "getAwardedAt$annotations", "()V", "Companion", "$serializer", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class AvatarInventoryItem {
    private final String altText;
    private final String assetName;
    private final ZonedDateTime awardedAt;
    private final String description;
    private final String id;
    private final int index;
    private final String name;
    private final boolean seen;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, new ContextualSerializer<>(Reflection.getOrCreateKotlinClass(ZonedDateTime.class), (KSerializer) null, new KSerializer[0])};

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarInventoryItem)) {
            return false;
        }
        AvatarInventoryItem avatarInventoryItem = (AvatarInventoryItem) other;
        return Intrinsics.areEqual(this.assetName, avatarInventoryItem.assetName) && Intrinsics.areEqual(this.description, avatarInventoryItem.description) && Intrinsics.areEqual(this.id, avatarInventoryItem.id) && this.index == avatarInventoryItem.index && Intrinsics.areEqual(this.name, avatarInventoryItem.name) && Intrinsics.areEqual(this.type, avatarInventoryItem.type) && Intrinsics.areEqual(this.altText, avatarInventoryItem.altText) && this.seen == avatarInventoryItem.seen && Intrinsics.areEqual(this.awardedAt, avatarInventoryItem.awardedAt);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.assetName.hashCode() * 31) + this.description.hashCode()) * 31) + this.id.hashCode()) * 31) + Integer.hashCode(this.index)) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.altText.hashCode()) * 31) + Boolean.hashCode(this.seen)) * 31;
        ZonedDateTime zonedDateTime = this.awardedAt;
        return iHashCode + (zonedDateTime == null ? 0 : zonedDateTime.hashCode());
    }

    public String toString() {
        return "AvatarInventoryItem(assetName=" + this.assetName + ", description=" + this.description + ", id=" + this.id + ", index=" + this.index + ", name=" + this.name + ", type=" + this.type + ", altText=" + this.altText + ", seen=" + this.seen + ", awardedAt=" + this.awardedAt + ")";
    }

    /* JADX INFO: compiled from: AvatarInventoryItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/disney/ix/sdk/api/avatar/model/data/AvatarInventoryItem$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/avatar/model/data/AvatarInventoryItem;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AvatarInventoryItem> serializer() {
            return AvatarInventoryItem$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AvatarInventoryItem(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, boolean z, @Contextual ZonedDateTime zonedDateTime, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i, 511, AvatarInventoryItem$$serializer.INSTANCE.getDescriptor());
        }
        this.assetName = str;
        this.description = str2;
        this.id = str3;
        this.index = i2;
        this.name = str4;
        this.type = str5;
        this.altText = str6;
        this.seen = z;
        this.awardedAt = zonedDateTime;
    }

    public AvatarInventoryItem(String str, String str2, String str3, int i, String str4, String str5, String str6, boolean z, ZonedDateTime zonedDateTime) {
        Intrinsics.checkNotNullParameter(str, "assetName");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, FeatureFlag.ID);
        Intrinsics.checkNotNullParameter(str4, "name");
        Intrinsics.checkNotNullParameter(str5, "type");
        Intrinsics.checkNotNullParameter(str6, "altText");
        this.assetName = str;
        this.description = str2;
        this.id = str3;
        this.index = i;
        this.name = str4;
        this.type = str5;
        this.altText = str6;
        this.seen = z;
        this.awardedAt = zonedDateTime;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_container_sdk_release(AvatarInventoryItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        SerializationStrategy[] serializationStrategyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.assetName);
        output.encodeStringElement(serialDesc, 1, self.description);
        output.encodeStringElement(serialDesc, 2, self.id);
        output.encodeIntElement(serialDesc, 3, self.index);
        output.encodeStringElement(serialDesc, 4, self.name);
        output.encodeStringElement(serialDesc, 5, self.type);
        output.encodeStringElement(serialDesc, 6, self.altText);
        output.encodeBooleanElement(serialDesc, 7, self.seen);
        output.encodeNullableSerializableElement(serialDesc, 8, serializationStrategyArr[8], self.awardedAt);
    }
}
