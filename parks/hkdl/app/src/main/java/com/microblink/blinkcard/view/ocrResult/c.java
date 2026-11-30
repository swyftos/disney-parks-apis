package com.microblink.blinkcard.view.ocrResult;

import android.view.animation.Animation;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class c implements Runnable {
    final /* synthetic */ ArrayList a;
    final /* synthetic */ OcrResultDotsView b;

    c(OcrResultDotsView ocrResultDotsView, ArrayList arrayList) {
        this.b = ocrResultDotsView;
        this.a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.a.size(); i++) {
            this.b.e[i].startAnimation((Animation) this.a.get(i));
        }
    }
}
