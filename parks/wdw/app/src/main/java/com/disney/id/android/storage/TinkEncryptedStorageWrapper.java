package com.disney.id.android.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u000eH\u0016J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u001cH\u0016J\u0013\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010#\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/id/android/storage/TinkEncryptedStorageWrapper;", "Landroid/content/SharedPreferences;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "prefsName", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "tinkStorage", "Lcom/disney/id/android/storage/TinkEncryptedStorage;", "listeners", C4Constants.LogDomain.DEFAULT, "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "getAll", C4Constants.LogDomain.DEFAULT, "getString", "key", "defValue", "getStringSet", C4Constants.LogDomain.DEFAULT, "defValues", "getInt", C4Constants.LogDomain.DEFAULT, "getLong", C4Constants.LogDomain.DEFAULT, "getFloat", C4Constants.LogDomain.DEFAULT, "getBoolean", C4Constants.LogDomain.DEFAULT, "contains", "edit", "Landroid/content/SharedPreferences$Editor;", "registerOnSharedPreferenceChangeListener", C4Constants.LogDomain.DEFAULT, "listener", "unregisterOnSharedPreferenceChangeListener", "TinkEditor", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTinkEncryptedStorageWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TinkEncryptedStorageWrapper.kt\ncom/disney/id/android/storage/TinkEncryptedStorageWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public final class TinkEncryptedStorageWrapper implements SharedPreferences {
    public static final int $stable = 8;

    @NotNull
    private final List<SharedPreferences.OnSharedPreferenceChangeListener> listeners;

    @NotNull
    private final TinkEncryptedStorage tinkStorage;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ&\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u001c\u0010\u0012\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0014\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010 \u001a\u00020\u0001H\u0016J\b\u0010!\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/id/android/storage/TinkEncryptedStorageWrapper$TinkEditor;", "Landroid/content/SharedPreferences$Editor;", "tinkStorage", "Lcom/disney/id/android/storage/TinkEncryptedStorage;", "listeners", C4Constants.LogDomain.DEFAULT, "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/disney/id/android/storage/TinkEncryptedStorage;Ljava/util/List;Landroid/content/SharedPreferences;)V", "keysChanged", C4Constants.LogDomain.DEFAULT, "putAndTrack", "key", "action", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "putString", "value", "putStringSet", "values", C4Constants.LogDomain.DEFAULT, "putInt", C4Constants.LogDomain.DEFAULT, "putLong", C4Constants.LogDomain.DEFAULT, "putFloat", C4Constants.LogDomain.DEFAULT, "putBoolean", C4Constants.LogDomain.DEFAULT, "remove", "clear", "commit", "apply", "notifyListeners", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nTinkEncryptedStorageWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TinkEncryptedStorageWrapper.kt\ncom/disney/id/android/storage/TinkEncryptedStorageWrapper$TinkEditor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1869#2,2:107\n1869#2:109\n1869#2,2:110\n1870#2:112\n*S KotlinDebug\n*F\n+ 1 TinkEncryptedStorageWrapper.kt\ncom/disney/id/android/storage/TinkEncryptedStorageWrapper$TinkEditor\n*L\n80#1:107,2\n98#1:109\n99#1:110,2\n98#1:112\n*E\n"})
    static final class TinkEditor implements SharedPreferences.Editor {

        @NotNull
        private final List<String> keysChanged;

        @NotNull
        private final List<SharedPreferences.OnSharedPreferenceChangeListener> listeners;

        @NotNull
        private final SharedPreferences sharedPreferences;

        @NotNull
        private final TinkEncryptedStorage tinkStorage;

        public TinkEditor(@NotNull TinkEncryptedStorage tinkEncryptedStorage, @NotNull List<SharedPreferences.OnSharedPreferenceChangeListener> list, @NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(tinkEncryptedStorage, "tinkStorage");
            Intrinsics.checkNotNullParameter(list, "listeners");
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            this.tinkStorage = tinkEncryptedStorage;
            this.listeners = list;
            this.sharedPreferences = sharedPreferences;
            this.keysChanged = new ArrayList();
        }

        private final void notifyListeners() {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.listeners) {
                Iterator<T> it = this.keysChanged.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.sharedPreferences, (String) it.next());
                }
            }
        }

        private final SharedPreferences.Editor putAndTrack(String key, Function1<? super String, Unit> action) {
            if (key != null) {
                action.invoke(key);
                this.keysChanged.add(key);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putBoolean$lambda$7(TinkEditor tinkEditor, boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.putBoolean(str, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putFloat$lambda$6(TinkEditor tinkEditor, float f, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.putFloat(str, f);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putInt$lambda$4(TinkEditor tinkEditor, int i, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.putInt(str, i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putLong$lambda$5(TinkEditor tinkEditor, long j, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.putLong(str, j);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putString$lambda$2(TinkEditor tinkEditor, String str, String str2) {
            Intrinsics.checkNotNullParameter(str2, "it");
            tinkEditor.tinkStorage.putString(str2, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit putStringSet$lambda$3(TinkEditor tinkEditor, Set set, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.putStringSet(str, set);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit remove$lambda$8(TinkEditor tinkEditor, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            tinkEditor.tinkStorage.remove(str);
            return Unit.INSTANCE;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            notifyListeners();
            this.keysChanged.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor clear() {
            List list = CollectionsKt.toList(this.tinkStorage.getAll().keySet());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.tinkStorage.remove((String) it.next());
            }
            this.keysChanged.addAll(list);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            notifyListeners();
            this.keysChanged.clear();
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putBoolean(@Nullable String key, final boolean value) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.d
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putBoolean$lambda$7(this.a, value, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putFloat(@Nullable String key, final float value) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.f
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putFloat$lambda$6(this.a, value, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putInt(@Nullable String key, final int value) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.g
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putInt$lambda$4(this.a, value, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putLong(@Nullable String key, final long value) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.b
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putLong$lambda$5(this.a, value, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putString(@Nullable String key, @Nullable final String value) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.a
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putString$lambda$2(this.a, value, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putStringSet(@Nullable String key, @Nullable final Set<String> values) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.e
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.putStringSet$lambda$3(this.a, values, (String) obj);
                }
            });
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor remove(@Nullable String key) {
            return putAndTrack(key, new Function1() { // from class: com.disney.id.android.storage.c
                public final Object invoke(Object obj) {
                    return TinkEncryptedStorageWrapper.TinkEditor.remove$lambda$8(this.a, (String) obj);
                }
            });
        }
    }

    public TinkEncryptedStorageWrapper(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "prefsName");
        this.tinkStorage = new TinkEncryptedStorage(context, str);
        this.listeners = new ArrayList();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(@Nullable String key) {
        if (key != null) {
            return this.tinkStorage.contains(key);
        }
        return false;
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public SharedPreferences.Editor edit() {
        return new TinkEditor(this.tinkStorage, this.listeners, this);
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public Map<String, ?> getAll() {
        return MapsKt.toMutableMap(this.tinkStorage.getAll());
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@Nullable String key, boolean defValue) {
        return key != null ? this.tinkStorage.getBoolean(key, defValue) : defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@Nullable String key, float defValue) {
        return key != null ? this.tinkStorage.getFloat(key, defValue) : defValue;
    }

    @Override // android.content.SharedPreferences
    public int getInt(@Nullable String key, int defValue) {
        return key != null ? this.tinkStorage.getInt(key, defValue) : defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(@Nullable String key, long defValue) {
        return key != null ? this.tinkStorage.getLong(key, defValue) : defValue;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(@Nullable String key, @Nullable String defValue) {
        String string;
        return (key == null || (string = this.tinkStorage.getString(key, defValue)) == null) ? defValue : string;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(@Nullable String key, @Nullable Set<String> defValues) {
        if (key != null) {
            Set<String> stringSet = this.tinkStorage.getStringSet(key, defValues);
            Set<String> mutableSet = stringSet != null ? CollectionsKt.toMutableSet(stringSet) : null;
            if (mutableSet != null) {
                return mutableSet;
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener listener) {
        if (listener != null) {
            this.listeners.add(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener listener) {
        if (listener != null) {
            this.listeners.remove(listener);
        }
    }
}
