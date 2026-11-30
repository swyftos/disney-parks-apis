package nw;

import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMbpAssetUpdateConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeUpdateType;
import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import ct.f;
import hy.c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Lnw/a;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/a;", "assetMapToAssetDataMapper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/a;)V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "firmwareData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateConfig;", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateConfig;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAssetUpdateConfig;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMbpAssetUpdateConfig;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", c.GUEST_ID, "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "softwareInfo", "Lct/f;", "mbpDeviceStatus", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "linkingFlowPassThroughInformation", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lct/f;Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a assetMapToAssetDataMapper;

    @Inject
    public a(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "assetMapToAssetDataMapper");
        this.assetMapToAssetDataMapper = aVar;
    }

    public static /* synthetic */ HawkeyeOtaUpdateScreenConfig b(a aVar, HawkeyeVid hawkeyeVid, String str, HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo, f fVar, HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation, int i, Object obj) {
        if ((i & 16) != 0) {
            hawkeyeLinkingFlowPassThroughInformation = null;
        }
        return aVar.a(hawkeyeVid, str, hawkeyeMbpSoftwareInfo, fVar, hawkeyeLinkingFlowPassThroughInformation);
    }

    private final HawkeyeMbpAssetUpdateConfig c(HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData assetData) {
        return new HawkeyeMbpAssetUpdateConfig(assetData.f(), this.assetMapToAssetDataMapper.a(assetData.d()), assetData.e());
    }

    private final HawkeyeFirmwareUpdateConfig d(HawkeyeMagicBandPlusDetails.HawkeyeMbpFirmwareData firmwareData) {
        return new HawkeyeFirmwareUpdateConfig(firmwareData.b(), firmwareData.a());
    }

    @Nullable
    public final HawkeyeOtaUpdateScreenConfig a(@NotNull HawkeyeVid vid, @NotNull String guestId, @NotNull HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo softwareInfo, @NotNull f mbpDeviceStatus, @Nullable HawkeyeLinkingFlowPassThroughInformation linkingFlowPassThroughInformation) {
        HawkeyeUpdateType firmwareUpdate;
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(softwareInfo, "softwareInfo");
        Intrinsics.checkNotNullParameter(mbpDeviceStatus, "mbpDeviceStatus");
        boolean zAreEqual = Intrinsics.areEqual(softwareInfo.a().f(), mbpDeviceStatus.f().b());
        boolean zAreEqual2 = Intrinsics.areEqual(softwareInfo.b().b(), mbpDeviceStatus.f().c());
        if (!zAreEqual && !zAreEqual2) {
            firmwareUpdate = new HawkeyeUpdateType.AssetAndFirmwareUpdate(d(softwareInfo.b()), c(softwareInfo.a()));
        } else if (!zAreEqual) {
            firmwareUpdate = new HawkeyeUpdateType.AssetUpdate(c(softwareInfo.a()));
        } else {
            if (zAreEqual2) {
                return null;
            }
            firmwareUpdate = new HawkeyeUpdateType.FirmwareUpdate(d(softwareInfo.b()));
        }
        return linkingFlowPassThroughInformation != null ? new HawkeyeOtaUpdateScreenConfig.PairingFlowType(vid, guestId, firmwareUpdate, linkingFlowPassThroughInformation) : new HawkeyeOtaUpdateScreenConfig.ManageFlowType(vid, guestId, firmwareUpdate);
    }
}
