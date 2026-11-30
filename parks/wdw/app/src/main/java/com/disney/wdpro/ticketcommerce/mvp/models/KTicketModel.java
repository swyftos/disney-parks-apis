package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KTicketModel;", "", "contentMissing", "", "productsCardList", "", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductCard;", "<init>", "(ZLjava/util/Map;)V", "getContentMissing", "()Z", "getProductsCardList", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class KTicketModel {
    private final boolean contentMissing;

    @NotNull
    private final Map<String, KProductCard> productsCardList;

    public KTicketModel(boolean z, @NotNull Map<String, KProductCard> map) {
        Intrinsics.checkNotNullParameter(map, "productsCardList");
        this.contentMissing = z;
        this.productsCardList = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KTicketModel copy$default(KTicketModel kTicketModel, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = kTicketModel.contentMissing;
        }
        if ((i & 2) != 0) {
            map = kTicketModel.productsCardList;
        }
        return kTicketModel.copy(z, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getContentMissing() {
        return this.contentMissing;
    }

    @NotNull
    public final Map<String, KProductCard> component2() {
        return this.productsCardList;
    }

    @NotNull
    public final KTicketModel copy(boolean contentMissing, @NotNull Map<String, KProductCard> productsCardList) {
        Intrinsics.checkNotNullParameter(productsCardList, "productsCardList");
        return new KTicketModel(contentMissing, productsCardList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KTicketModel)) {
            return false;
        }
        KTicketModel kTicketModel = (KTicketModel) other;
        return this.contentMissing == kTicketModel.contentMissing && Intrinsics.areEqual(this.productsCardList, kTicketModel.productsCardList);
    }

    public final boolean getContentMissing() {
        return this.contentMissing;
    }

    @NotNull
    public final Map<String, KProductCard> getProductsCardList() {
        return this.productsCardList;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.contentMissing) * 31) + this.productsCardList.hashCode();
    }

    @NotNull
    public String toString() {
        return "KTicketModel(contentMissing=" + this.contentMissing + ", productsCardList=" + this.productsCardList + ")";
    }
}
