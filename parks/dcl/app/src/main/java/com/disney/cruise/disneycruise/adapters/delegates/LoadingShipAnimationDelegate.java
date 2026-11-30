package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingShipAnimationDelegate implements Delegate<ViewHolder, VacationPlanningDesk> {
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, VacationPlanningDesk desk) {
        holder.bind(desk);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView animationSubtitleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_future_cruise_ship_animation_loader, parent, false));
            this.animationSubtitleTextView = (TextView) this.itemView.findViewById(R$id.ship_animation_subtitle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk desk) {
            this.animationSubtitleTextView.setText(desk.getOperationInProgressMessageResId());
            if (desk.isFocusedForAccessibility()) {
                this.animationSubtitleTextView.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LoadingShipAnimationDelegate$ViewHolder$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$0();
                    }
                }, 500L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0() {
            this.animationSubtitleTextView.sendAccessibilityEvent(8);
        }
    }
}
