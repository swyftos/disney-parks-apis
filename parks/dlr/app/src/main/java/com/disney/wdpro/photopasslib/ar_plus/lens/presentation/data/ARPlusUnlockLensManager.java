package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data;

import android.content.SharedPreferences;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUnlockedLens;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)V", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "getGson", "()Lcom/google/gson/Gson;", "unlockLens", "", ARPlusLensActivity.LENS_ID, "", "lensUnlockedSeconds", "", "getUnlockedLenses", "", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUnlockedLens;", "shouldLockLens", "", "lockLens", "shouldUnlockForever", "lensDurationSeconds", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nARPlusUnlockLensManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusUnlockLensManager.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager\n+ 2 Gson.kt\ncom/disney/wdpro/photopasscommons/ext/GsonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n10#2:96\n295#3,2:97\n*S KotlinDebug\n*F\n+ 1 ARPlusUnlockLensManager.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager\n*L\n56#1:96\n67#1:97,2\n*E\n"})
public final class ARPlusUnlockLensManager {
    public static final int $stable = 8;

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public ARPlusUnlockLensManager(@NotNull SharedPreferences sharedPreferences, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.sharedPreferences = sharedPreferences;
        this.gson = gson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lockLens$lambda$0(String str, ARPlusUnlockedLens aRPlusUnlockedLens) {
        Intrinsics.checkNotNullParameter(aRPlusUnlockedLens, "unlockedLens");
        return Intrinsics.areEqual(aRPlusUnlockedLens.getLensId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lockLens$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean shouldUnlockForever(long lensDurationSeconds) {
        return lensDurationSeconds == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockLens$lambda$0(String str, ARPlusUnlockedLens aRPlusUnlockedLens) {
        Intrinsics.checkNotNullParameter(aRPlusUnlockedLens, "unlockedLens");
        return Intrinsics.areEqual(aRPlusUnlockedLens.getLensId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlockLens$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public final Gson getGson() {
        return this.gson;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @NotNull
    public final List<ARPlusUnlockedLens> getUnlockedLenses() {
        String string = this.sharedPreferences.getString(PhotoPassExtensionsUtils.AR_PLUS_UNLOCKED_LENSES, "");
        if (string == null || string.length() <= 0) {
            return CollectionsKt.emptyList();
        }
        Gson gson = this.gson;
        Type type = new TypeToken<List<? extends ARPlusUnlockedLens>>() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager$getUnlockedLenses$$inlined$fromJson$1
        }.getType();
        Object objFromJson = gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type);
        Intrinsics.checkNotNull(objFromJson);
        return (List) objFromJson;
    }

    public final void lockLens(@NotNull final String lensId) {
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        List mutableList = CollectionsKt.toMutableList(getUnlockedLenses());
        final Function1 function1 = new Function1() { // from class: r40.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ARPlusUnlockLensManager.lockLens$lambda$0(lensId, (ARPlusUnlockedLens) obj));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: r40.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ARPlusUnlockLensManager.lockLens$lambda$1(function1, obj);
            }
        });
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Gson gson = this.gson;
        editorEdit.putString(PhotoPassExtensionsUtils.AR_PLUS_UNLOCKED_LENSES, gson == null ? gson.toJson(mutableList) : GsonInstrumentation.toJson(gson, mutableList)).apply();
    }

    public final boolean shouldLockLens(@NotNull String lensId) {
        Object next;
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        Iterator<T> it = getUnlockedLenses().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ARPlusUnlockedLens) next).getLensId(), lensId));
        ARPlusUnlockedLens aRPlusUnlockedLens = (ARPlusUnlockedLens) next;
        if (aRPlusUnlockedLens == null) {
            return false;
        }
        return LocalDateTime.now().isAfter(LocalDateTime.parse(aRPlusUnlockedLens.getEndDate()));
    }

    public final void unlockLens(@NotNull final String lensId, long lensUnlockedSeconds) {
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        List mutableList = CollectionsKt.toMutableList(getUnlockedLenses());
        final Function1 function1 = new Function1() { // from class: r40.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ARPlusUnlockLensManager.unlockLens$lambda$0(lensId, (ARPlusUnlockedLens) obj));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: r40.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ARPlusUnlockLensManager.unlockLens$lambda$1(function1, obj);
            }
        });
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        LocalDateTime localDateTimePlusSeconds = shouldUnlockForever(lensUnlockedSeconds) ? LocalDateTime.MAX : localDateTimeNow.plusSeconds(lensUnlockedSeconds);
        String string = localDateTimeNow.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = localDateTimePlusSeconds.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        mutableList.add(new ARPlusUnlockedLens(string, string2, lensId));
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Gson gson = this.gson;
        editorEdit.putString(PhotoPassExtensionsUtils.AR_PLUS_UNLOCKED_LENSES, gson == null ? gson.toJson(mutableList) : GsonInstrumentation.toJson(gson, mutableList)).apply();
    }
}
