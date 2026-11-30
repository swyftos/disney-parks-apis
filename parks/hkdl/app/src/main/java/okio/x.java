package okio;

import ab.s;
import ab.v;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Size;
import gb.SourceFetchResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import p002wb.p;
import rb.Options;
import rb.g;
import rb.k;
import rn0.h;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Leb/x;", "Leb/i;", "Landroid/graphics/ImageDecoder$Source;", "source", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lrb/q;", "options", "Lrn0/h;", "parallelismLock", "<init>", "(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Lrb/q;Lrn0/h;)V", "Landroid/graphics/ImageDecoder;", "", "e", "(Landroid/graphics/ImageDecoder;)V", "Leb/g;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/ImageDecoder$Source;", "b", "Ljava/lang/AutoCloseable;", "c", "Lrb/q;", "d", "Lrn0/h;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt\n*L\n1#1,167:1\n81#2,3:168\n85#2,2:172\n38#3:171\n*S KotlinDebug\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n*L\n41#1:168,3\n41#1:172,2\n44#1:171\n*E\n"})
public final class x implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ImageDecoder.Source source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final h parallelismLock;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Leb/x$a;", "Leb/i$a;", "Lrn0/h;", "parallelismLock", "<init>", "(Lrn0/h;)V", "Lrb/q;", "options", "", "b", "(Lrb/q;)Z", "Lgb/o;", "result", "Lab/s;", "imageLoader", "Leb/i;", "a", "(Lgb/o;Lrb/q;Lab/s;)Leb/i;", "Lrn0/h;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final h parallelismLock;

        public a(h hVar) {
            this.parallelismLock = hVar;
        }

        private final boolean b(Options options) {
            Bitmap.Config configO = k.o(options);
            return configO == Bitmap.Config.ARGB_8888 || configO == Bitmap.Config.HARDWARE;
        }

        @Override // eb.i.a
        public i a(SourceFetchResult result, Options options, s imageLoader) {
            ImageDecoder.Source sourceB;
            if (b(options) && (sourceB = z.b(result.getSource(), options, false)) != null) {
                return new x(sourceB, result.getSource(), options, this.parallelismLock);
            }
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", i = {0, 0}, l = {168}, m = "decode", n = {"$this$withPermit$iv", "$i$f$withPermit"}, s = {"L$0", "I$0"})
    static final class b extends ContinuationImpl {
        Object j;
        int k;
        /* synthetic */ Object l;
        int n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return x.this.a(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageDecoder.kt\nandroidx/core/graphics/ImageDecoderKt$decodeBitmap$1\n+ 2 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n+ 3 Size.kt\nandroidx/core/util/SizeKt\n+ 4 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,38:1\n46#2:39\n48#2,5:51\n47#2:56\n54#2,24:60\n35#3,11:40\n23#4,3:57\n*S KotlinDebug\n*F\n+ 1 StaticImageDecoder.kt\ncoil3/decode/StaticImageDecoder\n*L\n46#1:40,11\n47#1:57,3\n*E\n"})
    public static final class c implements ImageDecoder.OnHeaderDecodedListener {
        final /* synthetic */ Ref.BooleanRef b;

        public c(Ref.BooleanRef booleanRef) {
            this.b = booleanRef;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) throws NoWhenBranchMatchedException {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = h.b(width, height, x.this.options.getSize(), x.this.options.getScale(), g.e(x.this.options));
            int iC = p.c(jB);
            int iD = p.d(jB);
            if (width > 0 && height > 0 && (width != iC || height != iD)) {
                double d = h.d(width, height, iC, iD, x.this.options.getScale());
                Ref.BooleanRef booleanRef = this.b;
                boolean z = d < 1.0d;
                booleanRef.element = z;
                if (z || x.this.options.getPrecision() == sb.c.EXACT) {
                    imageDecoder.setTargetSize(MathKt.roundToInt(((double) width) * d), MathKt.roundToInt(d * ((double) height)));
                }
            }
            x.this.e(imageDecoder);
        }
    }

    public x(ImageDecoder.Source source, AutoCloseable autoCloseable, Options options, h hVar) {
        this.source = source;
        this.closeable = autoCloseable;
        this.options = options;
        this.parallelismLock = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: eb.w
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return x.f(decodeException);
            }
        });
        imageDecoder.setAllocator(p002wb.b.d(k.o(this.options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!k.l(this.options) ? 1 : 0);
        if (k.p(this.options) != null) {
            imageDecoder.setTargetColorSpace(k.p(this.options));
        }
        imageDecoder.setUnpremultipliedRequired(!k.r(this.options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // okio.i
    public Object a(Continuation<? super DecodeResult> continuation) {
        b bVar;
        h hVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.n = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar2 = this.parallelismLock;
            bVar.j = hVar2;
            bVar.k = 0;
            bVar.n = 1;
            if (hVar2.d(bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) bVar.j;
            ResultKt.throwOnFailure(obj);
        }
        try {
            AutoCloseable autoCloseable = this.closeable;
            try {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                DecodeResult decodeResult = new DecodeResult(v.d(ImageDecoder.decodeBitmap(this.source, new c(booleanRef)), false, 1, null), booleanRef.element);
                AutoCloseableKt.closeFinally(autoCloseable, (Throwable) null);
                hVar.release();
                return decodeResult;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            hVar.release();
            throw th3;
        }
    }
}
