package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.BookableCta;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BookableCtaDelegate implements Delegate<ViewHolder, BookableCta> {
    private BookableCTAListener listener;

    public interface BookableCTAListener {
        void onBookableCTAButtonClicked(BookableCta bookableCTA);
    }

    public BookableCtaDelegate(BookableCTAListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, BookableCta bookableCTA) {
        holder.bind(bookableCTA);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private Button bookableButton;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_bookable_cta, parent, false));
            this.bookableButton = (Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.bookable_cta);
        }

        public void bind(final BookableCta bookableCTA) {
            this.bookableButton.setText(bookableCTA.getLabel());
            this.bookableButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.BookableCtaDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$bind$0(bookableCTA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(BookableCta bookableCta, View view) {
            BookableCtaDelegate.this.listener.onBookableCTAButtonClicked(bookableCta);
        }
    }
}
