package org.jivesoftware.smackx.json.provider;

import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JsonExtensionProvider extends AbstractJsonExtensionProvider<JsonPacketExtension> {
    @Override // org.jivesoftware.smackx.json.provider.AbstractJsonExtensionProvider
    public JsonPacketExtension from(String str) {
        return new JsonPacketExtension(str);
    }
}
