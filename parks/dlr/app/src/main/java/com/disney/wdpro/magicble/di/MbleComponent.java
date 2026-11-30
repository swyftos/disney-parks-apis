package com.disney.wdpro.magicble.di;

import com.disney.wdpro.magicble.services.GeofenceUpdateScheduler;
import com.disney.wdpro.magicble.services.MbleStartAdvertScheduler;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/magicble/di/MbleComponent;", "", "inject", "", "service", "Lcom/disney/wdpro/magicble/services/GeofenceUpdateScheduler;", "Lcom/disney/wdpro/magicble/services/MbleStartAdvertScheduler;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleComponent {
    void inject(@NotNull GeofenceUpdateScheduler service);

    void inject(@NotNull MbleStartAdvertScheduler service);
}
