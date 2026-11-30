package com.plattysoft.leonids;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import vg0.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
class ParticleField extends View {
    private ArrayList<b> a;

    public ParticleField(Context context) {
        super(context);
    }

    public void a(ArrayList<b> arrayList) {
        this.a = arrayList;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        synchronized (this.a) {
            for (int i = 0; i < this.a.size(); i++) {
                try {
                    this.a.get(i).c(canvas);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
