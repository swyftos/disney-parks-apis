package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.widget.ImageView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface y {
    public static final y a = new a();

    public class a implements y {
        a() {
        }

        @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.y
        public void a(ImageView imageView, k kVar) {
            imageView.setVisibility(8);
        }

        @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.y
        public void cancel() {
        }
    }

    void a(ImageView imageView, k kVar);

    void cancel();
}
