package com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.model.StrictCheckboxItem;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class StrictCheckboxDelegateAdapter implements c<StrictCheckboxViewHolder, StrictCheckboxItem> {
    private StrictCheckboxAdapterListener listener;

    public interface StrictCheckboxAdapterListener {
        void onCheckboxClicked(boolean z);
    }

    public static class StrictCheckboxViewHolder extends RecyclerView.g0 {
        public DisneyCheckBox checkBox;
        public Context context;

        public StrictCheckboxViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_strict_checkbox, viewGroup, false));
            this.context = viewGroup.getContext();
            this.checkBox = ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_select);
        }
    }

    public StrictCheckboxDelegateAdapter(StrictCheckboxAdapterListener strictCheckboxAdapterListener) {
        this.listener = strictCheckboxAdapterListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(CompoundButton compoundButton, boolean z) {
        this.listener.onCheckboxClicked(z);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public StrictCheckboxViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new StrictCheckboxViewHolder(viewGroup);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(StrictCheckboxViewHolder strictCheckboxViewHolder, StrictCheckboxItem strictCheckboxItem) {
        if (y.b(strictCheckboxItem.getStrictCheckboxText())) {
            strictCheckboxViewHolder.checkBox.setVisibility(8);
        } else {
            strictCheckboxViewHolder.checkBox.setVisibility(0);
            strictCheckboxViewHolder.checkBox.setText(strictCheckboxItem.getStrictCheckboxText());
        }
        strictCheckboxViewHolder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.lambda$onBindViewHolder$0(compoundButton, z);
            }
        });
    }
}
