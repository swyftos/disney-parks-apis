package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"isPrimary", "", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusPurchaseReviewAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusPurchaseReviewAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/OrionGeniePlusPurchaseReviewAnalyticsHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1761#2,3:101\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusPurchaseReviewAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/OrionGeniePlusPurchaseReviewAnalyticsHelperKt\n*L\n99#1:101,3\n*E\n"})
public final class OrionGeniePlusPurchaseReviewAnalyticsHelperKt {
    public static final boolean isPrimary(@NotNull Set<OrionGuestModel> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Set<OrionGuestModel> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            if (((OrionGuestModel) it.next()).isAccountHolder()) {
                return true;
            }
        }
        return false;
    }
}
