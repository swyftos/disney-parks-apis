package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ResortCTAPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCTAView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.ResortCtaItem;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.utils.TransformationUtilsKt;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.support.views.CTASection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u0019B\u0019\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter$CTAViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortCtaItem;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "resortCTAProvider", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortCTAPresenter;", "resortCTAPresenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortCTAPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter$CTAViewHolder;", "holder", "resortReservationModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter$CTAViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/ResortCtaItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortCTAPresenter;", "", "Lcom/disney/wdpro/support/views/j;", "ctas", "Ljava/util/List;", "Companion", "CTAViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortCTADelegateAdapter implements com.disney.wdpro.commons.adapter.c<CTAViewHolder, ResortCtaItem> {
    private static final int CTA_NO_PADDING = 0;
    private static final int CTA_PADDING = 20;
    private List<? extends com.disney.wdpro.support.views.j> ctas;

    @NotNull
    private final ResortCTAPresenter resortCTAPresenter;

    @NotNull
    private final ResortCTAProvider resortCTAProvider;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter$CTAViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortCTAView;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortCTADelegateAdapter;Landroid/view/ViewGroup;)V", "", "addPadding", "()V", "Lcom/disney/wdpro/support/views/CTASection;", "ctaSection", "Lcom/disney/wdpro/support/views/CTASection;", "getCtaSection", "()Lcom/disney/wdpro/support/views/CTASection;", "setCtaSection", "(Lcom/disney/wdpro/support/views/CTASection;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CTAViewHolder extends RecyclerView.g0 implements ResortCTAView {

        @NotNull
        private CTASection ctaSection;
        final /* synthetic */ ResortCTADelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CTAViewHolder(@NotNull ResortCTADelegateAdapter resortCTADelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_cta, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = resortCTADelegateAdapter;
            CTASection cTASection = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNull(cTASection, "null cannot be cast to non-null type com.disney.wdpro.support.views.CTASection");
            this.ctaSection = cTASection;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortCTAView
        public void addPadding() {
            this.ctaSection.setPadding(TransformationUtilsKt.dpToPx(0), TransformationUtilsKt.dpToPx(20), TransformationUtilsKt.dpToPx(0), TransformationUtilsKt.dpToPx(20));
        }

        @NotNull
        public final CTASection getCtaSection() {
            return this.ctaSection;
        }

        public final void setCtaSection(@NotNull CTASection cTASection) {
            Intrinsics.checkNotNullParameter(cTASection, "<set-?>");
            this.ctaSection = cTASection;
        }
    }

    @Inject
    public ResortCTADelegateAdapter(@NotNull ResortCTAProvider resortCTAProvider, @NotNull ResortCTAPresenter resortCTAPresenter) {
        Intrinsics.checkNotNullParameter(resortCTAProvider, "resortCTAProvider");
        Intrinsics.checkNotNullParameter(resortCTAPresenter, "resortCTAPresenter");
        this.resortCTAProvider = resortCTAProvider;
        this.resortCTAPresenter = resortCTAPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(CTAViewHolder cTAViewHolder, com.disney.wdpro.support.views.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "callToAction");
        CTASection.c context = ((RecyclerView.g0) cTAViewHolder).itemView.getContext();
        if (context instanceof CTASection.c) {
            context.onCallToActionClicked(jVar);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CTAViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CTAViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull final CTAViewHolder holder, @NotNull ResortCtaItem resortReservationModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(resortReservationModel, "resortReservationModel");
        CTASection ctaSection = holder.getCtaSection();
        ctaSection.setUpCTAs(this.resortCTAProvider.getCTAs(resortReservationModel.getResortReservationModel()));
        ctaSection.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.f
            public final void onCallToActionClicked(com.disney.wdpro.support.views.j jVar) {
                ResortCTADelegateAdapter.onBindViewHolder$lambda$0$0(holder, jVar);
            }
        });
        this.resortCTAPresenter.setView(holder);
        this.resortCTAPresenter.addPaddingCTA();
    }
}
