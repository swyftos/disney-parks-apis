package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes;

import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase;", "", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "invoke", "", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataProduct;", "products", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPassesFilterProductsByDateUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPassesFilterProductsByDateUseCase.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n774#2:32\n865#2,2:33\n*S KotlinDebug\n*F\n+ 1 RecommenderPassesFilterProductsByDateUseCase.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/RecommenderPassesFilterProductsByDateUseCase\n*L\n23#1:32\n23#1:33,2\n*E\n"})
public final class RecommenderPassesFilterProductsByDateUseCase {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public RecommenderPassesFilterProductsByDateUseCase(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.dateTimeUtils = dateTimeUtils;
    }

    @NotNull
    public final List<RecommenderPlanDataContent.PlanDataProduct> invoke(@NotNull List<RecommenderPlanDataContent.PlanDataProduct> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        for (Object obj : products) {
            if (IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, ((RecommenderPlanDataContent.PlanDataProduct) obj).getEndDate(), (String) null, 2, (Object) null).compareTo(this.dateTimeUtils.serverTodayStart()) >= 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
