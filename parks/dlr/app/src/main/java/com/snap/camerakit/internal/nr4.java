package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nr4 implements zi2 {
    public final /* synthetic */ Consumer a;
    public final /* synthetic */ LensesComponent.HttpHandler.Request b;

    public nr4(LensesComponent.HttpHandler.Request request, Consumer consumer) {
        this.a = consumer;
        this.b = request;
    }

    @Override // com.snap.camerakit.internal.zi2
    public final void a(z82 z82Var, z20 z20Var) {
        vc0.j(z82Var, "call");
        Consumer consumer = this.a;
        LensesComponent.HttpHandler.Request request = this.b;
        int i = z20Var.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ff ffVar = z20Var.f;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        vc0.i(comparator, "CASE_INSENSITIVE_ORDER");
        TreeSet treeSet = new TreeSet(comparator);
        int length = ffVar.a.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            treeSet.add(ffVar.a[i2 * 2]);
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        vc0.i(setUnmodifiableSet, "unmodifiableSet(result)");
        for (String str : setUnmodifiableSet) {
            String strD = z20Var.f.d(str);
            if (strD == null) {
                strD = Utils.Str.EMPTY_STRING;
            }
            linkedHashMap.put(str, strD);
        }
        fn0 fn0Var = z20Var.g;
        consumer.accept(new LensesComponent.HttpHandler.Response(request, i, linkedHashMap, fn0Var != null ? fn0Var.b() : null));
    }

    @Override // com.snap.camerakit.internal.zi2
    public final void b(z82 z82Var, IOException iOException) {
        vc0.j(z82Var, "call");
        this.a.accept(new LensesComponent.HttpHandler.Response(this.b, n36.CAMERA_KIT_CONNECTED_LENSES_JOIN_FIELD_NUMBER, i45.b(new y56("x-camera-kit-error-type", Constants.UNKNOWN_ERROR)), null));
    }
}
