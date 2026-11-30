package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ow.HawkeyeMagicBandPlusBatteryInformation;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/e;", "", "Ltq/b;", "Llr/b;", "contentRepository", "<init>", "(Ltq/b;)V", "Lct/d;", "batteryInfo", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Low/b;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lct/d;)Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Llr/a;", "Lwq/e;", "batteryLevelStates", "Ljava/util/Map;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 8;

    @Nullable
    private final Map<lr.a, wq.e> batteryLevelStates;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public e(@NotNull tq.b<lr.b> bVar) throws NoWhenBranchMatchedException {
        Map<lr.a, wq.e> mapO;
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            mapO = ((lr.b) content.getData()).o();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            mapO = null;
        }
        this.batteryLevelStates = mapO;
    }

    @NotNull
    public final Result<HawkeyeMagicBandPlusBatteryInformation> a(@NotNull ct.d batteryInfo) {
        lr.a aVar;
        wq.e eVar;
        Map<lr.a, wq.e> map;
        wq.e eVar2;
        Intrinsics.checkNotNullParameter(batteryInfo, "batteryInfo");
        if (batteryInfo.b() && (map = this.batteryLevelStates) != null && (eVar2 = map.get(lr.a.CHARGING)) != null) {
            return new Result.Success(new HawkeyeMagicBandPlusBatteryInformation(eVar2.c(), eVar2.d()));
        }
        int iA = batteryInfo.a();
        if (1 <= iA && iA < 25) {
            aVar = lr.a.CHARGE_SOON;
        } else if (25 <= iA && iA < 55) {
            aVar = lr.a.LOW;
        } else if (55 > iA || iA >= 75) {
            aVar = (75 > iA || iA >= 101) ? lr.a.UNKNOWN : lr.a.FULL;
        } else {
            aVar = lr.a.PARTIAL;
        }
        Map<lr.a, wq.e> map2 = this.batteryLevelStates;
        return (map2 == null || (eVar = map2.get(aVar)) == null) ? new Result.Failure(new IllegalStateException("There was an error with the content.")) : new Result.Success(new HawkeyeMagicBandPlusBatteryInformation(eVar.c(), eVar.d()));
    }
}
