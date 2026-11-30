package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarTitleViewHolder, CalendarTitleAndDescriptionItem>, com.disney.wdpro.commons.adapter.a<CalendarTitleViewHolder, CalendarTitleAndDescriptionItem> {
    private AgeGroup ageGroup = AgeGroup.ADULT;
    private CalendarDescriptionListener calendarDescriptionListener;
    private ClickableSpan clickableSpanListener;
    private CouchbaseResourceManager couchbaseResourceManager;

    public interface CalendarDescriptionListener {
        void onTapLowestPrice(String str);
    }

    private class CalendarTitleClickableSpan extends ClickableSpan {
        private Context context;
        private String link;

        CalendarTitleClickableSpan(Context context, String str) {
            this.context = context;
            this.link = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            CalendarTitleDelegateAdapter.this.calendarDescriptionListener.onTapLowestPrice(this.link);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(this.context.getResources().getColor(R.color.disney_blue));
        }
    }

    public static class CalendarTitleViewHolder extends RecyclerView.g0 {
        private RichTextView description;
        private TextView title;

        CalendarTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_number_of_days_title_and_description, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }

        public RichTextView getDescription() {
            return this.description;
        }

        public TextView getTitle() {
            return this.title;
        }
    }

    public CalendarTitleDelegateAdapter(CalendarDescriptionListener calendarDescriptionListener, CouchbaseResourceManager couchbaseResourceManager) {
        this.calendarDescriptionListener = calendarDescriptionListener;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private Spannable createSpannableString(Context context, int i, String str) {
        String strReplace = i > 1 ? this.couchbaseResourceManager.getSelectDateString("description").replace("[numDays]", String.valueOf(i)) : this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.DESCRIPTION_ONE_DAY);
        SpannableString spannableString = new SpannableString(strReplace + " " + this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.LOWEST_RATE_LINK_TEXT).replace("[price]", str));
        spannableString.setSpan(this.clickableSpanListener, strReplace.length() + 1, spannableString.length(), 33);
        return spannableString;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void onBindViewHolderAccessibility(CalendarTitleViewHolder calendarTitleViewHolder, CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem) {
        this.clickableSpanListener = new CalendarTitleClickableSpan(((RecyclerView.g0) calendarTitleViewHolder).itemView.getContext(), calendarTitleAndDescriptionItem.getLink() != null ? calendarTitleAndDescriptionItem.getLink().replace("[price]", String.valueOf(calendarTitleAndDescriptionItem.getLowestRate())) : "");
        Context context = ((RecyclerView.g0) calendarTitleViewHolder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.l(createSpannableString(context, calendarTitleAndDescriptionItem.getNumberOfDays(), calendarTitleAndDescriptionItem.getLowestRate()));
        dVar.m(context.getString(R.string.ticket_configure_spannable_link_accessibility));
        calendarTitleViewHolder.description.setContentDescription(dVar.toString());
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(context);
        if (calendarTitleAndDescriptionItem.getNumberOfDays() > 1) {
            this.couchbaseResourceManager.getSelectDateString("title").replace("[numDays]", String.valueOf(calendarTitleAndDescriptionItem.getNumberOfDays()));
        } else {
            this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TITLE_ONE_DAY);
        }
        if (!y.b(calendarTitleAndDescriptionItem.getTitle())) {
            calendarTitleAndDescriptionItem.getTitle().replace("[numDays]", String.valueOf(calendarTitleAndDescriptionItem.getNumberOfDays()));
        }
        if (!y.b(calendarTitleAndDescriptionItem.getAnnounceAccessibilityContent())) {
            dVar2.m(calendarTitleAndDescriptionItem.getAnnounceAccessibilityContent());
        }
        calendarTitleViewHolder.title.setContentDescription(dVar2.toString());
    }

    public CalendarTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CalendarTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(CalendarTitleViewHolder calendarTitleViewHolder, CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem) {
        String selectDateString;
        this.clickableSpanListener = new CalendarTitleClickableSpan(((RecyclerView.g0) calendarTitleViewHolder).itemView.getContext(), calendarTitleAndDescriptionItem.getLink() != null ? calendarTitleAndDescriptionItem.getLink().replace("[price]", calendarTitleAndDescriptionItem.getLowestRate()) : "");
        boolean z = true;
        if (calendarTitleAndDescriptionItem.getNumberOfDays() > 1) {
            selectDateString = this.couchbaseResourceManager.getSelectDateString("title").replace("[numDays]", String.valueOf(calendarTitleAndDescriptionItem.getNumberOfDays()));
        } else {
            selectDateString = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.TITLE_ONE_DAY);
        }
        if (!y.b(calendarTitleAndDescriptionItem.getTitle())) {
            selectDateString = calendarTitleAndDescriptionItem.getTitle().replace("[numDays]", String.valueOf(calendarTitleAndDescriptionItem.getNumberOfDays()));
        }
        if (y.b(selectDateString) && calendarTitleAndDescriptionItem.getTitleRes() == -1) {
            z = false;
        }
        calendarTitleViewHolder.title.setVisibility(z ? 0 : 8);
        calendarTitleViewHolder.description.setVisibility(z ? 0 : 8);
        calendarTitleViewHolder.title.setText(selectDateString);
        calendarTitleViewHolder.description.setText(createSpannableString(((RecyclerView.g0) calendarTitleViewHolder).itemView.getContext(), calendarTitleAndDescriptionItem.getNumberOfDays(), calendarTitleAndDescriptionItem.getLowestRate()));
        calendarTitleViewHolder.description.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
