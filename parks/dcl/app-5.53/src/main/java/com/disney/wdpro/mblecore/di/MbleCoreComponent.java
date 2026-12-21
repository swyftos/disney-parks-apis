package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.services.MbleAdvertiserService;
import com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleCoreComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Subcomponent
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/di/MbleCoreComponent;", "", "inject", "", "service", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService;", "Lcom/disney/wdpro/mblecore/services/MbleAdvertisingScheduler;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleCoreComponent {
    void inject(MbleAdvertiserService service);

    void inject(MbleAdvertisingScheduler service);
}
