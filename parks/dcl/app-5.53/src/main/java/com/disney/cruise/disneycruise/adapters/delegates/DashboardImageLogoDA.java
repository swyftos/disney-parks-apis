package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.view.CommonLottieView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DashboardImageLogoDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardImageLogoDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardImageLogoDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "roundedCardWithCTARM", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DashboardImageLogoDA implements DelegateAdapter<ViewHolder, CommonImageViewRM> {
    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.dashboard_image_logo_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, CommonImageViewRM roundedCardWithCTARM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(roundedCardWithCTARM);
    }

    /* JADX INFO: compiled from: DashboardImageLogoDA.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardImageLogoDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/DashboardImageLogoDA;Landroid/view/View;)V", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "commonImageViewRM", "", "bind", "(Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;)V", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "logoImage", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "getLogoImage", "()Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "setLogoImage", "(Lcom/go/disney/disneycruise/common/view/CommonLottieView;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private CommonLottieView logoImage;
        final /* synthetic */ DashboardImageLogoDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DashboardImageLogoDA dashboardImageLogoDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = dashboardImageLogoDA;
            CommonLottieView commonLottieViewFindViewById = view.findViewById(R$id.logo_image);
            Intrinsics.checkNotNullExpressionValue(commonLottieViewFindViewById, "findViewById(...)");
            this.logoImage = commonLottieViewFindViewById;
        }

        public final void bind(CommonImageViewRM commonImageViewRM) {
            if (commonImageViewRM != null) {
                this.logoImage.render(commonImageViewRM);
            }
        }
    }
}
