package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class E4 extends AbstractC0100a5<AbstractC0131d6.c> {

    @NotNull
    public final X4 e;

    @NotNull
    public final N0 f;

    @NotNull
    public final Function2<View, InterfaceC0153f8, AbstractC0119c4> g;

    @NotNull
    public final Logger h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4(@NotNull X4 x4, @NotNull MutableStateFlow mutableStateFlow, @NotNull Z0 z0, @NotNull InterfaceC0306v2 interfaceC0306v2, @NotNull C0304v0 c0304v0) {
        super(mutableStateFlow, interfaceC0306v2);
        Intrinsics.checkNotNullParameter(x4, "screenGraphProducer");
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(z0, "callback");
        Intrinsics.checkNotNullParameter(interfaceC0306v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0304v0, "composeScreenGraphGenerator");
        this.e = x4;
        this.f = z0;
        this.g = c0304v0;
        this.h = new Logger("RegularScreenRecorder");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final void a(AbstractC0131d6 abstractC0131d6) {
        Intrinsics.checkNotNullParameter((AbstractC0131d6.c) abstractC0131d6, CoreConstants.CONTEXT_SCOPE_VALUE);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final boolean b(AbstractC0131d6 abstractC0131d6) {
        Intrinsics.checkNotNullParameter((AbstractC0131d6.c) abstractC0131d6, CoreConstants.CONTEXT_SCOPE_VALUE);
        return true;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final void e() {
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    @NotNull
    public final Logger a() {
        return this.h;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final Object b(AbstractC0131d6 abstractC0131d6, Continuation continuation) {
        X4 x4 = this.e;
        ViewGroup viewGroupB = b();
        Intrinsics.checkNotNull(viewGroupB);
        String strD = d();
        Intrinsics.checkNotNull(strD);
        Object objA = x4.a(viewGroupB, strD, c(), ((C0197k2) this.b).f, this.f, this.g, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
