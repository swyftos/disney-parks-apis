package com.google.android.flexbox;

import android.view.View;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class b {
    int e;
    int f;
    int g;
    int h;
    int i;
    float j;
    float k;
    int l;
    int m;
    int o;
    int p;
    boolean q;
    boolean r;
    int a = Api.BaseClientBuilder.API_PRIORITY_OTHER;
    int b = Api.BaseClientBuilder.API_PRIORITY_OTHER;
    int c = Integer.MIN_VALUE;
    int d = Integer.MIN_VALUE;
    List<Integer> n = new ArrayList();

    b() {
    }

    public int a() {
        return this.g;
    }

    public int b() {
        return this.h;
    }

    public int c() {
        return this.h - this.i;
    }

    void d(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.a = Math.min(this.a, (view.getLeft() - flexItem.R1()) - i);
        this.b = Math.min(this.b, (view.getTop() - flexItem.q()) - i2);
        this.c = Math.max(this.c, view.getRight() + flexItem.Y1() + i3);
        this.d = Math.max(this.d, view.getBottom() + flexItem.W() + i4);
    }
}
