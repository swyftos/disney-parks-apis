package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class HexagonMapData {
    private double[] a;
    private double[] b;
    private double[] c;
    private float d;

    public HexagonMapData(Collection<WeightedLatLng> collection, float f) {
        int size = collection.size();
        this.a = new double[size];
        this.b = new double[size];
        this.c = new double[size];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.a[i] = weightedLatLng.getPoint().x;
            this.b[i2] = weightedLatLng.getPoint().y;
            this.c[i3] = weightedLatLng.getIntensity();
            i3++;
            i2++;
            i++;
        }
        this.d = f;
    }

    public void toBundle(Bundle bundle) {
        bundle.putDoubleArray("x_array", this.a);
        bundle.putDoubleArray("y_array", this.b);
        bundle.putDoubleArray("z_array", this.c);
    }
}
