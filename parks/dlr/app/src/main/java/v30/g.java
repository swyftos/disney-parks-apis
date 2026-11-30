package v30;

import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lv30/g;", "", "", "index", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "module", "", "isLargeFacility", "Lcom/disney/wdpro/support/dashboard/CardItem;", "a", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;Z)Lcom/disney/wdpro/support/dashboard/CardItem;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g {
    static /* synthetic */ CardItem b(g gVar, int i, ModuleDTO moduleDTO, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: facilityToCardViewItem");
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return gVar.a(i, moduleDTO, z);
    }

    @NotNull
    CardItem a(int index, @NotNull ModuleDTO module, boolean isLargeFacility);
}
