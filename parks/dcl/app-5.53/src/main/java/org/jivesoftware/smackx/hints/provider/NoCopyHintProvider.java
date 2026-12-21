package org.jivesoftware.smackx.hints.provider;

import org.jivesoftware.smackx.hints.element.NoCopyHint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class NoCopyHintProvider extends MessageProcessingHintProvider<NoCopyHint> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jivesoftware.smackx.hints.provider.MessageProcessingHintProvider
    public NoCopyHint getHint() {
        return NoCopyHint.INSTANCE;
    }
}
