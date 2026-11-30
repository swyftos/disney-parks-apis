package com.disney.wdpro.base_sales_ui_lib.adapters;

import android.text.Html;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.utils.ListTagHandler;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AboutAdapter extends RecyclerView.h<AboutViewHolder> {
    private List<AboutElement> aboutElementList;

    public static class AboutViewHolder extends RecyclerView.g0 {
        private final TextView aboutContent;
        private final TextView aboutTitle;

        public AboutViewHolder(View view) {
            super(view);
            this.aboutTitle = (TextView) view.findViewById(R.id.about_title);
            this.aboutContent = (TextView) view.findViewById(R.id.about_content);
        }
    }

    public AboutAdapter(List<AboutElement> list) {
        this.aboutElementList = list;
    }

    public int getItemCount() {
        List<AboutElement> list = this.aboutElementList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setAboutElementList(List<AboutElement> list) {
        this.aboutElementList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(AboutViewHolder aboutViewHolder, int i) {
        if (this.aboutElementList.get(i).getTitle().d()) {
            aboutViewHolder.aboutTitle.setText((CharSequence) this.aboutElementList.get(i).getTitle().c());
            aboutViewHolder.aboutTitle.setVisibility(0);
        } else {
            aboutViewHolder.aboutTitle.setVisibility(8);
        }
        aboutViewHolder.aboutContent.setText(URLSpanNoUnderline.replaceURLSpans((Spannable) Html.fromHtml(this.aboutElementList.get(i).getContent(), 0, null, new ListTagHandler())));
    }

    public AboutViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new AboutViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_sales_about_item, viewGroup, false));
    }
}
