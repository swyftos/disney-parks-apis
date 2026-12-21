package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PastVoyageHeaderDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageHeaderDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageHeaderDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PastVoyageHeaderDelegate implements Delegate<ViewHolder, PastVoyageItem> {
    public static final int $stable = 8;
    private AtHomeAnalytics atHomeAnalytics;

    public PastVoyageHeaderDelegate(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.voyage_header_detail_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, PastVoyageItem item) {
        if (holder != null) {
            holder.bind(item);
        }
    }

    /* JADX INFO: compiled from: PastVoyageHeaderDelegate.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageHeaderDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/PastVoyageHeaderDelegate;Landroid/view/View;)V", "voyageHeader", "shipName", "Landroid/widget/TextView;", DestinationInfoFragment.ARGS_KEY_VOYAGE_DATE, "voyageHeaderSubtitleShip", "voyageHeaderSubtitleSeparator", "stateRoomItems", "", "Ljava/lang/Integer;", "voyageHeaderPosition", "voyageHeaderItems", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/PastVoyageItem;", "setContentDescription", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private TextView shipName;
        private Integer stateRoomItems;
        final /* synthetic */ PastVoyageHeaderDelegate this$0;
        private TextView voyageDate;
        private View voyageHeader;
        private Integer voyageHeaderItems;
        private Integer voyageHeaderPosition;
        private TextView voyageHeaderSubtitleSeparator;
        private TextView voyageHeaderSubtitleShip;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PastVoyageHeaderDelegate pastVoyageHeaderDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = pastVoyageHeaderDelegate;
            this.stateRoomItems = 0;
            this.voyageHeaderPosition = 0;
            this.voyageHeaderItems = 0;
            this.voyageHeader = view.findViewById(R.id.voyage_header_detail);
            this.shipName = (TextView) view.findViewById(R.id.voyage_header_title);
            this.voyageDate = (TextView) view.findViewById(R.id.voyage_header_subtitle_dates);
            this.voyageHeaderSubtitleShip = (TextView) view.findViewById(R.id.voyage_header_subtitle_ship_name);
            this.voyageHeaderSubtitleSeparator = (TextView) view.findViewById(R.id.voyage_header_subtitle_separator);
        }

        public final void bind(PastVoyageItem item) {
            ResShip ship;
            this.stateRoomItems = item != null ? Integer.valueOf(item.getStateRoomItems()) : null;
            this.voyageHeaderPosition = item != null ? Integer.valueOf(item.getVoyageHeaderPosition()) : null;
            this.voyageHeaderItems = item != null ? Integer.valueOf(item.getVoyageHeaderItems()) : null;
            this.shipName.setText((item == null || (ship = item.getShip()) == null) ? null : ship.getName());
            this.voyageHeaderSubtitleShip.setVisibility(8);
            this.voyageHeaderSubtitleSeparator.setVisibility(8);
            this.voyageDate.setText(AtHomeDateUtils.getVoyageDateRange(item != null ? item.getStartDate() : null, item != null ? item.getEndDate() : null));
            setContentDescription(item);
        }

        private final void setContentDescription(PastVoyageItem item) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            List listListOf = CollectionsKt.listOf(new String[]{item != null ? item.getStartDate() : null, item != null ? item.getEndDate() : null});
            List listMutableListOf = CollectionsKt.mutableListOf(new String[]{item != null ? item.getStartDate() : null, item != null ? item.getEndDate() : null});
            try {
                int size = listListOf.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) listListOf.get(i);
                    if (str != null && str.length() != 0) {
                        Locale locale = Locale.US;
                        Date date = new SimpleDateFormat("yyyy-MM-dd", locale).parse(str);
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM dd yyyy", locale);
                        if (date != null) {
                            listMutableListOf.set(i, simpleDateFormat.format(date));
                        } else {
                            continue;
                        }
                    }
                }
            } catch (ParseException e) {
                this.this$0.atHomeAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
            View view = this.voyageHeader;
            Integer num = this.stateRoomItems;
            view.setContentDescription(context.getString((num != null && num.intValue() == 1) ? R.string.accessibility_past_voyage_header_one_stateroom : R.string.accessibility_past_voyage_header, this.voyageHeaderPosition, this.voyageHeaderItems, this.stateRoomItems, this.shipName.getText(), listMutableListOf.get(0), listMutableListOf.get(1)));
        }
    }
}
