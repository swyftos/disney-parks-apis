package p000lb;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import apptentive.com.android.feedback.Apptentive;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import gn0.h;
import gn0.l;
import hb.n;
import hb.s;
import hb.v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.c2;
import nb.SourceFetchResult;
import okio.BufferedSource;
import okio.a0;
import okio.e;
import okio.o;
import okio.p;
import okio.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.Options;
import yb.g;
import yb.j;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0013\u0019\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, d2 = {"Llb/c;", "Llb/i;", "Llb/s;", "source", "Lyb/p;", "options", "Lgn0/h;", "parallelismLock", "Llb/o;", "exifOrientationStrategy", "<init>", "(Llb/s;Lyb/p;Lgn0/h;Llb/o;)V", "Landroid/graphics/BitmapFactory$Options;", "Llb/g;", "e", "(Landroid/graphics/BitmapFactory$Options;)Llb/g;", "Llb/j;", "exifData", "", "c", "(Landroid/graphics/BitmapFactory$Options;Llb/j;)V", "d", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llb/s;", "b", "Lyb/p;", "Lgn0/h;", "Llb/o;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nBitmapFactoryDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapFactoryDecoder.kt\ncoil3/decode/BitmapFactoryDecoder\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 5 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 6 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,211:1\n81#2,6:212\n1#3:218\n51#4:219\n27#5:220\n23#6,3:221\n*S KotlinDebug\n*F\n+ 1 BitmapFactoryDecoder.kt\ncoil3/decode/BitmapFactoryDecoder\n*L\n39#1:212,6\n86#1:219\n86#1:220\n127#1:221,3\n*E\n"})
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final s source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h parallelismLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final o exifOrientationStrategy;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0013\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Llb/c$b;", "Lokio/o;", "Lokio/q0;", "delegate", "<init>", "(Lokio/q0;)V", "Lokio/e;", "sink", "", "byteCount", "read", "(Lokio/e;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "a", "Ljava/lang/Exception;", "b", "()Ljava/lang/Exception;", "exception", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    private static final class b extends o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private Exception exception;

        public b(@NotNull q0 q0Var) {
            super(q0Var);
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        public long read(@NotNull e sink, long byteCount) throws Exception {
            try {
                return super.read(sink, byteCount);
            } catch (Exception e) {
                this.exception = e;
                throw e;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1}, l = {212, 40}, m = "decode", n = {"$this$withPermit$iv", "$i$f$withPermit", "$this$withPermit$iv", "$i$f$withPermit", "$i$a$-withPermit-BitmapFactoryDecoder$decode$2"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class d extends ContinuationImpl {
        Object o;
        int p;
        int q;
        /* synthetic */ Object r;
        int t;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return c.this.a(this);
        }
    }

    public c(@NotNull s sVar, @NotNull Options options, @NotNull h hVar, @NotNull o oVar) {
        this.source = sVar;
        this.options = options;
        this.parallelismLock = hVar;
        this.exifOrientationStrategy = oVar;
    }

    private final void c(BitmapFactory.Options options, j jVar) {
        Bitmap.Config configK = j.k(this.options);
        if (jVar.getIsFlipped() || q.a(jVar)) {
            configK = okio.b.e(configK);
        }
        if (j.i(this.options) && configK == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, "image/jpeg")) {
            configK = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config = options.outConfig;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        if (config == config2 && configK != Bitmap.Config.HARDWARE) {
            configK = config2;
        }
        options.inPreferredConfig = configK;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void d(BitmapFactory.Options options, j jVar) throws NoWhenBranchMatchedException {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i = q.b(jVar) ? options.outHeight : options.outWidth;
        int i2 = q.b(jVar) ? options.outWidth : options.outHeight;
        long jB = h.b(i, i2, this.options.getSize(), this.options.getScale(), g.e(this.options));
        int iC = p.c(jB);
        int iD = p.d(jB);
        int iA = h.a(i, i2, iC, iD, this.options.getScale());
        options.inSampleSize = iA;
        double dC = h.c(((double) i) / ((double) iA), ((double) i2) / ((double) iA), iC, iD, this.options.getScale());
        if (this.options.getPrecision() == zb.c.INEXACT) {
            dC = RangesKt.coerceAtMost(dC, 1.0d);
        }
        boolean z = dC == 1.0d;
        options.inScaled = !z;
        if (z) {
            return;
        }
        if (dC > 1.0d) {
            options.inDensity = MathKt.roundToInt(((double) Integer.MAX_VALUE) / dC);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = MathKt.roundToInt(((double) Integer.MAX_VALUE) * dC);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DecodeResult e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.source.source());
        BufferedSource bufferedSourceC = a0.c(bVar);
        boolean z = true;
        options.inJustDecodeBounds = true;
        BitmapFactoryInstrumentation.decodeStream(bufferedSourceC.peek().e2(), (Rect) null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        p pVar = p.a;
        j jVarA = pVar.a(options.outMimeType, bufferedSourceC, this.exifOrientationStrategy);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (j.m(this.options) != null) {
            options.inPreferredColorSpace = j.m(this.options);
        }
        options.inPremultiplied = j.o(this.options);
        c(options, jVarA);
        d(options, jVarA);
        try {
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(bufferedSourceC.e2(), (Rect) null, options);
            CloseableKt.closeFinally(bufferedSourceC, (Throwable) null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.options.getContext().getResources().getDisplayMetrics().densityDpi);
            n nVarC = v.c(new BitmapDrawable(this.options.getContext().getResources(), pVar.b(bitmapDecodeStream, jVarA)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z = false;
            }
            return new DecodeResult(nVarC, z);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedSourceC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult f(c cVar) {
        return cVar.e(new BitmapFactory.Options());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000lb.i
    @Nullable
    public Object a(@NotNull Continuation<? super DecodeResult> continuation) throws Throwable {
        d dVar;
        h hVar;
        int i;
        Throwable th;
        h hVar2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.t = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.t;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                hVar = this.parallelismLock;
                dVar.o = hVar;
                dVar.p = 0;
                dVar.t = 1;
                if (hVar.d(dVar) != coroutine_suspended) {
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar2 = (h) dVar.o;
                try {
                    ResultKt.throwOnFailure(obj);
                    DecodeResult decodeResult = (DecodeResult) obj;
                    hVar2.release();
                    return decodeResult;
                } catch (Throwable th2) {
                    th = th2;
                    hVar2.release();
                    throw th;
                }
            }
            i = dVar.p;
            h hVar3 = (h) dVar.o;
            ResultKt.throwOnFailure(obj);
            hVar = hVar3;
            Function0 function0 = new Function0() { // from class: lb.b
                public final Object invoke() {
                    return c.f(this.a);
                }
            };
            dVar.o = hVar;
            dVar.p = i;
            dVar.q = 0;
            dVar.t = 2;
            Object objC = c2.c((CoroutineContext) null, function0, dVar, 1, (Object) null);
            if (objC != coroutine_suspended) {
                h hVar4 = hVar;
                obj = objC;
                hVar2 = hVar4;
                DecodeResult decodeResult2 = (DecodeResult) obj;
                hVar2.release();
                return decodeResult2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            h hVar5 = hVar;
            th = th3;
            hVar2 = hVar5;
            hVar2.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: lb.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Llb/c$c;", "Llb/i$a;", "Lgn0/h;", "parallelismLock", "Llb/o;", "exifOrientationStrategy", "<init>", "(Lgn0/h;Llb/o;)V", "Lnb/o;", "result", "Lyb/p;", "options", "Lhb/s;", "imageLoader", "Llb/i;", "a", "(Lnb/o;Lyb/p;Lhb/s;)Llb/i;", "Lgn0/h;", "b", "Llb/o;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class C0058c implements i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final h parallelismLock;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final o exifOrientationStrategy;

        public C0058c(@NotNull h hVar, @NotNull o oVar) {
            this.parallelismLock = hVar;
            this.exifOrientationStrategy = oVar;
        }

        @Override // lb.i.a
        @NotNull
        public i a(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull s imageLoader) {
            return new c(result.getSource(), options, this.parallelismLock, this.exifOrientationStrategy);
        }

        public /* synthetic */ C0058c(h hVar, o oVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? l.b(4, 0, 2, (Object) null) : hVar, (i & 2) != 0 ? o.c : oVar);
        }
    }
}
