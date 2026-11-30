package com.disney.wdpro.dine.mvvm.common.cta;

import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.support.views.h;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/cta/RestaurantDetailCTAProvider;", "Lcom/disney/wdpro/support/views/h;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "<init>", "(Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantDetailCTAProvider implements h {

    @NotNull
    private final DineConfiguration dineConfiguration;

    @Inject
    public RestaurantDetailCTAProvider(@NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.dineConfiguration = dineConfiguration;
    }

    @NotNull
    public List<j> getCTAs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FindOnMapCTA(null, 1, null));
        if (this.dineConfiguration.getIsWayFindingEnabled()) {
            arrayList.add(new GetDirectionsCTA());
        }
        arrayList.add(new ViewMenuCTA(null, 1, null));
        return arrayList;
    }
}
