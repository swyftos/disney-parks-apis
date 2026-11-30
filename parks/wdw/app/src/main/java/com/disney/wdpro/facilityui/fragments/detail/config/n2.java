package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.Schedule;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.AccessibilityInfoItem;
import yo.AgeItem;
import yo.DescriptionItem;
import yo.DiscountsItem;
import yo.ExperienceTypeItem;
import yo.ImageItem;
import yo.NdreItem;
import yo.PricesItem;
import yo.SpecialTicketsEventItem;
import yo.TitleItem;
import yo.TourTimesItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/config/n2;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/b;", "Lvo/a;", "provider", "Lwo/b;", "ctaProvider", "ctaProviderSecondRow", "<init>", "(Lvo/a;Lwo/b;Lwo/b;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "Lwo/b;", "getCtaProvider", "()Lwo/b;", "getCtaProviderSecondRow", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n2 extends b {

    @NotNull
    private final wo.b ctaProvider;

    @NotNull
    private final wo.b ctaProviderSecondRow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public n2(@Nullable vo.a<?> aVar, @NotNull wo.b bVar, @Named(wo.a.CTA_COMPOSITE_SECOND_ROW) @NotNull wo.b bVar2) {
        super(aVar, bVar, bVar2);
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(bVar2, "ctaProviderSecondRow");
        this.ctaProvider = bVar;
        this.ctaProviderSecondRow = bVar2;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.g
    @NotNull
    public List<com.disney.wdpro.commons.adapter.g> a(@NotNull com.disney.wdpro.facilityui.fragments.detail.q finderDetailModel) {
        Intrinsics.checkNotNullParameter(finderDetailModel, "finderDetailModel");
        ArrayList arrayList = new ArrayList();
        gp.x xVarN = finderDetailModel.n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        arrayList.add(new ImageItem(xVarN, false, 2, null));
        arrayList.add(new TitleItem(finderDetailModel));
        if (finderDetailModel.W()) {
            arrayList.add(new SpecialTicketsEventItem(finderDetailModel));
        }
        c(arrayList, finderDetailModel);
        if (finderDetailModel.T()) {
            arrayList.add(new NdreItem(finderDetailModel));
        }
        List<Schedule> listV = finderDetailModel.v(Schedule.ScheduleType.OPERATING);
        Intrinsics.checkNotNullExpressionValue(listV, "getScheduleTypeForToday(...)");
        if (!listV.isEmpty()) {
            arrayList.add(new TourTimesItem(finderDetailModel));
        }
        List<FacilityPrice> listU = finderDetailModel.u();
        if (listU != null && !listU.isEmpty()) {
            arrayList.add(new PricesItem(finderDetailModel));
        }
        List<FacilityDiscount> listK = finderDetailModel.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getFacilityDiscounts(...)");
        if (!listK.isEmpty()) {
            arrayList.add(new DiscountsItem(finderDetailModel));
        }
        if (finderDetailModel.D(gp.j.a.AGE)) {
            arrayList.add(new AgeItem(finderDetailModel));
        }
        if (finderDetailModel.D(gp.j.a.EXPERIENCE_TYPE)) {
            arrayList.add(new ExperienceTypeItem(finderDetailModel));
        }
        if (finderDetailModel.R()) {
            arrayList.add(new AccessibilityInfoItem(finderDetailModel));
        }
        String description = finderDetailModel.n().getDescription();
        if (description != null && description.length() != 0) {
            gp.x xVarN2 = finderDetailModel.n();
            Intrinsics.checkNotNullExpressionValue(xVarN2, "getFinderItem(...)");
            arrayList.add(new DescriptionItem(xVarN2));
        }
        return arrayList;
    }
}
