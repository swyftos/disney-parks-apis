package androidx.camera.camera2.internal.compat.quirk;

import java.util.ArrayList;
import p183o.k;
import p261u.O;
import p300x.h0;
import p300x.i0;
import p300x.k0;

/* JADX INFO: compiled from: CameraQuirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {
    public static k0 a(String str, k kVar) {
        h0 h0VarA = i0.b().a();
        ArrayList arrayList = new ArrayList();
        if (h0VarA.a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.e(kVar))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(kVar));
        }
        if (h0VarA.a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.d(kVar))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (h0VarA.a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.c(kVar))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (h0VarA.a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.c(kVar))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (h0VarA.a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.c(kVar))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(kVar));
        }
        if (h0VarA.a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.c(kVar))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (h0VarA.a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.c(kVar))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (h0VarA.a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.c(kVar))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (h0VarA.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.c(kVar))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (h0VarA.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.c(kVar))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (h0VarA.a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.i(kVar))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (h0VarA.a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.d(kVar))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (h0VarA.a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.c(kVar))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (h0VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.c(kVar))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (h0VarA.a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.c(kVar))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (h0VarA.a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.c(kVar))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (h0VarA.a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.c(kVar))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (h0VarA.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.c(kVar))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (h0VarA.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.c(kVar))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (h0VarA.a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.c(kVar))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (h0VarA.a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.h(kVar))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(kVar));
        }
        if (h0VarA.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.i())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (h0VarA.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.c())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (h0VarA.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.j())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (h0VarA.a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.d(kVar))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (h0VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.e())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (h0VarA.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.d())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        k0 k0Var = new k0(arrayList);
        O.a("CameraQuirks", "camera2 CameraQuirks = " + k0.d(k0Var));
        return k0Var;
    }
}
