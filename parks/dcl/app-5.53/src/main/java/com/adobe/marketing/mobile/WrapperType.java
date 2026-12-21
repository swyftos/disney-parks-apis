package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.CoreConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum WrapperType {
    NONE(CoreConstants.Wrapper.Type.NONE),
    REACT_NATIVE(CoreConstants.Wrapper.Type.REACT_NATIVE),
    FLUTTER(CoreConstants.Wrapper.Type.FLUTTER),
    CORDOVA(CoreConstants.Wrapper.Type.CORDOVA),
    UNITY(CoreConstants.Wrapper.Type.UNITY),
    XAMARIN(CoreConstants.Wrapper.Type.XAMARIN);

    private final String wrapperTag;

    WrapperType(String str) {
        this.wrapperTag = str;
    }

    public String getWrapperTag() {
        return this.wrapperTag;
    }

    public static WrapperType fromString(String str) {
        if (CoreConstants.Wrapper.Type.REACT_NATIVE.equals(str)) {
            return REACT_NATIVE;
        }
        if (CoreConstants.Wrapper.Type.FLUTTER.equals(str)) {
            return FLUTTER;
        }
        if (CoreConstants.Wrapper.Type.CORDOVA.equals(str)) {
            return CORDOVA;
        }
        if (CoreConstants.Wrapper.Type.UNITY.equals(str)) {
            return UNITY;
        }
        if (CoreConstants.Wrapper.Type.XAMARIN.equals(str)) {
            return XAMARIN;
        }
        return NONE;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.WrapperType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$WrapperType;

        static {
            int[] iArr = new int[WrapperType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$WrapperType = iArr;
            try {
                iArr[WrapperType.REACT_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$WrapperType[WrapperType.FLUTTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$WrapperType[WrapperType.CORDOVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$WrapperType[WrapperType.UNITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$WrapperType[WrapperType.XAMARIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$WrapperType[WrapperType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public String getFriendlyName() {
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$WrapperType[ordinal()];
        if (i == 1) {
            return CoreConstants.Wrapper.Name.REACT_NATIVE;
        }
        if (i == 2) {
            return CoreConstants.Wrapper.Name.FLUTTER;
        }
        if (i == 3) {
            return CoreConstants.Wrapper.Name.CORDOVA;
        }
        if (i == 4) {
            return CoreConstants.Wrapper.Name.UNITY;
        }
        if (i == 5) {
            return CoreConstants.Wrapper.Name.XAMARIN;
        }
        return CoreConstants.Wrapper.Name.NONE;
    }
}
