package com.disney.wdpro.dinecheckin.dine.adapter.da;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LocationServicesRecyclerModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationServicesAccessibilityDA implements com.disney.wdpro.commons.adapter.a<LocationServicesDA.ViewHolder, LocationServicesRecyclerModel> {
    public static final int $stable = 0;

    @Inject
    public LocationServicesAccessibilityDA() {
    }

    public void onBindViewHolderAccessibility(@NotNull LocationServicesDA.ViewHolder holder, @NotNull LocationServicesRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFocusOnAccessibility()) {
            item.setFocusOnAccessibility(false);
            View view = ((RecyclerView.g0) holder).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewExtKt.sendAccessibilityFocusDelayed$default(view, 0L, 1, null);
        }
    }
}
