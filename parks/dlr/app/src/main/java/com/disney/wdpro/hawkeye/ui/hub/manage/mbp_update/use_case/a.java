package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JG\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018JP\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0010j\b\u0012\u0004\u0012\u00020\u000e`\u0012H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/a;", "", "Lfw/a;", "softwareUpdateScreenConfigFactory", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "linkingFlowPassThroughInformation", "<init>", "(Lfw/a;Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", hy.c.GUEST_ID, "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "softwareUpdateInformation", "Lct/f;", "deviceStatus", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lct/f;)Lcom/disney/wdpro/ma/support/core/result/Result;", "updateInformation", "", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lct/f;)Z", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "mbpDetailsResult", "deviceStatusResult", "b", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;Lcom/disney/wdpro/ma/support/core/result/Result;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lfw/a;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final HawkeyeLinkingFlowPassThroughInformation linkingFlowPassThroughInformation;

    @NotNull
    private final fw.a softwareUpdateScreenConfigFactory;

    @Inject
    public a(@NotNull fw.a aVar, @NotNull HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation) {
        Intrinsics.checkNotNullParameter(aVar, "softwareUpdateScreenConfigFactory");
        Intrinsics.checkNotNullParameter(hawkeyeLinkingFlowPassThroughInformation, "linkingFlowPassThroughInformation");
        this.softwareUpdateScreenConfigFactory = aVar;
        this.linkingFlowPassThroughInformation = hawkeyeLinkingFlowPassThroughInformation;
    }

    private final Result<g> a(HawkeyeVid vid, String guestId, HawkeyeLinkingFlowPassThroughInformation linkingFlowPassThroughInformation, HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo softwareUpdateInformation, ct.f deviceStatus) {
        if (!c(softwareUpdateInformation, deviceStatus)) {
            return new Result.Success(g.a.INSTANCE);
        }
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfigA = this.softwareUpdateScreenConfigFactory.a(vid, guestId, softwareUpdateInformation, deviceStatus, linkingFlowPassThroughInformation);
        return hawkeyeOtaUpdateScreenConfigA == null ? new Result.Failure(new mu.a("Software Update Screen Config was null")) : new Result.Success(new g.SoftwareUpdateNeeded(hawkeyeOtaUpdateScreenConfigA));
    }

    private final boolean c(HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo updateInformation, ct.f deviceStatus) {
        return (Intrinsics.areEqual(updateInformation.a().f(), deviceStatus.f().b()) && Intrinsics.areEqual(updateInformation.b().b(), deviceStatus.f().c())) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<g> b(@NotNull HawkeyeVid vid, @NotNull String guestId, @NotNull HawkeyeMagicBandPlusDetails mbpDetailsResult, @NotNull Result<ct.f> deviceStatusResult) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(guestId, hy.c.GUEST_ID);
        Intrinsics.checkNotNullParameter(mbpDetailsResult, "mbpDetailsResult");
        Intrinsics.checkNotNullParameter(deviceStatusResult, "deviceStatusResult");
        if (deviceStatusResult instanceof Result.Success) {
            return a(vid, guestId, this.linkingFlowPassThroughInformation, mbpDetailsResult.e(), (ct.f) ((Result.Success) deviceStatusResult).getData());
        }
        if (deviceStatusResult instanceof Result.Failure) {
            return deviceStatusResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
