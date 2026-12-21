package org.jivesoftware.smackx.caps;

import org.jivesoftware.smack.packet.PresenceBuilder;
import org.jivesoftware.smack.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final /* synthetic */ class EntityCapsManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ EntityCapsManager f$0;

    public /* synthetic */ EntityCapsManager$$ExternalSyntheticLambda0(EntityCapsManager entityCapsManager) {
        this.f$0 = entityCapsManager;
    }

    @Override // org.jivesoftware.smack.util.Consumer
    public final void accept(Object obj) {
        this.f$0.addCapsExtension((PresenceBuilder) obj);
    }
}
