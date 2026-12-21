package com.go.disney.disneycruise.athome.manager;

import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface MyPlanItemCallbacks {
    void cancelConfirmationDialog(String eventId);

    void onAddOrExploreActivitiesClicked(ArrayList<ActionItem> actionItems, String date, String shipCode, String portCode, int label, String portName, boolean isAddActivityBookingCta);

    void onCancelActivity(String response);

    void onCancelActivityClicked(String eventId, int itemPosition, String name);
}
