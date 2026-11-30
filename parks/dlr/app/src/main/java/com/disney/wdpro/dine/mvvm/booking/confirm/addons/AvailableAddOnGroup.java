package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.service.model.dining.AddOnGroup;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroup;", "", "addOnGroup", "Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "products", "", "", "Lcom/disney/wdpro/service/model/dining/AddOnProduct;", "<init>", "(Lcom/disney/wdpro/service/model/dining/AddOnGroup;Ljava/util/Map;)V", "getAddOnGroup", "()Lcom/disney/wdpro/service/model/dining/AddOnGroup;", "getProducts", "()Ljava/util/Map;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvailableAddOnGroup {

    @NotNull
    private final AddOnGroup addOnGroup;

    @NotNull
    private final Map<String, AddOnProduct> products;

    public AvailableAddOnGroup(@NotNull AddOnGroup addOnGroup, @NotNull Map<String, ? extends AddOnProduct> map) {
        Intrinsics.checkNotNullParameter(addOnGroup, "addOnGroup");
        Intrinsics.checkNotNullParameter(map, "products");
        this.addOnGroup = addOnGroup;
        this.products = map;
    }

    @NotNull
    public final AddOnGroup getAddOnGroup() {
        return this.addOnGroup;
    }

    @NotNull
    public final Map<String, AddOnProduct> getProducts() {
        return this.products;
    }
}
