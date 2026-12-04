package com.contentsquare.android.sdk;

import android.view.View;
import androidx.core.util.Predicate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0178i3 implements InterfaceC0177i2 {
    @Override // com.contentsquare.android.sdk.InterfaceC0177i2
    @Nullable
    public final C0167h2 a(@NotNull InterfaceC0177i2.a aVar) {
        C0167h2 c0167h2;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(aVar, "request");
        x8<View> x8Var = aVar.a;
        Predicate predicate = new Predicate() { // from class: com.contentsquare.android.sdk.i3$$ExternalSyntheticLambda0
            public final boolean test(Object obj3) {
                return C0178i3.a((View) obj3);
            }
        };
        x8Var.getClass();
        Intrinsics.checkNotNullParameter(predicate, "filter");
        x8.a aVar2 = x8Var.b;
        while (true) {
            c0167h2 = null;
            if (aVar2 == null) {
                obj = null;
                break;
            }
            obj = aVar2.a.get();
            if (obj != null && predicate.test(obj)) {
                break;
            }
            aVar2 = aVar2.c;
        }
        View view = (View) obj;
        if (view == null) {
            x8.a aVar3 = aVar.a.b;
            while (true) {
                if (aVar3 == null) {
                    obj2 = null;
                    break;
                }
                obj2 = aVar3.a.get();
                if (obj2 != null) {
                    break;
                }
                aVar3 = aVar3.c;
            }
            view = (View) obj2;
        }
        if (view != null) {
            c0167h2 = new C0167h2(view, C0167h2.d, (view.isClickable() && view.hasOnClickListeners()) ? false : true);
        }
        return c0167h2;
    }

    public static final boolean a(View view) {
        return view != null && view.isClickable();
    }
}
