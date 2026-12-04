package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.sdk.AbstractC0131d6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public abstract class AbstractC0100a5<CONTEXT extends AbstractC0131d6> {

    @NotNull
    public final MutableStateFlow<Z4> a;

    @NotNull
    public final InterfaceC0306v2 b;

    @Nullable
    public String c;

    @Nullable
    public Bitmap d;

    public AbstractC0100a5(@NotNull MutableStateFlow<Z4> mutableStateFlow, @NotNull InterfaceC0306v2 interfaceC0306v2) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(interfaceC0306v2, "glassPane");
        this.a = mutableStateFlow;
        this.b = interfaceC0306v2;
    }

    @NotNull
    public abstract Logger a();

    @Nullable
    public final Object a(@NotNull CONTEXT context, @NotNull Continuation<? super Unit> continuation) {
        if (b(context)) {
            this.a.tryEmit(Z4.c.a);
        }
        if (d() == null) {
            a().e("Failed to capture screen, no screenview");
            Z4.b.d dVar = Z4.b.d.a;
            Intrinsics.checkNotNullParameter(dVar, "reason");
            this.a.tryEmit(new Z4.a(dVar, c()));
        } else {
            if (b() != null) {
                a(context);
                if (b(context)) {
                    e();
                }
                Object objB = b(context, continuation);
                return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
            }
            a().e("Failed to capture screen, decorView is null");
            Z4.b.e eVar = Z4.b.e.a;
            Intrinsics.checkNotNullParameter(eVar, "reason");
            this.a.tryEmit(new Z4.a(eVar, c()));
        }
        return Unit.INSTANCE;
    }

    @VisibleForTesting(otherwise = 4)
    public abstract void a(@NotNull CONTEXT context);

    @Nullable
    public final ViewGroup b() {
        return ((C0197k2) this.b).h.get();
    }

    @VisibleForTesting(otherwise = 4)
    @Nullable
    public abstract Object b(@NotNull CONTEXT context, @NotNull Continuation<? super Unit> continuation);

    public abstract boolean b(@NotNull CONTEXT context);

    @NotNull
    public final String c() {
        String str = ((C0197k2) this.b).e;
        return str == null ? "" : str;
    }

    @Nullable
    public final String d() {
        return ((C0197k2) this.b).d;
    }

    @VisibleForTesting(otherwise = 4)
    public abstract void e();

    public final void a(@NotNull Throwable th) {
        Z4.b bVar;
        Intrinsics.checkNotNullParameter(th, "exception");
        if (th instanceof OutOfMemoryError) {
            bVar = Z4.b.f.a;
        } else {
            Intrinsics.checkNotNullParameter(th, "<this>");
            String message = th.getMessage();
            bVar = (message == null || !StringsKt.contains$default(message, "hardware bitmap", false, 2, (Object) null)) ? Z4.b.e.a : Z4.b.a.a;
        }
        a().e(th, "Failed to capture screen: " + bVar);
        Intrinsics.checkNotNullParameter(bVar, "reason");
        this.a.tryEmit(new Z4.a(bVar, c()));
    }
}
