package com.disney.wdpro.facialpass.di;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facialpass/di/FacialNavigationEntriesProvider;", "", "getDeepLinkNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "deepLink", "", "getHomePageNavigationEntry", "getHybridNavigationEntry", "url", "clearTop", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacialNavigationEntriesProvider {
    IntentNavigationEntry getDeepLinkNavigationEntry(String deepLink);

    IntentNavigationEntry getHomePageNavigationEntry();

    IntentNavigationEntry getHybridNavigationEntry(String url, boolean clearTop);
}
