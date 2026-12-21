package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.EmptyPlaceHolder;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EmptyListPlaceHolderDelegate implements Delegate<ViewHolder, EmptyPlaceHolder> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder viewHolder, EmptyPlaceHolder emptyPlaceHolder) {
        viewHolder.bind(emptyPlaceHolder);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView imageEmpty;
        private TextView textEmpty;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.finder_empty_list, viewGroup, false));
            this.imageEmpty = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.image_empty);
            this.textEmpty = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.text_empty);
        }

        public void bind(final EmptyPlaceHolder emptyPlaceHolder) {
            if (!TextUtils.isEmpty(emptyPlaceHolder.getIcon())) {
                this.imageEmpty.setVisibility(0);
                this.imageEmpty.setText(Html.fromHtml(Utils.hexToLong(emptyPlaceHolder.getIcon())));
            } else {
                this.imageEmpty.setVisibility(8);
            }
            this.textEmpty.setText(emptyPlaceHolder.getText());
        }
    }
}
