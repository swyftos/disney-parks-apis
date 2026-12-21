package com.go.disney.flutter.listeners;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContextualDashboardListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011H&¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0004J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u001bH&¢\u0006\u0004\b\u001e\u0010\u001dJ\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u001bH&¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\rH&¢\u0006\u0004\b!\u0010\u0010J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH&¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010$\u001a\u00020#H&¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/go/disney/flutter/listeners/ContextualDashboardListener;", "", "", "initComponents", "()V", "", "messages", "updateChatMessages", "(I)V", "", "time", "updateTime", "(Ljava/lang/String;)V", "", "state", "updateTimeState", "(Z)V", "", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", "list", "updateSpotlight", "(Ljava/util/List;)V", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "updateItinerary", "updateMyPlansUi", "updateSpotlightUi", "nativeReady", "Landroidx/lifecycle/LiveData;", "getChatCount", "()Landroidx/lifecycle/LiveData;", "getSpotlightItemsListLiveData", "getItineraryItemsListLiveData", "showBanner", "updateIsShowBanner", "getIsShowBanner", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "getContextualDashboardSharedPreferences", "()Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ContextualDashboardListener {
    LiveData<Integer> getChatCount();

    ContextualDashboardPreferences getContextualDashboardSharedPreferences();

    LiveData<Boolean> getIsShowBanner();

    LiveData<List<MyPlansFlutterData>> getItineraryItemsListLiveData();

    LiveData<List<SpotlightItem>> getSpotlightItemsListLiveData();

    void initComponents();

    void nativeReady();

    void updateChatMessages(int messages);

    void updateIsShowBanner(boolean showBanner);

    void updateItinerary(List<MyPlansFlutterData> list);

    void updateMyPlansUi();

    void updateSpotlight(List<? extends SpotlightItem> list);

    void updateSpotlightUi();

    void updateTime(String time);

    void updateTimeState(boolean state);
}
