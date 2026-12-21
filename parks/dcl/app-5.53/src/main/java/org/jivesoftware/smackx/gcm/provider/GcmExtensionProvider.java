package org.jivesoftware.smackx.gcm.provider;

import org.jivesoftware.smackx.gcm.packet.GcmPacketExtension;
import org.jivesoftware.smackx.json.provider.AbstractJsonExtensionProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class GcmExtensionProvider extends AbstractJsonExtensionProvider<GcmPacketExtension> {
    @Override // org.jivesoftware.smackx.json.provider.AbstractJsonExtensionProvider
    public GcmPacketExtension from(String str) {
        return new GcmPacketExtension(str);
    }
}
