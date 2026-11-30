package l2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk0.PdfPageReference;
import zb.h;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a&\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\b\u0018\u00010\u0018R\u00020\u0012*\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u001b*\u00060\u0018R\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a4\u0010\"\u001a\u0004\u0018\u00010\u000e*\u00020\u00062\n\u0010 \u001a\u00060\u0018R\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\n\u0010 \u001a\u00060\u0018R\u00020\u0012H\u0000¢\u0006\u0004\b$\u0010%\u001a+\u0010(\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u0001H\u0001¢\u0006\u0004\b(\u0010)\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u001c\u00106\u001a\n 3*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"\u001a\u00109\u001a\u0004\u0018\u00010\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroid/net/Uri;", "", "pageNumber", "Luk0/c;", "h", "(Landroid/net/Uri;I)Luk0/c;", "Landroid/content/Context;", "Ljava/io/File;", "file", "g", "(Landroid/content/Context;Ljava/io/File;I)Luk0/c;", "pdfPageReference", "Lzb/h;", "requestedSize", "Landroid/graphics/drawable/Drawable;", "m", "(Landroid/content/Context;Luk0/c;Lzb/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "Landroid/graphics/pdf/PdfRenderer;", "j", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/pdf/PdfRenderer;", "k", "(Ljava/io/File;)Landroid/graphics/pdf/PdfRenderer;", "index", "Landroid/graphics/pdf/PdfRenderer$Page;", "q", "(Landroid/graphics/pdf/PdfRenderer;I)Landroid/graphics/pdf/PdfRenderer$Page;", "", "p", "(Landroid/graphics/pdf/PdfRenderer;)V", "o", "(Landroid/graphics/pdf/PdfRenderer$Page;)V", "page", "maxFileSize", "l", "(Landroid/content/Context;Landroid/graphics/pdf/PdfRenderer$Page;Lzb/h;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Landroid/content/Context;Lzb/h;Landroid/graphics/pdf/PdfRenderer$Page;)Lzb/h;", "width", "height", "r", "(Landroid/content/Context;Lzb/h;II)Lzb/h;", "", "a", "D", "MB_TO_BYTES", "Landroid/graphics/Bitmap$Config;", "b", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Logger;", "logger", "i", "(Ljava/io/File;)Ljava/lang/Integer;", "pdfPageCount", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPdfRendererExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdfRendererExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PdfRendererExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public final class y {
    private static final double a = Math.pow(10.0d, 6.0d);

    @NotNull
    private static final Bitmap.Config b = Bitmap.Config.ARGB_8888;
    private static final Logger c = Logger.getLogger("PdfRendererExt");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/graphics/drawable/Drawable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.PdfRendererExtKt$renderPdfPage$2", f = "PdfRendererExt.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPdfRendererExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdfRendererExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PdfRendererExtKt$renderPdfPage$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Drawable>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ PdfPageReference q;
        final /* synthetic */ h r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, PdfPageReference pdfPageReference, h hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = pdfPageReference;
            this.r = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            PdfRenderer.Page pageQ;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PdfRenderer pdfRendererJ = y.j(this.p, this.q.getUri());
                if (pdfRendererJ == null || (pageQ = y.q(pdfRendererJ, this.q.getPageNumber())) == null) {
                    return null;
                }
                Context context = this.p;
                h hVar = this.r;
                this.o = 1;
                obj = y.n(context, pageQ, hVar, 0, this, 4, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Drawable) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Drawable> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/graphics/drawable/BitmapDrawable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/graphics/drawable/BitmapDrawable;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.PdfRendererExtKt$renderPdfPage$4", f = "PdfRendererExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPdfRendererExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdfRendererExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PdfRendererExtKt$renderPdfPage$4\n+ 2 Dimension.kt\ncoil3/size/DimensionKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 4 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,162:1\n43#2:163\n88#3:164\n27#4:165\n*S KotlinDebug\n*F\n+ 1 PdfRendererExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/PdfRendererExtKt$renderPdfPage$4\n*L\n97#1:163\n97#1:164\n111#1:165\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super BitmapDrawable>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ h q;
        final /* synthetic */ PdfRenderer.Page r;
        final /* synthetic */ int s;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.PdfRendererExtKt$renderPdfPage$4$1", f = "PdfRendererExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ PdfRenderer.Page p;
            final /* synthetic */ Bitmap q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PdfRenderer.Page page, Bitmap bitmap, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = page;
                this.q = bitmap;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.p.render(this.q, null, null, 1);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, h hVar, PdfRenderer.Page page, int i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = hVar;
            this.r = page;
            this.s = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                h hVarS = y.s(this.p, this.q, this.r);
                zb.a.a aVarB = hVarS.b();
                int iF = aVarB instanceof zb.a.a ? aVarB.f() : 0;
                zb.a.a aVarA = hVarS.a();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iF, aVarA instanceof zb.a.a ? aVarA.f() : 0, y.b);
                bitmapCreateBitmap.eraseColor(-1);
                i.f((CoroutineContext) null, new a(this.r, bitmapCreateBitmap, null), 1, (Object) null);
                Logger logger = y.c;
                Level level = Level.INFO;
                logger.log(level, "Closed page: " + this.r.getIndex());
                y.o(this.r);
                double allocationByteCount = ((double) bitmapCreateBitmap.getAllocationByteCount()) / y.a;
                y.c.log(level, "Bitmap fileSize: " + allocationByteCount + " MB");
                y.c.log(level, "Bitmap resolution: " + bitmapCreateBitmap.getWidth() + "x" + bitmapCreateBitmap.getHeight());
                if (allocationByteCount <= this.s) {
                    Resources resources = this.p.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    return new BitmapDrawable(resources, bitmapCreateBitmap);
                }
                throw new Exception("Generated bitmap too large: " + allocationByteCount + " MB");
            } catch (Exception e) {
                y.c.log(Level.WARNING, e.getMessage());
                return null;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super BitmapDrawable> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final PdfPageReference g(@NotNull Context context, @NotNull File file, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Uri uriI = j.i(context, file);
        if (uriI != null) {
            return new PdfPageReference(uriI, i);
        }
        return null;
    }

    @NotNull
    public static final PdfPageReference h(@NotNull Uri uri, int i) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return new PdfPageReference(uri, i);
    }

    @Nullable
    public static final Integer i(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        PdfRenderer pdfRendererK = k(file);
        if (pdfRendererK == null) {
            return null;
        }
        int pageCount = pdfRendererK.getPageCount();
        p(pdfRendererK);
        return Integer.valueOf(pageCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PdfRenderer j(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                return new PdfRenderer(parcelFileDescriptorOpenFileDescriptor);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static final PdfRenderer k(File file) {
        try {
            return new PdfRenderer(ParcelFileDescriptor.open(file, 268435456));
        } catch (Exception unused) {
            return null;
        }
    }

    private static final Object l(Context context, PdfRenderer.Page page, h hVar, int i, Continuation<? super Drawable> continuation) {
        return i.g(g1.b(), new b(context, hVar, page, i, null), continuation);
    }

    @Nullable
    public static final Object m(@NotNull Context context, @NotNull PdfPageReference pdfPageReference, @NotNull h hVar, @NotNull Continuation<? super Drawable> continuation) {
        return i.g(g1.b(), new a(context, pdfPageReference, hVar, null), continuation);
    }

    static /* synthetic */ Object n(Context context, PdfRenderer.Page page, h hVar, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 30;
        }
        return l(context, page, hVar, i, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(PdfRenderer.Page page) {
        try {
            page.close();
        } catch (Exception e) {
            c.log(Level.WARNING, "Failed to close Page: " + e.getMessage());
        }
    }

    private static final void p(PdfRenderer pdfRenderer) {
        try {
            pdfRenderer.close();
        } catch (Exception e) {
            c.log(Level.WARNING, "Failed to close PdfRenderer: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PdfRenderer.Page q(PdfRenderer pdfRenderer, int i) {
        try {
            c.log(Level.INFO, "Opened page: " + i);
            return pdfRenderer.openPage(i);
        } catch (Exception e) {
            c.log(Level.WARNING, "Failed to open page: " + e.getMessage());
            return null;
        }
    }

    @NotNull
    public static final h r(@NotNull Context context, @NotNull h hVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(hVar, "requestedSize");
        zb.a.a aVarA = hVar.a();
        zb.a.a aVarB = hVar.b();
        boolean z = aVarA instanceof zb.a.a;
        if (z && (aVarB instanceof zb.a.a)) {
            float f = aVarB.f();
            float f2 = i;
            float f3 = i2;
            float fMin = Math.min(f / f2, aVarA.f() / f3);
            return zb.i.a((int) (f2 * fMin), (int) (f3 * fMin));
        }
        if (z) {
            zb.a.a aVar = aVarA;
            return zb.i.a((int) (i * (aVar.f() / i2)), aVar.f());
        }
        if (aVarB instanceof zb.a.a) {
            zb.a.a aVar2 = aVarB;
            return zb.i.a(aVar2.f(), (int) (i2 * (aVar2.f() / i)));
        }
        int i3 = context.getResources().getDisplayMetrics().heightPixels;
        return zb.i.a((int) (i * (i3 / i2)), i3);
    }

    @NotNull
    public static final h s(@NotNull Context context, @NotNull h hVar, @NotNull PdfRenderer.Page page) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(hVar, "requestedSize");
        Intrinsics.checkNotNullParameter(page, "page");
        return r(context, hVar, page.getWidth(), page.getHeight());
    }
}
