package org.jivesoftware.smackx.pubsub;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public enum ConfigureNodeFields {
    access_model,
    body_xslt,
    collection,
    dataform_xslt,
    deliver_payloads,
    itemreply,
    children_association_policy,
    children_association_whitelist,
    children,
    children_max,
    max_items,
    max_payload_size,
    node_type,
    notify_config,
    notify_delete,
    notify_retract,
    notification_type,
    persist_items,
    presence_based_delivery,
    publish_model,
    roster_groups_allowed,
    subscribe,
    title,
    type;

    public String getFieldName() {
        return "pubsub#" + toString();
    }
}
