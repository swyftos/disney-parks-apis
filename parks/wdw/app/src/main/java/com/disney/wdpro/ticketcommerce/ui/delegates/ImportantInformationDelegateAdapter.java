package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantInformationDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ImportantInformationViewHolder, ImportantInformationSectionItem> {
    private static final String END_DATE = "[endDate]";
    private static final String SKU = "[sku]";
    private static final String START_DATE = "[startDate]";
    private OnAvailCalendarLinkClickListener listener;
    private boolean withMargin;

    public static class ImportantInformationViewHolder extends RecyclerView.g0 {
        private TextView description;
        private TextView icon;
        private CardView parentLayout;
        private TextView title;
        private TextView viewCalendarCTA;

        public ImportantInformationViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.parentLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.parent_layout);
            this.icon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_icon);
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
            this.viewCalendarCTA = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.view_calendar_cta);
        }

        public CardView getParentLayout() {
            return this.parentLayout;
        }
    }

    public interface OnAvailCalendarLinkClickListener {
        void onAvailCalendarLinkClicked(String str, String str2);
    }

    public ImportantInformationDelegateAdapter(OnAvailCalendarLinkClickListener onAvailCalendarLinkClickListener, boolean z) {
        this.listener = onAvailCalendarLinkClickListener;
        this.withMargin = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(String str, ImportantInformationViewHolder importantInformationViewHolder, View view) {
        this.listener.onAvailCalendarLinkClicked(str, importantInformationViewHolder.viewCalendarCTA.getText().toString());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ImportantInformationViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        ImportantInformationViewHolder importantInformationViewHolder = new ImportantInformationViewHolder(viewGroup, R.layout.item_important_hub_information_section);
        if (this.withMargin) {
            int dimensionPixelSize = importantInformationViewHolder.parentLayout.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) importantInformationViewHolder.parentLayout.getLayoutParams();
            marginLayoutParams.leftMargin = dimensionPixelSize;
            marginLayoutParams.rightMargin = dimensionPixelSize;
            importantInformationViewHolder.parentLayout.setLayoutParams(marginLayoutParams);
        }
        return importantInformationViewHolder;
    }

    public void onBindViewHolder(final ImportantInformationViewHolder importantInformationViewHolder, ImportantInformationSectionItem importantInformationSectionItem) {
        final String strAddBaseUrlToLink;
        String calendarLinkUrl = importantInformationSectionItem.getCalendarLinkUrl();
        if (!y.b(importantInformationSectionItem.getIcon())) {
            importantInformationViewHolder.icon.setText(p.a(importantInformationSectionItem.getIcon()));
        }
        if (!y.b(importantInformationSectionItem.getTitle())) {
            importantInformationViewHolder.title.setText(TextUtils.createSpannedFromHtml(importantInformationSectionItem.getTitle()));
        }
        if (!y.b(importantInformationSectionItem.getDescription())) {
            importantInformationViewHolder.description.setText(TextUtils.createSpannedFromHtml(importantInformationSectionItem.getDescription()));
        }
        if (!y.b(importantInformationSectionItem.getCalendarLinkText())) {
            importantInformationViewHolder.viewCalendarCTA.setText(importantInformationSectionItem.getCalendarLinkText());
        }
        com.disney.wdpro.support.util.b.h(importantInformationViewHolder.viewCalendarCTA, importantInformationViewHolder.viewCalendarCTA.getText().toString());
        if (!y.b(importantInformationSectionItem.getCalendarLinkUrl())) {
            strAddBaseUrlToLink = TextUtils.addBaseUrlToLink(calendarLinkUrl.replace(SKU, importantInformationSectionItem.getSku()).replace(START_DATE, importantInformationSectionItem.getStartDate()).replace(END_DATE, importantInformationSectionItem.getEndDate()), importantInformationSectionItem.getWebBaseUrl());
        } else {
            strAddBaseUrlToLink = "";
        }
        if (y.b(strAddBaseUrlToLink)) {
            return;
        }
        importantInformationViewHolder.viewCalendarCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.delegates.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$0(strAddBaseUrlToLink, importantInformationViewHolder, view);
            }
        });
    }
}
