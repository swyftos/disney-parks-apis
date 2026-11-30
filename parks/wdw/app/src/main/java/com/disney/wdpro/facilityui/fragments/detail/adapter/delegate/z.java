package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/z;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/z$a;", "Lyo/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/view/ViewGroup;", "parent", "b", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/z$a;", "holder", "item", "", "a", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/z$a;Lyo/n;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z implements com.disney.wdpro.commons.adapter.c<a, yo.n> {

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/z$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/widget/Button;", "txtFastpassService", "Landroid/widget/Button;", "c", "()Landroid/widget/Button;", "setTxtFastpassService", "(Landroid/widget/Button;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.g0 {

        @NotNull
        private Button txtFastpassService;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finder_detail_module_fastpass_service, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(k2.finder_fastpass_service);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.txtFastpassService = (Button) viewFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Button getTxtFastpassService() {
            return this.txtFastpassService;
        }
    }

    @Inject
    public z(@NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.liveConfigurations = liveConfigurations;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, @NotNull yo.n item) {
        String strC;
        FinderConfigurationModel.FinderStrings strings;
        Map<String, String> detailStrings;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Button txtFastpassService = holder.getTxtFastpassService();
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strC = detailStrings.get(FinderConfigurationModel.FASTPASS_NOW_DISTRIBUTING_KEY)) == null) {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = ((RecyclerView.g0) holder).itemView.getContext().getString(o2.cb_finder_detail_disney_fastpass);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = lVar.c(string);
        }
        txtFastpassService.setText(strC);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(parent);
    }
}
