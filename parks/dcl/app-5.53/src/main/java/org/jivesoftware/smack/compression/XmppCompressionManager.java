package org.jivesoftware.smack.compression;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jivesoftware.smack.compress.packet.Compress;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmppCompressionManager {
    private static final List<XmppCompressionFactory> xmppCompressionFactories = new ArrayList(4);

    public static XmppCompressionFactory registerXmppCompressionFactory(XmppCompressionFactory xmppCompressionFactory) {
        XmppCompressionFactory next;
        String compressionMethod = xmppCompressionFactory.getCompressionMethod();
        List<XmppCompressionFactory> list = xmppCompressionFactories;
        synchronized (list) {
            try {
                Iterator<XmppCompressionFactory> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getCompressionMethod().equals(compressionMethod)) {
                        it.remove();
                        break;
                    }
                }
                List<XmppCompressionFactory> list2 = xmppCompressionFactories;
                list2.add(xmppCompressionFactory);
                Collections.sort(list2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return next;
    }

    public static XmppCompressionFactory getBestFactory(Compress.Feature feature) {
        List<String> methods = feature.getMethods();
        List<XmppCompressionFactory> list = xmppCompressionFactories;
        synchronized (list) {
            try {
                for (XmppCompressionFactory xmppCompressionFactory : list) {
                    if (methods.contains(xmppCompressionFactory.getCompressionMethod())) {
                        return xmppCompressionFactory;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
