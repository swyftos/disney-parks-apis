package hb;

import ab.v;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Size;
import gb.SourceFetchResult;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import okio.BufferedSource;
import okio.DecodeResult;
import okio.h;
import okio.i;
import okio.s;
import okio.z;
import p002wb.p;
import rb.Options;
import rb.g;
import rb.k;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0016\u0013B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lhb/b;", "Leb/i;", "Leb/s;", "source", "Lrb/q;", "options", "", "enforceMinimumFrameDelay", "<init>", "(Leb/s;Lrb/q;Z)V", "Landroid/graphics/ImageDecoder;", "", "f", "(Landroid/graphics/ImageDecoder;)V", "Landroid/graphics/drawable/Drawable;", "baseDrawable", "h", "(Landroid/graphics/drawable/Drawable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Leb/g;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Leb/s;", "b", "Lrb/q;", "c", "Z", "d", "coil-gif_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,174:1\n1#2:175\n50#3:176\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n63#1:176\n*E\n"})
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final s source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean enforceMinimumFrameDelay;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder", f = "AnimatedImageDecoder.kt", i = {0, 1, 1}, l = {59, 100}, m = "decode", n = {"isSampled", "isSampled", "drawable"}, s = {"L$0", "L$0", "L$1"})
    static final class c extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeDrawable$1\n+ 2 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n+ 3 Size.kt\nandroidx/core/util/SizeKt\n+ 4 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,52:1\n65#2:53\n67#2,5:65\n66#2:70\n73#2,24:74\n35#3,11:54\n23#4,3:71\n*S KotlinDebug\n*F\n+ 1 AnimatedImageDecoder.kt\ncoil3/gif/AnimatedImageDecoder\n*L\n65#1:54,11\n66#1:71,3\n*E\n"})
    public static final class d implements ImageDecoder.OnHeaderDecodedListener {
        final /* synthetic */ Ref.BooleanRef b;

        public d(Ref.BooleanRef booleanRef) {
            this.b = booleanRef;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) throws NoWhenBranchMatchedException {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = h.b(width, height, b.this.options.getSize(), b.this.options.getScale(), g.e(b.this.options));
            int iC = p.c(jB);
            int iD = p.d(jB);
            if (width > 0 && height > 0 && (width != iC || height != iD)) {
                double d = h.d(width, height, iC, iD, b.this.options.getScale());
                Ref.BooleanRef booleanRef = this.b;
                boolean z = d < 1.0d;
                booleanRef.element = z;
                if (z || b.this.options.getPrecision() == sb.c.EXACT) {
                    imageDecoder.setTargetSize(MathKt.roundToInt(((double) width) * d), MathKt.roundToInt(d * ((double) height)));
                }
            }
            b.this.f(imageDecoder);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder", f = "AnimatedImageDecoder.kt", i = {0, 0, 0}, l = {136}, m = "wrapDrawable", n = {"baseDrawable", "onStart", "onEnd"}, s = {"L$0", "L$1", "L$2"})
    static final class e extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        /* synthetic */ Object m;
        int o;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return b.this.h(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.gif.AnimatedImageDecoder$wrapDrawable$2", f = "AnimatedImageDecoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Drawable k;
        final /* synthetic */ Function0<Unit> l;
        final /* synthetic */ Function0<Unit> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Drawable drawable, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.k = drawable;
            this.l = function0;
            this.m = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((AnimatedImageDrawable) this.k).registerAnimationCallback(ib.e.b(this.l, this.m));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(s sVar, Options options, boolean z) {
        this.source = sVar;
        this.options = options;
        this.enforceMinimumFrameDelay = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(ImageDecoder imageDecoder) {
        imageDecoder.setAllocator(p002wb.b.d(k.o(this.options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!k.l(this.options) ? 1 : 0);
        if (k.p(this.options) != null) {
            imageDecoder.setTargetColorSpace(k.p(this.options));
        }
        hb.c cVarA = hb.e.a(this.options);
        imageDecoder.setPostProcessor(cVarA != null ? ib.e.c(cVarA) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable g(b bVar, Ref.BooleanRef booleanRef) {
        s sVarA = ib.b.a(bVar.source, bVar.enforceMinimumFrameDelay);
        try {
            ImageDecoder.Source sourceB = z.b(sVarA, bVar.options, true);
            if (sourceB == null) {
                BufferedSource bufferedSourceSource = sVarA.source();
                try {
                    ByteBuffer byteBufferF = ib.e.f(bufferedSourceSource);
                    CloseableKt.closeFinally(bufferedSourceSource, (Throwable) null);
                    sourceB = ImageDecoder.createSource(byteBufferF);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedSourceSource, th);
                        throw th2;
                    }
                }
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceB, bVar.new d(booleanRef));
            AutoCloseableKt.closeFinally(sVarA, (Throwable) null);
            return drawableDecodeDrawable;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AutoCloseableKt.closeFinally(sVarA, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Drawable drawable, Continuation<? super Drawable> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.o = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.o;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(drawable instanceof AnimatedImageDrawable)) {
                return drawable;
            }
            if (hb.e.d(this.options) != -2) {
                ((AnimatedImageDrawable) drawable).setRepeatCount(hb.e.d(this.options));
            }
            Function0<Unit> function0C = hb.e.c(this.options);
            Function0<Unit> function0B = hb.e.b(this.options);
            if (function0C != null || function0B != null) {
                p2 immediate = g1.c().getImmediate();
                f fVar = new f(drawable, function0C, function0B, null);
                eVar.j = drawable;
                eVar.k = SpillingKt.nullOutSpilledVariable(function0C);
                eVar.l = SpillingKt.nullOutSpilledVariable(function0B);
                eVar.o = 1;
                if (kotlinx.coroutines.i.g(immediate, fVar, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            drawable = (Drawable) eVar.j;
            ResultKt.throwOnFailure(obj);
        }
        return new sb.g(drawable, this.options.getScale());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // okio.i
    public Object a(Continuation<? super DecodeResult> continuation) {
        c cVar;
        final Ref.BooleanRef booleanRef;
        Object objC;
        Ref.BooleanRef booleanRef2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.n = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            booleanRef = new Ref.BooleanRef();
            Function0 function0 = new Function0() { // from class: hb.a
                public final Object invoke() {
                    return b.g(this.a, booleanRef);
                }
            };
            cVar.j = booleanRef;
            cVar.n = 1;
            objC = c2.c((CoroutineContext) null, function0, cVar, 1, (Object) null);
            if (objC != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) cVar.j;
            ResultKt.throwOnFailure(obj);
            objC = obj;
            booleanRef = booleanRef3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef2 = (Ref.BooleanRef) cVar.j;
            ResultKt.throwOnFailure(obj);
        }
        return new DecodeResult(v.c((Drawable) obj), booleanRef2.element);
        Drawable drawable = (Drawable) objC;
        cVar.j = booleanRef;
        cVar.k = SpillingKt.nullOutSpilledVariable(drawable);
        cVar.n = 2;
        Object objH = h(drawable, cVar);
        if (objH != coroutine_suspended) {
            Ref.BooleanRef booleanRef4 = booleanRef;
            obj = objH;
            booleanRef2 = booleanRef4;
            return new DecodeResult(v.c((Drawable) obj), booleanRef2.element);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: hb.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lhb/b$b;", "Leb/i$a;", "", "enforceMinimumFrameDelay", "<init>", "(Z)V", "Lokio/BufferedSource;", "source", "b", "(Lokio/BufferedSource;)Z", "Lgb/o;", "result", "Lrb/q;", "options", "Lab/s;", "imageLoader", "Leb/i;", "a", "(Lgb/o;Lrb/q;Lab/s;)Leb/i;", "Z", "coil-gif_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0048b implements i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean enforceMinimumFrameDelay;

        public C0048b(boolean z) {
            this.enforceMinimumFrameDelay = z;
        }

        private final boolean b(BufferedSource source) {
            h hVar = h.a;
            if (hb.d.c(hVar, source) || hb.d.b(hVar, source)) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 30 && hb.d.a(hVar, source);
        }

        @Override // eb.i.a
        public i a(SourceFetchResult result, Options options, ab.s imageLoader) {
            if (b(result.getSource().source())) {
                return new b(result.getSource(), options, this.enforceMinimumFrameDelay);
            }
            return null;
        }

        public /* synthetic */ C0048b(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Build.VERSION.SDK_INT < 34 : z);
        }
    }
}
