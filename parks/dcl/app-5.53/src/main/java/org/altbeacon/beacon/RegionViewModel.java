package org.altbeacon.beacon;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RegionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"Lorg/altbeacon/beacon/RegionViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "rangedBeacons", "Landroidx/lifecycle/MutableLiveData;", HttpUrl.FRAGMENT_ENCODE_SET, "Lorg/altbeacon/beacon/Beacon;", "getRangedBeacons", "()Landroidx/lifecycle/MutableLiveData;", "rangedBeacons$delegate", "Lkotlin/Lazy;", "regionState", HttpUrl.FRAGMENT_ENCODE_SET, "getRegionState", "regionState$delegate", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
public final class RegionViewModel extends ViewModel {

    /* JADX INFO: renamed from: regionState$delegate, reason: from kotlin metadata */
    private final Lazy regionState = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: org.altbeacon.beacon.RegionViewModel$regionState$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Integer> m719invoke() {
            return new MutableLiveData<>();
        }
    });

    /* JADX INFO: renamed from: rangedBeacons$delegate, reason: from kotlin metadata */
    private final Lazy rangedBeacons = LazyKt.lazy(new Function0<MutableLiveData<Collection<? extends Beacon>>>() { // from class: org.altbeacon.beacon.RegionViewModel$rangedBeacons$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Collection<Beacon>> m718invoke() {
            return new MutableLiveData<>();
        }
    });

    public final MutableLiveData<Collection<Beacon>> getRangedBeacons() {
        return (MutableLiveData) this.rangedBeacons.getValue();
    }

    public final MutableLiveData<Integer> getRegionState() {
        return (MutableLiveData) this.regionState.getValue();
    }
}
