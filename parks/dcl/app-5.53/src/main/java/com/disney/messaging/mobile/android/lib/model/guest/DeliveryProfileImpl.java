package com.disney.messaging.mobile.android.lib.model.guest;

import com.disney.messaging.mobile.android.lib.util.AddressBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeliveryProfileImpl implements DeliveryProfile {
    private Address address;
    private Map<String, String> buProperties;
    private transient boolean current;
    private String id;
    List<String> tags;
    private boolean enabled = true;
    private List<Subscription> memberships = new ArrayList();

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public Address getAddress() {
        return this.address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public List<Subscription> getMemberships() {
        return this.memberships;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public Subscription getMembership(String str) {
        List<Subscription> list = this.memberships;
        if (list == null) {
            return null;
        }
        for (Subscription subscription : list) {
            if (subscription.getRecipientListId().equals(str)) {
                return subscription;
            }
        }
        return null;
    }

    public void setCurrentDevice(String str) {
        this.current = str.equals(this.address.getDeviceId());
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public boolean isCurrent() {
        return this.current;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public String getDeviceId() {
        return getAddress().getDeviceId();
    }

    public String getInboxDomainId() {
        if (getAddress() == null || getAddress().getAttributes() == null) {
            return null;
        }
        return getAddress().getAttributes().get(AddressBuilder.Attr.inboxDomainId.name());
    }

    public void addMembership(Subscription subscription) {
        getMemberships().add(subscription);
    }

    public void removeMembership(String str) {
        Subscription subscriptionFindMembershipBy = findMembershipBy(str);
        if (subscriptionFindMembershipBy != null) {
            getMemberships().remove(subscriptionFindMembershipBy);
        }
    }

    private Subscription findMembershipBy(String str) {
        for (Subscription subscription : this.memberships) {
            String recipientListId = subscription.getRecipientListId();
            if (recipientListId != null && recipientListId.equals(str)) {
                return subscription;
            }
        }
        return null;
    }

    public void setBuProperties(Map<String, String> map) {
        this.buProperties = map;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile
    public boolean hasInboxDomainId(String str) {
        return str.equals(getInboxDomainId());
    }
}
