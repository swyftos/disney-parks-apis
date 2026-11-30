package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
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
import ow.HawkeyeMagicBandPlusBatteryInformation;
import ow.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import qw.HawkeyeAnalyticsRowData;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/f;", "Ltq/b;", "Llr/b;", "contentRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/e;", "batteryMapper", "<init>", "(Ltq/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/e;)V", "Low/d;", "magicBandPlusDynamicContent", "Low/c$a;", "e", "(Low/d;Llr/b;)Low/c$a;", "Lqw/c;", "d", "(Low/d;Llr/b;)Lqw/c;", "i", "Low/c$c;", "g", "(Low/d;Llr/b;)Low/c$c;", "", "Llr/a;", "Lwq/e;", "batteryLevelMap", "Low/b;", "c", "(Low/d;Ljava/util/Map;)Low/b;", "Low/c$b;", "f", "(Low/d;Llr/b;)Low/c$b;", "configuration", "Low/c;", "a", "(Low/d;)Low/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/e;", "Llr/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewItemsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewItemsMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeMagicBandPlusDetailsViewItemsMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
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

    private final qw.c d(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getDetailsInfo();
        ct.f physicalDeviceStatus = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getPhysicalDeviceStatus();
        return (detailsInfo == null || (physicalDeviceStatus != null ? physicalDeviceStatus.f() : null) == null) ? qw.c.a.INSTANCE : i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar);
    }

    private final ow.c.MagicBandPlusDetailsActive e(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        return new ow.c.MagicBandPlusDetailsActive(bVar.c(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().f()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getConnectionStatus() == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING ? bVar.h() : null, i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), d(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsReportAsLostEnabled() ? i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar) : qw.c.a.INSTANCE);
    }

    private final ow.c.MagicBandPlusDetailsInactive f(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo();
        bs.c cVarC = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo().c();
        return new ow.c.MagicBandPlusDetailsInactive(bVar.c(baseInfo.e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(baseInfo.f()), true, ((hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsActivationEnabled() && cVarC == bs.c.DEACTIVATED) || (hawkeyeMagicBandPlusDetailsViewUiConfiguration.getIsFoundEnabled() && cVarC == bs.c.LOST_STOLEN)) ? i(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar) : qw.c.a.INSTANCE);
    }

    private final ow.c.MagicBandPlusDetailsRetrievalError g(final HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo baseInfo = hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel().getBaseInfo();
        lr.b.c cVarY = bVar.y();
        return new ow.c.MagicBandPlusDetailsRetrievalError(bVar.c(baseInfo.e()), c(hawkeyeMagicBandPlusDetailsViewUiConfiguration, bVar.o()), bVar.e(baseInfo.f()), cVarY.c(), new MABannerConfig(cVarY.a().getText(), cVarY.b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.g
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

    private final qw.c i(HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfiguration, lr.b bVar) {
        return new qw.c.VisibleRow(bVar, new qw.c.VisibleRow.HawkeyeSelectedMagicBandPlus(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getMagicBandModel(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getConnectionStatus()), new HawkeyeAnalyticsRowData(new HawkeyeAnalyticsRowData.HawkeyeAnalyticsGuest(hawkeyeMagicBandPlusDetailsViewUiConfiguration.getGuest().d().b(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getGuest().e(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().getGuestCount(), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().getCurrentGuestPosition()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getAnalyticsPassThrough().c()), hawkeyeMagicBandPlusDetailsViewUiConfiguration.getGuest());
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f
    @Nullable
    public ow.c a(@NotNull HawkeyeMagicBandPlusDetailsViewUiConfiguration configuration) {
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
