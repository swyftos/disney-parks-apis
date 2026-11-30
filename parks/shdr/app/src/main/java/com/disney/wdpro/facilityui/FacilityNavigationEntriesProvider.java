package com.disney.wdpro.facilityui;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "", "standbyPassNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getStandbyPassNavigationEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "premiumNavigationEntry", "getPremiumNavigationEntry", "getDeepLinkNavigationEntry", "deepLink", "", "getHybridWebViewNavigationEntry", "url", "getTncHybridWebViewNavigationEntry", "getHybridLoginNavigationEntry", "nextNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacilityNavigationEntriesProvider {
    IntentNavigationEntry getDeepLinkNavigationEntry(String deepLink);

    IntentNavigationEntry getHybridLoginNavigationEntry(NavigationEntry nextNavigationEntry);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String url);

    IntentNavigationEntry getPremiumNavigationEntry();

    IntentNavigationEntry getStandbyPassNavigationEntry();

    IntentNavigationEntry getTncHybridWebViewNavigationEntry(String url);
}
