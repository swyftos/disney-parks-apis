package com.go.disney.disneycruise.widget.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.widget.ReadyToBookBulletItemView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningReadyToBookItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningReadyToBookListItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningReadyToBookDelegate implements Delegate<ViewHolder, VacationPlanningReadyToBookItem> {
    private OnReadyToBookListener listener;

    public interface OnReadyToBookListener {
        void onReservePlaceholderButtonClicked();
    }

    public VacationPlanningReadyToBookDelegate(OnReadyToBookListener onReadyToBookListener) {
        this.listener = onReadyToBookListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningReadyToBookItem vacationPlanningReadyToBookItem) {
        viewHolder.bind(vacationPlanningReadyToBookItem);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final Button cta;
        private final TextView description;
        private final LinearLayout itemContainer;
        private final TextView title;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_ready_to_book, viewGroup, false));
            this.title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ready_to_book_title);
            this.description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ready_to_book_description);
            this.cta = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ready_to_book_cta);
            this.itemContainer = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.ready_to_book_item_container);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningReadyToBookItem vacationPlanningReadyToBookItem) {
            this.title.setText(vacationPlanningReadyToBookItem.getTitle());
            this.description.setText(vacationPlanningReadyToBookItem.getDescription());
            this.cta.setText(vacationPlanningReadyToBookItem.getCtaText());
            this.cta.setVisibility(vacationPlanningReadyToBookItem.isShouldShowCta() ? 0 : 8);
            createItems(vacationPlanningReadyToBookItem.getItems());
            this.cta.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningReadyToBookDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            VacationPlanningReadyToBookDelegate.this.listener.onReservePlaceholderButtonClicked();
        }

        private void createItems(List<VacationPlanningReadyToBookListItem> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.itemContainer.removeAllViews();
            for (VacationPlanningReadyToBookListItem vacationPlanningReadyToBookListItem : list) {
                ReadyToBookBulletItemView readyToBookBulletItemView = new ReadyToBookBulletItemView(((RecyclerView.ViewHolder) this).itemView.getContext());
                readyToBookBulletItemView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
                readyToBookBulletItemView.setIcon(vacationPlanningReadyToBookListItem.getIcon());
                readyToBookBulletItemView.setTitle(vacationPlanningReadyToBookListItem.getTitle());
                this.itemContainer.addView(readyToBookBulletItemView);
            }
        }
    }
}
