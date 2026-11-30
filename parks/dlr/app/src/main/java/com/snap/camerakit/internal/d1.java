package com.snap.camerakit.internal;

import android.graphics.RectF;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class d1 {
    public static final ArrayList a(List list, kw0 kw0Var, boolean z) {
        LensesComponent.MediaPicker.View.Item.Media media;
        Object next;
        gm0 y10Var;
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pz1 pz1Var = (pz1) it.next();
            if (pz1Var instanceof m51) {
                m51 m51Var = (m51) pz1Var;
                List list2 = m51Var.g;
                int i = m51Var.d;
                int i2 = m51Var.e;
                vc0.j(list2, "faces");
                if (list2.size() == 1) {
                    y10Var = rw0.a((sj) list2.get(0), i, i2);
                } else {
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(rw0.a((sj) it2.next(), i, i2));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (obj instanceof y10) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    if (it3.hasNext()) {
                        next = it3.next();
                        while (it3.hasNext()) {
                            y10 y10Var2 = (y10) it3.next();
                            y10 y10Var3 = (y10) next;
                            next = new y10(Math.min(y10Var3.a, y10Var2.a), Math.min(y10Var3.b, y10Var2.b), Math.max(y10Var3.c, y10Var2.c), Math.max(y10Var3.d, y10Var2.d));
                        }
                    } else {
                        next = null;
                    }
                    y10 y10Var4 = (y10) next;
                    if (y10Var4 == null) {
                        y10Var = bc0.a;
                    } else {
                        float f = i;
                        float f2 = y10Var4.c * f;
                        float f3 = y10Var4.a;
                        float f4 = f3 * f;
                        float f5 = f2 - f4;
                        float f6 = i2;
                        float f7 = y10Var4.d * f6;
                        float f8 = y10Var4.b * f6;
                        float f9 = f7 - f8;
                        if (f5 > f9) {
                            float f10 = 2;
                            float f11 = f9 / f10;
                            float f12 = f5 / f10;
                            y10Var = new y10(f3, Math.max(0.0f, ((f8 + f11) - f12) / f6), y10Var4.c, Math.min(1.0f, (((y10Var4.d * f6) - f11) + f12) / f6));
                        } else {
                            float f13 = 2;
                            float f14 = f5 / f13;
                            float f15 = f9 / f13;
                            y10Var = new y10(Math.max(0.0f, ((f4 + f14) - f15) / f), y10Var4.b, Math.min(1.0f, (((y10Var4.c * f) - f14) + f15) / f), y10Var4.d);
                        }
                    }
                }
                gr grVar = y10Var instanceof bc0 ? m51Var.c : m51Var.b;
                String str = m51Var.a.a;
                String strA = o06.a(grVar);
                y10 y10Var5 = y10Var instanceof y10 ? (y10) y10Var : null;
                media = new LensesComponent.MediaPicker.View.Item.Media(str, strA, y10Var5 != null ? new RectF(y10Var5.a, y10Var5.b, y10Var5.c, y10Var5.d) : null, Utils.Str.EMPTY_STRING, m51Var.a.equals(kw0Var));
            } else if (pz1Var instanceof rp1) {
                rp1 rp1Var = (rp1) pz1Var;
                String str2 = rp1Var.a.a;
                String strA2 = o06.a(rp1Var.c);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                media = new LensesComponent.MediaPicker.View.Item.Media(str2, strA2, null, String.format("%01d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(rp1Var.d)), Long.valueOf(timeUnit.toSeconds(rp1Var.d))}, 2)), rp1Var.a.equals(kw0Var));
            } else {
                if (!(pz1Var instanceof nf1)) {
                    throw new vh3();
                }
                nf1 nf1Var = (nf1) pz1Var;
                media = new LensesComponent.MediaPicker.View.Item.Media(nf1Var.a.a, o06.a(nf1Var.c), null, Utils.Str.EMPTY_STRING, nf1Var.a.equals(kw0Var));
            }
            arrayList.add(media);
        }
        if (!z) {
            return arrayList;
        }
        LensesComponent.MediaPicker.View.Item.Loading loading = LensesComponent.MediaPicker.View.Item.Loading.INSTANCE;
        ArrayList arrayList4 = new ArrayList(arrayList.size() + 1);
        arrayList4.addAll(arrayList);
        arrayList4.add(loading);
        return arrayList4;
    }
}
