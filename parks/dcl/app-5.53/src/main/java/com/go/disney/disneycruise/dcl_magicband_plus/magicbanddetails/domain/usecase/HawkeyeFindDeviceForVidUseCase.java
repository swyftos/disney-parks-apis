package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeFindDeviceForVidUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "vid", "", "devices", "", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeFindDeviceForVidUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFindDeviceForVidUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n295#2,2:21\n*S KotlinDebug\n*F\n+ 1 HawkeyeFindDeviceForVidUseCase.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeFindDeviceForVidUseCase\n*L\n9#1:21,2\n*E\n"})
public final class HawkeyeFindDeviceForVidUseCase {
    @Inject
    public HawkeyeFindDeviceForVidUseCase() {
    }

    public final HawkeyeDevice invoke(String vid, List<HawkeyeDevice> devices) {
        Object obj;
        Object next;
        String deviceName;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(devices, "devices");
        Iterator<T> it = devices.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                deviceName = ((HawkeyeDevice) next).getHardwareInfo().getDeviceName();
            }
            return (HawkeyeDevice) obj;
        } while (!Intrinsics.areEqual(deviceName != null ? StringsKt.takeLast(deviceName, 4) : null, StringsKt.takeLast(vid, 4)));
        obj = next;
        return (HawkeyeDevice) obj;
    }
}
