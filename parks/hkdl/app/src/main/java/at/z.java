package at;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lat/z;", "Lcom/disney/wdpro/commons/adapter/c;", "Lat/z$a;", "Lft/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lbp/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lbp/l;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lat/z$a;", "holder", "item", "", "c", "(Lat/z$a;Lft/n;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lbp/l;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z implements com.disney.wdpro.commons.adapter.c<a, ft.n> {
    private final bp.l glueTextUtil;
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lat/z$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/widget/Button;", "txtFastpassService", "Landroid/widget/Button;", "f", "()Landroid/widget/Button;", "setTxtFastpassService", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.f0 {
        private Button txtFastpassService;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_fastpass_service, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(j2.finder_fastpass_service);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.txtFastpassService = (Button) viewFindViewById;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Button getTxtFastpassService() {
            return this.txtFastpassService;
        }
    }

    @Inject
    public z(LiveConfigurations liveConfigurations, bp.l lVar) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.liveConfigurations = liveConfigurations;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, ft.n item) {
        String strC;
        FinderConfigurationModel.FinderStrings strings;
        Map<String, String> detailStrings;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Button txtFastpassService = holder.getTxtFastpassService();
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strC = detailStrings.get(FinderConfigurationModel.FASTPASS_NOW_DISTRIBUTING_KEY)) == null) {
            bp.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.f0) holder).itemView.getContext().getString(n2.cb_finder_detail_disney_fastpass);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = lVar.c(string);
        }
        txtFastpassService.setText(strC);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(parent);
    }
}
