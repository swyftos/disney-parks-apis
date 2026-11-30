package com.assaabloy.mobilekeys.api.ble.internal;

import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DoOpenNetworkAction {
    void run(Reader reader, OpeningType openingType, boolean z);
}
