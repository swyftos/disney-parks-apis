package com.disney.wdpro.transportation.car_finder_ui.data.couchbase;

import com.disney.wdpro.transportation.car_finder_ui.data.model.ConfigurationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;", "", "getConfiguration", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface ConfigurationRepository {
    @Nullable
    Object getConfiguration(@NotNull Continuation<? super ConfigurationModel> continuation);
}
