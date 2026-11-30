package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMbpAsset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/a;", "", "<init>", "()V", "", "", "", "map", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAsset;", "a", "(Ljava/util/Map;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssetMapToAssetDataList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetMapToAssetDataList.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeAssetMapToAssetDataList\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,17:1\n126#2:18\n153#2,3:19\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetMapToAssetDataList.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeAssetMapToAssetDataList\n*L\n9#1:18\n9#1:19,3\n*E\n"})
public final class a {
    public static final int $stable = 0;

    @Inject
    public a() {
    }

    @NotNull
    public final List<HawkeyeMbpAsset> a(@NotNull Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            arrayList.add(new HawkeyeMbpAsset(String.valueOf(entry.getKey().intValue()), entry.getValue()));
        }
        return arrayList;
    }
}
