package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.ViewGroup;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.adapters.delegates.viewholder.MealsDisplayMenuCtaViewHolder;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MealsDisplayMenuCtaDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/disney/cruise/disneycruise/adapters/delegates/viewholder/MealsDisplayMenuCtaViewHolder;", "", "Lcom/disney/cruise/disneycruise/model/VenueOperatingHours;", "listener", "Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "venueOperatingHoursList", "DiningCtaListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MealsDisplayMenuCtaDelegate implements Delegate<MealsDisplayMenuCtaViewHolder, List<? extends VenueOperatingHours>> {
    private final DiningCtaListener listener;

    /* JADX INFO: compiled from: MealsDisplayMenuCtaDelegate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/MealsDisplayMenuCtaDelegate$DiningCtaListener;", "", "onDiningViewMenuClicked", "", "menus", "", "", "scheduleTimeId", "mealPeriodType", "mealPeriod", "navigateToLearnMore", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface DiningCtaListener {
        void navigateToLearnMore();

        void onDiningViewMenuClicked(List<String> menus, String scheduleTimeId, String mealPeriodType, String mealPeriod);
    }

    public MealsDisplayMenuCtaDelegate(DiningCtaListener diningCtaListener) {
        Intrinsics.checkNotNullParameter(diningCtaListener, "listener");
        this.listener = diningCtaListener;
    }

    public MealsDisplayMenuCtaViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MealsDisplayMenuCtaViewHolder(parent, this.listener);
    }

    public void onBindViewHolder(MealsDisplayMenuCtaViewHolder holder, List<? extends VenueOperatingHours> venueOperatingHoursList) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(venueOperatingHoursList, "venueOperatingHoursList");
        holder.bind(venueOperatingHoursList);
    }
}
