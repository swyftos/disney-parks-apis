package com.contentsquare.android.analytics.internal.features.clientmode.ui.developer;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nDeveloperActivationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeveloperActivationViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/developer/DeveloperActivationViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1549#2:68\n1620#2,3:69\n*S KotlinDebug\n*F\n+ 1 DeveloperActivationViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/developer/DeveloperActivationViewModel\n*L\n24#1:68\n24#1:69,3\n*E\n"})
public final class a extends ViewModel {

    @NotNull
    public final PreferencesStore a;

    /* JADX INFO: renamed from: com.contentsquare.android.analytics.internal.features.clientmode.ui.developer.a$a, reason: collision with other inner class name */
    public static final class C0024a implements ViewModelProvider.Factory {

        @NotNull
        public final PreferencesStore a;

        public C0024a(@NotNull PreferencesStore preferencesStore) {
            Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
            this.a = preferencesStore;
        }

        @NotNull
        public final <T extends ViewModel> T create(@NotNull Class<T> cls) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            if (Intrinsics.areEqual(cls, a.class)) {
                return new a(this.a);
            }
            T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNullExpressionValue(tNewInstance, "{\n                    mo…tance()\n                }");
            return tNewInstance;
        }
    }

    public a(@NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = preferencesStore;
    }
}
