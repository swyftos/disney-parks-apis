package com.disney.wdpro.secommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.model.DscribeItem;
import com.disney.wdpro.secommerce.ui.model.DscribeListItem;
import com.disney.wdpro.secommerce.ui.views.DscribeItemView;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class LearnMoreDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LearnMoreViewHolder, DscribeListItem> {

    public class LearnMoreViewHolder extends RecyclerView.g0 {
        private DscribeItemView learnMoreItem;

        public LearnMoreViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_learn_more, viewGroup, false));
            this.learnMoreItem = (DscribeItemView) ((RecyclerView.g0) this).itemView.findViewById(R.id.holder_learn_more_item);
        }

        public Context getContext() {
            return ((RecyclerView.g0) this).itemView.getContext();
        }
    }

    private void buildLearnMoreItem(LearnMoreViewHolder learnMoreViewHolder, List<DscribeItem> list, Context context) {
        if (learnMoreViewHolder.learnMoreItem == null) {
            return;
        }
        learnMoreViewHolder.learnMoreItem.removeAllViews();
        if (list != null) {
            for (DscribeItem dscribeItem : list) {
                DscribeItemView dscribeItemView = new DscribeItemView(context);
                String messageType = dscribeItem.getMessageType();
                messageType.getClass();
                switch (messageType) {
                    case "bulletListTitle":
                    case "paragraph":
                        dscribeItemView.setMessageWithoutBullet(dscribeItem.getMessage());
                        break;
                    case "bulletItem":
                        dscribeItemView.setMessage(dscribeItem.getMessage(), dscribeItem.isBulletted());
                        break;
                }
                learnMoreViewHolder.learnMoreItem.addView(dscribeItemView);
            }
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public LearnMoreViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new LearnMoreViewHolder(viewGroup);
    }

    public void onBindViewHolder(LearnMoreViewHolder learnMoreViewHolder, DscribeListItem dscribeListItem) {
        buildLearnMoreItem(learnMoreViewHolder, dscribeListItem.getDscribeItemList(), learnMoreViewHolder.getContext());
    }
}
