package com.contentsquare.android.analytics.internal.features.clientmode.ui.developer;

import androidx.view.r1;
import androidx.view.u1;
import dj.d;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@SourceDebugExtension({"SMAP\nDeveloperActivationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeveloperActivationViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/developer/DeveloperActivationViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1549#2:68\n1620#2,3:69\n*S KotlinDebug\n*F\n+ 1 DeveloperActivationViewModel.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/developer/DeveloperActivationViewModel\n*L\n24#1:68\n24#1:69,3\n*E\n"})
public final class a extends r1 {

    @NotNull
    public final d a;

    /* JADX INFO: renamed from: com.contentsquare.android.analytics.internal.features.clientmode.ui.developer.a$a, reason: collision with other inner class name */
    public static final class C0122a implements u1.c {

        @NotNull
        public final d b;

        public C0122a(@NotNull d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
            this.b = dVar;
        }

        @Override // androidx.lifecycle.u1.c
        @NotNull
        public final <T extends r1> T create(@NotNull Class<T> cls) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            if (Intrinsics.areEqual(cls, a.class)) {
                return new a(this.b);
            }
            T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNullExpressionValue(tNewInstance, "{\n                    mo…tance()\n                }");
            return tNewInstance;
        }
    }

    public a(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
    }
}
