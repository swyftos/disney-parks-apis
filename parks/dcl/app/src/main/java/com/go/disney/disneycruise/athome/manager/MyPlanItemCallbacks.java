package com.go.disney.disneycruise.athome.manager;

import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface MyPlanItemCallbacks {
    void cancelConfirmationDialog(String eventId);

    void onAddOrExploreActivitiesClicked(ArrayList<ActionItem> actionItems, String date, String shipCode, String portCode, int label, String portName, boolean isAddActivityBookingCta);

    void onCancelActivity(String response);

    void onCancelActivityClicked(String eventId, int itemPosition, String name);
}
