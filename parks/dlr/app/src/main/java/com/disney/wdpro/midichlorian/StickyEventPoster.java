package com.disney.wdpro.midichlorian;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public interface StickyEventPoster {
    Set<String> getStickyListenerIds(Class cls);

    void postEvent(Object obj, Set<String> set);
}
