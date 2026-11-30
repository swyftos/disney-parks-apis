package com.contentsquare.android;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.core.view.w0;
import com.baidu.platform.comapi.map.MapBundleKey;
import d3.v;
import e2.e;
import e2.f;
import g2.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import oi.b;
import si.d;
import wi.c;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/contentsquare/android/ComposeModule;", "Loi/b;", "Lsi/a;", "Lei/a;", "viewNodeProcessor", "Lki/i;", "viewLightProcessor", "<init>", "(Lei/a;Lki/i;)V", "()V", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeModule.kt\ncom/contentsquare/android/ComposeModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class ComposeModule implements b, si.a {
    public final ei.a a;
    public final i b;

    public static final class a extends Lambda implements Function1<View, d> {
        public final /* synthetic */ Pair<Integer, Integer> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Pair<Integer, Integer> pair) {
            super(1);
            this.b = pair;
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
            return ComposeModule.this.c(view, this.b);
        }
    }

    public ComposeModule(ei.a aVar, i iVar) {
        Intrinsics.checkNotNullParameter(aVar, "viewNodeProcessor");
        Intrinsics.checkNotNullParameter(iVar, "viewLightProcessor");
        this.a = aVar;
        this.b = iVar;
    }

    @Override // oi.b
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // si.a
    public final boolean b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof AndroidComposeView;
    }

    @Override // si.a
    public final d c(View view, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof AndroidComposeView) {
            return v.c(w2.a.d((AndroidComposeView) view), pair != null ? e.d(f.a(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue())) : null);
        }
        if (view instanceof ViewGroup) {
            return (d) SequencesKt.firstOrNull(SequencesKt.mapNotNull(w0.a((ViewGroup) view), new a(pair)));
        }
        return null;
    }

    @Override // si.a
    public final si.e d(View view, boolean z, Function1<? super Rect, String> function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof AndroidComposeView)) {
            return null;
        }
        e2.d dVarE = w2.a.e((AndroidComposeView) view);
        Intrinsics.checkNotNullParameter(dVarE, "node");
        return this.a.d(dVarE, z, function1);
    }

    @Override // oi.b
    public final void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.b();
    }

    @Override // si.a
    public final boolean f(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof AndroidViewsHandler;
    }

    @Override // si.a
    public final void g(View view, c cVar, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cVar, "nativeViewLight");
        if (view instanceof AndroidComposeView) {
            e2.d dVarE = w2.a.e((AndroidComposeView) view);
            Intrinsics.checkNotNullParameter(dVarE, "root");
            Intrinsics.checkNotNullParameter(cVar, "nativeViewLight");
            this.b.c(dVarE, cVar, z);
        }
    }

    @Override // si.a
    public final ri.b h(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof AndroidComposeView) {
            return w2.a.e((AndroidComposeView) view);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComposeModule() {
        this(new ei.a(null, 1, 0 == true ? 1 : 0), new i(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }
}
