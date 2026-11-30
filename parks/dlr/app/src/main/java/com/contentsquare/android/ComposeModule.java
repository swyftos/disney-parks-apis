package com.contentsquare.android;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.core.view.x0;
import g3.v;
import h2.e;
import h2.f;
import j2.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qi.b;
import ui.d;
import yi.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/contentsquare/android/ComposeModule;", "Lqi/b;", "Lui/a;", "Lgi/a;", "viewNodeProcessor", "Lmi/i;", "viewLightProcessor", "<init>", "(Lgi/a;Lmi/i;)V", "()V", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeModule.kt\ncom/contentsquare/android/ComposeModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class ComposeModule implements b, ui.a {

    @NotNull
    public final gi.a a;

    @NotNull
    public final i b;

    public static final class a extends Lambda implements Function1<View, d> {
        public final /* synthetic */ Pair<Integer, Integer> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Pair<Integer, Integer> pair) {
            super(1);
            this.p = pair;
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "child");
            return ComposeModule.this.d(view, this.p);
        }
    }

    public ComposeModule(gi.a aVar, i iVar) {
        Intrinsics.checkNotNullParameter(aVar, "viewNodeProcessor");
        Intrinsics.checkNotNullParameter(iVar, "viewLightProcessor");
        this.a = aVar;
        this.b = iVar;
    }

    @Override // qi.b
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // ui.a
    public final boolean b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof AndroidComposeView;
    }

    @Override // ui.a
    public final void c(View view, c cVar, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cVar, "nativeViewLight");
        if (view instanceof AndroidComposeView) {
            h2.d dVarE = z2.a.e((AndroidComposeView) view);
            Intrinsics.checkNotNullParameter(dVarE, "root");
            Intrinsics.checkNotNullParameter(cVar, "nativeViewLight");
            this.b.c(dVarE, cVar, z);
        }
    }

    @Override // ui.a
    @Nullable
    public final d d(View view, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof AndroidComposeView) {
            return v.c(z2.a.d((AndroidComposeView) view), pair != null ? e.d(f.a(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue())) : null);
        }
        if (view instanceof ViewGroup) {
            return (d) SequencesKt.firstOrNull(SequencesKt.mapNotNull(x0.a((ViewGroup) view), new a(pair)));
        }
        return null;
    }

    @Override // ui.a
    @Nullable
    public final ui.e e(View view, boolean z, Function1<? super Rect, String> function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof AndroidComposeView)) {
            return null;
        }
        h2.d dVarE = z2.a.e((AndroidComposeView) view);
        Intrinsics.checkNotNullParameter(dVarE, "node");
        return this.a.d(dVarE, z, function1);
    }

    @Override // qi.b
    public final void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.b();
    }

    @Override // ui.a
    public final boolean g(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof AndroidViewsHandler;
    }

    @Override // ui.a
    @Nullable
    public final ti.b h(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof AndroidComposeView) {
            return z2.a.e((AndroidComposeView) view);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComposeModule() {
        this(new gi.a(null, 1, 0 == true ? 1 : 0), new i(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }
}
