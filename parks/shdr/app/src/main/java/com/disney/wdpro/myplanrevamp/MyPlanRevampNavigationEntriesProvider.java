package com.disney.wdpro.myplanrevamp;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "", "webNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "url", "", "getHybridLoginNavigationEntry", "nextNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getDeepLinkNavigationEntry", "deepLink", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanRevampNavigationEntriesProvider {
    IntentNavigationEntry getDeepLinkNavigationEntry(String deepLink);

    IntentNavigationEntry getHybridLoginNavigationEntry(NavigationEntry nextNavigationEntry);

    IntentNavigationEntry webNavigationEntry(String url);
}
