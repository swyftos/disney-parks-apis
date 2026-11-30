package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import gw.MagicBandPlusImageModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/j;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/m;", "data", "", "Lgw/j;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/m;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusImageModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusImageModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/HawkeyeMagicBandPlusImageModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1573#2:47\n1604#2,4:48\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusImageModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/HawkeyeMagicBandPlusImageModelFactory\n*L\n22#1:47\n22#1:48,4\n*E\n"})
public final class j {
    public static final int $stable = 0;

    @Inject
    public j() {
    }

    @NotNull
    public final List<MagicBandPlusImageModel> a(@NotNull HawkeyeMbpImageModelFactoryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int size = data.a().size();
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listA = data.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        int i = 0;
        for (Object obj : listA) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) obj;
            int i3 = gu.j.hawkeye_mbp_placeholder;
            MAAssetType.MAImageAsset mAImageAssetD = hawkeyeMbpBaseInfoWithPhysicalDevice.c().d();
            if (mAImageAssetD instanceof MAAssetType.MAImageAsset) {
                MAAssetType.MAImageAsset mAImageAsset = mAImageAssetD;
                MAImageAssetType.MAImageUrl imageType = mAImageAsset.getImageType();
                if (imageType instanceof MAImageAssetType.MAImageUrl) {
                    mAImageAssetD = MAAssetType.MAImageAsset.copy$default(mAImageAsset, MAImageAssetType.MAImageUrl.copy$default(imageType, (String) null, Integer.valueOf(i3), (Float) null, (MADrawableSpec) null, 13, (Object) null), (MAImageCropStrategy) null, 2, (Object) null);
                }
            }
            if (mAImageAssetD == null) {
                mAImageAssetD = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(i3, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
            MAAssetType.MAImageAsset mAImageAsset2 = mAImageAssetD;
            String strF = hawkeyeMbpBaseInfoWithPhysicalDevice.c().f();
            String strG = hawkeyeMbpBaseInfoWithPhysicalDevice.c().g();
            Function5<String, Boolean, Boolean, Integer, Integer, String> function5B = data.b();
            bs.c cVarC = hawkeyeMbpBaseInfoWithPhysicalDevice.c().c();
            bs.c cVar = bs.c.ACTIVATED;
            arrayList.add(new MagicBandPlusImageModel(mAImageAsset2, strF, strG, function5B, cVarC != cVar, hawkeyeMbpBaseInfoWithPhysicalDevice.c().c() == cVar, i, size));
            i = i2;
        }
        return arrayList;
    }
}
