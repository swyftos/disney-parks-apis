package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class LoadingNewShipAnimationDelegate implements Delegate<ViewHolder, VacationPlanningDesk> {
    private boolean showSpacing;

    public LoadingNewShipAnimationDelegate(boolean z) {
        this.showSpacing = z;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningDesk vacationPlanningDesk) {
        viewHolder.bind(vacationPlanningDesk);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final CardView animationCardView;
        private final TextView animationSubtitleTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_new_future_cruise_ship_animation_loader, viewGroup, false));
            this.animationSubtitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ship_animation_subtitle);
            this.animationCardView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ship_animation_card_view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk vacationPlanningDesk) {
            this.animationSubtitleTextView.setText(vacationPlanningDesk.getOperationInProgressMessageResId());
            if (vacationPlanningDesk.isFocusedForAccessibility()) {
                this.animationSubtitleTextView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.LoadingNewShipAnimationDelegate$ViewHolder$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$0();
                    }
                }, 500L);
            }
            defineCardViewMargins();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0() {
            this.animationSubtitleTextView.sendAccessibilityEvent(8);
        }

        private void defineCardViewMargins() {
            if (LoadingNewShipAnimationDelegate.this.showSpacing) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) this.animationCardView.getLayoutParams()).setMargins(0, 0, 0, (int) ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimension(R.dimen.margin_small));
            this.animationCardView.requestLayout();
        }
    }
}
