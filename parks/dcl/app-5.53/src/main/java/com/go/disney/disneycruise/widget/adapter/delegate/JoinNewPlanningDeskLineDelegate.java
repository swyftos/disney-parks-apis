package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class JoinNewPlanningDeskLineDelegate implements Delegate<JoinLineViewHolder, VacationPlanningDesk> {
    private OnLineMeUpListener listener;
    private boolean showSpacing;

    public interface OnLineMeUpListener {
        void onLineMeUpButtonClicked();
    }

    public JoinNewPlanningDeskLineDelegate(OnLineMeUpListener onLineMeUpListener, boolean z) {
        this.listener = onLineMeUpListener;
        this.showSpacing = z;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public JoinLineViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new JoinLineViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(JoinLineViewHolder joinLineViewHolder, VacationPlanningDesk vacationPlanningDesk) {
        joinLineViewHolder.bind(vacationPlanningDesk);
    }

    public class JoinLineViewHolder extends RecyclerView.ViewHolder {
        private final Button joinLineButton;
        private final CardView joinLineCardView;
        private final TextView joinLineSubtitle;
        private final TextView joinLineTitle;

        public JoinLineViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_new_planning_desk_line_me_up, viewGroup, false));
            this.joinLineSubtitle = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.join_line_subtitle);
            this.joinLineButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.join_queue_button);
            this.joinLineCardView = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.join_line_card_view);
            this.joinLineTitle = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.join_line_title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningDesk vacationPlanningDesk) {
            updateLineMeUpCtaState(vacationPlanningDesk);
            this.joinLineTitle.setText(vacationPlanningDesk.getTitle());
            this.joinLineButton.setText(vacationPlanningDesk.getCtaText());
            this.joinLineButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.JoinNewPlanningDeskLineDelegate$JoinLineViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
            if (vacationPlanningDesk.isFocusedForAccessibility()) {
                this.joinLineButton.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.JoinNewPlanningDeskLineDelegate$JoinLineViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$bind$1();
                    }
                }, 250L);
            }
            defineCardViewMargins();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (JoinNewPlanningDeskLineDelegate.this.listener != null) {
                JoinNewPlanningDeskLineDelegate.this.listener.onLineMeUpButtonClicked();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1() {
            this.joinLineButton.sendAccessibilityEvent(8);
        }

        private void defineCardViewMargins() {
            if (JoinNewPlanningDeskLineDelegate.this.showSpacing) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) this.joinLineCardView.getLayoutParams()).setMargins(0, 0, 0, (int) ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimension(R.dimen.margin_small));
            this.joinLineCardView.requestLayout();
        }

        private void updateLineMeUpCtaState(VacationPlanningDesk vacationPlanningDesk) {
            if (vacationPlanningDesk.isAvailable()) {
                enableLineMeUp();
            } else {
                disableLineMeUp(vacationPlanningDesk.getUnavailableMessageResId());
            }
        }

        private void enableLineMeUp() {
            this.joinLineSubtitle.setVisibility(8);
            this.joinLineButton.setEnabled(true);
        }

        private void disableLineMeUp(int i) {
            this.joinLineSubtitle.setText(i);
            this.joinLineSubtitle.setVisibility(0);
            this.joinLineButton.setEnabled(false);
        }
    }
}
