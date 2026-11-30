package yc;

import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionHelper;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\b\u001a%\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\b\"\u001a\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f\"&\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"(\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\n0\n*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "f", "(Ljava/lang/Class;Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/Extension;", "", "h", "(Lcom/adobe/marketing/mobile/Extension;)V", "g", "", "c", "(Lcom/adobe/marketing/mobile/Extension;)Ljava/lang/String;", "extensionName", "e", "extensionVersion", "a", "extensionFriendlyName", "", "b", "(Lcom/adobe/marketing/mobile/Extension;)Ljava/util/Map;", "extensionMetadata", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/Class;)Ljava/lang/String;", "extensionTypeName", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class c0 {
    @Nullable
    public static final String a(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.a(extension);
    }

    @Nullable
    public static final Map<String, String> b(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.b(extension);
    }

    @Nullable
    public static final String c(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.c(extension);
    }

    public static final String d(@NotNull Class<? extends Extension> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return cls.getName();
    }

    @Nullable
    public static final String e(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        return ExtensionHelper.d(extension);
    }

    @Nullable
    public static final Extension f(@NotNull Class<? extends Extension> cls, @NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            Constructor<? extends Extension> declaredConstructor = cls.getDeclaredConstructor(ExtensionApi.class);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(extensionApi);
        } catch (Exception e) {
            ld.t.a("MobileCore", "ExtensionExt", "Initializing Extension " + cls + " failed with " + e, new Object[0]);
            return null;
        }
    }

    public static final void g(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        ExtensionHelper.e(extension);
    }

    public static final void h(@NotNull Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "<this>");
        ExtensionHelper.f(extension);
    }
}
