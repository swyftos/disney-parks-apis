package com.disney.wdpro.eservices_ui.resort.mvp.view;

import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\"\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH&J6\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J&\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u0018\u001a\u00020\tH&J\b\u0010\u0019\u001a\u00020\tH&J\u0012\u0010\u001a\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u001b\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\u0012\u0010\u001c\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u001d\u001a\u00020\tH&J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomNumberView;", "", "shouldSendAccessibilityEvent", "", "getShouldSendAccessibilityEvent", "()Ljava/lang/Boolean;", "setShouldSendAccessibilityEvent", "(Ljava/lang/Boolean;)V", "showCheckBackLaterView", "", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$FacilityRoomNumberViewHolder;", "roomIndex", "", "totalRooms", "showCheckBackLaterMultiRoomView", "showMultiRoomNumberView", "roomNumber", "", "roomLocation", "showSingleRoomNumberView", "showRoomNumberCTA", "parentView", "Landroid/view/ViewGroup;", "hideRoomNumberCTA", "showLoading", "hideLoading", "animateLayoutHeightChange", "animateRoomNumberView", "onSeeRoomNumberPressed", "isShowingMultipleRooms", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortRoomNumberView {
    void animateLayoutHeightChange(@Nullable ViewGroup parentView);

    void animateRoomNumberView(@Nullable ViewGroup parentView);

    @Nullable
    Boolean getShouldSendAccessibilityEvent();

    void hideLoading(@Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder);

    void hideRoomNumberCTA();

    boolean isShowingMultipleRooms(@Nullable ViewGroup parentView);

    void onSeeRoomNumberPressed();

    void setShouldSendAccessibilityEvent(@Nullable Boolean bool);

    void showCheckBackLaterMultiRoomView(@Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder, int totalRooms);

    void showCheckBackLaterView(@Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder);

    void showCheckBackLaterView(@Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder, int roomIndex, int totalRooms);

    void showLoading();

    void showMultiRoomNumberView(@Nullable String roomNumber, @Nullable String roomLocation, @Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder, int roomIndex, int totalRooms);

    void showRoomNumberCTA(@Nullable ViewGroup parentView);

    void showSingleRoomNumberView(@Nullable String roomNumber, @Nullable String roomLocation, @Nullable ResortRoomNumberAdapter.FacilityRoomNumberViewHolder holder);
}
