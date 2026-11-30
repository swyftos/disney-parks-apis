package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw4 implements LensesComponent.Lens.LaunchData.Builder {
    public final LinkedHashMap a = new LinkedHashMap();

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.LaunchData.Builder
    public final LensesComponent.Lens.LaunchData build() {
        return this.a.isEmpty() ? LensesComponent.Lens.LaunchData.Empty.INSTANCE : new j65(i45.d(this.a));
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.LaunchData.Builder
    public final LensesComponent.Lens.LaunchData.Builder putNumber(String str, Number number) {
        vc0.j(str, "key");
        vc0.j(number, "value");
        this.a.put(str, number);
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.LaunchData.Builder
    public final LensesComponent.Lens.LaunchData.Builder putNumbers(String str, Number[] numberArr) {
        vc0.j(str, "key");
        vc0.j(numberArr, "value");
        this.a.put(str, numberArr);
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.LaunchData.Builder
    public final LensesComponent.Lens.LaunchData.Builder putString(String str, String str2) {
        vc0.j(str, "key");
        vc0.j(str2, "value");
        this.a.put(str, str2);
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens.LaunchData.Builder
    public final LensesComponent.Lens.LaunchData.Builder putStrings(String str, String[] strArr) {
        vc0.j(str, "key");
        vc0.j(strArr, "value");
        this.a.put(str, strArr);
        return this;
    }
}
