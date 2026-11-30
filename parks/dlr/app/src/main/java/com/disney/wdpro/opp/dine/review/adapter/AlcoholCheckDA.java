package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.AlcoholCheckRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class AlcoholCheckDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, AlcoholCheckRecyclerModel> {
    public static final int VIEW_TYPE = 2104;
    private final Listener actionListener;

    public interface Listener {
        void onAlcoholCheckChanged(boolean z);
    }

    class ViewHolder extends RecyclerView.g0 {
        private final CheckBox alcoholCheckBox;
        private final TextView text;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_review_alcohol_check, viewGroup, false));
            this.alcoholCheckBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.alcohol_checkbox);
            this.text = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.alcohol_check_text);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(AlcoholCheckRecyclerModel alcoholCheckRecyclerModel, CompoundButton compoundButton, boolean z) {
            if (AlcoholCheckDA.this.actionListener != null) {
                AlcoholCheckDA.this.actionListener.onAlcoholCheckChanged(z);
            }
            alcoholCheckRecyclerModel.setChecked(z);
        }

        void bind(final AlcoholCheckRecyclerModel alcoholCheckRecyclerModel) {
            this.text.setText(alcoholCheckRecyclerModel.getText());
            this.alcoholCheckBox.setChecked(alcoholCheckRecyclerModel.isChecked());
            this.alcoholCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.a.lambda$bind$0(alcoholCheckRecyclerModel, compoundButton, z);
                }
            });
        }
    }

    public AlcoholCheckDA(Listener listener) {
        this.actionListener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public void onBindViewHolder(ViewHolder viewHolder, AlcoholCheckRecyclerModel alcoholCheckRecyclerModel) {
        viewHolder.bind(alcoholCheckRecyclerModel);
    }
}
