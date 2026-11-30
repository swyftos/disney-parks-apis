package com.bumptech.glide.integration.compose;

import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.n;
import d3.f0;
import e2.l;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import sg.ImmediateGlideSize;
import sg.Placeholder;
import sg.Resource;
import sg.Size;
import u2.u0;
import u2.v0;
import u3.s;
import w2.c2;
import w2.e0;
import w2.h0;
import w2.t;
import w2.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Z\\B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u001d\u001a\u0004\u0018\u00010\u0016*\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001d\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0002\b\u001bH\u0002ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010#\u001a\u00020\u001a*\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u001a2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u0007H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010\u0006J\u0019\u0010/\u001a\u00020.*\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u00020-2\u0006\u00101\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u0010\u000eJq\u0010B\u001a\u00020\u001a2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u00072\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010=\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010\u00142\b\u0010A\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bB\u0010CJ\u0013\u0010D\u001a\u00020\u001a*\u00020\u0013H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001aH\u0016¢\u0006\u0004\bF\u0010\u0006J\u000f\u0010G\u001a\u00020\u001aH\u0016¢\u0006\u0004\bG\u0010\u0006J\u000f\u0010H\u001a\u00020\u001aH\u0016¢\u0006\u0004\bH\u0010\u0006J)\u0010O\u001a\u00020L*\u00020I2\u0006\u0010K\u001a\u00020J2\u0006\u00101\u001a\u00020-H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bM\u0010NJ\u0013\u0010Q\u001a\u00020\u001a*\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u001a\u0010U\u001a\u00020.2\b\u0010T\u001a\u0004\u0018\u00010SH\u0096\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010=\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010@\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010A\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010uR\u0016\u0010~\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010kR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010kR\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R!\u0010\u0093\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001d\u0010\u0095\u0001\u001a\u00020.*\u00020\u000b8BX\u0082\u0004ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u00100R\u001d\u0010\u0097\u0001\u001a\u00020.*\u00020\u000b8BX\u0082\u0004ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u00100R\u001b\u0010\u009a\u0001\u001a\u00020.*\u0002078BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001d\u0010\u009c\u0001\u001a\u00020.*\u00020\u000b8BX\u0082\u0004ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u00100R\u0017\u0010\u009f\u0001\u001a\u00020.8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006 \u0001"}, d2 = {"Lcom/bumptech/glide/integration/compose/d;", "Lw2/t;", "Lw2/e0;", "Lw2/c2;", "Landroidx/compose/ui/Modifier$c;", "<init>", "()V", "Lcom/bumptech/glide/n;", "Lsg/e;", "n3", "(Lcom/bumptech/glide/n;)Lsg/e;", "Le2/k;", "Lu3/r;", "q3", "(J)J", "Lu3/n;", "Landroid/graphics/PointF;", "r3", "(J)Landroid/graphics/PointF;", "Lg2/c;", "Li2/d;", "painter", "Lcom/bumptech/glide/integration/compose/d$a;", "cache", "Lkotlin/Function2;", "Lg2/f;", "", "Lkotlin/ExtensionFunctionType;", "drawOne", "e3", "(Lg2/c;Li2/d;Lcom/bumptech/glide/integration/compose/d$a;Lkotlin/jvm/functions/Function2;)Lcom/bumptech/glide/integration/compose/d$a;", "Lkotlinx/coroutines/p0;", "Lsg/h;", "Landroid/graphics/drawable/Drawable;", "instant", "m3", "(Lkotlinx/coroutines/p0;Lsg/h;)V", "requestBuilder", "l3", "(Lcom/bumptech/glide/n;)V", "Lcom/bumptech/glide/integration/compose/d$b;", "newPrimary", "s3", "(Lcom/bumptech/glide/integration/compose/d$b;)V", "d3", "Lu3/b;", "", "g3", "(J)Z", "constraints", "o3", "Lu2/h;", "contentScale", "Ly1/e;", "alignment", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Lrg/e;", "requestListener", "draw", "Lcom/bumptech/glide/integration/compose/h$a;", "transitionFactory", "loadingPlaceholder", "errorPlaceholder", "p3", "(Lcom/bumptech/glide/n;Lu2/h;Ly1/e;Ljava/lang/Float;Landroidx/compose/ui/graphics/j0;Lrg/e;Ljava/lang/Boolean;Lcom/bumptech/glide/integration/compose/h$a;Li2/d;Li2/d;)V", "j", "(Lg2/c;)V", "v2", "x2", "w2", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Ld3/f0;", "D0", "(Ld3/f0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lcom/bumptech/glide/n;", "b", "Lu2/h;", "c", "Ly1/e;", "Lsg/g;", com.baidu.mapsdkplatform.comapi.d.a, "Lsg/g;", "resolvableGlideSize", "e", "F", "f", "Landroidx/compose/ui/graphics/j0;", "g", "Lcom/bumptech/glide/integration/compose/h$a;", "h", "Z", "i", "Lrg/e;", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/f2;", "currentJob", "k", "Lcom/bumptech/glide/integration/compose/d$b;", "primary", "l", "Li2/d;", "m", "Lcom/bumptech/glide/integration/compose/f;", "n", "Lcom/bumptech/glide/integration/compose/f;", "state", "o", "placeholder", "p", "isFirstResource", "q", "Lcom/bumptech/glide/integration/compose/d$a;", "placeholderPositionAndSize", "r", "drawablePositionAndSize", "s", "hasFixedSize", "Lsg/i;", "t", "Lsg/i;", "inferredGlideSize", "Lcom/bumptech/glide/integration/compose/h;", "u", "Lcom/bumptech/glide/integration/compose/h;", "transition", "Landroid/graphics/drawable/Drawable$Callback;", "v", "Lkotlin/Lazy;", "f3", "()Landroid/graphics/drawable/Drawable$Callback;", "callback", "k3", "isValidWidth", "j3", "isValidHeight", "i3", "(F)Z", "isValidDimension", "h3", "isValid", "q2", "()Z", "shouldAutoInvalidate", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlideModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlideModifier.kt\ncom/bumptech/glide/integration/compose/GlideNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,619:1\n1#2:620\n152#3:621\n152#3:622\n214#4,8:623\n261#4,8:631\n120#4,4:639\n269#4,3:643\n47#5,7:646\n47#5,7:653\n*S KotlinDebug\n*F\n+ 1 GlideModifier.kt\ncom/bumptech/glide/integration/compose/GlideNode\n*L\n268#1:621\n271#1:622\n324#1:623,8\n324#1:631,8\n325#1:639,4\n324#1:643,3\n336#1:646,7\n344#1:653,7\n*E\n"})
public final class d extends Modifier.c implements t, e0, c2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private n<Drawable> requestBuilder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private u2.h contentScale;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private y1.e alignment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private sg.g resolvableGlideSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private j0 colorFilter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private rg.e requestListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private f2 currentJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private b primary;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private i2.d loadingPlaceholder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private i2.d errorPlaceholder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private i2.d placeholder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private CachedPositionAndSize placeholderPositionAndSize;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private CachedPositionAndSize drawablePositionAndSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean hasFixedSize;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Size inferredGlideSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private com.bumptech.glide.integration.compose.h.a transitionFactory = a.C0136a.a;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean draw = true;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private com.bumptech.glide.integration.compose.f state = com.bumptech.glide.integration.compose.f.b.a;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isFirstResource = true;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private com.bumptech.glide.integration.compose.h transition = a.a;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy callback = LazyKt.lazy(new e());

    /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.d$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Lcom/bumptech/glide/integration/compose/d$a;", "", "Landroid/graphics/PointF;", "position", "Le2/k;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "<init>", "(Landroid/graphics/PointF;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/PointF;", "()Landroid/graphics/PointF;", "b", "J", "()J", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class CachedPositionAndSize {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PointF position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final long size;

        public /* synthetic */ CachedPositionAndSize(PointF pointF, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(pointF, j);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PointF getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedPositionAndSize)) {
                return false;
            }
            CachedPositionAndSize cachedPositionAndSize = (CachedPositionAndSize) other;
            return Intrinsics.areEqual(this.position, cachedPositionAndSize.position) && e2.k.f(this.size, cachedPositionAndSize.size);
        }

        public int hashCode() {
            return (this.position.hashCode() * 31) + e2.k.j(this.size);
        }

        public String toString() {
            return "CachedPositionAndSize(position=" + this.position + ", size=" + ((Object) e2.k.l(this.size)) + ')';
        }

        private CachedPositionAndSize(PointF pointF, long j) {
            Intrinsics.checkNotNullParameter(pointF, "position");
            this.position = pointF;
            this.size = j;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u000f\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/bumptech/glide/integration/compose/d$b;", "", "<init>", "()V", "", com.baidu.mapsdkplatform.comapi.d.a, "Landroid/graphics/drawable/Drawable$Callback;", "callback", "c", "(Landroid/graphics/drawable/Drawable$Callback;)V", "Li2/d;", "b", "()Li2/d;", "painter", "Landroid/graphics/drawable/Drawable;", "a", "()Landroid/graphics/drawable/Drawable;", "drawable", "Lcom/bumptech/glide/integration/compose/d$b$a;", "Lcom/bumptech/glide/integration/compose/d$b$b;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static abstract class b {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/bumptech/glide/integration/compose/d$b$a;", "Lcom/bumptech/glide/integration/compose/d$b;", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", com.baidu.mapsdkplatform.comapi.d.a, "()V", "Landroid/graphics/drawable/Drawable$Callback;", "callback", "c", "(Landroid/graphics/drawable/Drawable$Callback;)V", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "Li2/d;", "b", "Li2/d;", "()Li2/d;", "painter", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Drawable drawable;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final i2.d painter;

            public a(Drawable drawable) {
                super(null);
                this.drawable = drawable;
                Drawable drawable2 = getDrawable();
                this.painter = drawable2 != null ? rg.d.a(drawable2) : null;
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            /* JADX INFO: renamed from: a, reason: from getter */
            public Drawable getDrawable() {
                return this.drawable;
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public i2.d getPainter() {
                return this.painter;
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            public void c(Drawable.Callback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                Drawable drawable = getDrawable();
                if (drawable != null) {
                    drawable.setCallback(callback);
                }
                Drawable drawable2 = getDrawable();
                if (drawable2 != null) {
                    drawable2.setVisible(true, true);
                }
                Object drawable3 = getDrawable();
                Animatable animatable = drawable3 instanceof Animatable ? (Animatable) drawable3 : null;
                if (animatable != null) {
                    animatable.start();
                }
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            public void d() {
                Drawable drawable = getDrawable();
                if (drawable != null) {
                    drawable.setCallback(null);
                }
                Drawable drawable2 = getDrawable();
                if (drawable2 != null) {
                    drawable2.setVisible(false, false);
                }
                Object drawable3 = getDrawable();
                Animatable animatable = drawable3 instanceof Animatable ? (Animatable) drawable3 : null;
                if (animatable != null) {
                    animatable.stop();
                }
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.d$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/bumptech/glide/integration/compose/d$b$b;", "Lcom/bumptech/glide/integration/compose/d$b;", "Li2/d;", "painter", "<init>", "(Li2/d;)V", "", com.baidu.mapsdkplatform.comapi.d.a, "()V", "Landroid/graphics/drawable/Drawable$Callback;", "callback", "c", "(Landroid/graphics/drawable/Drawable$Callback;)V", "a", "Li2/d;", "b", "()Li2/d;", "", "Ljava/lang/Void;", "e", "()Ljava/lang/Void;", "drawable", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0138b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final i2.d painter;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Void drawable;

            public C0138b(i2.d dVar) {
                super(null);
                this.painter = dVar;
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ Drawable getDrawable() {
                return (Drawable) getDrawable();
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            /* JADX INFO: renamed from: b, reason: from getter */
            public i2.d getPainter() {
                return this.painter;
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            public void c(Drawable.Callback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.bumptech.glide.integration.compose.d.b
            public void d() {
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public Void getDrawable() {
                return this.drawable;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract Drawable getDrawable();

        /* JADX INFO: renamed from: b */
        public abstract i2.d getPainter();

        public abstract void c(Drawable.Callback callback);

        public abstract void d();

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/drawable/Drawable;", "a", "()Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<Drawable> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Drawable invoke() {
            b bVar = d.this.primary;
            if (bVar != null) {
                return bVar.getDrawable();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Li2/d;", "a", "()Li2/d;"}, k = 3, mv = {1, 8, 0})
    static final class C0139d extends Lambda implements Function0<i2.d> {
        C0139d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i2.d invoke() {
            b bVar = d.this.primary;
            if (bVar != null) {
                return bVar.getPainter();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"com/bumptech/glide/integration/compose/d$e$a", "a", "()Lcom/bumptech/glide/integration/compose/d$e$a;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function0<a> {

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/bumptech/glide/integration/compose/d$e$a", "Landroid/graphics/drawable/Drawable$Callback;", "Landroid/graphics/drawable/Drawable;", com.baidu.mapsdkplatform.comapi.d.a, "", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/Runnable;", "what", "", "time", "scheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V", "unscheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a implements Drawable.Callback {
            final /* synthetic */ d a;

            a(d dVar) {
                this.a = dVar;
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable d) {
                Intrinsics.checkNotNullParameter(d, com.baidu.mapsdkplatform.comapi.d.a);
                u.a(this.a);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable d, Runnable what, long time) {
                Intrinsics.checkNotNullParameter(d, com.baidu.mapsdkplatform.comapi.d.a);
                Intrinsics.checkNotNullParameter(what, "what");
                com.bumptech.glide.integration.compose.c.b().postAtTime(what, time);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable d, Runnable what) {
                Intrinsics.checkNotNullParameter(d, com.baidu.mapsdkplatform.comapi.d.a);
                Intrinsics.checkNotNullParameter(what, "what");
                com.bumptech.glide.integration.compose.c.b().removeCallbacks(what);
            }
        }

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(d.this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg2/f;", "Le2/k;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "a", "(Lg2/f;J)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function2<g2.f, e2.k, Unit> {
        final /* synthetic */ Function5<g2.f, i2.d, e2.k, Float, j0, Unit> a;
        final /* synthetic */ i2.d b;
        final /* synthetic */ d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function5<? super g2.f, ? super i2.d, ? super e2.k, ? super Float, ? super j0, Unit> function5, i2.d dVar, d dVar2) {
            super(2);
            this.a = function5;
            this.b = dVar;
            this.c = dVar2;
        }

        public final void a(g2.f fVar, long j) {
            Intrinsics.checkNotNullParameter(fVar, "$this$drawOne");
            this.a.invoke(fVar, this.b, e2.k.c(j), Float.valueOf(this.c.alpha), this.c.colorFilter);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((g2.f) obj, ((e2.k) obj2).m());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg2/f;", "Le2/k;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "a", "(Lg2/f;J)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends Lambda implements Function2<g2.f, e2.k, Unit> {
        final /* synthetic */ i2.d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(i2.d dVar) {
            super(2);
            this.b = dVar;
        }

        public final void a(g2.f fVar, long j) {
            Intrinsics.checkNotNullParameter(fVar, "$this$drawOne");
            d.this.transition.b().invoke(fVar, this.b, e2.k.c(j), Float.valueOf(d.this.alpha), d.this.colorFilter);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((g2.f) obj, ((e2.k) obj2).m());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ n<Drawable> b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.bumptech.glide.integration.compose.GlideNode$launchRequest$1$1", f = "GlideModifier.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ d l;
            final /* synthetic */ n<Drawable> m;

            /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.d$h$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsg/d;", "Landroid/graphics/drawable/Drawable;", "it", "", "<anonymous>", "(Lsg/d;)V"}, k = 3, mv = {1, 8, 0})
            static final class C0140a implements ln0.j<sg.d<Drawable>> {
                final /* synthetic */ d a;
                final /* synthetic */ p0 b;
                final /* synthetic */ n<Drawable> c;

                /* JADX INFO: renamed from: com.bumptech.glide.integration.compose.d$h$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                public /* synthetic */ class C0141a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[sg.j.values().length];
                        try {
                            iArr[sg.j.RUNNING.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[sg.j.CLEARED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[sg.j.FAILED.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[sg.j.SUCCEEDED.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        a = iArr;
                    }
                }

                C0140a(d dVar, p0 p0Var, n<Drawable> nVar) {
                    this.a = dVar;
                    this.b = p0Var;
                    this.c = nVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(sg.d<Drawable> dVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    Object obj;
                    i2.d dVar2;
                    Pair pair;
                    if (dVar instanceof Resource) {
                        Resource resource = (Resource) dVar;
                        this.a.m3(this.b, resource);
                        pair = new Pair(new com.bumptech.glide.integration.compose.f.Success(resource.getDataSource()), new b.a((Drawable) resource.d()));
                    } else {
                        if (!(dVar instanceof Placeholder)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        int i = C0141a.a[dVar.getStatus().ordinal()];
                        if (i == 1 || i == 2) {
                            obj = com.bumptech.glide.integration.compose.f.b.a;
                        } else {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw new IllegalStateException();
                            }
                            obj = com.bumptech.glide.integration.compose.f.a.a;
                        }
                        if (obj instanceof com.bumptech.glide.integration.compose.f.b) {
                            dVar2 = this.a.loadingPlaceholder;
                        } else {
                            if (!(obj instanceof com.bumptech.glide.integration.compose.f.a)) {
                                if (obj instanceof com.bumptech.glide.integration.compose.f.Success) {
                                    throw new IllegalStateException();
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            dVar2 = this.a.errorPlaceholder;
                        }
                        b c0138b = dVar2 != null ? new b.C0138b(dVar2) : new b.a(((Placeholder) dVar).getPlaceholder());
                        this.a.placeholder = c0138b.getPainter();
                        this.a.placeholderPositionAndSize = null;
                        pair = new Pair(obj, c0138b);
                    }
                    com.bumptech.glide.integration.compose.f fVar = (com.bumptech.glide.integration.compose.f) pair.component1();
                    b bVar = (b) pair.component2();
                    this.a.s3(bVar);
                    rg.e eVar = this.a.requestListener;
                    if (eVar != null) {
                        eVar.a(com.bumptech.glide.i.a(this.c), bVar.getPainter(), fVar);
                    }
                    this.a.state = fVar;
                    if (this.a.hasFixedSize) {
                        u.a(this.a);
                    } else {
                        h0.b(this.a);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, n<Drawable> nVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = dVar;
                this.m = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, this.m, continuation);
                aVar.k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0 p0Var = (p0) this.k;
                    sg.g gVar = null;
                    this.l.placeholder = null;
                    this.l.placeholderPositionAndSize = null;
                    n<Drawable> nVar = this.m;
                    sg.g gVar2 = this.l.resolvableGlideSize;
                    if (gVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resolvableGlideSize");
                    } else {
                        gVar = gVar2;
                    }
                    ln0.i iVarB = sg.c.b(nVar, gVar);
                    C0140a c0140a = new C0140a(this.l, p0Var, this.m);
                    this.j = 1;
                    if (iVarB.collect(c0140a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(n<Drawable> nVar) {
            super(0);
            this.b = nVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m37invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m37invoke() {
            n nVar = d.this.requestBuilder;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
                nVar = null;
            }
            if (Intrinsics.areEqual(nVar, this.b)) {
                ph.k.a(d.this.currentJob == null);
                d dVar = d.this;
                dVar.currentJob = kotlinx.coroutines.i.d(q0.j(dVar.l2(), g1.c().getImmediate()), (CoroutineContext) null, (r0) null, new a(d.this, this.b, null), 3, (Object) null);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.bumptech.glide.integration.compose.GlideNode$maybeAnimate$1", f = "GlideModifier.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar) {
                super(0);
                this.a = dVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m38invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m38invoke() {
                u.a(this.a);
            }
        }

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.bumptech.glide.integration.compose.h hVar = d.this.transition;
                a aVar = new a(d.this);
                this.j = 1;
                if (hVar.a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {1, 8, 0})
    static final class j extends Lambda implements Function1<v.a, Unit> {
        final /* synthetic */ v a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(v vVar) {
            super(1);
            this.a = vVar;
        }

        public final void a(v.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$layout");
            v.a.R(aVar, this.a, 0, 0, 0.0f, 4, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.bumptech.glide.integration.compose.GlideNode$onDetach$1", f = "GlideModifier.kt", i = {}, l = {493}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.bumptech.glide.integration.compose.h hVar = d.this.transition;
                this.j = 1;
                if (hVar.d(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void d3() {
        this.isFirstResource = true;
        f2 f2Var = this.currentJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
        this.state = com.bumptech.glide.integration.compose.f.b.a;
        s3(null);
    }

    private final CachedPositionAndSize e3(g2.c cVar, i2.d dVar, CachedPositionAndSize cachedPositionAndSize, Function2<? super g2.f, ? super e2.k, Unit> function2) {
        long jB;
        y1.e eVar;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (dVar == null) {
            return null;
        }
        if (cachedPositionAndSize == null) {
            long jA = l.a(k3(dVar.k()) ? e2.k.i(dVar.k()) : e2.k.i(cVar.b()), j3(dVar.k()) ? e2.k.g(dVar.k()) : e2.k.g(cVar.b()));
            if (h3(cVar.b())) {
                u2.h hVar = this.contentScale;
                if (hVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentScale");
                    hVar = null;
                }
                jB = v0.b(hVar.a(jA, cVar.b()), jA);
            } else {
                jB = e2.k.b.b();
            }
            y1.e eVar2 = this.alignment;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alignment");
                eVar = null;
            } else {
                eVar = eVar2;
            }
            cachedPositionAndSize = new CachedPositionAndSize(r3(eVar.a(q3(jB), q3(cVar.b()), cVar.getLayoutDirection())), jB, defaultConstructorMarker);
        }
        float fI = e2.k.i(cVar.b());
        float fG = e2.k.g(cVar.b());
        int iB = androidx.compose.ui.graphics.h0.a.b();
        g2.d dVarE0 = cVar.E0();
        long jB2 = dVarE0.b();
        dVarE0.e().u();
        dVarE0.i().c(0.0f, 0.0f, fI, fG, iB);
        float f2 = cachedPositionAndSize.getPosition().x;
        float f3 = cachedPositionAndSize.getPosition().y;
        cVar.E0().i().d(f2, f3);
        function2.invoke(cVar, e2.k.c(cachedPositionAndSize.getSize()));
        cVar.E0().i().d(-f2, -f3);
        dVarE0.e().n();
        dVarE0.f(jB2);
        return cachedPositionAndSize;
    }

    private final Drawable.Callback f3() {
        return (Drawable.Callback) this.callback.getValue();
    }

    private final boolean g3(long j2) {
        return u3.b.j(j2) && u3.b.i(j2);
    }

    private final boolean h3(long j2) {
        return k3(j2) && j3(j2);
    }

    private final boolean i3(float f2) {
        return (f2 <= 0.0f || Float.isInfinite(f2) || Float.isNaN(f2)) ? false : true;
    }

    private final boolean j3(long j2) {
        return j2 != e2.k.b.a() && i3(e2.k.g(j2));
    }

    private final boolean k3(long j2) {
        return j2 != e2.k.b.a() && i3(e2.k.i(j2));
    }

    private final void l3(n<Drawable> requestBuilder) {
        K2(new h(requestBuilder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m3(p0 p0Var, Resource<Drawable> resource) {
        if (resource.getDataSource() == ug.a.MEMORY_CACHE || !this.isFirstResource || Intrinsics.areEqual(this.transitionFactory, a.C0136a.a)) {
            this.isFirstResource = false;
            this.transition = a.a;
        } else {
            this.isFirstResource = false;
            this.transition = this.transitionFactory.build();
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new i(null), 3, (Object) null);
        }
    }

    private final ImmediateGlideSize n3(n<?> nVar) {
        Size sizeC = rg.f.c(nVar);
        if (sizeC != null) {
            return new ImmediateGlideSize(sizeC);
        }
        return null;
    }

    private final long o3(long constraints) {
        i2.d painter;
        int iRoundToInt;
        int iRoundToInt2;
        if (g3(constraints)) {
            return u3.b.d(constraints, u3.b.l(constraints), 0, u3.b.k(constraints), 0, 10, (Object) null);
        }
        b bVar = this.primary;
        if (bVar != null && (painter = bVar.getPainter()) != null) {
            long jK = painter.k();
            if (u3.b.j(constraints)) {
                iRoundToInt = u3.b.l(constraints);
            } else {
                iRoundToInt = k3(jK) ? MathKt.roundToInt(e2.k.i(jK)) : u3.b.n(constraints);
            }
            if (u3.b.i(constraints)) {
                iRoundToInt2 = u3.b.k(constraints);
            } else {
                iRoundToInt2 = j3(jK) ? MathKt.roundToInt(e2.k.g(jK)) : u3.b.m(constraints);
            }
            int iG = u3.c.g(constraints, iRoundToInt);
            int iF = u3.c.f(constraints, iRoundToInt2);
            long jA = l.a(iRoundToInt, iRoundToInt2);
            u2.h hVar = this.contentScale;
            if (hVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentScale");
                hVar = null;
            }
            long jA2 = hVar.a(jA, l.a(iG, iF));
            if (!u0.c(jA2, u0.a.a())) {
                long jA3 = v0.a(jA, jA2);
                return u3.b.d(constraints, u3.c.g(constraints, MathKt.roundToInt(e2.k.i(jA3))), 0, u3.c.f(constraints, MathKt.roundToInt(e2.k.g(jA3))), 0, 10, (Object) null);
            }
        }
        return constraints;
    }

    private final long q3(long j2) {
        return s.a(MathKt.roundToInt(e2.k.i(j2)), MathKt.roundToInt(e2.k.g(j2)));
    }

    private final PointF r3(long j2) {
        return new PointF(u3.n.i(j2), u3.n.j(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s3(b newPrimary) {
        b bVar = this.primary;
        if (bVar != null) {
            bVar.d();
        }
        this.primary = newPrimary;
        if (newPrimary != null) {
            newPrimary.c(f3());
        }
        this.drawablePositionAndSize = null;
    }

    public void D0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        com.bumptech.glide.integration.compose.c.e(f0Var, new c());
        com.bumptech.glide.integration.compose.c.f(f0Var, new C0139d());
    }

    public boolean equals(Object other) {
        if (other instanceof d) {
            n<Drawable> nVar = this.requestBuilder;
            y1.e eVar = null;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
                nVar = null;
            }
            d dVar = (d) other;
            n<Drawable> nVar2 = dVar.requestBuilder;
            if (nVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
                nVar2 = null;
            }
            if (Intrinsics.areEqual(nVar, nVar2)) {
                u2.h hVar = this.contentScale;
                if (hVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentScale");
                    hVar = null;
                }
                u2.h hVar2 = dVar.contentScale;
                if (hVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentScale");
                    hVar2 = null;
                }
                if (Intrinsics.areEqual(hVar, hVar2)) {
                    y1.e eVar2 = this.alignment;
                    if (eVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alignment");
                        eVar2 = null;
                    }
                    y1.e eVar3 = dVar.alignment;
                    if (eVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alignment");
                    } else {
                        eVar = eVar3;
                    }
                    if (Intrinsics.areEqual(eVar2, eVar) && Intrinsics.areEqual(this.colorFilter, dVar.colorFilter) && Intrinsics.areEqual(this.requestListener, dVar.requestListener) && this.draw == dVar.draw && Intrinsics.areEqual(this.transitionFactory, dVar.transitionFactory) && this.alpha == dVar.alpha && Intrinsics.areEqual(this.loadingPlaceholder, dVar.loadingPlaceholder) && Intrinsics.areEqual(this.errorPlaceholder, dVar.errorPlaceholder)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        n<Drawable> nVar = this.requestBuilder;
        y1.e eVar = null;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
            nVar = null;
        }
        int iHashCode = nVar.hashCode() * 31;
        u2.h hVar = this.contentScale;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentScale");
            hVar = null;
        }
        int iHashCode2 = (iHashCode + hVar.hashCode()) * 31;
        y1.e eVar2 = this.alignment;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alignment");
        } else {
            eVar = eVar2;
        }
        int iHashCode3 = (iHashCode2 + eVar.hashCode()) * 31;
        j0 j0Var = this.colorFilter;
        int iHashCode4 = (((iHashCode3 + (j0Var != null ? j0Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.draw)) * 31;
        rg.e eVar3 = this.requestListener;
        int iHashCode5 = (((((iHashCode4 + (eVar3 != null ? eVar3.hashCode() : 0)) * 31) + this.transitionFactory.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        i2.d dVar = this.loadingPlaceholder;
        int iHashCode6 = (iHashCode5 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        i2.d dVar2 = this.errorPlaceholder;
        return iHashCode6 + (dVar2 != null ? dVar2.hashCode() : 0);
    }

    public void j(g2.c cVar) {
        i2.d painter;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (this.draw) {
            Function5<g2.f, i2.d, e2.k, Float, j0, Unit> function5C = this.transition.c();
            if (function5C == null) {
                function5C = a.a.c();
            }
            i2.d dVar = this.placeholder;
            if (dVar != null) {
                c0 c0VarE = cVar.E0().e();
                try {
                    c0VarE.u();
                    this.placeholderPositionAndSize = e3(cVar, dVar, this.placeholderPositionAndSize, new f(function5C, dVar, this));
                    c0VarE.n();
                } catch (Throwable th2) {
                    c0VarE.n();
                    throw th2;
                }
            }
            b bVar = this.primary;
            if (bVar != null && (painter = bVar.getPainter()) != null) {
                c0 c0VarE2 = cVar.E0().e();
                try {
                    c0VarE2.u();
                    this.drawablePositionAndSize = e3(cVar, painter, this.drawablePositionAndSize, new g(painter));
                    c0VarE2.n();
                } catch (Throwable th3) {
                    c0VarE2.n();
                    throw th3;
                }
            }
        }
        cVar.M0();
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public u2.e0 m36measure3p2s80s(m mVar, u2.c0 c0Var, long j2) {
        Size size;
        Intrinsics.checkNotNullParameter(mVar, "$this$measure");
        Intrinsics.checkNotNullParameter(c0Var, "measurable");
        sg.g gVar = null;
        this.placeholderPositionAndSize = null;
        this.drawablePositionAndSize = null;
        this.hasFixedSize = g3(j2);
        this.inferredGlideSize = rg.f.a(j2);
        sg.g gVar2 = this.resolvableGlideSize;
        if (gVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resolvableGlideSize");
        } else {
            gVar = gVar2;
        }
        if ((gVar instanceof sg.a) && (size = this.inferredGlideSize) != null) {
            ((sg.a) gVar).b(size);
        }
        v vVarN0 = c0Var.n0(o3(j2));
        return m.q1(mVar, vVarN0.P0(), vVarN0.C0(), (Map) null, new j(vVarN0), 4, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public final void p3(n<Drawable> requestBuilder, u2.h contentScale, y1.e alignment, Float alpha, j0 colorFilter, rg.e requestListener, Boolean draw, com.bumptech.glide.integration.compose.h.a transitionFactory, i2.d loadingPlaceholder, i2.d errorPlaceholder) {
        boolean z;
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        Intrinsics.checkNotNullParameter(contentScale, "contentScale");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        n<Drawable> nVar = this.requestBuilder;
        if (nVar == null) {
            z = true;
        } else {
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
                nVar = null;
            }
            if (Intrinsics.areEqual(requestBuilder, nVar) && Intrinsics.areEqual(loadingPlaceholder, this.loadingPlaceholder) && Intrinsics.areEqual(errorPlaceholder, this.errorPlaceholder)) {
                z = false;
            } else {
                z = true;
            }
        }
        this.requestBuilder = requestBuilder;
        this.contentScale = contentScale;
        this.alignment = alignment;
        this.alpha = alpha != null ? alpha.floatValue() : 1.0f;
        this.colorFilter = colorFilter;
        this.requestListener = requestListener;
        this.draw = draw != null ? draw.booleanValue() : true;
        if (transitionFactory == null) {
            transitionFactory = a.C0136a.a;
        }
        this.transitionFactory = transitionFactory;
        this.loadingPlaceholder = loadingPlaceholder;
        this.errorPlaceholder = errorPlaceholder;
        sg.g gVarN3 = n3(requestBuilder);
        if (gVarN3 == null) {
            Size size = this.inferredGlideSize;
            gVarN3 = size != null ? new ImmediateGlideSize(size) : null;
            if (gVarN3 == null) {
                gVarN3 = new sg.a();
            }
        }
        this.resolvableGlideSize = gVarN3;
        if (!z) {
            u.a(this);
            return;
        }
        d3();
        s3(null);
        if (s2()) {
            l3(requestBuilder);
        }
    }

    public boolean q2() {
        return false;
    }

    public void v2() {
        super.v2();
        if (this.currentJob == null) {
            n<Drawable> nVar = this.requestBuilder;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestBuilder");
                nVar = null;
            }
            l3(nVar);
        }
    }

    public void w2() {
        super.w2();
        d3();
        if (Intrinsics.areEqual(this.transition, a.a)) {
            return;
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new k(null), 3, (Object) null);
    }

    public void x2() {
        super.x2();
        d3();
        s3(null);
    }
}
