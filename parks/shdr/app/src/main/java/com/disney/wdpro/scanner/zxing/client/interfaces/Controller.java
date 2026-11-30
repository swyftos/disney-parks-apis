package com.disney.wdpro.scanner.zxing.client.interfaces;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.google.zxing.Result;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface Controller {
    Bundle getArguments();

    CameraManager getCameraManager();

    Handler getHandler();

    void handleDecode(Result result, Bitmap bitmap, float f);
}
