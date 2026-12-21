package com.disney.messaging.mobile.android.lib.model.guest.impl;

import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.disney.messaging.mobile.android.lib.model.guest.ExternalIdType;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class GuestImpl implements Guest {
    private String buCreativeLabel;
    private Map<String, String> buProperties;
    private List<DeliveryProfileImpl> deliveryProfiles = new ArrayList();
    private String externalId;
    private ExternalIdType externalIdType;
    private String languagePref;
    private List<String> tags;

    @Override // com.disney.messaging.mobile.android.lib.model.guest.Guest
    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public void setLanguagePref(String str) {
        this.languagePref = str;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.Guest
    public List<DeliveryProfile> getDeliveryProfiles() {
        ArrayList arrayList = new ArrayList(this.deliveryProfiles.size());
        Iterator<DeliveryProfileImpl> it = this.deliveryProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void addDeliveryProfile(DeliveryProfileImpl deliveryProfileImpl) {
        if (this.deliveryProfiles == null) {
            this.deliveryProfiles = new ArrayList();
        }
        this.deliveryProfiles.add(deliveryProfileImpl);
    }

    public void setCurrentDevice(String str) {
        if (str == null) {
            return;
        }
        Iterator<DeliveryProfileImpl> it = this.deliveryProfiles.iterator();
        while (it.hasNext()) {
            it.next().setCurrentDevice(str);
        }
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.Guest
    public DeliveryProfile getCurrentGcmProfile() {
        for (DeliveryProfileImpl deliveryProfileImpl : this.deliveryProfiles) {
            if (deliveryProfileImpl.isCurrent()) {
                return deliveryProfileImpl;
            }
        }
        return null;
    }

    public DeliveryProfile getProfileThatContainsDeviceId(String str) {
        for (DeliveryProfileImpl deliveryProfileImpl : this.deliveryProfiles) {
            String deviceId = deliveryProfileImpl.getDeviceId();
            if (deviceId != null && deviceId.equals(str)) {
                return deliveryProfileImpl;
            }
        }
        return null;
    }

    @Override // com.disney.messaging.mobile.android.lib.model.guest.Guest
    public DeliveryProfileImpl findProfileBy(String str) {
        for (DeliveryProfileImpl deliveryProfileImpl : this.deliveryProfiles) {
            String id = deliveryProfileImpl.getId();
            if (id != null && id.equals(str)) {
                return deliveryProfileImpl;
            }
        }
        return null;
    }

    public void enableProfile(String str) {
        enableDisableProfile(str, true);
    }

    public void disableProfile(String str) {
        enableDisableProfile(str, false);
    }

    private void enableDisableProfile(String str, boolean z) {
        DeliveryProfileImpl deliveryProfileImplFindProfileBy = findProfileBy(str);
        if (deliveryProfileImplFindProfileBy != null) {
            deliveryProfileImplFindProfileBy.setEnabled(z);
        }
    }

    public boolean hasInboxProfileForDomainId(String str) {
        Iterator<DeliveryProfileImpl> it = this.deliveryProfiles.iterator();
        while (it.hasNext()) {
            if (it.next().hasInboxDomainId(str)) {
                return true;
            }
        }
        return false;
    }

    public void setBuProperties(Map<String, String> map) {
        this.buProperties = map;
    }

    public void setBuCreativeLabel(String str) {
        this.buCreativeLabel = str;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public void setExternalIdType(ExternalIdType externalIdType) {
        this.externalIdType = externalIdType;
    }
}
