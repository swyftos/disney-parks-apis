package com.snap.camerakit.internal;

import com.looksery.sdk.CamplatPlusAwareComponentLayout;
import com.snap.nloader.android.NativeComponentsLayout;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i92 implements NativeComponentsLayout {
    public final CamplatPlusAwareComponentLayout a = new CamplatPlusAwareComponentLayout();

    @Override // com.snap.nloader.android.NativeComponentsLayout
    public final NativeComponentsLayout.ComponentHostInfo getComponentHostInfo(String str) {
        vc0.j(str, "componentName");
        if (str.equals("snapscan")) {
            return new NativeComponentsLayout.ComponentHostInfo("snapscan", Utils.Str.EMPTY_STRING);
        }
        NativeComponentsLayout.ComponentHostInfo componentHostInfo = this.a.getComponentHostInfo(str);
        vc0.i(componentHostInfo, "{\n            delegate.g…(componentName)\n        }");
        return componentHostInfo;
    }

    @Override // com.snap.nloader.android.NativeComponentsLayout
    public final List getRuntimeDependenciesOrdered(String str) {
        vc0.j(str, "libraryName");
        if (str.equals("snapscan")) {
            List listSingletonList = Collections.singletonList("opencv");
            vc0.i(listSingletonList, "singletonList(element)");
            return listSingletonList;
        }
        List runtimeDependenciesOrdered = this.a.getRuntimeDependenciesOrdered(str);
        vc0.i(runtimeDependenciesOrdered, "{\n            delegate.g…ed(libraryName)\n        }");
        return runtimeDependenciesOrdered;
    }
}
