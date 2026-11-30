package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesLifecycleResponseListener extends ExtensionListener {
    protected MobileServicesLifecycleResponseListener(ExtensionApi extensionApi, String str, String str2) {
        super(extensionApi, str, str2);
    }

    public void hear(Event event) {
        getParentExtension().handleLifecycleResponseEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MobileServicesExtension getParentExtension() {
        return (MobileServicesExtension) super.getParentExtension();
    }
}
