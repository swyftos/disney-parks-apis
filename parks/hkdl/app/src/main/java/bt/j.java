package bt;

import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import ft.AccessibilityInfoItem;
import ft.AgeItem;
import ft.DescriptionItem;
import ft.EntertainmentDurationItem;
import ft.EntertainmentTypeItem;
import ft.ForecastedWaitTimeItem;
import ft.HowToGetFastPassItem;
import ft.ImageItem;
import ft.NdreItem;
import ft.PerformancesItem;
import ft.SpecialTicketsEventItem;
import ft.TipBoardItem;
import ft.TitleItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lbt/j;", "Lbt/b;", "Lct/a;", "provider", "Ldt/b;", "ctaProvider", "ctaProviderSecondRow", "<init>", "(Lct/a;Ldt/b;Ldt/b;)V", "Lzs/n;", "finderDetailModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "(Lzs/n;)Ljava/util/List;", "", "display", "d", "(Z)Lbt/j;", "Ldt/b;", "getCtaProvider", "()Ldt/b;", "getCtaProviderSecondRow", "displayHowToGetFastPass", "Z", "displayDisneyFastPassService", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends b {
    private final dt.b ctaProvider;
    private final dt.b ctaProviderSecondRow;
    private boolean displayDisneyFastPassService;
    private boolean displayHowToGetFastPass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public j(ct.a<?> aVar, dt.b bVar, @Named("CTACompositeSecondRow") dt.b bVar2) {
        super(aVar, bVar, bVar2);
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(bVar2, "ctaProviderSecondRow");
        this.ctaProvider = bVar;
        this.ctaProviderSecondRow = bVar2;
        this.displayHowToGetFastPass = true;
    }

    @Override // bt.g
    public List<com.disney.wdpro.commons.adapter.g> a(zs.n finderDetailModel) {
        Intrinsics.checkNotNullParameter(finderDetailModel, "finderDetailModel");
        ArrayList arrayList = new ArrayList();
        au.x xVarN = finderDetailModel.n();
        Intrinsics.checkNotNull(xVarN, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
        au.v vVar = (au.v) xVarN;
        arrayList.add(new ImageItem(vVar, false, 2, null));
        arrayList.add(new TitleItem(finderDetailModel));
        if (finderDetailModel.W()) {
            arrayList.add(new SpecialTicketsEventItem(finderDetailModel));
        }
        if (finderDetailModel.o() != null && !finderDetailModel.I().booleanValue()) {
            arrayList.add(new ForecastedWaitTimeItem(finderDetailModel));
        }
        arrayList.add(new TipBoardItem(finderDetailModel));
        finderDetailModel.f();
        c(arrayList, finderDetailModel);
        if (finderDetailModel.T()) {
            arrayList.add(new NdreItem(finderDetailModel));
        }
        if (finderDetailModel.U()) {
            arrayList.add(new PerformancesItem(finderDetailModel));
        }
        String strC = vVar.c();
        if (strC != null && !Intrinsics.areEqual(HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR, strC) && !Intrinsics.areEqual("00:00:00:0", strC)) {
            arrayList.add(new EntertainmentDurationItem(finderDetailModel));
        }
        if (finderDetailModel.D(au.j.a.AGE)) {
            arrayList.add(new AgeItem(finderDetailModel));
        }
        if (finderDetailModel.D(au.j.a.ENTERTAINMENT_TYPE)) {
            arrayList.add(new EntertainmentTypeItem(finderDetailModel));
        }
        if (this.displayDisneyFastPassService && vVar.hasFastPass()) {
            arrayList.add(new ft.n());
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

    public final j d(boolean display) {
        this.displayHowToGetFastPass = display;
        return this;
    }
}
