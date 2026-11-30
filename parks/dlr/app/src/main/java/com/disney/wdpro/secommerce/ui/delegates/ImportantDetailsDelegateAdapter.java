package com.disney.wdpro.secommerce.ui.delegates;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.linkhelper.RichTextView;
import com.disney.wdpro.secommerce.ui.model.ImportantDetailsItem;
import com.disney.wdpro.secommerce.util.TextUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ImportantDetailsDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ImportantDetailsViewHolder, ImportantDetailsItem> {
    private static final String BOLD_EVENT_CHECKIN = "<b>Event Check-In</b>";
    private static final String BOLD_EVENT_HOURS = "<b>Event Hours</b>";
    private static final String START_DATE_KEY = "[validityStartDate]";

    public class ImportantDetailsViewHolder extends RecyclerView.g0 {
        private RichTextView description;
        private RichTextView title;

        public ImportantDetailsViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_important_details, viewGroup, false));
            this.title = (RichTextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.important_details_title);
            this.description = (RichTextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.important_details_description);
        }

        public Context getContext() {
            return ((RecyclerView.g0) this).itemView.getContext();
        }

        public void setContentDescription(String str) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext());
            dVar.m(str);
            this.description.setContentDescription(dVar.toString());
        }
    }

    private void bindBrick(ImportantDetailsViewHolder importantDetailsViewHolder, ImportantDetailsItem importantDetailsItem) {
        if (y.b(importantDetailsItem.getTitle())) {
            importantDetailsViewHolder.title.setVisibility(8);
        } else {
            importantDetailsViewHolder.title.setText(importantDetailsItem.getTitle());
            importantDetailsViewHolder.title.setVisibility(0);
        }
        CharSequence charSequenceCreateLinkifySpannableFromString = TextUtils.createLinkifySpannableFromString(TextUtils.createSpannedFromHtml(importantDetailsItem.getDescription().replace(START_DATE_KEY, importantDetailsItem.getEventStartDate())));
        importantDetailsViewHolder.description.setText(charSequenceCreateLinkifySpannableFromString);
        if (com.disney.wdpro.facility.flex.b.r(importantDetailsViewHolder.getContext()).u()) {
            importantDetailsViewHolder.setContentDescription(charSequenceCreateLinkifySpannableFromString.toString());
        } else {
            importantDetailsViewHolder.description.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ImportantDetailsViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ImportantDetailsViewHolder(viewGroup);
    }

    public void onBindViewHolder(ImportantDetailsViewHolder importantDetailsViewHolder, ImportantDetailsItem importantDetailsItem) {
        bindBrick(importantDetailsViewHolder, importantDetailsItem);
    }
}
