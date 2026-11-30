package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001aJ0\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00018\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0094@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0004J\b\u0010!\u001a\u00020\u0017H\u0004R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\rX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "T", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "fileName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/ref/WeakReference;Lcom/google/gson/Gson;Ljava/lang/String;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "prefsReader", "getPrefsReader", "()Landroid/content/SharedPreferences;", "prefsEditor", "Landroid/content/SharedPreferences$Editor;", "getPrefsEditor", "()Landroid/content/SharedPreferences$Editor;", "save", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "key", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "load", "default", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAll", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class SharedPrefs<T> {

    @NotNull
    public static final String PREFS_FILENAME = "LOCATION_REGIONS_PREFS";

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences.Editor prefsEditor;

    @NotNull
    private final SharedPreferences prefsReader;
    private final SharedPreferences sharedPreferences;

    public SharedPrefs(@NotNull WeakReference<Context> weakReference, @NotNull Gson gson, @NotNull String str) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.gson = gson;
        Context context = weakReference.get();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.sharedPreferences = sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        this.prefsReader = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        this.prefsEditor = editorEdit;
    }

    static /* synthetic */ <T> Object load$suspendImpl(SharedPrefs<T> sharedPrefs, String str, T t, Class<T> cls, Continuation<? super T> continuation) {
        SharedPreferences sharedPreferences = ((SharedPrefs) sharedPrefs).prefsReader;
        String str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        String string = sharedPreferences.getString(str, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
        if (string != null) {
            str2 = string;
        }
        if (str2.length() == 0) {
            return t;
        }
        Gson gson = ((SharedPrefs) sharedPrefs).gson;
        return gson == null ? gson.fromJson(str2, cls) : GsonInstrumentation.fromJson(gson, str2, cls);
    }

    protected final void delete(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefsEditor.remove(key).commit();
    }

    protected final void deleteAll() {
        this.prefsEditor.clear().commit();
    }

    @NotNull
    protected final SharedPreferences.Editor getPrefsEditor() {
        return this.prefsEditor;
    }

    @NotNull
    protected final SharedPreferences getPrefsReader() {
        return this.prefsReader;
    }

    @Nullable
    protected Object load(@NotNull String str, @Nullable T t, @NotNull Class<T> cls, @NotNull Continuation<? super T> continuation) {
        return load$suspendImpl(this, str, t, cls, continuation);
    }

    protected void save(@NotNull String key, T data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Gson gson = this.gson;
        this.prefsEditor.putString(key, gson == null ? gson.toJson(data) : GsonInstrumentation.toJson(gson, data)).apply();
    }

    public /* synthetic */ SharedPrefs(WeakReference weakReference, Gson gson, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(weakReference, gson, (i & 4) != 0 ? PREFS_FILENAME : str);
    }
}
