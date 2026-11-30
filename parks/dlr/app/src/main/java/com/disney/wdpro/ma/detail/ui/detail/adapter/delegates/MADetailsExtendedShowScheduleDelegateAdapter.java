package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$MADetailsExtendedShowtimesViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$PassDetailsExtendedShowScheduleViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$MADetailsExtendedShowtimesViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$MADetailsExtendedShowtimesViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$PassDetailsExtendedShowScheduleViewType;)V", "Companion", "MADetailsExtendedShowtimesViewHolder", "PassDetailsExtendedShowScheduleViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsExtendedShowScheduleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MADetailsExtendedShowtimesViewHolder, PassDetailsExtendedShowScheduleViewType> {
    public static final int VIEW_TYPE = 710;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$MADetailsExtendedShowtimesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "extendedHoursHeader", "Landroid/widget/TextView;", "getExtendedHoursHeader", "()Landroid/widget/TextView;", "earlyEntryValue", "getEarlyEntryValue", "earlyEntryLabel", "getEarlyEntryLabel", "eveningHoursSeparator", "Landroid/view/View;", "getEveningHoursSeparator", "()Landroid/view/View;", "eveningHoursValue", "getEveningHoursValue", "eveningHoursLabel", "getEveningHoursLabel", "specialTicketHoursSeparator", "getSpecialTicketHoursSeparator", "specialTicketHoursValue", "getSpecialTicketHoursValue", "specialTicketHoursLabel", "getSpecialTicketHoursLabel", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class MADetailsExtendedShowtimesViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView earlyEntryLabel;

        @NotNull
        private final TextView earlyEntryValue;

        @NotNull
        private final TextView eveningHoursLabel;

        @NotNull
        private final View eveningHoursSeparator;

        @NotNull
        private final TextView eveningHoursValue;

        @NotNull
        private final TextView extendedHoursHeader;

        @NotNull
        private final TextView specialTicketHoursLabel;

        @NotNull
        private final View specialTicketHoursSeparator;

        @NotNull
        private final TextView specialTicketHoursValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADetailsExtendedShowtimesViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.pass_details_extended_hours_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.extendedHoursHeader = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.pass_details_early_entry_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.earlyEntryValue = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.pass_details_early_entry_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.earlyEntryLabel = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.pass_details_extended_evening_hours_separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.eveningHoursSeparator = viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.pass_details_extended_evening_hours_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.eveningHoursValue = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.pass_details_extended_evening_hours_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.eveningHoursLabel = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.pass_details_special_ticket_hours_separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.specialTicketHoursSeparator = viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.pass_details_special_ticket_hours_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.specialTicketHoursValue = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.pass_details_special_ticket_hours_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.specialTicketHoursLabel = (TextView) viewFindViewById9;
        }

        @NotNull
        public final TextView getEarlyEntryLabel() {
            return this.earlyEntryLabel;
        }

        @NotNull
        public final TextView getEarlyEntryValue() {
            return this.earlyEntryValue;
        }

        @NotNull
        public final TextView getEveningHoursLabel() {
            return this.eveningHoursLabel;
        }

        @NotNull
        public final View getEveningHoursSeparator() {
            return this.eveningHoursSeparator;
        }

        @NotNull
        public final TextView getEveningHoursValue() {
            return this.eveningHoursValue;
        }

        @NotNull
        public final TextView getExtendedHoursHeader() {
            return this.extendedHoursHeader;
        }

        @NotNull
        public final TextView getSpecialTicketHoursLabel() {
            return this.specialTicketHoursLabel;
        }

        @NotNull
        public final View getSpecialTicketHoursSeparator() {
            return this.specialTicketHoursSeparator;
        }

        @NotNull
        public final TextView getSpecialTicketHoursValue() {
            return this.specialTicketHoursValue;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0001H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0018HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsExtendedShowScheduleDelegateAdapter$PassDetailsExtendedShowScheduleViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "extendHoursLabel", "", "earlyEntryLabel", "earlyEntryHours", "extendedEveningsLabel", "extendedEveningsHours", "specialShowTimesLabel", "specialShowTimesHours", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExtendHoursLabel", "()Ljava/lang/String;", "getEarlyEntryLabel", "getEarlyEntryHours", "getExtendedEveningsLabel", "getExtendedEveningsHours", "getSpecialShowTimesLabel", "getSpecialShowTimesHours", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsExtendedShowScheduleViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final String earlyEntryHours;

        @NotNull
        private final String earlyEntryLabel;

        @NotNull
        private final String extendHoursLabel;

        @NotNull
        private final String extendedEveningsHours;

        @NotNull
        private final String extendedEveningsLabel;

        @NotNull
        private final String specialShowTimesHours;

        @NotNull
        private final String specialShowTimesLabel;

        public PassDetailsExtendedShowScheduleViewType(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
            Intrinsics.checkNotNullParameter(str, "extendHoursLabel");
            Intrinsics.checkNotNullParameter(str2, "earlyEntryLabel");
            Intrinsics.checkNotNullParameter(str3, "earlyEntryHours");
            Intrinsics.checkNotNullParameter(str4, "extendedEveningsLabel");
            Intrinsics.checkNotNullParameter(str5, "extendedEveningsHours");
            Intrinsics.checkNotNullParameter(str6, "specialShowTimesLabel");
            Intrinsics.checkNotNullParameter(str7, "specialShowTimesHours");
            this.extendHoursLabel = str;
            this.earlyEntryLabel = str2;
            this.earlyEntryHours = str3;
            this.extendedEveningsLabel = str4;
            this.extendedEveningsHours = str5;
            this.specialShowTimesLabel = str6;
            this.specialShowTimesHours = str7;
        }

        public static /* synthetic */ PassDetailsExtendedShowScheduleViewType copy$default(PassDetailsExtendedShowScheduleViewType passDetailsExtendedShowScheduleViewType, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = passDetailsExtendedShowScheduleViewType.extendHoursLabel;
            }
            if ((i & 2) != 0) {
                str2 = passDetailsExtendedShowScheduleViewType.earlyEntryLabel;
            }
            if ((i & 4) != 0) {
                str3 = passDetailsExtendedShowScheduleViewType.earlyEntryHours;
            }
            if ((i & 8) != 0) {
                str4 = passDetailsExtendedShowScheduleViewType.extendedEveningsLabel;
            }
            if ((i & 16) != 0) {
                str5 = passDetailsExtendedShowScheduleViewType.extendedEveningsHours;
            }
            if ((i & 32) != 0) {
                str6 = passDetailsExtendedShowScheduleViewType.specialShowTimesLabel;
            }
            if ((i & 64) != 0) {
                str7 = passDetailsExtendedShowScheduleViewType.specialShowTimesHours;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return passDetailsExtendedShowScheduleViewType.copy(str, str2, str11, str4, str10, str8, str9);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExtendHoursLabel() {
            return this.extendHoursLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEarlyEntryLabel() {
            return this.earlyEntryLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEarlyEntryHours() {
            return this.earlyEntryHours;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getExtendedEveningsLabel() {
            return this.extendedEveningsLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getExtendedEveningsHours() {
            return this.extendedEveningsHours;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSpecialShowTimesLabel() {
            return this.specialShowTimesLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSpecialShowTimesHours() {
            return this.specialShowTimesHours;
        }

        @NotNull
        public final PassDetailsExtendedShowScheduleViewType copy(@NotNull String extendHoursLabel, @NotNull String earlyEntryLabel, @NotNull String earlyEntryHours, @NotNull String extendedEveningsLabel, @NotNull String extendedEveningsHours, @NotNull String specialShowTimesLabel, @NotNull String specialShowTimesHours) {
            Intrinsics.checkNotNullParameter(extendHoursLabel, "extendHoursLabel");
            Intrinsics.checkNotNullParameter(earlyEntryLabel, "earlyEntryLabel");
            Intrinsics.checkNotNullParameter(earlyEntryHours, "earlyEntryHours");
            Intrinsics.checkNotNullParameter(extendedEveningsLabel, "extendedEveningsLabel");
            Intrinsics.checkNotNullParameter(extendedEveningsHours, "extendedEveningsHours");
            Intrinsics.checkNotNullParameter(specialShowTimesLabel, "specialShowTimesLabel");
            Intrinsics.checkNotNullParameter(specialShowTimesHours, "specialShowTimesHours");
            return new PassDetailsExtendedShowScheduleViewType(extendHoursLabel, earlyEntryLabel, earlyEntryHours, extendedEveningsLabel, extendedEveningsHours, specialShowTimesLabel, specialShowTimesHours);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsExtendedShowScheduleViewType)) {
                return false;
            }
            PassDetailsExtendedShowScheduleViewType passDetailsExtendedShowScheduleViewType = (PassDetailsExtendedShowScheduleViewType) other;
            return Intrinsics.areEqual(this.extendHoursLabel, passDetailsExtendedShowScheduleViewType.extendHoursLabel) && Intrinsics.areEqual(this.earlyEntryLabel, passDetailsExtendedShowScheduleViewType.earlyEntryLabel) && Intrinsics.areEqual(this.earlyEntryHours, passDetailsExtendedShowScheduleViewType.earlyEntryHours) && Intrinsics.areEqual(this.extendedEveningsLabel, passDetailsExtendedShowScheduleViewType.extendedEveningsLabel) && Intrinsics.areEqual(this.extendedEveningsHours, passDetailsExtendedShowScheduleViewType.extendedEveningsHours) && Intrinsics.areEqual(this.specialShowTimesLabel, passDetailsExtendedShowScheduleViewType.specialShowTimesLabel) && Intrinsics.areEqual(this.specialShowTimesHours, passDetailsExtendedShowScheduleViewType.specialShowTimesHours);
        }

        @NotNull
        public final String getEarlyEntryHours() {
            return this.earlyEntryHours;
        }

        @NotNull
        public final String getEarlyEntryLabel() {
            return this.earlyEntryLabel;
        }

        @NotNull
        public final String getExtendHoursLabel() {
            return this.extendHoursLabel;
        }

        @NotNull
        public final String getExtendedEveningsHours() {
            return this.extendedEveningsHours;
        }

        @NotNull
        public final String getExtendedEveningsLabel() {
            return this.extendedEveningsLabel;
        }

        @NotNull
        public final String getSpecialShowTimesHours() {
            return this.specialShowTimesHours;
        }

        @NotNull
        public final String getSpecialShowTimesLabel() {
            return this.specialShowTimesLabel;
        }

        public int getViewType() {
            return 710;
        }

        public int hashCode() {
            return (((((((((((this.extendHoursLabel.hashCode() * 31) + this.earlyEntryLabel.hashCode()) * 31) + this.earlyEntryHours.hashCode()) * 31) + this.extendedEveningsLabel.hashCode()) * 31) + this.extendedEveningsHours.hashCode()) * 31) + this.specialShowTimesLabel.hashCode()) * 31) + this.specialShowTimesHours.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return (other instanceof PassDetailsExtendedShowScheduleViewType) && Intrinsics.areEqual(this, other);
        }

        @NotNull
        public String toString() {
            return "PassDetailsExtendedShowScheduleViewType(extendHoursLabel=" + this.extendHoursLabel + ", earlyEntryLabel=" + this.earlyEntryLabel + ", earlyEntryHours=" + this.earlyEntryHours + ", extendedEveningsLabel=" + this.extendedEveningsLabel + ", extendedEveningsHours=" + this.extendedEveningsHours + ", specialShowTimesLabel=" + this.specialShowTimesLabel + ", specialShowTimesHours=" + this.specialShowTimesHours + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MADetailsExtendedShowtimesViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MADetailsExtendedShowtimesViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_extended_showtimes_info, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MADetailsExtendedShowtimesViewHolder holder, @NotNull PassDetailsExtendedShowScheduleViewType item) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z2 = true;
        if (item.getEarlyEntryHours().length() == 0) {
            holder.getEarlyEntryLabel().setVisibility(8);
            holder.getEarlyEntryValue().setVisibility(8);
            z = false;
        } else {
            holder.getEarlyEntryLabel().setVisibility(0);
            holder.getEarlyEntryValue().setVisibility(0);
            holder.getEarlyEntryLabel().setText(item.getEarlyEntryLabel());
            holder.getEarlyEntryValue().setText(item.getEarlyEntryHours());
            z = true;
        }
        if (item.getExtendedEveningsHours().length() == 0) {
            holder.getEveningHoursSeparator().setVisibility(8);
            holder.getEveningHoursLabel().setVisibility(8);
            holder.getEveningHoursValue().setVisibility(8);
        } else {
            holder.getEveningHoursSeparator().setVisibility(z ? 0 : 8);
            holder.getEveningHoursLabel().setVisibility(0);
            holder.getEveningHoursValue().setVisibility(0);
            holder.getEveningHoursLabel().setText(item.getExtendedEveningsLabel());
            holder.getEveningHoursValue().setText(item.getExtendedEveningsHours());
            z = true;
        }
        if (item.getSpecialShowTimesHours().length() == 0) {
            holder.getSpecialTicketHoursSeparator().setVisibility(8);
            holder.getSpecialTicketHoursLabel().setVisibility(8);
            holder.getSpecialTicketHoursValue().setVisibility(8);
            z2 = z;
        } else {
            holder.getSpecialTicketHoursSeparator().setVisibility(z ? 0 : 8);
            holder.getSpecialTicketHoursLabel().setVisibility(0);
            holder.getSpecialTicketHoursValue().setVisibility(0);
            holder.getSpecialTicketHoursLabel().setText(item.getSpecialShowTimesLabel());
            holder.getSpecialTicketHoursValue().setText(item.getSpecialShowTimesHours());
        }
        if (z2) {
            holder.getExtendedHoursHeader().setVisibility(0);
            holder.getExtendedHoursHeader().setText(item.getExtendHoursLabel());
        } else {
            holder.getExtendedHoursHeader().setVisibility(8);
        }
    }
}
