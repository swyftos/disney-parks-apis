package com.disney.wdpro.ticketsandpasses.linking;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.EntitlementLinkingActivity;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingIntentLauncher {

    public static class LinkingActivityIntentBuilder {
        private Context context;
        private LinkingEntitlement entitlement;
        private NavigationEntry<?> exitNavigation;
        private ArrayList<String> guestIds;
        private boolean isAlphaNumericKeyboard;
        private boolean isFriendsAndFamilyAssignAvailable;
        private boolean isFromScannerFlow;
        private boolean isRoomWithTicketsLinkingAvailable;
        private Class<?> startingClass;

        public LinkingActivityIntentBuilder(Context context) {
            this.context = context;
        }

        public Intent build() {
            Intent intent = new Intent(this.context, (Class<?>) EntitlementLinkingActivity.class);
            intent.putExtra(EntitlementLinkingConstants.KEY_IS_ROOM_TICKETS_LINKING_AVAILABLE, this.isRoomWithTicketsLinkingAvailable);
            intent.putExtra(EntitlementLinkingConstants.KEY_IS_ALPHANUMERIC_KEYBOARD_AVAILABLE, this.isAlphaNumericKeyboard);
            intent.putExtra(EntitlementLinkingConstants.KEY_IS_FRIENDS_AND_FAMILY_ASSIGN_AVAILABLE, this.isFriendsAndFamilyAssignAvailable);
            intent.putExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS, this.startingClass);
            intent.putExtra("entitlement", this.entitlement);
            intent.putExtra(EntitlementLinkingConstants.KEY_LINKING_IS_FROM_SCANNER_FLOW, this.isFromScannerFlow);
            intent.putStringArrayListExtra(EntitlementLinkingConstants.GUEST_IDS, this.guestIds);
            NavigationEntry<?> navigationEntry = this.exitNavigation;
            if (navigationEntry != null) {
                intent.putExtra(EntitlementLinkingConstants.KEY_EXIT_NAVIGATION, (Parcelable) navigationEntry);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        public LinkingActivityIntentBuilder withAlphaNumericKeyboard() {
            this.isAlphaNumericKeyboard = true;
            return this;
        }

        public LinkingActivityIntentBuilder withEntitlement(LinkingEntitlement linkingEntitlement) {
            this.entitlement = linkingEntitlement;
            return this;
        }

        public LinkingActivityIntentBuilder withExitNavigation(NavigationEntry<?> navigationEntry) {
            this.exitNavigation = navigationEntry;
            return this;
        }

        public LinkingActivityIntentBuilder withFriendsAndFamilyAssign() {
            this.isFriendsAndFamilyAssignAvailable = true;
            return this;
        }

        public LinkingActivityIntentBuilder withGuestIds(ArrayList<String> arrayList) {
            this.guestIds = arrayList;
            return this;
        }

        public LinkingActivityIntentBuilder withRoomTicketsLinkingFeature() {
            this.isRoomWithTicketsLinkingAvailable = true;
            return this;
        }

        public LinkingActivityIntentBuilder withScannerFlow(boolean z) {
            this.isFromScannerFlow = z;
            return this;
        }

        public LinkingActivityIntentBuilder withStartingClass(Class<?> cls) {
            this.startingClass = cls;
            return this;
        }
    }
}
