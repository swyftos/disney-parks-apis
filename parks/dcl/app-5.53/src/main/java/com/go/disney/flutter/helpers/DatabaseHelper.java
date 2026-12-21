package com.go.disney.flutter.helpers;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DatabaseHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u0005H&J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H&¨\u0006\u0013"}, d2 = {"Lcom/go/disney/flutter/helpers/DatabaseHelper;", "", "getSpotLightItems", "", "getSpotlightItemsList", "Landroidx/lifecycle/LiveData;", "", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", "getItineraryItems", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getItineraryItemsList", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "removeFavoritePlan", "", "deletedPlanFlutterId", "", "addFavoritePlan", "favoritePlanFlutterId", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DatabaseHelper {
    boolean addFavoritePlan(String favoritePlanFlutterId);

    void getItineraryItems(RemoteConfig remoteConfig);

    LiveData<List<MyPlansFlutterData>> getItineraryItemsList();

    void getSpotLightItems();

    LiveData<List<SpotlightItem>> getSpotlightItemsList();

    boolean removeFavoritePlan(String deletedPlanFlutterId);
}
