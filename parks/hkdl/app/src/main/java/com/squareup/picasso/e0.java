package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
class e0 extends d0 {
    private final Context a;

    e0(Context context) {
        this.a = context;
    }

    private static Bitmap j(Resources resources, int i, b0 b0Var) {
        BitmapFactory.Options optionsD = d0.d(b0Var);
        if (d0.g(optionsD)) {
            BitmapFactoryInstrumentation.decodeResource(resources, i, optionsD);
            d0.b(b0Var.h, b0Var.i, optionsD, b0Var);
        }
        return BitmapFactoryInstrumentation.decodeResource(resources, i, optionsD);
    }

    @Override // com.squareup.picasso.d0
    public boolean c(b0 b0Var) {
        if (b0Var.e != 0) {
            return true;
        }
        return "android.resource".equals(b0Var.d.getScheme());
    }

    @Override // com.squareup.picasso.d0
    public d0.a f(b0 b0Var, int i) throws IOException {
        Resources resourcesN = k0.n(this.a, b0Var);
        return new d0.a(j(resourcesN, k0.m(resourcesN, b0Var), b0Var), v.e.DISK);
    }
}
