package com.disney.wdpro.midichlorian;

import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface StickyEventPoster {
    Set<String> getStickyListenerIds(Class cls);

    void postEvent(Object obj, Set<String> set);
}
