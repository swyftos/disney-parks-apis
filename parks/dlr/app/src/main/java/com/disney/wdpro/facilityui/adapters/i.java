package com.disney.wdpro.facilityui.adapters;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u000bR\u0016\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0016\u0010 \u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0016\u0010!\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0016\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0016\u0010#\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0016\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0016\u0010%\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0016\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0016\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0016\u0010(\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0019R\u0016\u0010)\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u0016\u0010*\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001eR\u0016\u0010+\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001eR\u0016\u0010,\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001e¨\u0006-"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/i;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "magicHourVisible", "separatorVisible", "", "f", "(ZZ)V", "magicMorningVisible", "g", "(Z)V", "showExtendedHeader", "e", "earlyEntrySectionVisible", "c", "extendedEveningSectionVisible", "d", "specialTicketSectionVisible", "h", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "extendedHoursHeader", "magicHoursValue", "magicHoursSeparator", "Landroid/view/View;", "magicHoursLabel", "magicMorningValue", "magicMorningLabel", "earlyEntryValue", "earlyEntryLabel", "extendedEveningHoursValue", "extendedEveningHoursLabel", "extendedEveningHoursSeparator", "specialTicketHoursSeparator", "specialHoursValue", "specialHoursTitle", "extendedHoursSeparator", "extendedHoursContainer", "regularHoursContainer", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScheduleViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScheduleViewHolder.kt\ncom/disney/wdpro/facilityui/adapters/ScheduleViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,116:1\n1#2:117\n257#3,2:118\n257#3,2:120\n257#3,2:122\n*S KotlinDebug\n*F\n+ 1 ScheduleViewHolder.kt\ncom/disney/wdpro/facilityui/adapters/ScheduleViewHolder\n*L\n99#1:118,2\n100#1:120,2\n101#1:122,2\n*E\n"})
public class i extends RecyclerView.g0 {

    @JvmField
    @NotNull
    public TextView earlyEntryLabel;

    @JvmField
    @NotNull
    public TextView earlyEntryValue;

    @JvmField
    @NotNull
    public TextView extendedEveningHoursLabel;

    @JvmField
    @NotNull
    public View extendedEveningHoursSeparator;

    @JvmField
    @NotNull
    public TextView extendedEveningHoursValue;

    @JvmField
    @NotNull
    public View extendedHoursContainer;

    @JvmField
    @NotNull
    public TextView extendedHoursHeader;

    @JvmField
    @NotNull
    public View extendedHoursSeparator;

    @JvmField
    @NotNull
    public TextView header;

    @JvmField
    @NotNull
    public TextView magicHoursLabel;

    @JvmField
    @NotNull
    public View magicHoursSeparator;

    @JvmField
    @NotNull
    public TextView magicHoursValue;

    @JvmField
    @NotNull
    public TextView magicMorningLabel;

    @JvmField
    @NotNull
    public TextView magicMorningValue;

    @JvmField
    @NotNull
    public View regularHoursContainer;

    @JvmField
    @NotNull
    public TextView specialHoursTitle;

    @JvmField
    @NotNull
    public TextView specialHoursValue;

    @JvmField
    @NotNull
    public View specialTicketHoursSeparator;

    @JvmField
    @NotNull
    public TextView value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_facet_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.header = (TextView) viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_facet_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.value = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_extended_hours_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.extendedHoursHeader = (TextView) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_magic_hours_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.magicHoursValue = (TextView) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_magic_hours_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.magicHoursSeparator = viewFindViewById5;
        View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_magic_hours_admission_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.magicHoursLabel = (TextView) viewFindViewById6;
        View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_magic_morning_hours_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.magicMorningValue = (TextView) viewFindViewById7;
        View viewFindViewById8 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_magic_morning_admission_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.magicMorningLabel = (TextView) viewFindViewById8;
        View viewFindViewById9 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_early_entry_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.earlyEntryValue = (TextView) viewFindViewById9;
        View viewFindViewById10 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_early_entry_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.earlyEntryLabel = (TextView) viewFindViewById10;
        View viewFindViewById11 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_extended_evening_hours_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.extendedEveningHoursValue = (TextView) viewFindViewById11;
        View viewFindViewById12 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_extended_evening_hours_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.extendedEveningHoursLabel = (TextView) viewFindViewById12;
        View viewFindViewById13 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_extended_evening_hours_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.extendedEveningHoursSeparator = viewFindViewById13;
        View viewFindViewById14 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_special_ticket_hours_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.specialTicketHoursSeparator = viewFindViewById14;
        View viewFindViewById15 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_special_hours_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.specialHoursValue = (TextView) viewFindViewById15;
        View viewFindViewById16 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_special_hours_title);
        TextView textView = (TextView) viewFindViewById16;
        textView.setText(m.a(textView.getContext().getString(n2.park_hours_schedule_special_ticketed_event)));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "apply(...)");
        this.specialHoursTitle = textView;
        View viewFindViewById17 = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_extendend_hours_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.extendedHoursSeparator = viewFindViewById17;
        View viewFindViewById18 = ((RecyclerView.g0) this).itemView.findViewById(j2.extended_hours_layout_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.extendedHoursContainer = viewFindViewById18;
        View viewFindViewById19 = ((RecyclerView.g0) this).itemView.findViewById(j2.regular_hours_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.regularHoursContainer = viewFindViewById19;
    }

    public final void c(boolean earlyEntrySectionVisible) {
        if (earlyEntrySectionVisible) {
            this.earlyEntryValue.setVisibility(0);
            this.earlyEntryLabel.setVisibility(0);
        } else {
            this.earlyEntryValue.setVisibility(8);
            this.earlyEntryLabel.setVisibility(8);
        }
    }

    public final void d(boolean extendedEveningSectionVisible) {
        this.extendedEveningHoursValue.setVisibility(extendedEveningSectionVisible ? 0 : 8);
        this.extendedEveningHoursLabel.setVisibility(extendedEveningSectionVisible ? 0 : 8);
        this.extendedEveningHoursSeparator.setVisibility(extendedEveningSectionVisible ? 0 : 8);
    }

    public final void e(boolean showExtendedHeader) {
        if (showExtendedHeader) {
            this.extendedHoursHeader.setVisibility(0);
            this.extendedHoursSeparator.setVisibility(0);
        } else {
            this.extendedHoursHeader.setVisibility(8);
            this.extendedHoursSeparator.setVisibility(8);
        }
    }

    public final void f(boolean magicHourVisible, boolean separatorVisible) {
        if (magicHourVisible) {
            this.magicHoursValue.setVisibility(0);
            this.magicHoursLabel.setVisibility(0);
        } else {
            this.magicHoursValue.setVisibility(8);
            this.magicHoursLabel.setVisibility(8);
        }
        this.magicHoursSeparator.setVisibility(separatorVisible ? 0 : 8);
    }

    public final void g(boolean magicMorningVisible) {
        if (magicMorningVisible) {
            this.magicMorningValue.setVisibility(0);
            this.magicMorningLabel.setVisibility(0);
        } else {
            this.magicMorningValue.setVisibility(8);
            this.magicMorningLabel.setVisibility(8);
        }
    }

    public final void h(boolean specialTicketSectionVisible, boolean separatorVisible) {
        if (specialTicketSectionVisible) {
            this.specialHoursValue.setVisibility(0);
            this.specialHoursTitle.setVisibility(0);
        } else {
            this.specialHoursValue.setVisibility(8);
            this.specialHoursTitle.setVisibility(8);
        }
        this.specialTicketHoursSeparator.setVisibility(separatorVisible ? 0 : 8);
    }
}
