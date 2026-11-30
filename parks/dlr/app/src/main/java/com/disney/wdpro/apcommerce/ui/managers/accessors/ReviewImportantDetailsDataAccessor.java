package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.ReviewImportantDetailsPolicyItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ReviewImportantDetailsDataAccessor {
    List<ReviewImportantDetailsPolicyItem> getReviewImportantDetailsPolicies();

    boolean hasReviewedImportantDetails();

    boolean isResidentCheckboxAccepted();

    boolean isReviewImportantDetailsAccepted();

    void setImportantDetailsReviewed(boolean z);

    void setResidentCheckboxAccepted(boolean z);

    void setReviewImportantDetailsAccepted(boolean z);
}
