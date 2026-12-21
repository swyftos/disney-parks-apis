package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class IdentityProperties {
    private static final String LOG_SOURCE = "IdentityProperties";
    private static final List<String> reservedNamespaces = Arrays.asList("ECID", "GAID", "IDFA");
    private final IdentityMap identityMap;

    IdentityProperties() {
        this.identityMap = new IdentityMap();
    }

    IdentityProperties(Map<String, Object> map) {
        IdentityMap identityMapFromXDMMap = IdentityMap.fromXDMMap(map);
        this.identityMap = identityMapFromXDMMap == null ? new IdentityMap() : identityMapFromXDMMap;
    }

    String getAdId() {
        List<IdentityItem> identityItemsForNamespace = this.identityMap.getIdentityItemsForNamespace("GAID");
        if (Utils.isNullOrEmpty(identityItemsForNamespace) || identityItemsForNamespace.get(0) == null) {
            return null;
        }
        return identityItemsForNamespace.get(0).getId();
    }

    void setAdId(String str) {
        String adId = getAdId();
        if (adId != null && !adId.equalsIgnoreCase(str)) {
            this.identityMap.removeItem(new IdentityItem(adId), "GAID");
        }
        if (StringUtils.isNullOrEmpty(str)) {
            return;
        }
        this.identityMap.addItem(new IdentityItem(str, AuthenticatedState.AMBIGUOUS, false), "GAID");
    }

    void setECID(ECID ecid) {
        ECID ecid2 = getECID();
        if (ecid2 != null) {
            this.identityMap.removeItem(new IdentityItem(ecid2.toString()), "ECID");
        }
        if (ecid == null) {
            setECIDSecondary(null);
            this.identityMap.clearItemsForNamespace("ECID");
        } else {
            this.identityMap.addItem(new IdentityItem(ecid.toString(), AuthenticatedState.AMBIGUOUS, false), "ECID", true);
        }
    }

    ECID getECID() {
        List<IdentityItem> identityItemsForNamespace = this.identityMap.getIdentityItemsForNamespace("ECID");
        if (identityItemsForNamespace == null || identityItemsForNamespace.isEmpty() || identityItemsForNamespace.get(0) == null || StringUtils.isNullOrEmpty(identityItemsForNamespace.get(0).getId())) {
            return null;
        }
        return new ECID(identityItemsForNamespace.get(0).getId());
    }

    void setECIDSecondary(ECID ecid) {
        ECID eCIDSecondary = getECIDSecondary();
        if (eCIDSecondary != null) {
            this.identityMap.removeItem(new IdentityItem(eCIDSecondary.toString()), "ECID");
        }
        if (getECID() == null) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Cannot set secondary ECID value as no primary ECID exists.", new Object[0]);
        } else if (ecid != null) {
            this.identityMap.addItem(new IdentityItem(ecid.toString(), AuthenticatedState.AMBIGUOUS, false), "ECID");
        }
    }

    ECID getECIDSecondary() {
        List<IdentityItem> identityItemsForNamespace = this.identityMap.getIdentityItemsForNamespace("ECID");
        if (identityItemsForNamespace == null || identityItemsForNamespace.size() <= 1 || identityItemsForNamespace.get(1) == null || StringUtils.isNullOrEmpty(identityItemsForNamespace.get(1).getId())) {
            return null;
        }
        return new ECID(identityItemsForNamespace.get(1).getId());
    }

    void updateCustomerIdentifiers(IdentityMap identityMap) {
        removeIdentitiesWithReservedNamespaces(identityMap);
        this.identityMap.merge(identityMap);
    }

    void removeCustomerIdentifiers(IdentityMap identityMap) {
        removeIdentitiesWithReservedNamespaces(identityMap);
        this.identityMap.remove(identityMap);
    }

    Map<String, Object> toXDMData() {
        return toXDMData(false);
    }

    Map<String, Object> toXDMData(boolean z) {
        return this.identityMap.asXDMMap(z);
    }

    private void removeIdentitiesWithReservedNamespaces(IdentityMap identityMap) {
        for (String str : reservedNamespaces) {
            if (identityMap.clearItemsForNamespace(str)) {
                if (str.equalsIgnoreCase("GAID") || str.equalsIgnoreCase("IDFA")) {
                    Log.debug("EdgeIdentity", LOG_SOURCE, String.format("Operation not allowed for namespace %s; use MobileCore.setAdvertisingIdentifier instead.", str), new Object[0]);
                } else {
                    Log.debug("EdgeIdentity", LOG_SOURCE, String.format("Updating/Removing identifiers in namespace %s is not allowed.", str), new Object[0]);
                }
            }
        }
    }
}
