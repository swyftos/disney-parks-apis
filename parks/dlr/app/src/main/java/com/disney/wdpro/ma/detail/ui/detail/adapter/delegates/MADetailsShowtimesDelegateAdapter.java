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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$MADetailsShowtimesViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$PassDetailsShowtimesViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$MADetailsShowtimesViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$MADetailsShowtimesViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$PassDetailsShowtimesViewType;)V", "Companion", "MADetailsShowtimesViewHolder", "PassDetailsShowtimesViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsShowtimesDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MADetailsShowtimesViewHolder, PassDetailsShowtimesViewType> {
    public static final int VIEW_TYPE = 709;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$MADetailsShowtimesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "showtimesHeader", "Landroid/widget/TextView;", "getShowtimesHeader", "()Landroid/widget/TextView;", "showtimesValue", "getShowtimesValue", "nextShowtimeHeader", "getNextShowtimeHeader", "nextShowtimeValue", "getNextShowtimeValue", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class MADetailsShowtimesViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView nextShowtimeHeader;

        @NotNull
        private final TextView nextShowtimeValue;

        @NotNull
        private final TextView showtimesHeader;

        @NotNull
        private final TextView showtimesValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADetailsShowtimesViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.showtime_shows_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.showtimesHeader = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.showtime_shows_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.showtimesValue = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.showtime_next_show_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.nextShowtimeHeader = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.showtime_next_show_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.nextShowtimeValue = (TextView) viewFindViewById4;
        }

        @NotNull
        public final TextView getNextShowtimeHeader() {
            return this.nextShowtimeHeader;
        }

        @NotNull
        public final TextView getNextShowtimeValue() {
            return this.nextShowtimeValue;
        }

        @NotNull
        public final TextView getShowtimesHeader() {
            return this.showtimesHeader;
        }

        @NotNull
        public final TextView getShowtimesValue() {
            return this.showtimesValue;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MADetailsShowtimesViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MADetailsShowtimesViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_showtime_info, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MADetailsShowtimesViewHolder holder, @NotNull PassDetailsShowtimesViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getShowtimesHeader().setText(item.getShowtimesTitle());
        holder.getShowtimesValue().setText(item.getShowtimes());
        CharSequence nextShowtime = item.getNextShowtime();
        if (nextShowtime != null && nextShowtime.length() != 0) {
            holder.getNextShowtimeHeader().setVisibility(0);
            holder.getNextShowtimeValue().setVisibility(0);
            holder.getNextShowtimeHeader().setText(item.getNextShowtimeTitle());
            holder.getNextShowtimeValue().setText(item.getNextShowtime());
            return;
        }
        holder.getNextShowtimeHeader().setVisibility(8);
        holder.getNextShowtimeValue().setVisibility(8);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$PassDetailsShowtimesViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "showtimesTitle", "", "showtimes", "nextShowtimeTitle", "nextShowtime", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "getShowtimesTitle", "()Ljava/lang/CharSequence;", "getShowtimes", "getNextShowtimeTitle", "getNextShowtime", "compareContentTo", "", MADetailCMSLabelInfo.OTHER, "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsShowtimesViewType implements MADiffUtilAdapterItem {

        @Nullable
        private final CharSequence nextShowtime;

        @Nullable
        private final CharSequence nextShowtimeTitle;

        @NotNull
        private final CharSequence showtimes;

        @NotNull
        private final CharSequence showtimesTitle;

        public PassDetailsShowtimesViewType(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @Nullable CharSequence charSequence3, @Nullable CharSequence charSequence4) {
            Intrinsics.checkNotNullParameter(charSequence, "showtimesTitle");
            Intrinsics.checkNotNullParameter(charSequence2, "showtimes");
            this.showtimesTitle = charSequence;
            this.showtimes = charSequence2;
            this.nextShowtimeTitle = charSequence3;
            this.nextShowtime = charSequence4;
        }

        public static /* synthetic */ PassDetailsShowtimesViewType copy$default(PassDetailsShowtimesViewType passDetailsShowtimesViewType, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i, Object obj) {
            if ((i & 1) != 0) {
                charSequence = passDetailsShowtimesViewType.showtimesTitle;
            }
            if ((i & 2) != 0) {
                charSequence2 = passDetailsShowtimesViewType.showtimes;
            }
            if ((i & 4) != 0) {
                charSequence3 = passDetailsShowtimesViewType.nextShowtimeTitle;
            }
            if ((i & 8) != 0) {
                charSequence4 = passDetailsShowtimesViewType.nextShowtime;
            }
            return passDetailsShowtimesViewType.copy(charSequence, charSequence2, charSequence3, charSequence4);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CharSequence getShowtimesTitle() {
            return this.showtimesTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CharSequence getShowtimes() {
            return this.showtimes;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CharSequence getNextShowtimeTitle() {
            return this.nextShowtimeTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CharSequence getNextShowtime() {
            return this.nextShowtime;
        }

        @NotNull
        public final PassDetailsShowtimesViewType copy(@NotNull CharSequence showtimesTitle, @NotNull CharSequence showtimes, @Nullable CharSequence nextShowtimeTitle, @Nullable CharSequence nextShowtime) {
            Intrinsics.checkNotNullParameter(showtimesTitle, "showtimesTitle");
            Intrinsics.checkNotNullParameter(showtimes, "showtimes");
            return new PassDetailsShowtimesViewType(showtimesTitle, showtimes, nextShowtimeTitle, nextShowtime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsShowtimesViewType)) {
                return false;
            }
            PassDetailsShowtimesViewType passDetailsShowtimesViewType = (PassDetailsShowtimesViewType) other;
            return Intrinsics.areEqual(this.showtimesTitle, passDetailsShowtimesViewType.showtimesTitle) && Intrinsics.areEqual(this.showtimes, passDetailsShowtimesViewType.showtimes) && Intrinsics.areEqual(this.nextShowtimeTitle, passDetailsShowtimesViewType.nextShowtimeTitle) && Intrinsics.areEqual(this.nextShowtime, passDetailsShowtimesViewType.nextShowtime);
        }

        @Nullable
        public final CharSequence getNextShowtime() {
            return this.nextShowtime;
        }

        @Nullable
        public final CharSequence getNextShowtimeTitle() {
            return this.nextShowtimeTitle;
        }

        @NotNull
        public final CharSequence getShowtimes() {
            return this.showtimes;
        }

        @NotNull
        public final CharSequence getShowtimesTitle() {
            return this.showtimesTitle;
        }

        public int getViewType() {
            return 709;
        }

        public int hashCode() {
            int iHashCode = ((this.showtimesTitle.hashCode() * 31) + this.showtimes.hashCode()) * 31;
            CharSequence charSequence = this.nextShowtimeTitle;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.nextShowtime;
            return iHashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof PassDetailsShowtimesViewType)) {
                return false;
            }
            PassDetailsShowtimesViewType passDetailsShowtimesViewType = (PassDetailsShowtimesViewType) other;
            return Intrinsics.areEqual(this.showtimes, passDetailsShowtimesViewType.showtimes) && Intrinsics.areEqual(this.nextShowtime, passDetailsShowtimesViewType.nextShowtime);
        }

        @NotNull
        public String toString() {
            return "PassDetailsShowtimesViewType(showtimesTitle=" + ((Object) this.showtimesTitle) + ", showtimes=" + ((Object) this.showtimes) + ", nextShowtimeTitle=" + ((Object) this.nextShowtimeTitle) + ", nextShowtime=" + ((Object) this.nextShowtime) + ")";
        }

        public /* synthetic */ PassDetailsShowtimesViewType(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, charSequence2, (i & 4) != 0 ? null : charSequence3, (i & 8) != 0 ? null : charSequence4);
        }
    }
}
