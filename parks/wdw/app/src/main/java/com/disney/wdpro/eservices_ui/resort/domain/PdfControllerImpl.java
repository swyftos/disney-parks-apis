package com.disney.wdpro.eservices_ui.resort.domain;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import java.io.File;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J(\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u00170\u00112\u0006\u0010\u0018\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0012H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0018\u00010\u000bR\u00020\tX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/PdfControllerImpl;", "Lcom/disney/wdpro/eservices_ui/resort/domain/PdfController;", "context", "Landroid/content/Context;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "renderer", "Landroid/graphics/pdf/PdfRenderer;", "currentPage", "Landroid/graphics/pdf/PdfRenderer$Page;", "parcelFileDescriptor", "Landroid/os/ParcelFileDescriptor;", "pageBitmap", "Landroid/graphics/Bitmap;", "openPdfFile", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "", "file", "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderPage", "Lkotlin/Pair;", "index", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeRenderer", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scaleToFitHeight", "b", "height", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PdfControllerImpl implements PdfController {

    @NotNull
    private final Context context;

    @Nullable
    private PdfRenderer.Page currentPage;

    @NotNull
    private final Executor executor;
    private Bitmap pageBitmap;

    @Nullable
    private ParcelFileDescriptor parcelFileDescriptor;

    @Nullable
    private PdfRenderer renderer;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$closeRenderer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$closeRenderer$2", f = "PdfControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PdfControllerImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PdfRenderer pdfRenderer = PdfControllerImpl.this.renderer;
                if (pdfRenderer != null) {
                    pdfRenderer.close();
                }
                ParcelFileDescriptor parcelFileDescriptor = PdfControllerImpl.this.parcelFileDescriptor;
                if (parcelFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptor.close();
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$openPdfFile$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$openPdfFile$2", f = "PdfControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02382 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Integer>>, Object> {
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02382(File file, Continuation<? super C02382> continuation) {
            super(1, continuation);
            this.$file = file;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PdfControllerImpl.this.new C02382(this.$file, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PdfControllerImpl.this.parcelFileDescriptor = ParcelFileDescriptor.open(this.$file, 268435456);
                ParcelFileDescriptor parcelFileDescriptor = PdfControllerImpl.this.parcelFileDescriptor;
                if (parcelFileDescriptor == null) {
                    return new Result.Failure(new IOException("File is empty"));
                }
                PdfControllerImpl pdfControllerImpl = PdfControllerImpl.this;
                pdfControllerImpl.renderer = new PdfRenderer(parcelFileDescriptor);
                PdfRenderer pdfRenderer = pdfControllerImpl.renderer;
                return new Result.Success(Boxing.boxInt(pdfRenderer != null ? pdfRenderer.getPageCount() : 0));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Integer>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$renderPage$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl$renderPage$2", f = "PdfControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02392 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Pair<? extends Bitmap, ? extends Integer>>>, Object> {
        final /* synthetic */ int $index;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02392(int i, Continuation<? super C02392> continuation) {
            super(1, continuation);
            this.$index = i;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PdfControllerImpl.this.new C02392(this.$index, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PdfControllerImpl pdfControllerImpl = PdfControllerImpl.this;
                PdfRenderer pdfRenderer = pdfControllerImpl.renderer;
                Bitmap bitmap = null;
                pdfControllerImpl.currentPage = pdfRenderer != null ? pdfRenderer.openPage(this.$index) : null;
                PdfRenderer.Page page = PdfControllerImpl.this.currentPage;
                if (page == null) {
                    return new Result.Failure(new Exception("Error rendering pdf"));
                }
                PdfControllerImpl pdfControllerImpl2 = PdfControllerImpl.this;
                int i = this.$index;
                int i2 = pdfControllerImpl2.context.getResources().getDisplayMetrics().heightPixels;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(page.getWidth(), page.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                pdfControllerImpl2.pageBitmap = pdfControllerImpl2.scaleToFitHeight(bitmapCreateBitmap, i2);
                Bitmap bitmap2 = pdfControllerImpl2.pageBitmap;
                if (bitmap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageBitmap");
                    bitmap2 = null;
                }
                page.render(bitmap2, null, null, 1);
                page.close();
                Bitmap bitmap3 = pdfControllerImpl2.pageBitmap;
                if (bitmap3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageBitmap");
                } else {
                    bitmap = bitmap3;
                }
                return new Result.Success(new Pair(bitmap, Boxing.boxInt(i)));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Pair<Bitmap, Integer>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PdfControllerImpl(@NotNull Context context, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.context = context;
        this.executor = executor;
    }

    static /* synthetic */ Object closeRenderer$suspendImpl(PdfControllerImpl pdfControllerImpl, Continuation<? super Unit> continuation) {
        return pdfControllerImpl.executor.launchInNetWorkThread(pdfControllerImpl.new AnonymousClass2(null), continuation);
    }

    static /* synthetic */ Object openPdfFile$suspendImpl(PdfControllerImpl pdfControllerImpl, File file, Continuation<? super Result<Integer>> continuation) {
        return pdfControllerImpl.executor.launchInNetWorkThread(pdfControllerImpl.new C02382(file, null), continuation);
    }

    static /* synthetic */ Object renderPage$suspendImpl(PdfControllerImpl pdfControllerImpl, int i, Continuation<? super Result<Pair<Bitmap, Integer>>> continuation) {
        return pdfControllerImpl.executor.launchInNetWorkThread(pdfControllerImpl.new C02392(i, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap scaleToFitHeight(Bitmap b, int height) {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(b, (int) (b.getWidth() * (height / b.getHeight())), height, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.domain.PdfController
    @Nullable
    public Object closeRenderer(@NotNull Continuation<? super Unit> continuation) {
        return closeRenderer$suspendImpl(this, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.domain.PdfController
    @Nullable
    public Object openPdfFile(@NotNull File file, @NotNull Continuation<? super Result<Integer>> continuation) {
        return openPdfFile$suspendImpl(this, file, continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.domain.PdfController
    @Nullable
    public Object renderPage(int i, @NotNull Continuation<? super Result<Pair<Bitmap, Integer>>> continuation) {
        return renderPage$suspendImpl(this, i, continuation);
    }
}
