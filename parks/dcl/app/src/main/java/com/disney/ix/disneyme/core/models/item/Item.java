package com.disney.ix.disneyme.core.models.item;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: Item.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/Item;", "", "assetName", "", "description", "id", "index", "", "name", "type", "altText", "seen", "", "awardedAt", "Lkotlinx/datetime/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/datetime/LocalDateTime;)V", "getAssetName", "()Ljava/lang/String;", "getDescription", "getId", "getIndex", "()I", "getName", "getType", "getAltText", "getSeen", "()Z", "getAwardedAt", "()Lkotlinx/datetime/LocalDateTime;", "Companion", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Item {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String altText;
    private final String assetName;
    private final LocalDateTime awardedAt;
    private final String description;
    private final String id;
    private final int index;
    private final String name;
    private final boolean seen;
    private final String type;

    public Item(String assetName, String description, String id, int i, String name, String type, String altText, boolean z, LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(altText, "altText");
        this.assetName = assetName;
        this.description = description;
        this.id = id;
        this.index = i;
        this.name = name;
        this.type = type;
        this.altText = altText;
        this.seen = z;
        this.awardedAt = localDateTime;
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

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final boolean getSeen() {
        return this.seen;
    }

    public final LocalDateTime getAwardedAt() {
        return this.awardedAt;
    }

    /* JADX INFO: compiled from: Item.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/Item$Companion;", "", "<init>", "()V", "createFrom", "Lcom/disney/ix/disneyme/core/models/item/Item;", "manifestItem", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "inventoryItem", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Item createFrom(AvatarManifestItem manifestItem, InventoryItem inventoryItem) {
            String id;
            Intrinsics.checkNotNullParameter(manifestItem, "manifestItem");
            String assetName = manifestItem.getAssetName();
            String description = manifestItem.getDescription();
            if (inventoryItem == null || (id = inventoryItem.getId()) == null) {
                id = manifestItem.getId();
            }
            return new Item(assetName, description, id, manifestItem.getIndex(), manifestItem.getName(), manifestItem.getType(), manifestItem.getAltText(), inventoryItem != null ? inventoryItem.getSeen() : true, inventoryItem != null ? inventoryItem.getLocalDateTime() : null);
        }
    }
}
