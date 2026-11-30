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
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.ui.model.KCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0004()*'B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u000b2\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$KCalendarDrawerViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayListener;", "calendarTrayListener", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayListener;)V", "Landroid/view/View;", "view", "", "setFadeAnimation", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$KCalendarDrawerViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$KCalendarDrawerViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;)V", "", CouchbaseResourceConstants.TRAY_LINK_TEXT, "Landroid/text/Spannable;", "createSpannableString", "(Ljava/lang/String;)Landroid/text/Spannable;", "onBindViewHolderAccessibility", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayListener;", "", "animationShown", "Z", "Landroid/text/style/ClickableSpan;", "clickableSpanListener", "Landroid/text/style/ClickableSpan;", "getClickableSpanListener", "()Landroid/text/style/ClickableSpan;", "setClickableSpanListener", "(Landroid/text/style/ClickableSpan;)V", "Companion", "KCalendarDrawerViewHolder", "CalendarTrayListener", "CalendarTrayClickableSpan", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KCalendarDrawerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<KCalendarDrawerViewHolder, KCalendarDrawerItem>, com.disney.wdpro.commons.adapter.a<KCalendarDrawerViewHolder, KCalendarDrawerItem> {
    private static final int FADE_DURATION = 1000;
    private boolean animationShown;

    @Nullable
    private final CalendarTrayListener calendarTrayListener;

    @Nullable
    private ClickableSpan clickableSpanListener;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayClickableSpan;", "Landroid/text/style/ClickableSpan;", "context", "Landroid/content/Context;", DescriptionInteractorImpl.TYPE_LINK, "", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter;Landroid/content/Context;Ljava/lang/String;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "textPaint", "Landroid/text/TextPaint;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class CalendarTrayClickableSpan extends ClickableSpan {

        @NotNull
        private final Context context;

        @NotNull
        private final String link;
        final /* synthetic */ KCalendarDrawerDelegateAdapter this$0;

        public CalendarTrayClickableSpan(@NotNull KCalendarDrawerDelegateAdapter kCalendarDrawerDelegateAdapter, @NotNull Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, DescriptionInteractorImpl.TYPE_LINK);
            this.this$0 = kCalendarDrawerDelegateAdapter;
            this.context = context;
            this.link = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            CalendarTrayListener calendarTrayListener = this.this$0.calendarTrayListener;
            if (calendarTrayListener != null) {
                calendarTrayListener.onCalendarLinkClicked(this.link);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(true);
            textPaint.setColor(-1);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayListener;", "", "onCalendarLinkClicked", "", DescriptionInteractorImpl.TYPE_LINK, "", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CalendarTrayListener {
        void onCalendarLinkClicked(@NotNull String link);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0013\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$KCalendarDrawerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "textViewMultiDayDetails", "Landroid/widget/TextView;", "getTextViewMultiDayDetails$ticket_commerce_ui_release", "()Landroid/widget/TextView;", "textViewTicketDates", "getTextViewTicketDates$ticket_commerce_ui_release", "validityDatesDisclaimer", "getValidityDatesDisclaimer$ticket_commerce_ui_release", "calendarTrayLink", "getCalendarTrayLink$ticket_commerce_ui_release", "textViewPricePerDay", "getTextViewPricePerDay$ticket_commerce_ui_release", "textViewPricePerTicket", "getTextViewPricePerTicket$ticket_commerce_ui_release", "Landroid/widget/LinearLayout;", "linearLayoutItemCalendarDrawer", "Landroid/widget/LinearLayout;", "getLinearLayoutItemCalendarDrawer$ticket_commerce_ui_release", "()Landroid/widget/LinearLayout;", CouchbaseResourceConstants.TRAY_PRICE_RANGE, "getTrayPriceRange$ticket_commerce_ui_release", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class KCalendarDrawerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView calendarTrayLink;

        @NotNull
        private final LinearLayout linearLayoutItemCalendarDrawer;

        @NotNull
        private final TextView textViewMultiDayDetails;

        @NotNull
        private final TextView textViewPricePerDay;

        @NotNull
        private final TextView textViewPricePerTicket;

        @NotNull
        private final TextView textViewTicketDates;
        final /* synthetic */ KCalendarDrawerDelegateAdapter this$0;

        @NotNull
        private final TextView trayPriceRange;

        @NotNull
        private final TextView validityDatesDisclaimer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KCalendarDrawerViewHolder(@NotNull KCalendarDrawerDelegateAdapter kCalendarDrawerDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sales_item_calendar_drawer, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = kCalendarDrawerDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendar_tray_multiDay_details);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.textViewMultiDayDetails = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendar_validity_dates);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.textViewTicketDates = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendar_tray_disclaimer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.validityDatesDisclaimer = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendar_tray_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.calendarTrayLink = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendars_price_per_day);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.textViewPricePerDay = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendars_price_per_ticket);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.textViewPricePerTicket = (TextView) viewFindViewById6;
            View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(R.id.item_calendar_drawer_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.linearLayoutItemCalendarDrawer = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = ((RecyclerView.g0) this).itemView.findViewById(R.id.calendars_tray_price_range);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.trayPriceRange = (TextView) viewFindViewById8;
        }

        @NotNull
        /* JADX INFO: renamed from: getCalendarTrayLink$ticket_commerce_ui_release, reason: from getter */
        public final TextView getCalendarTrayLink() {
            return this.calendarTrayLink;
        }

        @NotNull
        /* JADX INFO: renamed from: getLinearLayoutItemCalendarDrawer$ticket_commerce_ui_release, reason: from getter */
        public final LinearLayout getLinearLayoutItemCalendarDrawer() {
            return this.linearLayoutItemCalendarDrawer;
        }

        @NotNull
        /* JADX INFO: renamed from: getTextViewMultiDayDetails$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTextViewMultiDayDetails() {
            return this.textViewMultiDayDetails;
        }

        @NotNull
        /* JADX INFO: renamed from: getTextViewPricePerDay$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTextViewPricePerDay() {
            return this.textViewPricePerDay;
        }

        @NotNull
        /* JADX INFO: renamed from: getTextViewPricePerTicket$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTextViewPricePerTicket() {
            return this.textViewPricePerTicket;
        }

        @NotNull
        /* JADX INFO: renamed from: getTextViewTicketDates$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTextViewTicketDates() {
            return this.textViewTicketDates;
        }

        @NotNull
        /* JADX INFO: renamed from: getTrayPriceRange$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTrayPriceRange() {
            return this.trayPriceRange;
        }

        @NotNull
        /* JADX INFO: renamed from: getValidityDatesDisclaimer$ticket_commerce_ui_release, reason: from getter */
        public final TextView getValidityDatesDisclaimer() {
            return this.validityDatesDisclaimer;
        }
    }

    public KCalendarDrawerDelegateAdapter(@Nullable CalendarTrayListener calendarTrayListener) {
        this.calendarTrayListener = calendarTrayListener;
    }

    private final void setFadeAnimation(View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        view.startAnimation(alphaAnimation);
    }

    @NotNull
    public final Spannable createSpannableString(@NotNull String trayLinkText) {
        Intrinsics.checkNotNullParameter(trayLinkText, CouchbaseResourceConstants.TRAY_LINK_TEXT);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(trayLinkText, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(this.clickableSpanListener, 0, spannableString.length(), 33);
        return spannableString;
    }

    @Nullable
    public final ClickableSpan getClickableSpanListener() {
        return this.clickableSpanListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setClickableSpanListener(@Nullable ClickableSpan clickableSpan) {
        this.clickableSpanListener = clickableSpan;
    }

    public void onBindViewHolderAccessibility(@NotNull KCalendarDrawerViewHolder holder, @NotNull KCalendarDrawerItem item) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext());
        if (item.getNumberOfDays() > 1) {
            dVar.f(holder.getTextViewMultiDayDetails().getText().toString());
        }
        String strReplace$default2 = StringsKt.replace$default(item.getTicketDates(), "-", TicketCommerceConstants.ACCESSIBILITY_TO, false, 4, (Object) null);
        String strReplace$default3 = StringsKt.replace$default(StringsKt.replace$default(item.getPricePerDay(), TicketCommerceConstants.ACCESSIBILITY_SLASH_SIGN, TicketCommerceConstants.ACCESSIBILITY_PER, false, 4, (Object) null), TicketCommerceConstants.ACCESSIBIliTY_X_SIGN, TicketCommerceConstants.ACCESSIBILITY_FOR, false, 4, (Object) null);
        String strReplace$default4 = StringsKt.replace$default(StringsKt.replace$default(item.getPricePerTicket(), TicketCommerceConstants.ACCESSIBILITY_SLASH_SIGN, TicketCommerceConstants.ACCESSIBILITY_PER, false, 4, (Object) null), TicketCommerceConstants.ACCESSIBIliTY_X_SIGN, TicketCommerceConstants.ACCESSIBILITY_FOR, false, 4, (Object) null);
        String trayPriceRange = item.getTrayPriceRange();
        String strReplace$default5 = (trayPriceRange == null || (strReplace$default = StringsKt.replace$default(trayPriceRange, "-", TicketCommerceConstants.ACCESSIBILITY_TO, false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, TicketCommerceConstants.ACCESSIBILITY_SLASH_SIGN, TicketCommerceConstants.ACCESSIBILITY_PER, false, 4, (Object) null);
        holder.getTextViewTicketDates().setContentDescription(strReplace$default2);
        holder.getTextViewPricePerDay().setContentDescription(strReplace$default3);
        holder.getTextViewPricePerTicket().setContentDescription(strReplace$default4);
        holder.getTrayPriceRange().setContentDescription(strReplace$default5);
        holder.getCalendarTrayLink().setLongClickable(false);
        if (item.getIsRequestAccessibilityFocus() && item.getNumberOfDays() > 1) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) holder).itemView.getContext()).B(holder.getTextViewMultiDayDetails());
            item.setRequestAccessibilityFocus(false);
        } else if (item.getIsRequestAccessibilityFocus()) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) holder).itemView.getContext()).B(holder.getTextViewTicketDates());
            item.setRequestAccessibilityFocus(false);
        }
    }

    @NotNull
    public KCalendarDrawerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new KCalendarDrawerViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull KCalendarDrawerViewHolder holder, @NotNull KCalendarDrawerItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getTextViewMultiDayDetails().setText(item.getTextViewMultiDayDetails());
        holder.getTextViewTicketDates().setText(item.getTicketDates());
        holder.getValidityDatesDisclaimer().setText(item.getValidityDatesDisclaimer());
        holder.getTextViewPricePerDay().setText(item.getPricePerDay());
        holder.getTextViewPricePerTicket().setText(item.getPricePerTicket());
        holder.getTrayPriceRange().setText(item.getTrayPriceRange());
        holder.getCalendarTrayLink().setText(item.getTrayLinkText());
        String trayLink = item.getTrayLink();
        if (trayLink != null && trayLink.length() != 0) {
            Context context = ((RecyclerView.g0) holder).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.clickableSpanListener = new CalendarTrayClickableSpan(this, context, item.getTrayLink());
            holder.getCalendarTrayLink().setText(createSpannableString(item.getTrayLinkText()));
            holder.getCalendarTrayLink().setMovementMethod(LinkMovementMethod.getInstance());
        }
        String trayPriceRange = item.getTrayPriceRange();
        if (trayPriceRange != null && trayPriceRange.length() != 0) {
            holder.getTrayPriceRange().setVisibility(0);
        } else {
            holder.getTrayPriceRange().setVisibility(8);
        }
        CharSequence text = holder.getCalendarTrayLink().getText();
        if (text != null && text.length() != 0) {
            holder.getCalendarTrayLink().setVisibility(0);
        } else {
            holder.getCalendarTrayLink().setVisibility(8);
        }
        CharSequence text2 = holder.getValidityDatesDisclaimer().getText();
        if (text2 != null && text2.length() != 0) {
            holder.getValidityDatesDisclaimer().setVisibility(0);
        } else {
            holder.getValidityDatesDisclaimer().setVisibility(8);
        }
        if (item.getNumberOfDays() > 1) {
            holder.getTextViewMultiDayDetails().setVisibility(0);
        } else {
            holder.getTextViewMultiDayDetails().setVisibility(8);
        }
        if (this.animationShown) {
            return;
        }
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        setFadeAnimation(view);
        this.animationShown = true;
    }
}
