package com.disney.wdpro.facialpass.Utils;

import android.hardware.Camera;
import com.disney.wdpro.facialpass.service.models.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CameraSizePair {
    private Size pictureSize;
    private Size previewSize;

    public CameraSizePair(Camera.Size size, Camera.Size size2) {
        this.previewSize = new Size(size.width, size.height);
        if (size2 != null) {
            this.pictureSize = new Size(size2.width, size2.height);
        }
    }

    public CameraSizePair(Size size, Size size2) {
        this.previewSize = size;
        this.pictureSize = size2;
    }

    private static List<CameraSizePair> generateValidPreviewSizeList(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            float f = size.width / size.height;
            for (Camera.Size size2 : supportedPictureSizes) {
                if (Math.abs(f - (size2.width / size2.height)) < 0.01f) {
                    arrayList.add(new CameraSizePair(size, size2));
                }
            }
        }
        if (arrayList.isEmpty()) {
            Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
            while (it.hasNext()) {
                arrayList.add(new CameraSizePair(it.next(), (Camera.Size) null));
            }
        }
        return arrayList;
    }

    public static CameraSizePair selectSizePair(Camera camera, int i, int i2) {
        List<CameraSizePair> listGenerateValidPreviewSizeList = generateValidPreviewSizeList(camera);
        CameraSizePair cameraSizePair = new CameraSizePair(new Size(i, i2), new Size(i, i2));
        int i3 = Integer.MAX_VALUE;
        boolean z = false;
        int width = 0;
        for (CameraSizePair cameraSizePair2 : listGenerateValidPreviewSizeList) {
            Size sizePreviewSize = cameraSizePair2.previewSize();
            Size sizePictureSize = cameraSizePair2.pictureSize();
            int iAbs = Math.abs(sizePreviewSize.getWidth() - sizePictureSize.getWidth()) + Math.abs(sizePreviewSize.getHeight() - sizePictureSize.getHeight());
            if (iAbs == 0) {
                if (width < cameraSizePair2.previewSize.getWidth()) {
                    width = cameraSizePair2.previewSize.getWidth();
                    cameraSizePair = cameraSizePair2;
                }
                z = true;
            } else if (!z && iAbs < i3) {
                cameraSizePair = cameraSizePair2;
                i3 = iAbs;
            }
        }
        return cameraSizePair;
    }

    public Size pictureSize() {
        return this.pictureSize;
    }

    public Size previewSize() {
        return this.previewSize;
    }
}
