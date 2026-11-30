package com.disney.wdpro.hawkeye.domain.media.mbp.usecase;

import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "vid", StringUtils.EMPTY, "Lmt/b;", "devices", "a", "(Ljava/lang/String;Ljava/util/List;)Lmt/b;", "Companion", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeFindDeviceForVidUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFindDeviceForVidUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeFindDeviceForVidUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n295#2,2:21\n*S KotlinDebug\n*F\n+ 1 HawkeyeFindDeviceForVidUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/usecase/HawkeyeFindDeviceForVidUseCase\n*L\n9#1:21,2\n*E\n"})
public final class a {
    private static final int LENGTH_OF_VID_IN_DEVICE_NAME = 4;

    @Inject
    public a() {
    }

    @Nullable
    public final HawkeyeDevice a(@NotNull String vid, @NotNull List<HawkeyeDevice> devices) {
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
