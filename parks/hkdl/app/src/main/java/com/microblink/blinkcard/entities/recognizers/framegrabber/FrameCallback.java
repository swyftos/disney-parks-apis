package com.microblink.blinkcard.entities.recognizers.framegrabber;

import android.os.Parcelable;
import com.microblink.blinkcard.image.Image;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface FrameCallback extends Parcelable {
    void l0(Image image, boolean z, double d);
}
