package com.disney.messaging.mobile.android.lib.util;

import com.disney.messaging.mobile.android.lib.model.guest.Address;
import com.disney.messaging.mobile.android.lib.model.guest.Channel;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AddressBuilder {

    public enum Attr {
        mdn,
        deviceId,
        emailAddress,
        applicationId,
        applicationToken,
        inboxDomainId,
        guestId
    }

    public static AttrPair attr(Attr attr, String str) {
        return new AttrPair(attr, str);
    }

    public static Address newAddress(Channel channel, AttrPair... attrPairArr) {
        HashMap map = new HashMap();
        for (AttrPair attrPair : attrPairArr) {
            map.put(attrPair.key.name(), attrPair.value);
        }
        Address address = new Address();
        address.setAttributes(map);
        address.setChannel(channel);
        return address;
    }

    public static class AttrPair {
        final Attr key;
        final String value;

        public AttrPair(Attr attr, String str) {
            this.key = attr;
            this.value = str;
        }
    }
}
