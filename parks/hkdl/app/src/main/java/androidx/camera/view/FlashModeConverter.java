package androidx.camera.view;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class FlashModeConverter {
    private FlashModeConverter() {
    }

    public static String nameOf(int i6) {
        if (i6 == 0) {
            return "AUTO";
        }
        if (i6 == 1) {
            return "ON";
        }
        if (i6 == 2) {
            return "OFF";
        }
        throw new IllegalArgumentException("Unknown flash mode " + i6);
    }

    public static int valueOf(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        switch (str) {
            case "ON":
                return 1;
            case "OFF":
                return 2;
            case "AUTO":
                return 0;
            default:
                throw new IllegalArgumentException("Unknown flash mode name " + str);
        }
    }
}
