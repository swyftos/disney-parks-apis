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
public class DiscountsFaqLinkDA implements com.disney.wdpro.commons.adapter.c<DiscountsFaqLinkViewHolder, Model> {
    public static final int VIEW_TYPE = 4004;
    private ActionListener actions;

    public interface ActionListener {
        void onDiscountsFaqLinkClicked();
    }

    class DiscountsFaqLinkViewHolder extends RecyclerView.g0 {
        private Context context;
        private TextView whereIsMyDiscount;
        private TextView whereIsMyDiscountIcon;

        public DiscountsFaqLinkViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_review_discounts_faq, viewGroup, false));
            this.whereIsMyDiscount = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.discount_where_is_my_discount);
            this.whereIsMyDiscountIcon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.discount_where_is_my_discount_icon);
            this.context = viewGroup.getContext();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setWhereIsMyDiscountListener$0(boolean z, View view) {
            if (DiscountsFaqLinkDA.this.actions == null || !z) {
                return;
            }
            DiscountsFaqLinkDA.this.actions.onDiscountsFaqLinkClicked();
        }

        private void setWhereIsMyDiscountListener(final boolean z) {
            this.whereIsMyDiscount.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$setWhereIsMyDiscountListener$0(z, view);
                }
            });
        }

        private void setWhereIsMyDiscountTextColor(boolean z) {
            int color = z ? this.context.getResources().getColor(R.color.sb_AB) : this.context.getResources().getColor(R.color.opp_dine_promos_section_disable_text);
            this.whereIsMyDiscount.setTextColor(color);
            this.whereIsMyDiscountIcon.setTextColor(color);
        }

        private void shouldEnableWhereIsMyDiscount(boolean z) {
            this.whereIsMyDiscount.setEnabled(z);
            this.whereIsMyDiscount.setFocusable(z);
        }

        public void bind(Model model) {
            shouldEnableWhereIsMyDiscount(model.isEnabled());
            setWhereIsMyDiscountListener(model.isEnabled());
            setWhereIsMyDiscountTextColor(model.isEnabled());
            this.whereIsMyDiscount.setText(model.getText());
            ViewExtKt.s(this.whereIsMyDiscountIcon, model.getIcon(), ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_discount_faq_link));
        }
    }

    public static class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        private final String icon;
        private final boolean isEnabled;
        private final String text;

        public Model(boolean z, String str, String str2) {
            this.isEnabled = z;
            this.icon = str;
            this.text = str2;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getText() {
            return this.text;
        }

        public int getViewType() {
            return DiscountsFaqLinkDA.VIEW_TYPE;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }
    }

    public DiscountsFaqLinkDA(ActionListener actionListener) {
        this.actions = actionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public DiscountsFaqLinkViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DiscountsFaqLinkViewHolder(viewGroup);
    }

    public void onBindViewHolder(DiscountsFaqLinkViewHolder discountsFaqLinkViewHolder, Model model) {
        discountsFaqLinkViewHolder.bind(model);
    }
}
