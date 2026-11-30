package com.disney.wdpro.mstemplate.bean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CommonData {
    public static boolean SUPPORT_HDR;

    public enum AspectRatio {
        ASPECT_16V9(1, 1.7777778f, "16v9"),
        ASPECT_1V1(2, 1.0f, "1v1"),
        ASPECT_9V16(4, 0.5625f, "9v16"),
        ASPECT_4V3(8, 1.3333334f, "4v3"),
        ASPECT_3V4(16, 0.75f, "3v4"),
        ASPECT_18V9(32, 2.0f, "18v9"),
        ASPECT_9V18(64, 0.5f, "9v18"),
        ASPECT_21V9(512, 2.3333333f, "21v9"),
        ASPECT_9V21(1024, 0.42857143f, "9v21");

        private int aspect;
        private float ratio;
        private String stringValue;

        AspectRatio(int i, float f, String str) {
            this.aspect = i;
            this.ratio = f;
            this.stringValue = str;
        }
    }

    public static class UserAssetType {
    }
}
