package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.ResortViewMyPlansInfoBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ViewMyPlansAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ViewMyPlansView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ViewMyPlansItem;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$FacilityViewMyPlansInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ViewMyPlansItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ViewMyPlansAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ViewMyPlansAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$FacilityViewMyPlansInfoViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$FacilityViewMyPlansInfoViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ViewMyPlansItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ViewMyPlansAdapterPresenter;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "listener", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "getListener", "()Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "setListener", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;)V", "FacilityViewMyPlansInfoViewHolder", "ViewMyPlansDeepLinkListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewMyPlansAdapter implements com.disney.wdpro.commons.adapter.c<FacilityViewMyPlansInfoViewHolder, ViewMyPlansItem> {

    @Nullable
    private ViewMyPlansDeepLinkListener listener;

    @NotNull
    private final ViewMyPlansAdapterPresenter presenter;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$FacilityViewMyPlansInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ViewMyPlansView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortViewMyPlansInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortViewMyPlansInfoBinding;)V", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "", "onViewMyPlansClick", "(Ljava/lang/String;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FacilityViewMyPlansInfoViewHolder extends RecyclerView.g0 implements ViewMyPlansView {
        final /* synthetic */ ViewMyPlansAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityViewMyPlansInfoViewHolder(@NotNull ViewMyPlansAdapter viewMyPlansAdapter, ResortViewMyPlansInfoBinding resortViewMyPlansInfoBinding) {
            super(resortViewMyPlansInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortViewMyPlansInfoBinding, "binding");
            this.this$0 = viewMyPlansAdapter;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ViewMyPlansView
        public void onViewMyPlansClick(@NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
            ViewMyPlansDeepLinkListener listener = this.this$0.getListener();
            if (listener != null) {
                listener.onViewMyPlansClick(deepLink);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "", "onViewMyPlansClick", "", "url", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ViewMyPlansDeepLinkListener {
        void onViewMyPlansClick(@NotNull String url);
    }

    @Inject
    public ViewMyPlansAdapter(@NotNull ViewMyPlansAdapterPresenter viewMyPlansAdapterPresenter) {
        Intrinsics.checkNotNullParameter(viewMyPlansAdapterPresenter, "presenter");
        this.presenter = viewMyPlansAdapterPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(ViewMyPlansAdapter viewMyPlansAdapter, View view) {
        viewMyPlansAdapter.presenter.onViewMyPlansCTAClicked();
    }

    @Nullable
    public final ViewMyPlansDeepLinkListener getListener() {
        return this.listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setListener(@Nullable ViewMyPlansDeepLinkListener viewMyPlansDeepLinkListener) {
        this.listener = viewMyPlansDeepLinkListener;
    }

    @NotNull
    public FacilityViewMyPlansInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortViewMyPlansInfoBinding resortViewMyPlansInfoBindingInflate = ResortViewMyPlansInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortViewMyPlansInfoBindingInflate, "inflate(...)");
        resortViewMyPlansInfoBindingInflate.viewMyPlansButton.setText(GlueTextUtilKt.asEServicesGlueText(parent.getContext().getString(R.string.view_my_plans_text_button)));
        resortViewMyPlansInfoBindingInflate.viewMyPlansButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewMyPlansAdapter.onCreateViewHolder$lambda$0(this.a, view);
            }
        });
        return new FacilityViewMyPlansInfoViewHolder(this, resortViewMyPlansInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityViewMyPlansInfoViewHolder holder, @NotNull ViewMyPlansItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.presenter.setViewAndModel(holder);
    }
}
