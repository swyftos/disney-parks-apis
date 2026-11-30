package com.disney.cruise.disneycruise.adapters.delegates.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.delegates.MealsDisplayMenuCtaDelegate;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.common.adapter.DiningRotationTimeTextRM;
import com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: MealsDisplayMenuCtaViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/viewholder/MealsDisplayMenuCtaViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/CardWithHoursAndCtaView$CardWithHoursAndCtaViewListener;", "Landroid/view/ViewGroup;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/ViewGroup;Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;)V", "", "Lcom/disney/cruise/disneycruise/model/VenueOperatingHours;", "venueOperatingHoursList", "", Bind.ELEMENT, "(Ljava/util/List;)V", "navigateToLearnMore", "()V", "Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;", "getListener", "()Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;", "setListener", "(Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MealsDisplayMenuCtaViewHolder extends RecyclerView.ViewHolder implements CardWithHoursAndCtaView.CardWithHoursAndCtaViewListener {
    private MealsDisplayMenuCtaDelegate.DiningCtaListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MealsDisplayMenuCtaViewHolder(ViewGroup parent, MealsDisplayMenuCtaDelegate.DiningCtaListener listener) {
        super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_meals_menu, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void bind(List<? extends VenueOperatingHours> venueOperatingHoursList) {
        String string;
        Intrinsics.checkNotNullParameter(venueOperatingHoursList, "venueOperatingHoursList");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView");
        CardWithHoursAndCtaView cardWithHoursAndCtaView = (CardWithHoursAndCtaView) view;
        Context context = this.itemView.getContext();
        if (venueOperatingHoursList.isEmpty()) {
            return;
        }
        final VenueOperatingHours venueOperatingHours = venueOperatingHoursList.get(0);
        if (venueOperatingHours.isDiningVenue()) {
            if (venueOperatingHours.getRoomService().booleanValue()) {
                string = venueOperatingHours.getMealPeriodName();
            } else {
                string = venueOperatingHours.getMealPeriodType();
            }
            Intrinsics.checkNotNull(string);
        } else if (venueOperatingHours.isTheatre()) {
            string = context.getString(R$string.finder_details_theater_showtimes);
            Intrinsics.checkNotNull(string);
        } else {
            string = context.getString(R$string.finder_details_no_dining_venue_period_name);
            Intrinsics.checkNotNull(string);
        }
        cardWithHoursAndCtaView.setTitle(string);
        cardWithHoursAndCtaView.setPreAssignedSeating(venueOperatingHours.isPreAssignedSeating());
        if (venueOperatingHours.isPreAssignedSeating()) {
            cardWithHoursAndCtaView.setTimesArray(CollectionsKt.listOf(new DiningRotationTimeTextRM("", "Reserved Dining Time", true)));
            cardWithHoursAndCtaView.setCardWithHoursAndCtaViewListener(this);
            cardWithHoursAndCtaView.setViewMenuCtaAccessibilityState(1);
            cardWithHoursAndCtaView.setTimeTextRecyclerViewAccessibilityState(1);
        } else {
            cardWithHoursAndCtaView.setViewMenuCtaAccessibilityState(2);
            cardWithHoursAndCtaView.setTimeTextRecyclerViewAccessibilityState(2);
            if (venueOperatingHours.getDisplayMealPeriods() != null && venueOperatingHours.getDisplayMealPeriods().size() > 0) {
                ArrayList arrayList = new ArrayList();
                HashMap<String, String> displayMealPeriods = venueOperatingHours.getDisplayMealPeriods();
                Intrinsics.checkNotNullExpressionValue(displayMealPeriods, "getDisplayMealPeriods(...)");
                for (Map.Entry<String, String> entry : displayMealPeriods.entrySet()) {
                    entry.getKey();
                    String value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    arrayList.add(new DiningRotationTimeTextRM("", value, false, 4, null));
                }
                cardWithHoursAndCtaView.setTimesArray(arrayList);
            }
        }
        cardWithHoursAndCtaView.setTitle(string);
        String string2 = context.getResources().getString(R$string.view_menus);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        cardWithHoursAndCtaView.setTitleCTA(string2);
        if (venueOperatingHours.getMenus().size() > 0) {
            cardWithHoursAndCtaView.hideMenuCTA(false);
        } else {
            cardWithHoursAndCtaView.hideMenuCTA(true);
        }
        cardWithHoursAndCtaView.setOnMenuCTAClick(new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.viewholder.MealsDisplayMenuCtaViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MealsDisplayMenuCtaViewHolder.bind$lambda$0(venueOperatingHours, this, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0(VenueOperatingHours venueOperatingHours, MealsDisplayMenuCtaViewHolder mealsDisplayMenuCtaViewHolder, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (venueOperatingHours.getMenus().size() > 0) {
            mealsDisplayMenuCtaViewHolder.listener.onDiningViewMenuClicked(venueOperatingHours.getMenus(), venueOperatingHours.getScheduleTimeId(), venueOperatingHours.getMealPeriodType(), venueOperatingHours.getMealPeriod());
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.common.view.CardWithHoursAndCtaView.CardWithHoursAndCtaViewListener
    public void navigateToLearnMore() {
        this.listener.navigateToLearnMore();
    }
}
