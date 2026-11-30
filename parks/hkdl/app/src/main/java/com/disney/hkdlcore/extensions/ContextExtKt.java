package com.disney.hkdlcore.extensions;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import com.disney.hkdlcore.domain.TranslationUseCase;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\"\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¨\u0006\b"}, d2 = {"isDeviceHasCamera", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "localizeWithPriorityPaths", C4Constants.LogDomain.DEFAULT, "key", "priorityPaths", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/disney/hkdlcore/extensions/ContextExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1869#2,2:43\n*S KotlinDebug\n*F\n+ 1 ContextExt.kt\ncom/disney/hkdlcore/extensions/ContextExtKt\n*L\n29#1:43,2\n*E\n"})
public final class ContextExtKt {
    public static final boolean isDeviceHasCamera(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    public static final String localizeWithPriorityPaths(Context context, String str, List<String> list) {
        Map<String, String> propertyContent;
        HKDLCoreComponent hKDLCoreComponent;
        HKDLCoreManager hKDLCoreManagerManager;
        HKDLCommonResourceManager commonResource;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "priorityPaths");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!list.isEmpty()) {
            Object applicationContext = context.getApplicationContext();
            TranslationUseCase translationUseCase = null;
            HKDLCoreComponentProvider hKDLCoreComponentProvider = applicationContext instanceof HKDLCoreComponentProvider ? (HKDLCoreComponentProvider) applicationContext : null;
            if (hKDLCoreComponentProvider != null && (hKDLCoreComponent = hKDLCoreComponentProvider.getHKDLCoreComponent()) != null && (hKDLCoreManagerManager = hKDLCoreComponent.manager()) != null && (commonResource = hKDLCoreManagerManager.getCommonResource()) != null) {
                translationUseCase = commonResource.getTranslationUseCase();
            }
            for (String str2 : CollectionsKt.reversed(list)) {
                if (translationUseCase != null && (propertyContent = translationUseCase.getPropertyContent(str2)) != null) {
                    linkedHashMap.putAll(propertyContent);
                }
            }
        }
        String str3 = (String) linkedHashMap.get(str);
        return (str3 == null || !(StringsKt.isBlank(str3) ^ true)) ? ViewKt.localize(context, str) : str3;
    }

    public static /* synthetic */ String localizeWithPriorityPaths$default(Context context, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return localizeWithPriorityPaths(context, str, list);
    }
}
