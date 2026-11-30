package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KProduct;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductCard;", "", "productCardTitle", "", "productCardDescription", "productCard1ParkPerDayDescription", "adultProductList", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProduct;", "childProductList", CouchbaseResourceConstants.IMAGE_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getProductCardTitle", "()Ljava/lang/String;", "getProductCardDescription", "getProductCard1ParkPerDayDescription", "getAdultProductList", "()Ljava/util/List;", "getChildProductList", "getImageUrl", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KProductCard {

    @NotNull
    private final List<KProduct> adultProductList;

    @NotNull
    private final List<KProduct> childProductList;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final String productCard1ParkPerDayDescription;

    @Nullable
    private final String productCardDescription;

    @Nullable
    private final String productCardTitle;

    public KProductCard(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<KProduct> list, @NotNull List<KProduct> list2, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(list, "adultProductList");
        Intrinsics.checkNotNullParameter(list2, "childProductList");
        this.productCardTitle = str;
        this.productCardDescription = str2;
        this.productCard1ParkPerDayDescription = str3;
        this.adultProductList = list;
        this.childProductList = list2;
        this.imageUrl = str4;
    }

    @NotNull
    public final List<KProduct> getAdultProductList() {
        return this.adultProductList;
    }

    @NotNull
    public final List<KProduct> getChildProductList() {
        return this.childProductList;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getProductCard1ParkPerDayDescription() {
        return this.productCard1ParkPerDayDescription;
    }

    @Nullable
    public final String getProductCardDescription() {
        return this.productCardDescription;
    }

    @Nullable
    public final String getProductCardTitle() {
        return this.productCardTitle;
    }
}
