package com.twobigears.audio360;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public enum AssetAccessMode {
    FILE,
    MEMORY,
    DECODED_MEMORY,
    INVALID;

    private final int swigValue;

    private static class SwigNext {
        private static int next;

        private SwigNext() {
        }

        static /* synthetic */ int access$008() {
            int i = next;
            next = i + 1;
            return i;
        }
    }

    AssetAccessMode() {
        this.swigValue = SwigNext.access$008();
    }

    public static AssetAccessMode swigToEnum(int i) {
        AssetAccessMode[] assetAccessModeArr = (AssetAccessMode[]) AssetAccessMode.class.getEnumConstants();
        if (i < assetAccessModeArr.length && i >= 0) {
            AssetAccessMode assetAccessMode = assetAccessModeArr[i];
            if (assetAccessMode.swigValue == i) {
                return assetAccessMode;
            }
        }
        for (AssetAccessMode assetAccessMode2 : assetAccessModeArr) {
            if (assetAccessMode2.swigValue == i) {
                return assetAccessMode2;
            }
        }
        throw new IllegalArgumentException("No enum " + AssetAccessMode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    AssetAccessMode(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    AssetAccessMode(AssetAccessMode assetAccessMode) {
        int i = assetAccessMode.swigValue;
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }
}
