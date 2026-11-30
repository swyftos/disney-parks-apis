package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class CurrentPromotionsLinkDA implements com.disney.wdpro.commons.adapter.c<CurrentPromotionsLinkViewHolder, Model> {
    public static final int VIEW_TYPE = 4001;
    private ActionListener actions;

    public interface ActionListener {
        void onSeeCurrentPromotionsLinkClicked();
    }

    class CurrentPromotionsLinkViewHolder extends RecyclerView.g0 {
        private Context context;
        private TextView seeCurrentPromotion;
        private TextView seeCurrentPromotionIcon;

        public CurrentPromotionsLinkViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_review_current_promotions, viewGroup, false));
            this.context = viewGroup.getContext();
            this.seeCurrentPromotion = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.current_promotions_see_promotions);
            this.seeCurrentPromotionIcon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.current_promotions_see_promotions_icon);
            this.seeCurrentPromotion.setTypeface(com.disney.wdpro.support.font.a.d(viewGroup.getContext()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSeeCurrentPromotionListener$0(boolean z, View view) {
            if (CurrentPromotionsLinkDA.this.actions == null || !z) {
                return;
            }
            CurrentPromotionsLinkDA.this.actions.onSeeCurrentPromotionsLinkClicked();
        }

        private void setSeeCurrentPromotionListener(final boolean z) {
            this.seeCurrentPromotion.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$setSeeCurrentPromotionListener$0(z, view);
                }
            });
        }

        private void setSeeCurrentPromotionTextColor(boolean z) {
            int color = z ? this.context.getResources().getColor(R.color.sb_AB) : this.context.getResources().getColor(R.color.opp_dine_promos_section_disable_text);
            this.seeCurrentPromotion.setTextColor(color);
            this.seeCurrentPromotionIcon.setTextColor(color);
        }

        private void shouldEnableSeeCurrentPromotion(boolean z) {
            this.seeCurrentPromotion.setEnabled(z);
            this.seeCurrentPromotion.setFocusable(z);
        }

        public void bind(Model model) {
            shouldEnableSeeCurrentPromotion(model.isEnabled());
            setSeeCurrentPromotionTextColor(model.isEnabled());
            setSeeCurrentPromotionListener(model.isEnabled());
            this.seeCurrentPromotion.setText(model.getLabel());
            ViewExtKt.s(this.seeCurrentPromotionIcon, model.getIcon(), ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_current_promotions_icon_));
        }
    }

    public static class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        private final String icon;
        private final boolean isEnabled;
        private final String label;

        public Model(boolean z, String str, String str2) {
            this.isEnabled = z;
            this.icon = str;
            this.label = str2;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getLabel() {
            return this.label;
        }

        public int getViewType() {
            return CurrentPromotionsLinkDA.VIEW_TYPE;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }
    }

    public CurrentPromotionsLinkDA(ActionListener actionListener) {
        this.actions = actionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public CurrentPromotionsLinkViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CurrentPromotionsLinkViewHolder(viewGroup);
    }

    public void onBindViewHolder(CurrentPromotionsLinkViewHolder currentPromotionsLinkViewHolder, Model model) {
        currentPromotionsLinkViewHolder.bind(model);
    }
}
