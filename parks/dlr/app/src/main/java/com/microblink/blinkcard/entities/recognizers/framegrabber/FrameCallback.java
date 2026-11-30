package com.microblink.blinkcard.entities.recognizers.framegrabber;

import android.os.Parcelable;
import com.microblink.blinkcard.image.Image;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface FrameCallback extends Parcelable {
    void o0(Image image, boolean z, double d);
}
