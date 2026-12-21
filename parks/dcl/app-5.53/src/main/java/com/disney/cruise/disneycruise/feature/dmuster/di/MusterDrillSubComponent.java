package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreFragment;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusterDrillSubComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Subcomponent(modules = {MusterDrillModule.class})
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/di/MusterDrillSubComponent;", "", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment;", "musterLandingFragment", "", "inject", "(Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment;", "musterLearnMoreFragment", "(Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreFragment;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment;", "musterMapFragment", "(Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MusterDrillSubComponent {
    void inject(MusterLandingFragment musterLandingFragment);

    void inject(MusterLearnMoreFragment musterLearnMoreFragment);

    void inject(MusterMapFragment musterMapFragment);
}
