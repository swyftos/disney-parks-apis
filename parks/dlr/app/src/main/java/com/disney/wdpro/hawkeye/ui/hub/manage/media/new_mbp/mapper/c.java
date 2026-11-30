package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJE\u0010\u0014\u001a\u0004\u0018\u00010\u00132\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e0\n2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/c;", "", "Ltq/b;", "", "Lnr/b;", "themeContentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ltq/b;Lcom/disney/wdpro/analytics/o;)V", "", "", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "detailsMap", "vid", "Lmt/b;", "physicalDevice", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "a", "(Ljava/util/Map;Ljava/lang/String;Lmt/b;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Ltq/b;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPDetailsResultToDetailsInfoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPDetailsResultToDetailsInfoMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeMBPDetailsResultToDetailsInfoMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1374#2:61\n1460#2,5:62\n295#2,2:67\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPDetailsResultToDetailsInfoMapper.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/HawkeyeMBPDetailsResultToDetailsInfoMapper\n*L\n36#1:61\n36#1:62,5\n38#1:67,2\n*E\n"})
public final class c {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final tq.b<List<nr.b>> themeContentRepository;

    @Inject
    public c(@NotNull tq.b<List<nr.b>> bVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "themeContentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.themeContentRepository = bVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo a(@NotNull Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>> detailsMap, @NotNull String vid, @Nullable mt.b physicalDevice) throws NoWhenBranchMatchedException {
        Object next;
        TextWithAccessibility textWithAccessibilityC;
        Intrinsics.checkNotNullParameter(detailsMap, "detailsMap");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Result.Success success = (Result) detailsMap.get(vid);
        String text = null;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                return null;
            }
            if (success == null) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) success.getData();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail hawkeyeUpdateDetail = new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail(bs.a.Companion.a(hawkeyeMagicBandPlusDetails.e(), physicalDevice != null ? physicalDevice.e() : null), hawkeyeMagicBandPlusDetails.e());
        List list = (List) ResultKt.getDataOrReportCrashAndNull(this.themeContentRepository.getContent(), this.crashHelper);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((nr.b) it.next()).c());
            }
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((nr.a) next).b(), hawkeyeMagicBandPlusDetails.c()));
            nr.a aVar = (nr.a) next;
            if (aVar != null && (textWithAccessibilityC = aVar.c()) != null) {
                text = textWithAccessibilityC.getText();
            }
        }
        String strD = hawkeyeMagicBandPlusDetails.d();
        if (text == null) {
            text = "";
        }
        return new HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo(strD, text, (HawkeyeProduct.HawkeyeProductAssociatedGuest) null, physicalDevice != null, hawkeyeUpdateDetail, hawkeyeMagicBandPlusDetails.b(), bs.b.LINKED, hawkeyeMagicBandPlusDetails.f(), 4, (DefaultConstructorMarker) null);
    }
}
