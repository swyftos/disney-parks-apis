package dg0;

import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;

/* JADX INFO: loaded from: classes8.dex */
public final class h2 {
    public CameraCharacteristics a;
    public final q4 b;
    public Size c;
    public Size d;
    public int e;

    public h2(q4 q4Var) {
        this.b = q4Var;
    }

    public static double a(Size size, double d, long j) {
        if (size.getWidth() * size.getHeight() <= 230400) {
            return Double.POSITIVE_INFINITY;
        }
        return (Math.abs((((double) size.getWidth()) / ((double) size.getHeight())) - d) * 1100.0d) + (Math.abs(((((double) size.getWidth()) * ((double) size.getHeight())) / j) - 1.0d) * 1200.0d);
    }

    public final Size b(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.a.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new RuntimeException("Unable to obtain scaler stream configuration map. This is a bug in device!");
        }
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

    public final d2 c() {
        Size size = this.c;
        if (size == null) {
            return null;
        }
        return new d2(size.getWidth(), this.c.getHeight());
    }

    public final void d(CameraCharacteristics cameraCharacteristics, o2 o2Var) {
        v5 v5VarA;
        w3 w3Var;
        Size size;
        this.a = cameraCharacteristics;
        VideoResolutionPreset videoResolutionPreset = o2Var.a;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new RuntimeException("Unable to obtain scaler stream configuration map. This is a bug in device!");
        }
        for (int i : streamConfigurationMap.getOutputFormats()) {
            if (i == 35) {
                Size[] outputSizes = streamConfigurationMap.getOutputSizes(35);
                if (videoResolutionPreset == VideoResolutionPreset.VIDEO_RESOLUTION_MAX_AVAILABLE) {
                    size = b(35);
                } else {
                    Size size2 = outputSizes[0];
                    Integer num = (Integer) this.a.get(CameraCharacteristics.LENS_FACING);
                    w3 w3Var2 = null;
                    if (num != null && num.intValue() == 1) {
                        v5 v5VarA2 = this.b.a();
                        if (v5VarA2 != null) {
                            w3Var = v5VarA2.c;
                            w3Var2 = w3Var;
                        }
                    } else if (num != null && num.intValue() == 0 && (v5VarA = this.b.a()) != null) {
                        w3Var = v5VarA.d;
                        w3Var2 = w3Var;
                    }
                    VideoResolutionPreset videoResolutionPreset2 = VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT;
                    if (videoResolutionPreset != videoResolutionPreset2 || w3Var2 == null) {
                        Display defaultDisplay = ((WindowManager) this.b.b.getSystemService("window")).getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getSize(point);
                        int iMax = Math.max(point.x, point.y);
                        int iMin = Math.min(point.x, point.y);
                        double d = videoResolutionPreset == videoResolutionPreset2 ? ((double) iMax) / ((double) iMin) : 1.7777777777777777d;
                        com.microblink.blinkcard.util.b.g(this, "Expected camera frame aspect ratio is {}", Double.valueOf(d));
                        int idealHeight = videoResolutionPreset.getIdealHeight();
                        long jRound = Math.round(((double) idealHeight) * d);
                        com.microblink.blinkcard.util.b.g(this, "Attempting to choose resolution most similar to {}x{} (screen is {}x{})", Long.valueOf(jRound), Integer.valueOf(idealHeight), Integer.valueOf(iMax), Integer.valueOf(iMin));
                        long j = jRound * ((long) idealHeight);
                        double dA = a(size2, d, j);
                        for (int i2 = 1; i2 < outputSizes.length; i2++) {
                            com.microblink.blinkcard.util.b.a(this, "Available preview size is {}", outputSizes[i2]);
                            double dA2 = a(outputSizes[i2], d, j);
                            com.microblink.blinkcard.util.b.k(this, "Compatibility for size {} is {}", outputSizes[i2], Double.valueOf(dA2));
                            if (dA2 < dA) {
                                size2 = outputSizes[i2];
                                dA = dA2;
                            }
                        }
                        size = size2;
                    } else {
                        size = new Size(w3Var2.a, w3Var2.b);
                        com.microblink.blinkcard.util.b.g(this, "This device will use special preview size because normal default appears to be buggy", size);
                    }
                }
                com.microblink.blinkcard.util.b.g(this, "For preset {}, selected preview size is {}", videoResolutionPreset, size);
                com.microblink.blinkcard.util.b.g(this, "Output stall duration is {}", Long.valueOf(streamConfigurationMap.getOutputStallDuration(35, size)));
                com.microblink.blinkcard.util.b.g(this, "Output min frame duration is {}", Long.valueOf(streamConfigurationMap.getOutputMinFrameDuration(35, size)));
                this.c = size;
                Size sizeB = b(35);
                Size sizeB2 = b(256);
                if (sizeB.getHeight() * sizeB.getWidth() >= sizeB2.getHeight() * sizeB2.getWidth()) {
                    this.e = 35;
                } else {
                    this.e = 256;
                    sizeB = sizeB2;
                }
                this.d = sizeB;
                return;
            }
        }
        throw new RuntimeException("Expected preview format not supported!");
    }
}
