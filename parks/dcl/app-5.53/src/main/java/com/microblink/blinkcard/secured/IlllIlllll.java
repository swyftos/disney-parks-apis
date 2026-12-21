package com.microblink.blinkcard.secured;

import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlllIlllll {
    public final llIIllllIl IlIllIlIIl;
    public int IllIIIIllI;
    public Size IllIIIllII;
    public Size llIIIlllll;
    public CameraCharacteristics llIIlIlIIl;

    public IlllIlllll(llIIllllIl lliillllil) {
        this.IlIllIlIIl = lliillllil;
    }

    public final void llIIlIlIIl(CameraCharacteristics cameraCharacteristics, lIIIIIllIl liiiiillil) {
        lllllIIIlI llllliiiliIlIllIlIIl;
        lIllIlIlIl lillililil;
        Size size;
        this.llIIlIlIIl = cameraCharacteristics;
        VideoResolutionPreset videoResolutionPreset = liiiiillil.llIIlIlIIl;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new RuntimeException("Unable to obtain scaler stream configuration map. This is a bug in device!");
        }
        for (int i : streamConfigurationMap.getOutputFormats()) {
            if (i == 35) {
                Size[] outputSizes = streamConfigurationMap.getOutputSizes(35);
                if (videoResolutionPreset == VideoResolutionPreset.VIDEO_RESOLUTION_MAX_AVAILABLE) {
                    size = llIIlIlIIl(35);
                } else {
                    Size size2 = outputSizes[0];
                    Integer num = (Integer) this.llIIlIlIIl.get(CameraCharacteristics.LENS_FACING);
                    lIllIlIlIl lillililil2 = null;
                    if (num != null && num.intValue() == 1) {
                        lllllIIIlI llllliiiliIlIllIlIIl2 = this.IlIllIlIIl.IlIllIlIIl();
                        if (llllliiiliIlIllIlIIl2 != null) {
                            lillililil = llllliiiliIlIllIlIIl2.IllIIIllII;
                            lillililil2 = lillililil;
                        }
                    } else if (num != null && num.intValue() == 0 && (llllliiiliIlIllIlIIl = this.IlIllIlIIl.IlIllIlIIl()) != null) {
                        lillililil = llllliiiliIlIllIlIIl.llIIIlllll;
                        lillililil2 = lillililil;
                    }
                    VideoResolutionPreset videoResolutionPreset2 = VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT;
                    if (videoResolutionPreset != videoResolutionPreset2 || lillililil2 == null) {
                        Display defaultDisplay = ((WindowManager) this.IlIllIlIIl.IlIllIlIIl.getSystemService("window")).getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getSize(point);
                        int iMax = Math.max(point.x, point.y);
                        int iMin = Math.min(point.x, point.y);
                        double d = videoResolutionPreset == videoResolutionPreset2 ? ((double) iMax) / ((double) iMin) : 1.7777777777777777d;
                        Log.i(this, "Expected camera frame aspect ratio is {}", Double.valueOf(d));
                        int idealHeight = videoResolutionPreset.getIdealHeight();
                        long jRound = Math.round(((double) idealHeight) * d);
                        Log.i(this, "Attempting to choose resolution most similar to {}x{} (screen is {}x{})", Long.valueOf(jRound), Integer.valueOf(idealHeight), Integer.valueOf(iMax), Integer.valueOf(iMin));
                        long j = jRound * ((long) idealHeight);
                        double dLlIIlIlIIl = llIIlIlIIl(size2, d, j);
                        for (int i2 = 1; i2 < outputSizes.length; i2++) {
                            Log.d(this, "Available preview size is {}", outputSizes[i2]);
                            double dLlIIlIlIIl2 = llIIlIlIIl(outputSizes[i2], d, j);
                            Log.v(this, "Compatibility for size {} is {}", outputSizes[i2], Double.valueOf(dLlIIlIlIIl2));
                            if (dLlIIlIlIIl2 < dLlIIlIlIIl) {
                                size2 = outputSizes[i2];
                                dLlIIlIlIIl = dLlIIlIlIIl2;
                            }
                        }
                        size = size2;
                    } else {
                        size = new Size(lillililil2.llIIlIlIIl, lillililil2.IlIllIlIIl);
                        Log.i(this, "This device will use special preview size because normal default appears to be buggy", size);
                    }
                }
                Log.i(this, "For preset {}, selected preview size is {}", videoResolutionPreset, size);
                Log.i(this, "Output stall duration is {}", Long.valueOf(streamConfigurationMap.getOutputStallDuration(35, size)));
                Log.i(this, "Output min frame duration is {}", Long.valueOf(streamConfigurationMap.getOutputMinFrameDuration(35, size)));
                this.IllIIIllII = size;
                Size sizeLlIIlIlIIl = llIIlIlIIl(35);
                Size sizeLlIIlIlIIl2 = llIIlIlIIl(256);
                if (sizeLlIIlIlIIl.getHeight() * sizeLlIIlIlIIl.getWidth() >= sizeLlIIlIlIIl2.getHeight() * sizeLlIIlIlIIl2.getWidth()) {
                    this.IllIIIIllI = 35;
                } else {
                    this.IllIIIIllI = 256;
                    sizeLlIIlIlIIl = sizeLlIIlIlIIl2;
                }
                this.llIIIlllll = sizeLlIIlIlIIl;
                return;
            }
        }
        throw new RuntimeException("Expected preview format not supported!");
    }

    public final IllIllIlll llIIlIlIIl() {
        Size size = this.IllIIIllII;
        if (size == null) {
            return null;
        }
        return new IllIllIlll(size.getWidth(), this.IllIIIllII.getHeight());
    }

    public final Size llIIlIlIIl(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.llIIlIlIIl.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            for (int i2 : streamConfigurationMap.getOutputFormats()) {
                if (i2 == i) {
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(i);
                    Size size = outputSizes[0];
                    int width = size.getWidth() * size.getHeight();
                    for (int i3 = 1; i3 < outputSizes.length; i3++) {
                        int height = outputSizes[i3].getHeight() * outputSizes[i3].getWidth();
                        if (height > width) {
                            size = outputSizes[i3];
                            width = height;
                        }
                    }
                    return size;
                }
            }
            throw new RuntimeException("Expected preview format not supported!");
        }
        throw new RuntimeException("Unable to obtain scaler stream configuration map. This is a bug in device!");
    }

    public static double llIIlIlIIl(Size size, double d, long j) {
        if (size.getWidth() * size.getHeight() <= 230400) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs((((double) size.getWidth()) / ((double) size.getHeight())) - d) * 1100.0d) + (Math.abs(((((double) size.getWidth()) * ((double) size.getHeight())) / j) - 1.0d) * 1200.0d);
    }
}
