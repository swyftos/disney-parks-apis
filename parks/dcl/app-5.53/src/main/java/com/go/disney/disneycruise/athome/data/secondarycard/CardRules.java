package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface CardRules {
    public static final int DECLINED = R.string.declined;
    public static final int PARTIAL_PURCHASE = R.string.partial_purchased;
    public static final int PARTIAL_COVERAGE = R.string.partial_coverage;
    public static final int PURCHASED = R.string.purchased;
    public static final int NOT_AVAILABLE = R.string.not_available;
    public static final int NIL = R.string.empty_string;

    default ContentCardDetail getAcknowledgedCardDetails() {
        return null;
    }

    int[] getActionStrings();

    int getCloseString();

    String getConfirmationNo();

    default int getCoveredGuestCount() {
        return -1;
    }

    default ContentCardDetail getDashboardCardDetails() {
        return null;
    }

    int getDescription();

    int[] getOpenAcknowledgedData();

    int getOpenString();

    int getTitleStatus();

    default int getTotalGuestCount() {
        return -1;
    }

    boolean isClosed();

    default boolean isDineModifiable() {
        return true;
    }

    default boolean isDiningWaitlist() {
        return false;
    }

    default boolean isPrepaidGratuityCard() {
        return false;
    }

    default boolean isSpecialRequestOrService() {
        return false;
    }

    default boolean showOneAction() {
        return false;
    }

    default String getDescriptionAsString() {
        return Integer.toString(getDescription());
    }

    default List<AssemblyButtonModel> getActions() {
        return new ArrayList();
    }

    default String getTitle() {
        return "";
    }

    default String getTitleAcknowledge() {
        return "";
    }
}
