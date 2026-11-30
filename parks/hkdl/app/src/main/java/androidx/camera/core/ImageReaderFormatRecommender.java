package androidx.camera.core;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class ImageReaderFormatRecommender {

    static abstract class FormatCombo {
        FormatCombo() {
        }

        static FormatCombo create(int i6, int i7) {
            return new AutoValue_ImageReaderFormatRecommender_FormatCombo(i6, i7);
        }

        abstract int imageAnalysisFormat();

        abstract int imageCaptureFormat();
    }

    private ImageReaderFormatRecommender() {
    }

    static FormatCombo chooseCombo() {
        return FormatCombo.create(256, 35);
    }
}
