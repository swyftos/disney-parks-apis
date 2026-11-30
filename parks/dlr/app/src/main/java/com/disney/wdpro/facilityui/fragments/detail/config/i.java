package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.MealPeriod;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import jo.AccessibilityInfoItem;
import jo.CuisineItem;
import jo.DescriptionItem;
import jo.DiningArrivalWindowItem;
import jo.DiningExperienceItem;
import jo.DiningPlansItem;
import jo.DiscountsItem;
import jo.ExpeditedAccessItem;
import jo.ForecastedWaitTimeItem;
import jo.ImageItem;
import jo.MealPeriodsItem;
import jo.NdreItem;
import jo.PriceRangeItem;
import jo.ReservationOfferingsItem;
import jo.ScheduleItem;
import jo.SpecialTicketsEventItem;
import jo.TipBoardItem;
import jo.TitleItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/config/i;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/c;", "Lgo/a;", "provider", "Lcom/disney/wdpro/facilityui/fragments/detail/config/e2;", "mobileOrderFinderConfig", "Lho/b;", "ctaProvider", "ctaProviderSecondRow", "<init>", "(Lgo/a;Lcom/disney/wdpro/facilityui/fragments/detail/config/e2;Lho/b;Lho/b;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "d", "()Lcom/disney/wdpro/facilityui/fragments/detail/config/i;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/e2;", "Lho/b;", "getCtaProvider", "()Lho/b;", "getCtaProviderSecondRow", "", "showMealPeriods", "Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends c {

    @NotNull
    private final ho.b ctaProvider;

    @NotNull
    private final ho.b ctaProviderSecondRow;

    @NotNull
    private final e2 mobileOrderFinderConfig;
    private boolean showMealPeriods;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(@NotNull go.a<?> aVar, @NotNull e2 e2Var, @NotNull ho.b bVar, @Named(ho.a.CTA_COMPOSITE_SECOND_ROW) @NotNull ho.b bVar2) {
        super(aVar, bVar, bVar2);
        Intrinsics.checkNotNullParameter(aVar, "provider");
        Intrinsics.checkNotNullParameter(e2Var, "mobileOrderFinderConfig");
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(bVar2, "ctaProviderSecondRow");
        this.mobileOrderFinderConfig = e2Var;
        this.ctaProvider = bVar;
        this.ctaProviderSecondRow = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    @Override // com.disney.wdpro.facilityui.fragments.detail.config.h
    @NotNull
    public List<com.disney.wdpro.commons.adapter.g> a(@NotNull com.disney.wdpro.facilityui.fragments.detail.q finderDetailModel) {
        Intrinsics.checkNotNullParameter(finderDetailModel, "finderDetailModel");
        ArrayList arrayList = new ArrayList();
        ro.x xVarN = finderDetailModel.n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        arrayList.add(new ImageItem(xVarN, false, 2, null));
        arrayList.add(new TitleItem(finderDetailModel));
        if (finderDetailModel.W()) {
            arrayList.add(new SpecialTicketsEventItem(finderDetailModel));
        }
        arrayList.add(new TipBoardItem(finderDetailModel));
        if (finderDetailModel.o() != null && !finderDetailModel.I().booleanValue()) {
            arrayList.add(new ForecastedWaitTimeItem(finderDetailModel));
        }
        if (finderDetailModel.f() != null) {
            arrayList.add(new ExpeditedAccessItem(finderDetailModel));
        }
        if (finderDetailModel.K() && this.mobileOrderFinderConfig.isMobileOrderArrivalTimeWindowsEnabled()) {
            arrayList.add(new DiningArrivalWindowItem(null, false, 0L, 7, null));
        }
        c(arrayList, finderDetailModel);
        if (finderDetailModel.T()) {
            arrayList.add(new NdreItem(finderDetailModel));
        }
        if (this.showMealPeriods) {
            List<MealPeriod> listR = finderDetailModel.r();
            Intrinsics.checkNotNullExpressionValue(listR, "getMealPeriodsForToday(...)");
            if (listR.isEmpty()) {
                if (finderDetailModel.V()) {
                    arrayList.add(new ScheduleItem(finderDetailModel));
                }
                if (finderDetailModel.D(ro.j.a.PRICE_RANGE)) {
                    arrayList.add(new PriceRangeItem(finderDetailModel));
                }
            } else {
                List<MealPeriod> listR2 = finderDetailModel.r();
                Intrinsics.checkNotNullExpressionValue(listR2, "getMealPeriodsForToday(...)");
                arrayList.add(new MealPeriodsItem(listR2));
            }
        } else {
            if (finderDetailModel.V()) {
                arrayList.add(new ScheduleItem(finderDetailModel));
            }
            if (finderDetailModel.D(ro.j.a.PRICE_RANGE)) {
                arrayList.add(new PriceRangeItem(finderDetailModel));
            }
        }
        List<FacilityDiscount> listK = finderDetailModel.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getFacilityDiscounts(...)");
        if (!listK.isEmpty()) {
            arrayList.add(new DiscountsItem(finderDetailModel));
        }
        if (finderDetailModel.D(ro.j.a.DINING_PLAN) && (!finderDetailModel.K() || this.mobileOrderFinderConfig.isMobileOrderDinePlanEnabled())) {
            arrayList.add(new DiningPlansItem(finderDetailModel));
        }
        List<FacilityFacet> listJ = finderDetailModel.j(ro.j.a.DINING_EXP);
        Intrinsics.checkNotNullExpressionValue(listJ, "getFacetsListForGroup(...)");
        if (!listJ.isEmpty()) {
            arrayList.add(new DiningExperienceItem(finderDetailModel));
        }
        if (finderDetailModel.D(ro.j.a.CUISINE)) {
            arrayList.add(new CuisineItem(finderDetailModel));
        }
        if (finderDetailModel.D(ro.j.a.RESERVATION_OFFERINGS)) {
            arrayList.add(new ReservationOfferingsItem(finderDetailModel));
        }
        if (finderDetailModel.R()) {
            arrayList.add(new AccessibilityInfoItem(finderDetailModel));
        }
        String description = finderDetailModel.n().getDescription();
        if (description != null && description.length() != 0) {
            ro.x xVarN2 = finderDetailModel.n();
            Intrinsics.checkNotNullExpressionValue(xVarN2, "getFinderItem(...)");
            arrayList.add(new DescriptionItem(xVarN2));
        }
        return arrayList;
    }

    @NotNull
    public final i d() {
        this.showMealPeriods = true;
        return this;
    }
}
