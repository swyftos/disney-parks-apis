package com.disney.wdpro.facilityui.fragments.detail.config;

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
import yo.EntertainmentDurationItem;
import yo.EntertainmentTypeItem;
import yo.ExpeditedAccessItem;
import yo.ForecastedWaitTimeItem;
import yo.HowToGetFastPassItem;
import yo.ImageItem;
import yo.NdreItem;
import yo.PerformancesItem;
import yo.SpecialTicketsEventItem;
import yo.TipBoardItem;
import yo.TitleItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/config/i;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/b;", "Lvo/a;", "provider", "Lwo/b;", "ctaProvider", "ctaProviderSecondRow", "<init>", "(Lvo/a;Lwo/b;Lwo/b;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "Lwo/b;", "getCtaProvider", "()Lwo/b;", "getCtaProviderSecondRow", "", "displayHowToGetFastPass", "Z", "displayDisneyFastPassService", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends b {

    @NotNull
    private final wo.b ctaProvider;

    @NotNull
    private final wo.b ctaProviderSecondRow;
    private boolean displayDisneyFastPassService;
    private boolean displayHowToGetFastPass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public i(@Nullable vo.a<?> aVar, @NotNull wo.b bVar, @Named(wo.a.CTA_COMPOSITE_SECOND_ROW) @NotNull wo.b bVar2) {
        super(aVar, bVar, bVar2);
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(bVar2, "ctaProviderSecondRow");
        this.ctaProvider = bVar;
        this.ctaProviderSecondRow = bVar2;
        this.displayHowToGetFastPass = true;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.g
    @NotNull
    public List<com.disney.wdpro.commons.adapter.g> a(@NotNull com.disney.wdpro.facilityui.fragments.detail.q finderDetailModel) {
        Intrinsics.checkNotNullParameter(finderDetailModel, "finderDetailModel");
        ArrayList arrayList = new ArrayList();
        gp.x xVarN = finderDetailModel.n();
        Intrinsics.checkNotNull(xVarN, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
        gp.v vVar = (gp.v) xVarN;
        arrayList.add(new ImageItem(vVar, false, 2, null));
        arrayList.add(new TitleItem(finderDetailModel));
        if (finderDetailModel.W()) {
            arrayList.add(new SpecialTicketsEventItem(finderDetailModel));
        }
        if (finderDetailModel.o() != null && !finderDetailModel.I().booleanValue()) {
            arrayList.add(new ForecastedWaitTimeItem(finderDetailModel));
        }
        arrayList.add(new TipBoardItem(finderDetailModel));
        if (finderDetailModel.f() != null) {
            arrayList.add(new ExpeditedAccessItem(finderDetailModel));
        }
        c(arrayList, finderDetailModel);
        if (finderDetailModel.T()) {
            arrayList.add(new NdreItem(finderDetailModel));
        }
        if (finderDetailModel.U()) {
            arrayList.add(new PerformancesItem(finderDetailModel));
        }
        String strC = vVar.c();
        if (strC != null && !Intrinsics.areEqual("0", strC) && !Intrinsics.areEqual("00:00:00:0", strC)) {
            arrayList.add(new EntertainmentDurationItem(finderDetailModel));
        }
        if (finderDetailModel.D(gp.j.a.AGE)) {
            arrayList.add(new AgeItem(finderDetailModel));
        }
        if (finderDetailModel.D(gp.j.a.ENTERTAINMENT_TYPE)) {
            arrayList.add(new EntertainmentTypeItem(finderDetailModel));
        }
        if (this.displayDisneyFastPassService && vVar.hasFastPass()) {
            arrayList.add(new yo.n());
        }
        if (this.displayHowToGetFastPass && vVar.hasFastPass()) {
            arrayList.add(new HowToGetFastPassItem(vVar));
        }
        if (finderDetailModel.R()) {
            arrayList.add(new AccessibilityInfoItem(finderDetailModel));
        }
        String description = vVar.getDescription();
        if (description != null && description.length() != 0) {
            arrayList.add(new DescriptionItem(vVar));
        }
        return arrayList;
    }
}
