package com.disney.wdpro.eservices_ui.olci.utils;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/NotificationAnalyticsUtils;", "", "<init>", "()V", "getActionToSend", "", "prevEmailNotification", "newEmailNotification", "prevMobileNotification", "newMobileNotification", "getNotificationValueOptin", "", "notificationValue", "isNotificationValueRemoved", "", "prevNotificationValue", "newNotificationValue", "isSameNotificationValue", "isNotificationValueAdded", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NotificationAnalyticsUtils {
    public static final int $stable = 0;

    @Inject
    public NotificationAnalyticsUtils() {
    }

    @Nullable
    public String getActionToSend(@Nullable String prevEmailNotification, @Nullable String newEmailNotification, @Nullable String prevMobileNotification, @Nullable String newMobileNotification) {
        if (isSameNotificationValue(prevEmailNotification, newEmailNotification) && isSameNotificationValue(prevMobileNotification, newMobileNotification)) {
            return null;
        }
        if (isNotificationValueAdded(prevEmailNotification, newEmailNotification) && isSameNotificationValue(prevMobileNotification, newMobileNotification)) {
            return OlciAnalyticsUtils.ADDED_EMAIL_ACTION;
        }
        if (isNotificationValueAdded(prevMobileNotification, newMobileNotification) && isSameNotificationValue(prevEmailNotification, newEmailNotification)) {
            return OlciAnalyticsUtils.ADDED_MOBILE_ACTION;
        }
        if (isNotificationValueRemoved(prevEmailNotification, newEmailNotification) && isSameNotificationValue(prevMobileNotification, newMobileNotification)) {
            return OlciAnalyticsUtils.REMOVED_EMAIL_ACTION;
        }
        if (isNotificationValueRemoved(prevMobileNotification, newMobileNotification) && isSameNotificationValue(prevEmailNotification, newEmailNotification)) {
            return OlciAnalyticsUtils.REMOVED_MOBILE_ACTION;
        }
        if (isSameNotificationValue(prevEmailNotification, newEmailNotification) || !isSameNotificationValue(prevMobileNotification, newMobileNotification)) {
            return (isSameNotificationValue(prevMobileNotification, newMobileNotification) || !isSameNotificationValue(prevEmailNotification, newEmailNotification)) ? OlciAnalyticsUtils.EDITED_BOTH_ACTION : OlciAnalyticsUtils.EDITED_MOBILE_ACTION;
        }
        return OlciAnalyticsUtils.EDITED_EMAIL_ACTION;
    }

    public int getNotificationValueOptin(@Nullable String notificationValue) {
        return 1 ^ ((notificationValue == null || notificationValue.length() == 0) ? 1 : 0);
    }

    public boolean isNotificationValueAdded(@Nullable String prevNotificationValue, @Nullable String newNotificationValue) {
        return ((prevNotificationValue != null && prevNotificationValue.length() != 0) || newNotificationValue == null || newNotificationValue.length() == 0) ? false : true;
    }

    public boolean isNotificationValueRemoved(@Nullable String prevNotificationValue, @Nullable String newNotificationValue) {
        if (prevNotificationValue == null || prevNotificationValue.length() == 0) {
            return false;
        }
        return newNotificationValue == null || newNotificationValue.length() == 0;
    }

    public boolean isSameNotificationValue(@Nullable String prevNotificationValue, @Nullable String newNotificationValue) {
        return prevNotificationValue != null && Intrinsics.areEqual(prevNotificationValue, newNotificationValue);
    }
}
