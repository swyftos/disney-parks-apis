package com.contentsquare.android.sdk;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Predicate;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0185g0 {

    @Nullable
    public static C0185g0 e;

    @NonNull
    public final C0167e2 a;

    @Nullable
    @VisibleForTesting
    public String b;

    @Nullable
    @VisibleForTesting
    public C0218j3 c;

    @NonNull
    public final Logger d;

    public C0185g0() {
        F7 f7 = new F7(Q1.f);
        Intrinsics.checkNotNullParameter(f7, "touchTargetDetector");
        C0167e2 c0167e2 = new C0167e2(f7, 62);
        this.d = new Logger("BridgeEventProcessor");
        this.a = c0167e2;
    }

    public final void a(@NonNull Activity activity, @NonNull final String str) {
        this.d.d("findView: " + str);
        this.c = null;
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        Predicate<View> predicate = Q1.f;
        K2.a aVar = new K2.a() { // from class: com.contentsquare.android.sdk.g0$$ExternalSyntheticLambda0
            @Override // com.contentsquare.android.sdk.K2.a
            public final void a(View view) {
                this.f$0.a(str, view);
            }
        };
        Intrinsics.checkNotNullParameter(aVar, "processor");
        Intrinsics.checkNotNullParameter(predicate, "viewFilter");
        new K2(aVar, predicate).a(viewGroup);
    }

    public final /* synthetic */ void a(String str, View view) {
        if (view.getClass().getName().contains(str)) {
            this.c = new C0218j3(view);
        }
    }
}
