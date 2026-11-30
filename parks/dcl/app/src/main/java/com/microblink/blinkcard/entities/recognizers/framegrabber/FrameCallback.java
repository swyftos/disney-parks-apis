package com.microblink.blinkcard.entities.recognizers.framegrabber;

import android.os.Parcelable;
import com.microblink.blinkcard.image.Image;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface FrameCallback extends Parcelable {
    void onFrameAvailable(Image image, boolean z, double d);
}
