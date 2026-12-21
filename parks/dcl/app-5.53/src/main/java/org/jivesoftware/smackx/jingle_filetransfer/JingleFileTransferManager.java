package org.jivesoftware.smackx.jingle_filetransfer;

import java.util.WeakHashMap;
import org.jivesoftware.smack.Manager;
import org.jivesoftware.smack.XMPPConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class JingleFileTransferManager extends Manager {
    private static final WeakHashMap<XMPPConnection, JingleFileTransferManager> INSTANCES = new WeakHashMap<>();

    private JingleFileTransferManager(XMPPConnection xMPPConnection) {
        super(xMPPConnection);
    }

    public static synchronized JingleFileTransferManager getInstanceFor(XMPPConnection xMPPConnection) {
        JingleFileTransferManager jingleFileTransferManager;
        WeakHashMap<XMPPConnection, JingleFileTransferManager> weakHashMap = INSTANCES;
        jingleFileTransferManager = weakHashMap.get(xMPPConnection);
        if (jingleFileTransferManager == null) {
            jingleFileTransferManager = new JingleFileTransferManager(xMPPConnection);
            weakHashMap.put(xMPPConnection, jingleFileTransferManager);
        }
        return jingleFileTransferManager;
    }
}
