package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import gw.HawkeyeMagicBandPlusBatteryInformation;
import gw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import iw.HawkeyeAnalyticsRowData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/f;", "Ltq/b;", "Llr/b;", "contentRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "batteryMapper", "<init>", "(Ltq/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;)V", "Lgw/e;", "magicBandPlusDynamicContent", "Lgw/d$a;", "e", "(Lgw/e;Llr/b;)Lgw/d$a;", "Liw/b;", "d", "(Lgw/e;Llr/b;)Liw/b;", "i", "Lgw/d$c;", "g", "(Lgw/e;Llr/b;)Lgw/d$c;", "", "Llr/a;", "Lwq/e;", "batteryLevelMap", "Lgw/a;", "c", "(Lgw/e;Ljava/util/Map;)Lgw/a;", "Lgw/d$b;", "f", "(Lgw/e;Llr/b;)Lgw/d$b;", "configuration", "Lgw/d;", "a", "(Lgw/e;)Lgw/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "Llr/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewItemsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewItemsMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/HawkeyeMagicBandPlusDetailsViewItemsMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class h implements f {
    public static final int $stable = 8;

    @NotNull
    private final e batteryMapper;

    @Nullable
    private final lr.b magicBandPlusDynamicContent;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public h(@NotNull tq.b<lr.b> bVar, @NotNull e eVar) throws NoWhenBranchMatchedException {
        lr.b bVar2;
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(eVar, "batteryMapper");
        this.batteryMapper = eVar;
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            bVar2 = (lr.b) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar2 = null;
        }
        this.magicBandPlusDynamicContent = bVar2;
    }

    private final HawkeyeMagicBandPlusBatteryInformation c(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, Map<lr.a, wq.e> map) {
        wq.e eVar;
        ct.d dVarC;
        Result<HawkeyeMagicBandPlusBatteryInformation> resultA;
        if (hawkeyeMagicBandPlusDetailsViewUiConfiguration.getConnectionStatus() != HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED) {
            if (hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getPhysicalDevice() == null || (eVar = map.get(lr.a.NOT_CONNECTED)) == null) {
                return null;
            }
            return new HawkeyeMagicBandPlusBatteryInformation(eVar.c(), eVar.d());
        }
        ct.f physicalDeviceStatus = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getPhysicalDeviceStatus();
        if (physicalDeviceStatus == null || (dVarC = physicalDeviceStatus.c()) == null || (resultA = this.batteryMapper.a(dVarC)) == null) {
            return null;
        }
        return (HawkeyeMagicBandPlusBatteryInformation) ResultKt.getData(resultA);
    }

    private final iw.b d(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getDetailsInfo();
        ct.f physicalDeviceStatus = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getPhysicalDeviceStatus();
        return (detailsInfo == null || (physicalDeviceStatus != null ? physicalDeviceStatus.f() : null) == null) ? iw.b.a.INSTANCE : i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar);
    }

    private final gw.d.MagicBandPlusDetailsActive e(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        return new gw.d.MagicBandPlusDetailsActive(bVar.c(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().f()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getConnectionStatus() == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING ? bVar.h() : null, bVar.k() != null ? i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar) : iw.b.a.INSTANCE, i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), d(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsReportAsLostEnabled() ? i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar) : iw.b.a.INSTANCE, i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar));
    }

    private final gw.d.MagicBandPlusDetailsInactive f(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo();
        bs.c cVarC = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().c();
        return new gw.d.MagicBandPlusDetailsInactive(bVar.c(baseInfo.e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(baseInfo.f()), true, ((hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsActivationEnabled() && cVarC == bs.c.DEACTIVATED) || (hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsFoundEnabled() && cVarC == bs.c.LOST_STOLEN)) ? i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar) : iw.b.a.INSTANCE, iw.b.a.INSTANCE);
    }

    private final gw.d.MagicBandPlusDetailsRetrievalError g(final HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo();
        lr.b.c cVarY = bVar.y();
        return new gw.d.MagicBandPlusDetailsRetrievalError(bVar.c(baseInfo.e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(baseInfo.f()), cVarY.c(), new MABannerConfig(cVarY.a().getText(), cVarY.b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.g
            public final Object invoke(Object obj) {
                return h.h(hawkeyeMagicBandPlusDetailsViewUiConfiguration, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, MABannerAction mABannerAction) {
        Function0<Unit> function0B;
        Intrinsics.checkNotNullParameter(mABannerAction, "bannerAction");
        if ((mABannerAction instanceof MABannerAction.Retry) && (function0B = hawkeyeMagicBandPlusDetailsViewUiConfiguration.b()) != null) {
            function0B.invoke();
        }
        return Unit.INSTANCE;
    }

    private final iw.b i(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        return new iw.b.VisibleRow(bVar, new iw.b.VisibleRow.HawkeyeSelectedMagicBandPlus(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getConnectionStatus()), new HawkeyeAnalyticsRowData(new HawkeyeAnalyticsRowData.HawkeyeAnalyticsGuest(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getGuestSwid(), true, hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().getGuestCount(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().getCurrentGuestPosition()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().c()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getGuestSwid(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getOwnerName());
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f
    @Nullable
    public gw.d a(@NotNull HawkeyeMagicBandPlusDetailsViewUiConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (this.magicBandPlusDynamicContent == null) {
            return null;
        }
        bs.c cVarC = configuration.getMagicBandModel().getBaseInfo().c();
        if (configuration.getMagicBandModel().getDetailsInfo() == null) {
            return g(configuration, this.magicBandPlusDynamicContent);
        }
        return cVarC == bs.c.ACTIVATED ? e(configuration, this.magicBandPlusDynamicContent) : f(configuration, this.magicBandPlusDynamicContent);
    }
}
