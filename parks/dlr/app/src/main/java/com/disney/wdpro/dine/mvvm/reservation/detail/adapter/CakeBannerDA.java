package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiCakeBannerItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0015\u0016\u0017\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "actionsListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "analyticsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "Companion", "ViewHolder", "ActionsListener", "AnalyticsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CakeBannerDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, CakeBannerRecyclerModel> {
    public static final int VIEW_TYPE = 504;

    @NotNull
    private final ActionsListener actionsListener;

    @NotNull
    private final AnalyticsListener analyticsListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ActionsListener;", "", "onCakeBannerCallToOrderClick", "", CBDineDetailConstants.NUMBER, "", "onCakeBannerLearnMoreClick", "url", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onCakeBannerCallToOrderClick(@NotNull String number);

        void onCakeBannerLearnMoreClick(@NotNull String url);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$AnalyticsListener;", "", "onCakeBannerVisible", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AnalyticsListener {
        void onCakeBannerVisible();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiCakeBannerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA;Landroid/view/ViewGroup;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCakeBannerDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CakeBannerDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,73:1\n20#2:74\n*S KotlinDebug\n*F\n+ 1 CakeBannerDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/CakeBannerDA$ViewHolder\n*L\n42#1:74\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiCakeBannerItemBinding> {
        final /* synthetic */ CakeBannerDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final CakeBannerDA cakeBannerDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = cakeBannerDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiCakeBannerItemBinding dineUiCakeBannerItemBindingInflate = DineUiCakeBannerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiCakeBannerItemBindingInflate, "create(...)");
            super(dineUiCakeBannerItemBindingInflate);
            getBinding();
            getBinding().getRoot().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA$ViewHolder$2$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    cakeBannerDA.analyticsListener.onCakeBannerVisible();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }
            });
        }
    }

    @Inject
    public CakeBannerDA(@NotNull ActionsListener actionsListener, @NotNull AnalyticsListener analyticsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        Intrinsics.checkNotNullParameter(analyticsListener, "analyticsListener");
        this.actionsListener = actionsListener;
        this.analyticsListener = analyticsListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(CakeBannerDA cakeBannerDA, CakeBannerRecyclerModel cakeBannerRecyclerModel, View view) {
        ActionsListener actionsListener = cakeBannerDA.actionsListener;
        String callToOrderNumber = cakeBannerRecyclerModel.getCallToOrderNumber();
        Intrinsics.checkNotNull(callToOrderNumber);
        actionsListener.onCakeBannerCallToOrderClick(callToOrderNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(CakeBannerDA cakeBannerDA, CakeBannerRecyclerModel cakeBannerRecyclerModel, View view) {
        ActionsListener actionsListener = cakeBannerDA.actionsListener;
        String learnMoreButtonUrl = cakeBannerRecyclerModel.getLearnMoreButtonUrl();
        Intrinsics.checkNotNull(learnMoreButtonUrl);
        actionsListener.onCakeBannerLearnMoreClick(learnMoreButtonUrl);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull final CakeBannerRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().dineCelebrationCake.setContentDescription(item.getCakeImageContentDescription());
        holder.getBinding().learnMoreButton.setContentDescription(item.getLearnMoreButtonContentDescription());
        holder.getBinding().dineCelebrationCakeAddSubtitle.setText(item.getSubtitle());
        holder.getBinding().learnMoreButton.setText(item.getLearnMoreButtonLabel());
        holder.getBinding().callToOrderButton.setText(item.getCallToOrderLabel());
        String callToOrderNumber = item.getCallToOrderNumber();
        if (callToOrderNumber != null && callToOrderNumber.length() != 0) {
            holder.getBinding().callToOrderButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CakeBannerDA.onBindViewHolder$lambda$0(this.a, item, view);
                }
            });
        }
        String learnMoreButtonUrl = item.getLearnMoreButtonUrl();
        if (learnMoreButtonUrl == null || learnMoreButtonUrl.length() == 0) {
            return;
        }
        holder.getBinding().learnMoreButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CakeBannerDA.onBindViewHolder$lambda$1(this.a, item, view);
            }
        });
    }
}
