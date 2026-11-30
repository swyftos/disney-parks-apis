package com.bumptech.glide.integration.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.x1;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.List;
import java.util.Map;
import k1.d3;
import k1.f3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.c0;
import u2.d0;
import u2.e0;
import u2.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a§\u0001\u0010\u0019\u001a\u00020\u00182\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112*\b\u0002\u0010\u0017\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ah\u0010\u001e\u001a\u00020\u00182\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042*\b\u0002\u0010\u0017\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0015`\u00162\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010 \u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010$\u001a\u00020\u000e2\b\b\u0001\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001aY\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010'\u001a\u00020&2(\u0010\u0017\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0015`\u00162\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b,\u0010-*@\u0010/\u001a\u0004\b\u0000\u0010.\"\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00132\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u0013¨\u00060"}, d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Lcom/bumptech/glide/integration/compose/e;", "loading", "failure", "Lcom/bumptech/glide/integration/compose/h$a;", "transition", "Lkotlin/Function1;", "Lcom/bumptech/glide/n;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/integration/compose/RequestBuilderTransform;", "requestBuilderTransform", "", "a", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;Lcom/bumptech/glide/integration/compose/e;Lcom/bumptech/glide/integration/compose/e;Lcom/bumptech/glide/integration/compose/h$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lrg/b;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "c", "(Lcom/bumptech/glide/integration/compose/e;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", "resourceId", "i", "(I)Lcom/bumptech/glide/integration/compose/e;", "Lcom/bumptech/glide/o;", "requestManager", "j", "(Ljava/lang/Object;Lcom/bumptech/glide/o;Lkotlin/jvm/functions/Function1;Lu2/h;Landroidx/compose/runtime/Composer;I)Lcom/bumptech/glide/n;", "h", "(Lcom/bumptech/glide/n;Lu2/h;)Lcom/bumptech/glide/n;", com.baidu.mapsdkplatform.comapi.d.a, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "T", "RequestBuilderTransform", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlideImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlideImage.kt\ncom/bumptech/glide/integration/compose/GlideImageKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,475:1\n76#2:476\n76#2:485\n76#2:486\n76#2:574\n1#3:477\n36#4:478\n36#4:487\n67#4,3:494\n66#4:497\n67#4,3:504\n66#4:507\n67#4,3:514\n66#4:517\n67#4,3:524\n66#4:527\n456#4,8:551\n464#4,3:565\n467#4,3:569\n83#4,3:575\n286#4,8:589\n294#4,2:609\n1097#5,6:479\n1097#5,6:488\n1097#5,6:498\n1097#5,6:508\n1097#5,6:518\n1097#5,6:528\n1097#5,6:578\n66#6,6:534\n72#6:568\n76#6:573\n78#7,11:540\n91#7:572\n123#7,5:584\n129#7,5:597\n134#7:608\n136#7:611\n4144#8,6:559\n4144#8,6:602\n*S KotlinDebug\n*F\n+ 1 GlideImage.kt\ncom/bumptech/glide/integration/compose/GlideImageKt\n*L\n101#1:476\n111#1:485\n258#1:486\n317#1:574\n101#1:478\n258#1:487\n260#1:494,3\n260#1:497\n265#1:504,3\n265#1:507\n268#1:514,3\n268#1:517\n273#1:524,3\n273#1:527\n282#1:551,8\n282#1:565,3\n282#1:569,3\n436#1:575,3\n469#1:589,8\n469#1:609,2\n101#1:479,6\n258#1:488,6\n260#1:498,6\n265#1:508,6\n268#1:518,6\n273#1:528,6\n436#1:578,6\n282#1:534,6\n282#1:568\n282#1:573\n282#1:540,11\n282#1:572\n469#1:584,5\n469#1:597,5\n469#1:608\n469#1:611\n282#1:559,6\n469#1:602,6\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> {
        public static final a a = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bumptech.glide.n<Drawable> invoke(com.bumptech.glide.n<Drawable> nVar) {
            Intrinsics.checkNotNullParameter(nVar, "it");
            return nVar;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class C0137b extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Object a;
        final /* synthetic */ String b;
        final /* synthetic */ Modifier c;
        final /* synthetic */ y1.e d;
        final /* synthetic */ u2.h e;
        final /* synthetic */ float f;
        final /* synthetic */ j0 g;
        final /* synthetic */ com.bumptech.glide.integration.compose.e h;
        final /* synthetic */ com.bumptech.glide.integration.compose.e i;
        final /* synthetic */ com.bumptech.glide.integration.compose.h.a j;
        final /* synthetic */ Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> k;
        final /* synthetic */ int l;
        final /* synthetic */ int m;
        final /* synthetic */ int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0137b(Object obj, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f, j0 j0Var, com.bumptech.glide.integration.compose.e eVar2, com.bumptech.glide.integration.compose.e eVar3, com.bumptech.glide.integration.compose.h.a aVar, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, int i, int i2, int i3) {
            super(2);
            this.a = obj;
            this.b = str;
            this.c = modifier;
            this.d = eVar;
            this.e = hVar;
            this.f = f;
            this.g = j0Var;
            this.h = eVar2;
            this.i = eVar3;
            this.j = aVar;
            this.k = function1;
            this.l = i;
            this.m = i2;
            this.n = i3;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(Composer composer, int i) throws NoWhenBranchMatchedException {
            b.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, composer, k2.a(this.l | 1), k2.a(this.m), this.n);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/bumptech/glide/n;", "Landroid/graphics/drawable/Drawable;", "it", "a", "(Lcom/bumptech/glide/n;)Lcom/bumptech/glide/n;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> {
        final /* synthetic */ com.bumptech.glide.n<Drawable> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.bumptech.glide.n<Drawable> nVar) {
            super(1);
            this.a = nVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bumptech.glide.n<Drawable> invoke(com.bumptech.glide.n<Drawable> nVar) {
            Intrinsics.checkNotNullParameter(nVar, "it");
            return this.a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrg/b;", "", "a", "(Lrg/b;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function3<rg.b, Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> a;
        final /* synthetic */ Function2<Composer, Integer, Unit> b;
        final /* synthetic */ String c;
        final /* synthetic */ Modifier d;
        final /* synthetic */ y1.e e;
        final /* synthetic */ u2.h f;
        final /* synthetic */ float g;
        final /* synthetic */ j0 h;
        final /* synthetic */ int i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f, j0 j0Var, int i) {
            super(3);
            this.a = function2;
            this.b = function3;
            this.c = str;
            this.d = modifier;
            this.e = eVar;
            this.f = hVar;
            this.g = f;
            this.h = j0Var;
            this.i = i;
        }

        public final void a(rg.b bVar, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(bVar, "$this$GlideSubcomposition");
            if ((i & 14) == 0) {
                i2 = (composer.changed(bVar) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 91) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1823704622, i, -1, "com.bumptech.glide.integration.compose.GlideImage.<anonymous> (GlideImage.kt:119)");
            }
            if (Intrinsics.areEqual(bVar.getState(), com.bumptech.glide.integration.compose.f.b.a) && this.a != null) {
                composer.N(-1111684313);
                this.a.invoke(composer, 0);
                composer.Z();
            } else if (!Intrinsics.areEqual(bVar.getState(), com.bumptech.glide.integration.compose.f.a.a) || this.b == null) {
                composer.N(-1111684163);
                i2.d painter = bVar.getPainter();
                String str = this.c;
                Modifier modifier = this.d;
                y1.e eVar = this.e;
                u2.h hVar = this.f;
                float f = this.g;
                j0 j0Var = this.h;
                int i3 = this.i;
                d1.c(painter, str, modifier, eVar, hVar, f, j0Var, composer, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (i3 & 3670016), 0);
                composer.Z();
            } else {
                composer.N(-1111684206);
                this.b.invoke(composer, 0);
                composer.Z();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((rg.b) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class e extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Object a;
        final /* synthetic */ String b;
        final /* synthetic */ Modifier c;
        final /* synthetic */ y1.e d;
        final /* synthetic */ u2.h e;
        final /* synthetic */ float f;
        final /* synthetic */ j0 g;
        final /* synthetic */ com.bumptech.glide.integration.compose.e h;
        final /* synthetic */ com.bumptech.glide.integration.compose.e i;
        final /* synthetic */ com.bumptech.glide.integration.compose.h.a j;
        final /* synthetic */ Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> k;
        final /* synthetic */ int l;
        final /* synthetic */ int m;
        final /* synthetic */ int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Object obj, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f, j0 j0Var, com.bumptech.glide.integration.compose.e eVar2, com.bumptech.glide.integration.compose.e eVar3, com.bumptech.glide.integration.compose.h.a aVar, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, int i, int i2, int i3) {
            super(2);
            this.a = obj;
            this.b = str;
            this.c = modifier;
            this.d = eVar;
            this.e = hVar;
            this.f = f;
            this.g = j0Var;
            this.h = eVar2;
            this.i = eVar3;
            this.j = aVar;
            this.k = function1;
            this.l = i;
            this.m = i2;
            this.n = i3;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(Composer composer, int i) throws NoWhenBranchMatchedException {
            b.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, composer, k2.a(this.l | 1), k2.a(this.m), this.n);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Integer, com.bumptech.glide.n<Drawable>> {
        f(Object obj) {
            super(1, obj, com.bumptech.glide.n.class, "placeholder", "placeholder(I)Lcom/bumptech/glide/request/BaseRequestOptions;", 0);
        }

        public final com.bumptech.glide.n<Drawable> a(int i) {
            return (com.bumptech.glide.n) ((com.bumptech.glide.n) ((CallableReference) this).receiver).e0(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function1<Drawable, com.bumptech.glide.n<Drawable>> {
        g(Object obj) {
            super(1, obj, com.bumptech.glide.n.class, "placeholder", "placeholder(Landroid/graphics/drawable/Drawable;)Lcom/bumptech/glide/request/BaseRequestOptions;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bumptech.glide.n<Drawable> invoke(Drawable drawable) {
            return (com.bumptech.glide.n) ((com.bumptech.glide.n) ((CallableReference) this).receiver).f0(drawable);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class h extends FunctionReferenceImpl implements Function1<Integer, com.bumptech.glide.n<Drawable>> {
        h(Object obj) {
            super(1, obj, com.bumptech.glide.n.class, "error", "error(I)Lcom/bumptech/glide/request/BaseRequestOptions;", 0);
        }

        public final com.bumptech.glide.n<Drawable> a(int i) {
            return (com.bumptech.glide.n) ((com.bumptech.glide.n) ((CallableReference) this).receiver).j(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class i extends FunctionReferenceImpl implements Function1<Drawable, com.bumptech.glide.n<Drawable>> {
        i(Object obj) {
            super(1, obj, com.bumptech.glide.n.class, "error", "error(Landroid/graphics/drawable/Drawable;)Lcom/bumptech/glide/request/BaseRequestOptions;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bumptech.glide.n<Drawable> invoke(Drawable drawable) {
            return (com.bumptech.glide.n) ((com.bumptech.glide.n) ((CallableReference) this).receiver).k(drawable);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class j extends Lambda implements Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> {
        public static final j a = new j();

        j() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bumptech.glide.n<Drawable> invoke(com.bumptech.glide.n<Drawable> nVar) {
            Intrinsics.checkNotNullParameter(nVar, "it");
            return nVar;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class k extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Object a;
        final /* synthetic */ Modifier b;
        final /* synthetic */ Function1<com.bumptech.glide.n<Drawable>, com.bumptech.glide.n<Drawable>> c;
        final /* synthetic */ Function3<rg.b, Composer, Integer, Unit> d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(Object obj, Modifier modifier, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, Function3<? super rg.b, ? super Composer, ? super Integer, Unit> function3, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = modifier;
            this.c = function1;
            this.d = function3;
            this.e = i;
            this.f = i2;
        }

        public final void a(Composer composer, int i) {
            b.b(this.a, this.b, this.c, this.d, composer, k2.a(this.e | 1), this.f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class l extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ com.bumptech.glide.integration.compose.e a;
        final /* synthetic */ String b;
        final /* synthetic */ Modifier c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(com.bumptech.glide.integration.compose.e eVar, String str, Modifier modifier, int i) {
            super(2);
            this.a = eVar;
            this.b = str;
            this.c = modifier;
            this.d = i;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(Composer composer, int i) throws NoWhenBranchMatchedException {
            b.c(this.a, this.b, this.c, composer, k2.a(this.d | 1));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "T", "Lk1/c;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/ui/layout/LayoutKt$Layout$$inlined$ReusableComposeNode$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nComposables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt$ReusableComposeNode$1\n*L\n1#1,484:1\n*E\n"})
    public static final class m extends Lambda implements Function0<w2.g> {
        final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0 function0) {
            super(0);
            this.a = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, w2.g] */
        public final w2.g invoke() {
            return this.a.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "<anonymous parameter 0>", "Lu3/b;", "constraints", "Lu2/e0;", "<anonymous>", "(Landroidx/compose/ui/layout/m;Ljava/util/List;Lu3/b;)Lu2/e0;"}, k = 3, mv = {1, 8, 0})
    static final class n implements d0 {
        public static final n a = new n();

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {
            public static final a a = new a();

            a() {
                super(1);
            }

            public final void a(v.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "$this$layout");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        n() {
        }

        public final e0 e(androidx.compose.ui.layout.m mVar, List<? extends c0> list, long j) {
            Intrinsics.checkNotNullParameter(mVar, "$this$Layout");
            Intrinsics.checkNotNullParameter(list, "<anonymous parameter 0>");
            return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j), u3.b.m(j), (Map) null, a.a, 4, (Object) null);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class o extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Modifier modifier, int i) {
            super(2);
            this.a = modifier;
            this.b = i;
        }

        public final void a(Composer composer, int i) {
            b.d(this.a, composer, k2.a(this.b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(Object obj, String str, Modifier modifier, y1.e eVar, u2.h hVar, float f2, j0 j0Var, com.bumptech.glide.integration.compose.e eVar2, com.bumptech.glide.integration.compose.e eVar3, com.bumptech.glide.integration.compose.h.a aVar, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, Composer composer, int i2, int i3, int i4) throws NoWhenBranchMatchedException {
        y1.e eVar4;
        com.bumptech.glide.n<Drawable> nVarA;
        Composer composerD = composer.D(1955430130);
        Modifier modifier2 = (i4 & 4) != 0 ? Modifier.a : modifier;
        y1.e eVarE = (i4 & 8) != 0 ? y1.e.a.e() : eVar;
        u2.h hVarE = (i4 & 16) != 0 ? u2.h.a.e() : hVar;
        float f3 = (i4 & 32) != 0 ? 1.0f : f2;
        j0 j0Var2 = (i4 & 64) != 0 ? null : j0Var;
        com.bumptech.glide.integration.compose.e eVar5 = (i4 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0 ? null : eVar2;
        com.bumptech.glide.integration.compose.e eVar6 = (i4 & 256) != 0 ? null : eVar3;
        com.bumptech.glide.integration.compose.h.a aVar2 = (i4 & 512) != 0 ? null : aVar;
        Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function2 = (i4 & BmLocated.HALF_TOP) != 0 ? a.a : function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1955430130, i2, i3, "com.bumptech.glide.integration.compose.GlideImage (GlideImage.kt:84)");
        }
        composerD.N(482162156);
        Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
        composerD.N(1157296644);
        boolean zChanged = composerD.changed(context);
        Object objO = composerD.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = com.bumptech.glide.b.t(context);
            Intrinsics.checkNotNullExpressionValue(objO, "with(it)");
            composerD.I(objO);
        }
        composerD.Z();
        com.bumptech.glide.o oVar = (com.bumptech.glide.o) objO;
        composerD.Z();
        Intrinsics.checkNotNullExpressionValue(oVar, "LocalContext.current.let…(it) { Glide.with(it) } }");
        int i5 = i2 >> 3;
        com.bumptech.glide.n<Drawable> nVarJ = j(obj, oVar, function2, hVarE, composerD, ((i3 << 6) & 896) | 72 | (i5 & 7168));
        if (eVar5 != null) {
            eVar4 = eVarE;
            com.bumptech.glide.n<Drawable> nVarA2 = eVar5.a(new f(nVarJ), new g(nVarJ));
            if (nVarA2 != null) {
                nVarJ = nVarA2;
            }
        } else {
            eVar4 = eVarE;
        }
        if (eVar6 == null || (nVarA = eVar6.a(new h(nVarJ), new i(nVarJ))) == null) {
            nVarA = nVarJ;
        }
        composerD.N(482162656);
        if (((Boolean) composerD.p(x1.a())).booleanValue() && eVar5 != null && eVar5.b()) {
            c(eVar5, str, modifier2, composerD, ((i2 >> 21) & 14) | (i2 & 112) | (i2 & 896));
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            d3 d3VarF = composerD.F();
            if (d3VarF == null) {
                return;
            }
            d3VarF.a(new C0137b(obj, str, modifier2, eVar4, hVarE, f3, j0Var2, eVar5, eVar6, aVar2, function2, i2, i3, i4));
            return;
        }
        com.bumptech.glide.integration.compose.e eVar7 = eVar6;
        float f4 = f3;
        com.bumptech.glide.integration.compose.e eVar8 = eVar5;
        Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function3 = function2;
        y1.e eVar9 = eVar4;
        composerD.Z();
        Function2<Composer, Integer, Unit> function2C = eVar8 != null ? eVar8.c() : null;
        Function2<Composer, Integer, Unit> function2C2 = eVar7 != null ? eVar7.c() : null;
        if (function2C == null && function2C2 == null) {
            composerD.N(482163560);
            u2.h hVar2 = hVarE;
            hVarE = hVar2;
            d(com.bumptech.glide.integration.compose.c.d(modifier2, nVarA, str, eVar9, hVar2, Float.valueOf(f4), j0Var2, aVar2, null, null, eVar8 != null ? eVar8.d() : null, eVar7 != null ? eVar7.d() : null, 384, null), composerD, 0);
            composerD.Z();
        } else {
            composerD.N(482163071);
            b(obj, modifier2, new c(nVarA), s1.v.b(composerD, -1823704622, true, new d(function2C, function2C2, str, modifier2, eVar9, hVarE, f4, j0Var2, i2)), composerD, (i5 & 112) | 3080, 0);
            composerD.Z();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 == null) {
            return;
        }
        d3VarF2.a(new e(obj, str, modifier2, eVar9, hVarE, f4, j0Var2, eVar8, eVar7, aVar2, function3, i2, i3, i4));
    }

    public static final void b(Object obj, Modifier modifier, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, Function3<? super rg.b, ? super Composer, ? super Integer, Unit> function3, Composer composer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerD = composer.D(289486858);
        Modifier modifier2 = (i3 & 2) != 0 ? Modifier.a : modifier;
        Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function2 = (i3 & 4) != 0 ? j.a : function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(289486858, i2, -1, "com.bumptech.glide.integration.compose.GlideSubcomposition (GlideImage.kt:251)");
        }
        composerD.N(1096724416);
        Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
        composerD.N(1157296644);
        boolean zChanged = composerD.changed(context);
        Object objO = composerD.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = com.bumptech.glide.b.t(context);
            Intrinsics.checkNotNullExpressionValue(objO, "with(it)");
            composerD.I(objO);
        }
        composerD.Z();
        com.bumptech.glide.o oVar = (com.bumptech.glide.o) objO;
        composerD.Z();
        Intrinsics.checkNotNullExpressionValue(oVar, "LocalContext.current.let…(it) { Glide.with(it) } }");
        composerD.N(1618982084);
        boolean zChanged2 = composerD.changed(obj) | composerD.changed(oVar) | composerD.changed(function2);
        Object objO2 = composerD.O();
        if (zChanged2 || objO2 == Composer.a.a()) {
            com.bumptech.glide.n<Drawable> nVarM = oVar.m(obj);
            Intrinsics.checkNotNullExpressionValue(nVarM, "requestManager.load(model)");
            objO2 = (com.bumptech.glide.n) function2.invoke(nVarM);
            composerD.I(objO2);
        }
        composerD.Z();
        com.bumptech.glide.n nVar = (com.bumptech.glide.n) objO2;
        composerD.N(1618982084);
        boolean zChanged3 = composerD.changed(obj) | composerD.changed(oVar) | composerD.changed(function2);
        Object objO3 = composerD.O();
        if (zChanged3 || objO3 == Composer.a.a()) {
            objO3 = androidx.compose.runtime.d0.i(com.bumptech.glide.integration.compose.f.b.a, (l3) null, 2, (Object) null);
            composerD.I(objO3);
        }
        composerD.Z();
        o1 o1Var = (o1) objO3;
        composerD.N(1618982084);
        boolean zChanged4 = composerD.changed(obj) | composerD.changed(oVar) | composerD.changed(function2);
        Object objO4 = composerD.O();
        if (zChanged4 || objO4 == Composer.a.a()) {
            objO4 = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
            composerD.I(objO4);
        }
        composerD.Z();
        o1 o1Var2 = (o1) objO4;
        composerD.N(1618982084);
        boolean zChanged5 = composerD.changed(obj) | composerD.changed(oVar) | composerD.changed(function2);
        Object objO5 = composerD.O();
        if (zChanged5 || objO5 == Composer.a.a()) {
            objO5 = new com.bumptech.glide.integration.compose.g(o1Var, o1Var2);
            composerD.I(objO5);
        }
        composerD.Z();
        rg.c cVar = new rg.c((i2.d) o1Var2.getValue(), (com.bumptech.glide.integration.compose.f) o1Var.getValue());
        Modifier modifierD = com.bumptech.glide.integration.compose.c.d(modifier2, nVar, null, null, null, null, null, null, (com.bumptech.glide.integration.compose.g) objO5, Boolean.FALSE, null, null, 1662, null);
        composerD.N(733328855);
        d0 d0VarK = p.k(y1.e.a.o(), false, composerD, 0);
        composerD.N(-1323940314);
        int iA = k1.g.a(composerD, 0);
        k1.c0 c0VarI = composerD.i();
        w2.g.a aVar = w2.g.y0;
        Function0 function0A = aVar.a();
        Function3 function3C = w.c(modifierD);
        if (composerD.E() == null) {
            k1.g.d();
        }
        composerD.n();
        if (composerD.C()) {
            composerD.V(function0A);
        } else {
            composerD.j();
        }
        Composer composerA = q3.a(composerD);
        q3.b(composerA, d0VarK, aVar.e());
        q3.b(composerA, c0VarI, aVar.g());
        Function2 function2B = aVar.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
            composerA.I(Integer.valueOf(iA));
            composerA.e(Integer.valueOf(iA), function2B);
        }
        function3C.invoke(f3.a(f3.b(composerD)), composerD, 0);
        composerD.N(2058660585);
        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
        function3.invoke(cVar, composerD, Integer.valueOf(((i2 >> 6) & 112) | 8));
        composerD.Z();
        composerD.l();
        composerD.Z();
        composerD.Z();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new k(obj, modifier2, function2, function3, i2, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(com.bumptech.glide.integration.compose.e eVar, String str, Modifier modifier, Composer composer, int i2) throws NoWhenBranchMatchedException {
        int i3;
        i2.d dVarE;
        String str2;
        Modifier modifier2;
        Composer composerD = composer.D(-1753501208);
        if ((i2 & 14) == 0) {
            i3 = (composerD.changed(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= composerD.changed(modifier) ? 256 : BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        if ((i3 & 731) == 146 && composerD.c()) {
            composerD.r();
            str2 = str;
            modifier2 = modifier;
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1753501208, i3, -1, "com.bumptech.glide.integration.compose.PreviewResourceOrDrawable (GlideImage.kt:307)");
            }
            composerD.N(910160286);
            if (eVar instanceof com.bumptech.glide.integration.compose.e.b) {
                dVarE = rg.d.a(((com.bumptech.glide.integration.compose.e.b) eVar).e());
            } else if (eVar instanceof com.bumptech.glide.integration.compose.e.d) {
                dVarE = rg.d.a(((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getDrawable(((com.bumptech.glide.integration.compose.e.d) eVar).getResourceId()));
            } else {
                if (!(eVar instanceof com.bumptech.glide.integration.compose.e.c)) {
                    if (!(eVar instanceof com.bumptech.glide.integration.compose.e.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new IllegalArgumentException("Composables should go through the production codepath");
                }
                dVarE = ((com.bumptech.glide.integration.compose.e.c) eVar).e();
            }
            i2.d dVar = dVarE;
            composerD.Z();
            str2 = str;
            modifier2 = modifier;
            d1.c(dVar, str2, modifier2, (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, (i3 & 112) | 8 | (i3 & 896), 120);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new l(eVar, str2, modifier2, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Modifier modifier, Composer composer, int i2) {
        int i3;
        Composer composerD = composer.D(-1856253139);
        if ((i2 & 14) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 11) == 2 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1856253139, i3, -1, "com.bumptech.glide.integration.compose.SimpleLayout (GlideImage.kt:465)");
            }
            n nVar = n.a;
            composerD.N(544976794);
            int iA = k1.g.a(composerD, 0);
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            k1.c0 c0VarI = composerD.i();
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            composerD.N(1405779621);
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(new m(function0A));
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, nVar, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            q3.b(composerA, modifierE, aVar.f());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            composerD.l();
            composerD.Z();
            composerD.Z();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF == null) {
            return;
        }
        d3VarF.a(new o(modifier, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.bumptech.glide.n<Drawable> h(com.bumptech.glide.n<Drawable> nVar, u2.h hVar) {
        u2.h.a aVar = u2.h.a;
        if (Intrinsics.areEqual(hVar, aVar.a())) {
            com.bumptech.glide.request.a aVarV = nVar.V();
            Intrinsics.checkNotNullExpressionValue(aVarV, "{\n      optionalCenterCrop()\n    }");
            return (com.bumptech.glide.n) aVarV;
        }
        if (!(Intrinsics.areEqual(hVar, aVar.f()) ? true : Intrinsics.areEqual(hVar, aVar.e()))) {
            return nVar;
        }
        com.bumptech.glide.request.a aVarY = nVar.Y();
        Intrinsics.checkNotNullExpressionValue(aVarY, "{\n      // Outside compo…ionalCenterInside()\n    }");
        return (com.bumptech.glide.n) aVarY;
    }

    public static final com.bumptech.glide.integration.compose.e i(int i2) {
        return new com.bumptech.glide.integration.compose.e.d(i2);
    }

    private static final com.bumptech.glide.n<Drawable> j(Object obj, com.bumptech.glide.o oVar, Function1<? super com.bumptech.glide.n<Drawable>, ? extends com.bumptech.glide.n<Drawable>> function1, u2.h hVar, Composer composer, int i2) {
        composer.N(1761561633);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1761561633, i2, -1, "com.bumptech.glide.integration.compose.rememberRequestBuilderWithDefaults (GlideImage.kt:429)");
        }
        Object[] objArr = {obj, oVar, function1, hVar};
        composer.N(-568225417);
        boolean zChanged = false;
        for (int i3 = 0; i3 < 4; i3++) {
            zChanged |= composer.changed(objArr[i3]);
        }
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            com.bumptech.glide.n<Drawable> nVarM = oVar.m(obj);
            Intrinsics.checkNotNullExpressionValue(nVarM, "requestManager.load(model)");
            objO = (com.bumptech.glide.n) function1.invoke(h(nVarM, hVar));
            composer.I(objO);
        }
        composer.Z();
        com.bumptech.glide.n<Drawable> nVar = (com.bumptech.glide.n) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.Z();
        return nVar;
    }
}
