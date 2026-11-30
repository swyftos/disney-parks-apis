package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/j;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/n;", "data", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/n;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusImageModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusImageModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeMagicBandPlusImageModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1563#2:31\n1634#2,3:32\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusImageModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeMagicBandPlusImageModelFactory\n*L\n17#1:31\n17#1:32,3\n*E\n"})
public final class j {
    public static final int $stable = 0;

    @Inject
    public j() {
    }

    @NotNull
    public final List<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel> a(@NotNull HawkeyeMbpImageModelFactoryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listA = data.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice : listA) {
            arrayList.add(new com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a.MagicBandPlusImageModel(hawkeyeMbpBaseInfoWithPhysicalDevice.c().d(), hawkeyeMbpBaseInfoWithPhysicalDevice.c().f(), hawkeyeMbpBaseInfoWithPhysicalDevice.c().g(), data.b(), hawkeyeMbpBaseInfoWithPhysicalDevice.c().c() != bs.c.ACTIVATED, hawkeyeMbpBaseInfoWithPhysicalDevice.c().c() != bs.c.DEACTIVATED));
        }
        return arrayList;
    }
}
