package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionHelper;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionExt.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0002H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"&\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004\"(\u0010\u000b\u001a\n \f*\u0004\u0018\u00010\u00010\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0018"}, d2 = {"extensionFriendlyName", "", "Lcom/adobe/marketing/mobile/Extension;", "getExtensionFriendlyName", "(Lcom/adobe/marketing/mobile/Extension;)Ljava/lang/String;", "extensionMetadata", "", "getExtensionMetadata", "(Lcom/adobe/marketing/mobile/Extension;)Ljava/util/Map;", "extensionName", "getExtensionName", "extensionTypeName", "kotlin.jvm.PlatformType", "Ljava/lang/Class;", "getExtensionTypeName", "(Ljava/lang/Class;)Ljava/lang/String;", "extensionVersion", "getExtensionVersion", "initWith", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "onExtensionRegistered", "", "onExtensionUnregistered", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ExtensionExtKt {
    public static final Extension initWith(Class<? extends Extension> cls, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            Constructor<? extends Extension> declaredConstructor = cls.getDeclaredConstructor(ExtensionApi.class);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(extensionApi);
        } catch (Exception e) {
            Log.debug(CoreConstants.LOG_TAG, "ExtensionExt", "Initializing Extension " + cls + " failed with " + e, new Object[0]);
            return null;
        }
    }

    public static final String getExtensionName(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.getName(extension);
    }

    public static final String getExtensionVersion(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.getVersion(extension);
    }

    public static final String getExtensionFriendlyName(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.getFriendlyName(extension);
    }

    public static final Map<String, String> getExtensionMetadata(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.getMetadata(extension);
    }

    public static final void onExtensionUnregistered(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        ExtensionHelper.notifyUnregistered(extension);
    }

    public static final void onExtensionRegistered(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        ExtensionHelper.notifyRegistered(extension);
    }

    public static final String getExtensionTypeName(Class<? extends Extension> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return cls.getName();
    }
}
