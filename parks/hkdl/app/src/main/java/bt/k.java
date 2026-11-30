package bt;

import ft.AccessibilityInfoItem;
import ft.AgeItem;
import ft.DescriptionItem;
import ft.EventDatesItem;
import ft.ExperienceTypeItem;
import ft.ImageItem;
import ft.NdreItem;
import ft.ScheduleItem;
import ft.SpecialTicketsEventItem;
import ft.TitleItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lbt/k;", "Lbt/b;", "Lct/a;", "provider", "Ldt/b;", "ctaProvider", "ctaProviderSecondRow", "<init>", "(Lct/a;Ldt/b;Ldt/b;)V", "Lzs/n;", "finderDetailModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "a", "(Lzs/n;)Ljava/util/List;", "Ldt/b;", "getCtaProvider", "()Ldt/b;", "getCtaProviderSecondRow", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends b {
    private final dt.b ctaProvider;
    private final dt.b ctaProviderSecondRow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public k(ct.a<?> aVar, dt.b bVar, @Named("CTACompositeSecondRow") dt.b bVar2) {
        super(aVar, bVar, bVar2);
        Intrinsics.checkNotNullParameter(bVar, "ctaProvider");
        Intrinsics.checkNotNullParameter(bVar2, "ctaProviderSecondRow");
        this.ctaProvider = bVar;
        this.ctaProviderSecondRow = bVar2;
    }

    @Override // bt.g
    public List<com.disney.wdpro.commons.adapter.g> a(zs.n finderDetailModel) {
        String strD;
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
        c(arrayList, finderDetailModel);
        if (finderDetailModel.T()) {
            arrayList.add(new NdreItem(finderDetailModel));
        }
        if (finderDetailModel.D(au.j.a.AGE)) {
            arrayList.add(new AgeItem(finderDetailModel));
        }
        if (finderDetailModel.V()) {
            arrayList.add(new ScheduleItem(finderDetailModel));
        }
        String strI = vVar.i();
        if (strI != null && strI.length() != 0 && (strD = vVar.d()) != null && strD.length() != 0) {
            arrayList.add(new EventDatesItem(finderDetailModel));
        }
        if (finderDetailModel.D(au.j.a.EXPERIENCE_TYPE)) {
            arrayList.add(new ExperienceTypeItem(finderDetailModel));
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
