package com.snap.nloader.android;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes31.dex */
public class OneToOneComponentsLayout implements NativeComponentsLayout {
    @Override // com.snap.nloader.android.NativeComponentsLayout
    public NativeComponentsLayout.ComponentHostInfo getComponentHostInfo(String str) {
        return new NativeComponentsLayout.ComponentHostInfo(str, "");
    }

    @Override // com.snap.nloader.android.NativeComponentsLayout
    public List<String> getRuntimeDependenciesOrdered(String str) {
        return Collections.EMPTY_LIST;
    }
}
