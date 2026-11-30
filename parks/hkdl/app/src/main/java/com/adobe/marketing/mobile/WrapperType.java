package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum WrapperType {
    NONE("N"),
    REACT_NATIVE("R"),
    FLUTTER("F"),
    CORDOVA("C"),
    UNITY("U"),
    XAMARIN("X");

    private final String wrapperTag;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.WrapperType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WrapperType.values().length];
            a = iArr;
            try {
                iArr[WrapperType.REACT_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WrapperType.FLUTTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WrapperType.CORDOVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WrapperType.UNITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WrapperType.XAMARIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WrapperType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    WrapperType(String str) {
        this.wrapperTag = str;
    }

    public static WrapperType fromString(String str) {
        if ("R".equals(str)) {
            return REACT_NATIVE;
        }
        if ("F".equals(str)) {
            return FLUTTER;
        }
        if ("C".equals(str)) {
            return CORDOVA;
        }
        if ("U".equals(str)) {
            return UNITY;
        }
        return "X".equals(str) ? XAMARIN : NONE;
    }

    public String getFriendlyName() {
        int i = AnonymousClass1.a[ordinal()];
        if (i == 1) {
            return "React Native";
        }
        if (i == 2) {
            return "Flutter";
        }
        if (i == 3) {
            return "Cordova";
        }
        if (i != 4) {
            return i != 5 ? "None" : "Xamarin";
        }
        return "Unity";
    }

    public String getWrapperTag() {
        return this.wrapperTag;
    }
}
