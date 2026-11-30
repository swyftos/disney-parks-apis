package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j65 implements LensesComponent.Lens.LaunchData {
    public final Map a;

    public j65(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j65) && vc0.f(this.a, ((j65) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DefaultLaunchData(launchDataMap=" + this.a + ')';
    }
}
