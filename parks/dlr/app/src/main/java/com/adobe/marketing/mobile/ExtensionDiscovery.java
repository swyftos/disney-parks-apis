package com.adobe.marketing.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "a", "(Landroid/content/Context;)Ljava/util/List;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionDiscovery.kt\ncom/adobe/marketing/mobile/ExtensionDiscovery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1855#2,2:65\n*S KotlinDebug\n*F\n+ 1 ExtensionDiscovery.kt\ncom/adobe/marketing/mobile/ExtensionDiscovery\n*L\n40#1:65,2\n*E\n"})
public final class ExtensionDiscovery {
    @NotNull
    public final List<Class<? extends Extension>> a(@NotNull Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.adobe.marketing.mobile.ExtensionDiscoveryService"), 128);
            Intrinsics.checkNotNullExpressionValue(serviceInfo, "context.packageManager.g…T_META_DATA\n            )");
            Bundle bundle = serviceInfo.metaData;
            if (bundle != null) {
                Set<String> setKeySet = bundle.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "metadata.keySet()");
                for (String str : setKeySet) {
                    try {
                        linkedHashSet.add(Class.forName(str));
                        t.a("MobileCore", "ExtensionDiscovery", "Discovered extension: " + str + " bundled with the app.", new Object[0]);
                    } catch (Exception e) {
                        t.f("MobileCore", "ExtensionDiscovery", "Failed to load extension class " + str + " - " + e.getCause(), new Object[0]);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                t.a("MobileCore", "ExtensionDiscovery", "No metadata found for service com.adobe.marketing.mobile.ExtensionDiscoveryService.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            t.f("MobileCore", "ExtensionDiscovery", "Service com.adobe.marketing.mobile.ExtensionDiscoveryService not found.", new Object[0]);
        } catch (Exception e2) {
            t.f("MobileCore", "ExtensionDiscovery", "Error " + e2 + " during extension discovery.", new Object[0]);
        }
        t.a("MobileCore", "ExtensionDiscovery", "Found " + linkedHashSet.size() + " extensions.", new Object[0]);
        return CollectionsKt.toList(linkedHashSet);
    }
}
