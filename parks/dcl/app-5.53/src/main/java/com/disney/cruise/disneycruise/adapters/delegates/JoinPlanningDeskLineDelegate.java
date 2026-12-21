package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class JoinPlanningDeskLineDelegate implements Delegate<JoinLineViewHolder, VacationPlanningDesk> {
    private OnLineMeUpListener listener;

    public interface OnLineMeUpListener {
        void onLineMeUpButtonClicked();
    }

    public JoinPlanningDeskLineDelegate(OnLineMeUpListener listener) {
        this.listener = listener;
    }

    public JoinLineViewHolder onCreateViewHolder(ViewGroup parent) {
        return new JoinLineViewHolder(parent);
    }

    public void onBindViewHolder(JoinLineViewHolder holder, VacationPlanningDesk desk) {
        holder.bind(desk);
    }

    public class JoinLineViewHolder extends RecyclerView.ViewHolder {
        private final Button joinLineButton;
        private final TextView joinLineSubtitle;

        public JoinLineViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_planning_desk_line_me_up, parent, false));
            this.joinLineSubtitle = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(com.go.disney.disneycruise.R.id.join_line_subtitle);
            this.joinLineButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(com.go.disney.disneycruise.R.id.join_queue_button);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk desk) {
            updateLineMeUpCtaState(desk);
            this.joinLineButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.JoinPlanningDeskLineDelegate$JoinLineViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            if (desk.isFocusedForAccessibility()) {
                this.joinLineButton.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.adapters.delegates.JoinPlanningDeskLineDelegate$JoinLineViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$1();
                    }
                }, 250L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (JoinPlanningDeskLineDelegate.this.listener != null) {
                JoinPlanningDeskLineDelegate.this.listener.onLineMeUpButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1() {
            this.joinLineButton.sendAccessibilityEvent(8);
        }

        private void updateLineMeUpCtaState(VacationPlanningDesk desk) {
            if (desk.isAvailable()) {
                enableLineMeUp();
            } else {
                disableLineMeUp(desk.getUnavailableMessageResId());
            }
        }

        private void enableLineMeUp() {
            this.joinLineSubtitle.setVisibility(8);
            this.joinLineButton.setEnabled(true);
        }

        private void disableLineMeUp(int explanationResId) {
            this.joinLineSubtitle.setText(explanationResId);
            this.joinLineSubtitle.setVisibility(0);
            this.joinLineButton.setEnabled(false);
        }
    }
}
