package com.snap.nloader.android;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class OneToOneComponentsLayout implements NativeComponentsLayout {
    @Override // com.snap.nloader.android.NativeComponentsLayout
    public NativeComponentsLayout.ComponentHostInfo getComponentHostInfo(String str) {
        return new NativeComponentsLayout.ComponentHostInfo(str, Utils.Str.EMPTY_STRING);
    }

    @Override // com.snap.nloader.android.NativeComponentsLayout
    public List<String> getRuntimeDependenciesOrdered(String str) {
        return Collections.EMPTY_LIST;
    }
}
