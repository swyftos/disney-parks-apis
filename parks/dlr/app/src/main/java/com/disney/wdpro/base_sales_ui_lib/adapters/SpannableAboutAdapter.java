package com.disney.wdpro.base_sales_ui_lib.adapters;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.ui.models.SpannableAboutElement;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SpannableAboutAdapter extends RecyclerView.h<AboutViewHolder> {
    private final List<SpannableAboutElement> aboutElementList;

    public static class AboutViewHolder extends RecyclerView.g0 {
        private final TextView aboutContent;
        private final TextView aboutTitle;

        public AboutViewHolder(View view) {
            super(view);
            this.aboutTitle = (TextView) view.findViewById(R.id.about_title);
            this.aboutContent = (TextView) view.findViewById(R.id.about_content);
        }
    }

    public SpannableAboutAdapter(List<SpannableAboutElement> list) {
        this.aboutElementList = list;
    }

    public int getItemCount() {
        return this.aboutElementList.size();
    }

    public void onBindViewHolder(AboutViewHolder aboutViewHolder, int i) {
        if (this.aboutElementList.get(i).getTitle().d()) {
            aboutViewHolder.aboutTitle.setText((CharSequence) this.aboutElementList.get(i).getTitle().c());
            aboutViewHolder.aboutTitle.setVisibility(0);
        } else {
            aboutViewHolder.aboutTitle.setVisibility(8);
        }
        SpannableString content = this.aboutElementList.get(i).getContent();
        aboutViewHolder.aboutContent.setMovementMethod(LinkMovementMethod.getInstance());
        aboutViewHolder.aboutContent.setLinksClickable(true);
        aboutViewHolder.aboutContent.setText(content);
    }

    public AboutViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new AboutViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_sales_about_item, viewGroup, false));
    }
}
