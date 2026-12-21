package com.go.disney.disneycruise.athome.adapter.delegate;

import android.R;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class LoaderViewDelegate implements DelegateAdapter<ViewHolder, Model> {
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, Model model) {
        holder.bind(model);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_screen_loader, parent, false));
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.screen_loader_container).setBackgroundColor(((RecyclerView.ViewHolder) this).itemView.getResources().getColor(R.color.transparent));
            this.titleView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.screen_loader_message_textView);
        }

        public void bind(Model model) {
            this.titleView.setVisibility(!TextUtils.isEmpty(model.getTitle()) ? 0 : 8);
            this.titleView.setText(model.getTitle());
            ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(new RelativeLayout.LayoutParams(-1, model.getHighLoaderSize()));
            if (TextUtils.isEmpty(model.getContentDescription())) {
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(model.getContentDescription());
        }
    }

    public static class Model implements RecyclerViewType {
        private String contentDescription;
        private int highLoaderSize = -1;
        private final String title;

        public int getViewType() {
            return 22;
        }

        public int getHighLoaderSize() {
            return this.highLoaderSize;
        }

        public void setHighLoaderSize(int highLoaderSize) {
            this.highLoaderSize = highLoaderSize;
        }

        public Model(String title) {
            this.title = title;
        }

        public String getTitle() {
            return this.title;
        }

        public String getContentDescription() {
            return this.contentDescription;
        }

        public void setContentDescription(String contentDescription) {
            this.contentDescription = contentDescription;
        }
    }
}
