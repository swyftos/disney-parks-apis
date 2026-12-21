package org.jivesoftware.smackx.disco.packet;

import java.util.List;
import org.jivesoftware.smack.packet.IqView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface DiscoverInfoView extends IqView {
    List<DiscoverInfo.Feature> getFeatures();

    List<DiscoverInfo.Identity> getIdentities();

    String getNode();
}
