package xv;

import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.hkdlar.HKDLARComponent;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlreservation.HKDLReservationComponent;
import com.disney.wdpro.hkdl.HKDLApplication;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public interface v0 extends cl0.b<dagger.android.support.d>, w00.d0, w0 {
    bl.b c();

    yk.b d();

    HKDLARComponent getHKDLARComponent();

    HKDLCommerceComponent getHKDLCommerceComponent();

    HKDLCoreComponent getHKDLCoreComponent();

    HKDLProfileComponent getHKDLProfileUiComponent();

    HKDLReservationComponent getHKDLReservationComponent();

    DpepCoreLocationRepository i();

    void l(HKDLApplication hKDLApplication);
}
