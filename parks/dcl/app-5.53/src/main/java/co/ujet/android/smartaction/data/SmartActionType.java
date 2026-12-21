package co.ujet.android.smartaction.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/data/SmartActionType;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public enum SmartActionType {
    PHOTO("request_photos"),
    TAKE_PHOTO("request_take_photos"),
    SELECT_PHOTO_FROM_LIBRARY("request_select_photos_from_library"),
    /* JADX INFO: Fake field, exist only in values array */
    PHOTO_PREVIEW("request_photos_preview"),
    SCREENSHOT_PREVIEW("request_screenshots_preview"),
    SCREENSHOT("request_screenshots"),
    TEXT("request_text"),
    VIDEO("request_videos"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_PREVIEW("request_videos_preview"),
    VERIFY("request_verification"),
    COBROWSE("request_cobrowse");

    public final String a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/data/SmartActionType$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nSmartActionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartActionType.kt\nco/ujet/android/smartaction/data/SmartActionType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,21:1\n1310#2,2:22\n*S KotlinDebug\n*F\n+ 1 SmartActionType.kt\nco/ujet/android/smartaction/data/SmartActionType$Companion\n*L\n18#1:22,2\n*E\n"})
    public static final class Companion {
        public static SmartActionType a(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            for (SmartActionType smartActionType : SmartActionType.values()) {
                if (Intrinsics.areEqual(smartActionType.a, str)) {
                    return smartActionType;
                }
            }
            return null;
        }
    }

    SmartActionType(String str) {
        this.a = str;
    }
}
