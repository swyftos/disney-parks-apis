package com.bumptech.glide.integration.compose;

import androidx.compose.ui.graphics.j0;
import com.baidu.platform.comapi.map.MapBundleKey;
import e2.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nRL\u0010\u0017\u001a1\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00050\u000bj\u0002`\u0011¢\u0006\u0002\b\u00128\u0016X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016RL\u0010\u0018\u001a1\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00050\u000bj\u0002`\u0011¢\u0006\u0002\b\u00128\u0016X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/bumptech/glide/integration/compose/a;", "Lcom/bumptech/glide/integration/compose/h;", "<init>", "()V", "Lkotlin/Function0;", "", "invalidate", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", com.baidu.mapsdkplatform.comapi.d.a, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function5;", "Lg2/f;", "Li2/d;", "Le2/k;", "", "Landroidx/compose/ui/graphics/j0;", "Lcom/bumptech/glide/integration/compose/DrawPainter;", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function5;", "c", "()Lkotlin/jvm/functions/Function5;", "drawPlaceholder", "drawCurrent", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements h {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Function5<g2.f, i2.d, k, Float, j0, Unit> drawPlaceholder = c.a;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Function5<g2.f, i2.d, k, Float, j0, Unit> drawCurrent = b.a;

    /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bumptech/glide/integration/compose/a$a;", "Lcom/bumptech/glide/integration/compose/h$a;", "<init>", "()V", "Lcom/bumptech/glide/integration/compose/a;", "a", "()Lcom/bumptech/glide/integration/compose/a;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0136a implements h.a {
        public static final C0136a a = new C0136a();

        private C0136a() {
        }

        @Override // com.bumptech.glide.integration.compose.h.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a build() {
            return a.a;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lg2/f;", "Li2/d;", "painter", "Le2/k;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "a", "(Lg2/f;Li2/d;JFLandroidx/compose/ui/graphics/j0;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function5<g2.f, i2.d, k, Float, j0, Unit> {
        public static final b a = new b();

        b() {
            super(5);
        }

        public final void a(g2.f fVar, i2.d dVar, long j, float f, j0 j0Var) {
            Intrinsics.checkNotNullParameter(fVar, "$this$null");
            Intrinsics.checkNotNullParameter(dVar, "painter");
            dVar.j(fVar, j, f, j0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((g2.f) obj, (i2.d) obj2, ((k) obj3).m(), ((Number) obj4).floatValue(), (j0) obj5);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lg2/f;", "Li2/d;", "<anonymous parameter 0>", "Le2/k;", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "Landroidx/compose/ui/graphics/j0;", "<anonymous parameter 3>", "", "a", "(Lg2/f;Li2/d;JFLandroidx/compose/ui/graphics/j0;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function5<g2.f, i2.d, k, Float, j0, Unit> {
        public static final c a = new c();

        c() {
            super(5);
        }

        public final void a(g2.f fVar, i2.d dVar, long j, float f, j0 j0Var) {
            Intrinsics.checkNotNullParameter(fVar, "$this$null");
            Intrinsics.checkNotNullParameter(dVar, "<anonymous parameter 0>");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((g2.f) obj, (i2.d) obj2, ((k) obj3).m(), ((Number) obj4).floatValue(), (j0) obj5);
            return Unit.INSTANCE;
        }
    }

    private a() {
    }

    @Override // com.bumptech.glide.integration.compose.h
    public Object a(Function0<Unit> function0, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.bumptech.glide.integration.compose.h
    public Function5<g2.f, i2.d, k, Float, j0, Unit> b() {
        return drawCurrent;
    }

    @Override // com.bumptech.glide.integration.compose.h
    public Function5<g2.f, i2.d, k, Float, j0, Unit> c() {
        return drawPlaceholder;
    }

    @Override // com.bumptech.glide.integration.compose.h
    public Object d(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
