package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0015B5\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e\"\u0004\b\u0001\u0010\u00012\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00010\nH\u0016J&\u0010\u000f\u001a\u00020\u0010\"\u0004\b\u0001\u0010\u00012\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00010\nH\u0016J \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DefaultSharedPrefsInfoVersionEnforcer;", "T", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefsInfoVersionEnforcer;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "prefsFilename", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dataToRemoveKey", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V", "isSharedPrefsInfoAnnotationPresent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "checkPrefsVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "verifyVersionIsUpToDate", "mostRecentVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "className", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultSharedPrefsInfoVersionEnforcer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSharedPrefsInfoVersionEnforcer.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/common/DefaultSharedPrefsInfoVersionEnforcer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n4225#2,11:65\n4225#2,11:76\n*S KotlinDebug\n*F\n+ 1 DefaultSharedPrefsInfoVersionEnforcer.kt\ncom/disney/wdpro/locationservices/location_regions/data/storage/common/DefaultSharedPrefsInfoVersionEnforcer\n*L\n22#1:65,11\n35#1:76,11\n*E\n"})
public final class DefaultSharedPrefsInfoVersionEnforcer<T> implements SharedPrefsInfoVersionEnforcer {

    @NotNull
    private static final String PREFS_VERSION_KEY = "PREFS_VERSION_KEY";

    @NotNull
    private final WeakReference<Context> appContext;

    @NotNull
    private final String prefsFilename;

    public DefaultSharedPrefsInfoVersionEnforcer(@NotNull WeakReference<Context> weakReference, @NotNull String str, @NotNull String str2, @NotNull Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(str, "prefsFilename");
        Intrinsics.checkNotNullParameter(str2, "dataToRemoveKey");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.appContext = weakReference;
        this.prefsFilename = str;
        checkPrefsVersion(str2, cls);
    }

    private final void verifyVersionIsUpToDate(int mostRecentVersion, String dataToRemoveKey, String className) {
        Context context = this.appContext.get();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.prefsFilename, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (mostRecentVersion != sharedPreferences.getInt(PREFS_VERSION_KEY, 0)) {
            editorEdit.remove(dataToRemoveKey).commit();
            editorEdit.putInt(PREFS_VERSION_KEY, mostRecentVersion).commit();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfoVersionEnforcer
    public <T> void checkPrefsVersion(@NotNull String dataToRemoveKey, @NotNull Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(dataToRemoveKey, "dataToRemoveKey");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Annotation[] annotations = clazz.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : annotations) {
                if (annotation instanceof SharedPrefsInfo) {
                    arrayList.add(annotation);
                }
            }
            SharedPrefsInfo sharedPrefsInfo = (SharedPrefsInfo) CollectionsKt.firstOrNull(arrayList);
            if (sharedPrefsInfo != null) {
                int iVersion = sharedPrefsInfo.version();
                String simpleName = clazz.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                verifyVersionIsUpToDate(iVersion, dataToRemoveKey, simpleName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfoVersionEnforcer
    public <T> boolean isSharedPrefsInfoAnnotationPresent(@NotNull Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Annotation[] annotations = clazz.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : annotations) {
                if (annotation instanceof SharedPrefsInfo) {
                    arrayList.add(annotation);
                }
            }
            return CollectionsKt.firstOrNull(arrayList) != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
