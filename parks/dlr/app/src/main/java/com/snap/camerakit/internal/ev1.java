package com.snap.camerakit.internal;

import java.util.EnumSet;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LENSCORE_PROFILING_METHOD' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ev1 implements y95 {
    private static final /* synthetic */ ev1[] $VALUES;
    public static final ev1 ALLOW_EXTERNAL_FACE_DETECTOR_FOR_CORE;
    public static final ev1 FEATURE_GATING_DEVICE_CLASS;
    public static final ev1 FEATURE_GATING_GPU_INDEX;
    public static final ev1 LENSCORE_CATEGORIES_ACTIVATION_DISABLED;
    public static final ev1 LENSCORE_PROFILING_METHOD;
    public static final ev1 LENSCORE_PROFILING_MODE;
    public static final ev1 LENSES_ARCHIVE_FORCE_RELOAD;
    public static final ev1 LENSES_ARCHIVE_RESOLVE_MODE;
    public static final ev1 LENSES_EGL_CONTEXT_CHECK_ENABLED;
    public static final ev1 LENSES_ENABLE_HDR_TO_SDR_TONE_MAPPING;
    public static final ev1 LENSES_PERSISTENT_STORE_EXPIRATION_TIME_IN_MINUTES;
    public static final ev1 MEDIA_PICKER_FORCE_SHOW_ALL_MEDIAS;
    public static final ev1 NATIVE_LOGS_ENABLED;
    public static final ev1 PROCESSING_CAPTURED_IMAGE_RESOLUTION;
    public static final ev1 PROCESSING_IMAGE_RESOLUTION;
    private final zf4 delegate;
    private final EnumSet<zz4> permissions;

    static {
        ua1 ua1Var = ua1.STATISTICAL;
        vc0.j(ua1Var, "defaultValue");
        zf4 zf4Var = new zf4(String.class, ua1Var.name());
        EnumSet<zz4> enumSet = zz4.READ_ONLY;
        ev1 ev1Var = new ev1("LENSCORE_PROFILING_METHOD", 0, zf4Var, enumSet);
        LENSCORE_PROFILING_METHOD = ev1Var;
        vu1 vu1Var = vu1.NONE;
        vc0.j(vu1Var, "defaultValue");
        ev1 ev1Var2 = new ev1("LENSCORE_PROFILING_MODE", 1, new zf4(String.class, vu1Var.name()), enumSet);
        LENSCORE_PROFILING_MODE = ev1Var2;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        ev1 ev1Var3 = new ev1("NATIVE_LOGS_ENABLED", 2, new zf4(cls, bool), zz4.READ_WRITE);
        NATIVE_LOGS_ENABLED = ev1Var3;
        Class cls2 = Integer.TYPE;
        zf4 zf4Var2 = new zf4(cls2, -1);
        zf4Var2.c = "LENS_FEATURE_DEVICE_CLASS";
        ev1 ev1Var4 = new ev1("FEATURE_GATING_DEVICE_CLASS", 3, zf4Var2, enumSet);
        FEATURE_GATING_DEVICE_CLASS = ev1Var4;
        zf4 zf4Var3 = new zf4(cls2, -1);
        zf4Var3.c = "LENS_FEATURE_GPU_INDEX";
        ev1 ev1Var5 = new ev1("FEATURE_GATING_GPU_INDEX", 4, zf4Var3, enumSet);
        FEATURE_GATING_GPU_INDEX = ev1Var5;
        Class cls3 = Long.TYPE;
        zf4 zf4Var4 = new zf4(cls3, 4123168604700L);
        zf4Var4.c = "LENS_IMG_RES_PROCESSING";
        ev1 ev1Var6 = new ev1("PROCESSING_IMAGE_RESOLUTION", 5, zf4Var4, enumSet);
        PROCESSING_IMAGE_RESOLUTION = ev1Var6;
        zf4 zf4Var5 = new zf4(cls3, 8246337209400L);
        zf4Var5.c = "LENS_CAPTURED_IMG_RES_PROCESSING";
        ev1 ev1Var7 = new ev1("PROCESSING_CAPTURED_IMAGE_RESOLUTION", 6, zf4Var5, enumSet);
        PROCESSING_CAPTURED_IMAGE_RESOLUTION = ev1Var7;
        c05 c05Var = c05.LNS_ZSTD;
        vc0.j(c05Var, "defaultValue");
        ev1 ev1Var8 = new ev1("LENSES_ARCHIVE_RESOLVE_MODE", 7, new zf4(String.class, c05Var.name()), enumSet);
        LENSES_ARCHIVE_RESOLVE_MODE = ev1Var8;
        ev1 ev1Var9 = new ev1("LENSES_ARCHIVE_FORCE_RELOAD", 8, new zf4(cls, bool), enumSet);
        LENSES_ARCHIVE_FORCE_RELOAD = ev1Var9;
        ev1 ev1Var10 = new ev1("LENSES_PERSISTENT_STORE_EXPIRATION_TIME_IN_MINUTES", 9, new zf4(cls3, Long.valueOf(TimeUnit.DAYS.toMinutes(60L))), enumSet);
        LENSES_PERSISTENT_STORE_EXPIRATION_TIME_IN_MINUTES = ev1Var10;
        zf4 zf4Var6 = new zf4(cls, bool);
        zf4Var6.c = "LENSES_ALLOW_EXTERNAL_FACE_DETECTOR_FOR_CORE";
        ev1 ev1Var11 = new ev1("ALLOW_EXTERNAL_FACE_DETECTOR_FOR_CORE", 10, zf4Var6, enumSet);
        ALLOW_EXTERNAL_FACE_DETECTOR_FOR_CORE = ev1Var11;
        Boolean bool2 = Boolean.FALSE;
        ev1 ev1Var12 = new ev1("MEDIA_PICKER_FORCE_SHOW_ALL_MEDIAS", 11, new zf4(cls, bool2), enumSet);
        MEDIA_PICKER_FORCE_SHOW_ALL_MEDIAS = ev1Var12;
        zf4 zf4Var7 = new zf4(cls, bool2);
        zf4Var7.c = "LENSES_EGL_CONTEXT_CHECK_ENABLED_ANDROID";
        ev1 ev1Var13 = new ev1("LENSES_EGL_CONTEXT_CHECK_ENABLED", 12, zf4Var7, enumSet);
        LENSES_EGL_CONTEXT_CHECK_ENABLED = ev1Var13;
        zf4 zf4Var8 = new zf4(cls, bool2);
        zf4Var8.c = "LENSCORE_DEVICE_TRACKING_REQ_22_02_28_ENABLED";
        ev1 ev1Var14 = new ev1("LENSCORE_CATEGORIES_ACTIVATION_DISABLED", 13, zf4Var8, enumSet);
        LENSCORE_CATEGORIES_ACTIVATION_DISABLED = ev1Var14;
        zf4 zf4Var9 = new zf4(cls, bool2);
        zf4Var9.c = "LENSES_ENABLE_HDR_TO_SDR_TONE_MAPPING";
        ev1 ev1Var15 = new ev1("LENSES_ENABLE_HDR_TO_SDR_TONE_MAPPING", 14, zf4Var9, enumSet);
        LENSES_ENABLE_HDR_TO_SDR_TONE_MAPPING = ev1Var15;
        $VALUES = new ev1[]{ev1Var, ev1Var2, ev1Var3, ev1Var4, ev1Var5, ev1Var6, ev1Var7, ev1Var8, ev1Var9, ev1Var10, ev1Var11, ev1Var12, ev1Var13, ev1Var14, ev1Var15};
    }

    public ev1(String str, int i, zf4 zf4Var, EnumSet enumSet) {
        super(str, i);
        this.delegate = zf4Var;
        this.permissions = enumSet;
    }

    public static ev1 valueOf(String str) {
        return (ev1) Enum.valueOf(ev1.class, str);
    }

    public static ev1[] values() {
        return (ev1[]) $VALUES.clone();
    }

    @Override // com.snap.camerakit.internal.y95
    public final EnumSet a() {
        return this.permissions;
    }

    @Override // com.snap.camerakit.internal.y95
    public final zf4 b() {
        return this.delegate;
    }

    @Override // com.snap.camerakit.internal.y95
    public final /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
