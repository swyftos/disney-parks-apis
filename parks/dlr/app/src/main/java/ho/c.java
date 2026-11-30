package ho;

import com.disney.wdpro.facilityui.fragments.detail.ExpeditedAccessDataModel;
import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lho/c;", "Lho/b;", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailModel", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)V", "", "Lcom/disney/wdpro/support/views/j;", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)Ljava/util/List;", "", "b", "()Z", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExpeditedAccessCTAProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExpeditedAccessCTAProvider.kt\ncom/disney/wdpro/facilityui/fragments/detail/cta/FacilityExpeditedAccessCTAProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class c implements b {

    @NotNull
    private final q finderDetailModel;

    public c(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "finderDetailModel");
        this.finderDetailModel = qVar;
    }

    @Override // ho.b
    @NotNull
    public List<j> a(@Nullable q finderDetailModel) {
        ArrayList arrayList = new ArrayList();
        ExpeditedAccessDataModel expeditedAccessDataModelF = this.finderDetailModel.f();
        String modifyCTATitle = expeditedAccessDataModelF.getModifyCTATitle();
        if (modifyCTATitle != null) {
            if (modifyCTATitle.length() <= 0) {
                modifyCTATitle = null;
            }
            if (modifyCTATitle != null) {
                arrayList.add(new g(modifyCTATitle, expeditedAccessDataModelF.getModifyCTAIcon(), expeditedAccessDataModelF.getModifyCTADeeplink(), expeditedAccessDataModelF.getModifyCTAAnalytics()));
            }
        }
        String cancelCTATitle = expeditedAccessDataModelF.getCancelCTATitle();
        if (cancelCTATitle != null) {
            String str = cancelCTATitle.length() > 0 ? cancelCTATitle : null;
            if (str != null) {
                arrayList.add(new g(str, expeditedAccessDataModelF.getCancelCTAIcon(), expeditedAccessDataModelF.getCancelCTADeeplink(), expeditedAccessDataModelF.getCancelCTAAnalytics()));
            }
        }
        return arrayList;
    }

    public final boolean b() {
        return !a(this.finderDetailModel).isEmpty();
    }
}
