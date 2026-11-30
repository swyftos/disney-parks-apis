package com.disney.wdpro.ticketsandpasses.utils;

import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.google.common.base.l;
import com.google.common.base.y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes29.dex */
public class EntitlementOwnershipHelper {
    private static String getGuestFullName(Entitlement entitlement) {
        if (entitlement instanceof TicketEntitlement) {
            return ((TicketEntitlement) entitlement).getGuestFullName();
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return ((AnnualPassEntitlement) entitlement).getGuestFullName();
        }
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return ((MainEntrancePassEntitlement) entitlement).getGuestFullName();
        }
        return null;
    }

    private static boolean isManagedByLoggedInGuest(Entitlement entitlement, String str, List<UIFriend> list) {
        if (list == null) {
            return !entitlement.isShared() || str.equals(entitlement.getGuestId());
        }
        Iterator<UIFriend> it = list.iterator();
        while (it.hasNext()) {
            UIManagedFriend uIManagedFriend = (UIFriend) it.next();
            if ((uIManagedFriend instanceof UIManagedFriend) && l.k(StringUtilsKt.DELIMITER).l().g(uIManagedFriend.getFirstName(), uIManagedFriend.getLastName(), new Object[0]).equals(getGuestFullName(entitlement)) && uIManagedFriend.isManagedByMe()) {
                return true;
            }
        }
        return false;
    }

    private static boolean isOwnedByLoggedInGuest(Entitlement entitlement, String str, Profile profile) {
        String strG = "";
        if (profile != null && profile.getName() != null) {
            strG = l.k(StringUtilsKt.DELIMITER).l().g(profile.getName().getFirstName().g(""), profile.getName().getLastName().g(""), new Object[0]);
        }
        return strG.equals(getGuestFullName(entitlement)) && str.equals(isPackageTicket(entitlement) ? entitlement.getOwnerId() : entitlement.getGuestId());
    }

    public static boolean isOwnedOrManagedByLoggedInGuest(Entitlement entitlement, String str, Profile profile, List<UIFriend> list) {
        return isOwnedByLoggedInGuest(entitlement, str, profile) || isManagedByLoggedInGuest(entitlement, str, list);
    }

    private static boolean isPackageTicket(Entitlement entitlement) {
        return y.b(entitlement.getEntitlementId()) || entitlement.getEntitlementId().trim().length() == 0;
    }
}
