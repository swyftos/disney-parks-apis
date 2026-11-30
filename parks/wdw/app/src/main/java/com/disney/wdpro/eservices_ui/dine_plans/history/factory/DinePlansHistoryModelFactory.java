package com.disney.wdpro.eservices_ui.dine_plans.history.factory;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Coupon;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansHistoryDetails;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.DinePlansHistoryAdapter;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRedeemedViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DineHistoryRefundedViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view.DinePlansHistorySection;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import com.google.common.collect.a3;
import com.google.common.collect.h3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 D2\u00020\u0001:\u0001DB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010!\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b%\u0010&J=\u0010+\u001a\u00020*2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010,JS\u0010.\u001a\u00020-2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\u0006\u0010\u001c\u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/JI\u00104\u001a\u00020$2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\u0006\u00101\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u00010$2\b\u00103\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b4\u00105J5\u00106\u001a\u00020$2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\u0006\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b6\u00107JC\u0010:\u001a\u000608j\u0002`92\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\u0006\u00101\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010=J#\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryModelFactory;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryFactory;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "historyDetails", "Lcom/google/common/collect/a3;", "Ljava/util/Date;", "getTransactionsGroupedByDate", "(Ljava/util/List;)Lcom/google/common/collect/a3;", "", "sectionIndex", "transactionsGroupedByDate", "transactionDate", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "currentSection", "", "addHistoryDetail", "(ILcom/google/common/collect/a3;Ljava/util/Date;Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;)V", "Ljava/util/SortedSet;", "historySet", "getTotalItemsInSection", "(Ljava/util/SortedSet;)I", "historyDetail", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "redeemedCoupons", "refundedCoupons", "populateCouponsArrays", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;Ljava/util/List;Ljava/util/List;)V", "date", "", "getTransactionFormattedDate", "(Ljava/util/Date;)Ljava/lang/String;", "indexInSection", "totalItemsInSection", "transactionTime", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;", "getDineHistoryRefundedViewModel", "(Ljava/util/List;IIILjava/lang/String;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRefundedViewModel;", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;", "getDineHistoryRedeemedViewModel", "(Ljava/util/SortedSet;Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;Ljava/util/List;IIILjava/lang/String;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryRedeemedViewModel;", "coupons", "time", "location", "redeemedBy", "getRedeemedContentDescription", "(IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getRefundedContentDescription", "(IILjava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getBaseContentDescription", "(IILjava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;", "getTransactionContentDescription", "(II)Ljava/lang/String;", "getSectionViewModels", "(Ljava/util/List;)Ljava/util/List;", "getLastUpdatedDate", "()Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlansHistoryModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansHistoryModelFactory.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1869#2,2:253\n1869#2,2:255\n*S KotlinDebug\n*F\n+ 1 DinePlansHistoryModelFactory.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/factory/DinePlansHistoryModelFactory\n*L\n57#1:253,2\n229#1:255,2\n*E\n"})
public final class DinePlansHistoryModelFactory implements DinePlansHistoryFactory {

    @NotNull
    private static final String COUPON_REFUNDED_TYPE = "refunded";

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public DinePlansHistoryModelFactory(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.context = context;
        this.dateTimeUtils = dateTimeUtils;
    }

    private final void addHistoryDetail(int sectionIndex, a3<Date, DinePlansHistoryDetails> transactionsGroupedByDate, Date transactionDate, DinePlansHistorySection currentSection) {
        DinePlansHistoryModelFactory dinePlansHistoryModelFactory;
        int i;
        SortedSet<DinePlansHistoryDetails> sortedSet = transactionsGroupedByDate.get(transactionDate);
        Intrinsics.checkNotNull(sortedSet);
        int totalItemsInSection = getTotalItemsInSection(sortedSet);
        int i2 = 0;
        for (DinePlansHistoryDetails dinePlansHistoryDetails : sortedSet) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Intrinsics.checkNotNull(dinePlansHistoryDetails);
            this.populateCouponsArrays(dinePlansHistoryDetails, arrayList, arrayList2);
            boolean z = (arrayList2.isEmpty() || arrayList.isEmpty()) ? false : true;
            String transactionFormattedDate = this.getTransactionFormattedDate(dinePlansHistoryDetails.getPostingDate());
            if (arrayList.isEmpty()) {
                dinePlansHistoryModelFactory = this;
                i = sectionIndex;
            } else {
                dinePlansHistoryModelFactory = this;
                i = sectionIndex;
                currentSection.addHistoryDetail(dinePlansHistoryModelFactory.getDineHistoryRedeemedViewModel(sortedSet, dinePlansHistoryDetails, arrayList, i2, totalItemsInSection, i, transactionFormattedDate));
            }
            if (z) {
                i2++;
            }
            if (!arrayList2.isEmpty()) {
                currentSection.addHistoryDetail(dinePlansHistoryModelFactory.getDineHistoryRefundedViewModel(arrayList2, i2, totalItemsInSection, i, transactionFormattedDate));
            }
            i2++;
            this = dinePlansHistoryModelFactory;
            sectionIndex = i;
        }
    }

    private final StringBuilder getBaseContentDescription(int indexInSection, int totalItemsInSection, List<? extends Coupon> coupons, String time, String location) {
        StringBuilder sb = new StringBuilder();
        sb.append(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.dine_plans_transaction_accessibility), new Object[]{Integer.valueOf(indexInSection + 1), Integer.valueOf(totalItemsInSection)}));
        sb.append(", ");
        sb.append(location);
        sb.append(", ");
        for (Coupon coupon : coupons) {
            sb.append(coupon.getCount());
            sb.append(" ");
            sb.append(coupon.getCouponDescription());
            sb.append(", ");
        }
        sb.append(time);
        return sb;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0037  */
    private final DineHistoryRedeemedViewModel getDineHistoryRedeemedViewModel(SortedSet<DinePlansHistoryDetails> historySet, DinePlansHistoryDetails historyDetail, List<? extends Coupon> redeemedCoupons, int indexInSection, int totalItemsInSection, int sectionIndex, String transactionTime) {
        String strAsEServicesGlueText;
        String str;
        if (historyDetail.getChargedBy().d()) {
            Object objC = historyDetail.getChargedBy().c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            if (((CharSequence) objC).length() > 0) {
                str = (String) historyDetail.getChargedBy().c();
                strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dine_plans_redeemed_by));
            } else {
                strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dine_plans_redeemed));
                str = null;
            }
        } else {
            strAsEServicesGlueText = GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dine_plans_redeemed));
            str = null;
        }
        String str2 = str;
        return new DineHistoryRedeemedViewModel(redeemedCoupons, transactionTime, str2, strAsEServicesGlueText, historyDetail.getLocation(), getRedeemedContentDescription(indexInSection, totalItemsInSection, redeemedCoupons, transactionTime, historyDetail.getLocation(), str2), getTransactionContentDescription(sectionIndex, indexInSection), historySet.headSet(historyDetail).size(), totalItemsInSection);
    }

    private final DineHistoryRefundedViewModel getDineHistoryRefundedViewModel(List<? extends Coupon> refundedCoupons, int indexInSection, int totalItemsInSection, int sectionIndex, String transactionTime) {
        return new DineHistoryRefundedViewModel(refundedCoupons, transactionTime, getRefundedContentDescription(indexInSection, totalItemsInSection, refundedCoupons, transactionTime), getTransactionContentDescription(sectionIndex, indexInSection), indexInSection, totalItemsInSection);
    }

    private final String getRedeemedContentDescription(int indexInSection, int totalItemsInSection, List<? extends Coupon> coupons, String time, String location, String redeemedBy) {
        StringBuilder baseContentDescription = getBaseContentDescription(indexInSection, totalItemsInSection, coupons, time, location);
        if (!TextUtils.isEmpty(redeemedBy)) {
            baseContentDescription.append(", ");
            baseContentDescription.append(GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dine_plans_redeemed_by)));
            baseContentDescription.append(" ");
            baseContentDescription.append(redeemedBy);
        }
        String string = baseContentDescription.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String getRefundedContentDescription(int indexInSection, int totalItemsInSection, List<? extends Coupon> coupons, String time) {
        String string = getBaseContentDescription(indexInSection, totalItemsInSection, coupons, time, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dine_plans_adjustment))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final int getTotalItemsInSection(SortedSet<DinePlansHistoryDetails> historySet) {
        Iterator<DinePlansHistoryDetails> it = historySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            List<Coupon> coupons = it.next().getCoupons();
            if (coupons == null) {
                coupons = CollectionsKt.emptyList();
            }
            Iterator<Coupon> it2 = coupons.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it2.hasNext()) {
                if (StringsKt.equals(COUPON_REFUNDED_TYPE, it2.next().getTransactionType(), true)) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            if (z && z2) {
                i++;
            }
            i++;
        }
        return i;
    }

    private final String getTransactionContentDescription(int sectionIndex, int indexInSection) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.transaction_content_accessibility), new Object[]{Integer.valueOf(sectionIndex), Integer.valueOf(indexInSection)});
    }

    private final String getTransactionFormattedDate(Date date) {
        return date != null ? this.dateTimeUtils.getTransactionFormattedDate(date) : "";
    }

    private final a3<Date, DinePlansHistoryDetails> getTransactionsGroupedByDate(List<? extends DinePlansHistoryDetails> historyDetails) {
        h3 h3VarU = h3.U(Collections.reverseOrder(), Collections.reverseOrder());
        Intrinsics.checkNotNullExpressionValue(h3VarU, "create(...)");
        for (DinePlansHistoryDetails dinePlansHistoryDetails : historyDetails) {
            h3VarU.put(this.dateTimeUtils.getDateWithZeroHours(dinePlansHistoryDetails.getPostingDate()), dinePlansHistoryDetails);
        }
        return h3VarU;
    }

    private final void populateCouponsArrays(DinePlansHistoryDetails historyDetail, List<Coupon> redeemedCoupons, List<Coupon> refundedCoupons) {
        List<Coupon> listEmptyList;
        List<Coupon> coupons = historyDetail.getCoupons();
        if (coupons == null || (listEmptyList = CollectionsKt.sorted(coupons)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        for (Coupon coupon : listEmptyList) {
            if (StringsKt.equals(COUPON_REFUNDED_TYPE, coupon.getTransactionType(), true)) {
                refundedCoupons.add(coupon);
            } else {
                redeemedCoupons.add(coupon);
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory
    @NotNull
    public String getLastUpdatedDate() {
        return this.dateTimeUtils.getLastUpdatedDate();
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.history.factory.DinePlansHistoryFactory
    @NotNull
    public List<DinePlansHistorySection> getSectionViewModels(@NotNull List<? extends DinePlansHistoryDetails> historyDetails) {
        Intrinsics.checkNotNullParameter(historyDetails, "historyDetails");
        ArrayList arrayList = new ArrayList();
        a3<Date, DinePlansHistoryDetails> transactionsGroupedByDate = getTransactionsGroupedByDate(historyDetails);
        int i = DinePlansHistoryAdapter.DATE_VIEW_TYPE;
        int i2 = 0;
        for (Date date : transactionsGroupedByDate.keySet()) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            Intrinsics.checkNotNull(date);
            DinePlansHistorySection dinePlansHistorySection = new DinePlansHistorySection(this.context, i, dateTimeUtils.getHeaderFormattedDate(date), i2);
            addHistoryDetail(i2, transactionsGroupedByDate, date, dinePlansHistorySection);
            arrayList.add(dinePlansHistorySection);
            i++;
            i2++;
        }
        return arrayList;
    }
}
