package com.disney.wdpro.opp.dine.launcher.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class TutorialInterstitialDA implements c<TutorialViewHolder, TutorialInterstitialRecyclerModel> {
    public static final int VIEW_TYPE = 3000;
    private final TutorialActions actions;

    public interface TutorialActions {
        void onStartOrderClick();
    }

    class TutorialViewHolder extends RecyclerView.g0 {
        private final Button buttonStartOrder;
        private final TextView textViewDisclaimer;

        TutorialViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_tutorial_view, viewGroup, false));
            Button button = (Button) ((RecyclerView.g0) this).itemView.findViewById(R.id.button_start_order);
            this.buttonStartOrder = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.launcher.adapter.TutorialInterstitialDA.TutorialViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TutorialInterstitialDA.this.actions != null) {
                        TutorialInterstitialDA.this.actions.onStartOrderClick();
                    }
                }
            });
            this.textViewDisclaimer = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_tutorial_disclaimer_text);
            OppDineViewUtils.scaleLottieAnimationView(((RecyclerView.g0) this).itemView.findViewById(R.id.tutorial_animation_view));
        }

        public void bind(TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
            this.buttonStartOrder.setText(tutorialInterstitialRecyclerModel.getStartOrderButtonText());
            this.textViewDisclaimer.setText(tutorialInterstitialRecyclerModel.getTutorialDisclaimer());
        }
    }

    public TutorialInterstitialDA(TutorialActions tutorialActions) {
        this.actions = tutorialActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public TutorialViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new TutorialViewHolder(viewGroup);
    }

    public void onBindViewHolder(TutorialViewHolder tutorialViewHolder, TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        tutorialViewHolder.bind(tutorialInterstitialRecyclerModel);
    }
}
