package com.disney.wdpro.ticketcommerce.ui.viewitems;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import java.util.Comparator;

/* JADX INFO: loaded from: classes28.dex */
public class SelectableGuestItem implements g {
    private String age;
    private String avatarURL;
    private boolean checked;
    private boolean enabled;
    private final String entitlementId;
    private String firstName;
    private String lastName;
    private boolean loggedInUser;
    private boolean showAvatar;
    private boolean showFade;

    public static class Builder {
        private String age;
        private String avatarURL;
        private boolean checked;
        private boolean enabled;
        private String entitlementId;
        private String firstName;
        private String lastName;
        private boolean loggedInUser;
        private boolean showAvatar;
        private boolean showFade;

        public Builder(String str, String str2, String str3, String str4) {
            this.entitlementId = str;
            this.firstName = str2;
            this.lastName = str3;
            this.age = str4;
        }

        public SelectableGuestItem build() {
            return new SelectableGuestItem(this);
        }

        public Builder setAvatarURL(String str) {
            this.avatarURL = str;
            return this;
        }

        public Builder setChecked(boolean z) {
            this.checked = z;
            return this;
        }

        public Builder setEnabled(boolean z) {
            this.enabled = z;
            return this;
        }

        public Builder setLoggedInUser(boolean z) {
            this.loggedInUser = z;
            return this;
        }

        public Builder setShowAvatar(boolean z) {
            this.showAvatar = z;
            return this;
        }

        public Builder setShowFade(boolean z) {
            this.showFade = z;
            return this;
        }
    }

    public SelectableGuestItem(Builder builder) {
        this.entitlementId = builder.entitlementId;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.avatarURL = builder.avatarURL;
        this.loggedInUser = builder.loggedInUser;
        this.enabled = builder.enabled;
        this.checked = builder.checked;
        this.showAvatar = builder.showAvatar;
        this.showFade = builder.showFade;
    }

    public static /* synthetic */ int a(SelectableGuestItem selectableGuestItem, SelectableGuestItem selectableGuestItem2) {
        if (selectableGuestItem.isLoggedInUser() && !selectableGuestItem2.isLoggedInUser()) {
            return -1;
        }
        if (!selectableGuestItem2.isLoggedInUser() || selectableGuestItem.isLoggedInUser()) {
            return selectableGuestItem.getFullName().compareToIgnoreCase(selectableGuestItem2.getFullName());
        }
        return 1;
    }

    public static Comparator<SelectableGuestItem> getGuestItemComparator() {
        return new Comparator() { // from class: h90.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SelectableGuestItem.a((SelectableGuestItem) obj, (SelectableGuestItem) obj2);
            }
        };
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SelectableGuestItem)) {
            return false;
        }
        SelectableGuestItem selectableGuestItem = (SelectableGuestItem) obj;
        return this.entitlementId.equals(selectableGuestItem.getEntitlementId()) && this.firstName.equals(selectableGuestItem.getFirstName()) && this.lastName.equals(selectableGuestItem.getLastName()) && this.age.equals(selectableGuestItem.getAge());
    }

    public String getAge() {
        return this.age;
    }

    public String getAvatarURL() {
        return this.avatarURL;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public int getViewType() {
        return RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isLoggedInUser() {
        return this.loggedInUser;
    }

    public boolean isShowAvatar() {
        return this.showAvatar;
    }

    public boolean isShowFade() {
        return this.showFade;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setShowFade(boolean z) {
        this.showFade = z;
    }
}
