package org.jivesoftware.smackx.pubsub;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public enum SubscribeOptionFields {
    deliver,
    digest,
    digest_frequency,
    expire,
    include_body,
    show_values,
    subscription_type,
    subscription_depth;

    public String getFieldName() {
        if (this == show_values) {
            return "pubsub#" + toString().replace('_', '-');
        }
        return "pubsub#" + toString();
    }

    public static SubscribeOptionFields valueOfFromElement(String str) {
        String strSubstring = str.substring(str.lastIndexOf(36));
        if ("show-values".equals(strSubstring)) {
            return show_values;
        }
        return valueOf(strSubstring);
    }
}
