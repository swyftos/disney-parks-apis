package com.disney.wdpro.eservices_ui.resort.pdf;

import android.graphics.Bitmap;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.resort.domain.PdfController;
import java.io.File;
import javax.inject.Inject;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002FGB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u000fJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u000fJ\u001d\u0010 \u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\r¢\u0006\u0004\b,\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0016\u0010/\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00102R\"\u0010\u001f\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u0019R\u0016\u00107\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00108R\u0016\u00109\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020>0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020;0@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020>0@8F¢\u0006\u0006\u001a\u0004\bD\u0010B¨\u0006H"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/eservices_ui/resort/domain/PdfController;", "pdfController", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "manager", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/domain/PdfController;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;)V", "", "url", "getPdfFilenameFromUrl", "(Ljava/lang/String;)Ljava/lang/String;", "", "downloadFile", "()V", "showPdf", "Ljava/io/File;", "filesDir", "fileName", "checkForFileExistence", "(Ljava/io/File;Ljava/lang/String;)V", "setViewAndUrl", "(Ljava/lang/String;)V", "onResumed", "(Ljava/io/File;)V", "onDestroyed", "onNextPageButtonPressed", "onPreviousPageButtonPressed", "", "exists", "file", "onFileExists", "(ZLjava/io/File;)V", "onRetryButtonPressed", "Landroid/graphics/Bitmap;", "renderedPage", "", "currentPage", "onPageRendered", "(Landroid/graphics/Bitmap;I)V", "pageCount", "onPageCountCalculated", "(I)V", "onFileRenderError", "Lcom/disney/wdpro/eservices_ui/resort/domain/PdfController;", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "cleared", "Z", "fileUrl", "Ljava/lang/String;", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "setFile", "currentPageIndex", "I", "isFilePresent", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "pdfMapStatesMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;", "pdfMapEventsMutableLiveData", "Landroidx/lifecycle/m0;", "getPdfMapStatesLiveData", "()Landroidx/lifecycle/m0;", "pdfMapStatesLiveData", "getPdfMapEventsLiveData", "pdfMapEventsLiveData", "State", "Events", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PdfMapViewModel extends r1 implements d0 {
    private boolean cleared;
    private int currentPageIndex;
    public File file;

    @Nullable
    private String fileName;

    @Nullable
    private String fileUrl;
    private boolean isFilePresent;

    @NotNull
    private final CommonsManager manager;
    private int pageCount;

    @NotNull
    private final PdfController pdfController;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> pdfMapEventsMutableLiveData;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<State> pdfMapStatesMutableLiveData;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;", "", "<init>", "()V", "OnNextPageButtonPressed", "OnPreviousPageButtonPressed", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events$OnNextPageButtonPressed;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events$OnPreviousPageButtonPressed;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events$OnNextPageButtonPressed;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnNextPageButtonPressed extends Events {

            @NotNull
            public static final OnNextPageButtonPressed INSTANCE = new OnNextPageButtonPressed();

            private OnNextPageButtonPressed() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events$OnPreviousPageButtonPressed;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$Events;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPreviousPageButtonPressed extends Events {

            @NotNull
            public static final OnPreviousPageButtonPressed INSTANCE = new OnPreviousPageButtonPressed();

            private OnPreviousPageButtonPressed() {
                super(null);
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "", "<init>", "()V", "Loading", "Error", "PreparedPDF", "ShowPDF", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$Error;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$PreparedPDF;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$ShowPDF;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$Error;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends State {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends State {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$PreparedPDF;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "pageCount", "", "<init>", "(I)V", "getPageCount", "()I", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PreparedPDF extends State {
            private final int pageCount;

            public PreparedPDF(int i) {
                super(null);
                this.pageCount = i;
            }

            public final int getPageCount() {
                return this.pageCount;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State$ShowPDF;", "Lcom/disney/wdpro/eservices_ui/resort/pdf/PdfMapViewModel$State;", "enabledPreviousButton", "", "enabledNextButton", "renderedPage", "Landroid/graphics/Bitmap;", "<init>", "(ZZLandroid/graphics/Bitmap;)V", "getEnabledPreviousButton", "()Z", "getEnabledNextButton", "getRenderedPage", "()Landroid/graphics/Bitmap;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowPDF extends State {
            private final boolean enabledNextButton;
            private final boolean enabledPreviousButton;

            @NotNull
            private final Bitmap renderedPage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowPDF(boolean z, boolean z2, @NotNull Bitmap bitmap) {
                super(null);
                Intrinsics.checkNotNullParameter(bitmap, "renderedPage");
                this.enabledPreviousButton = z;
                this.enabledNextButton = z2;
                this.renderedPage = bitmap;
            }

            public final boolean getEnabledNextButton() {
                return this.enabledNextButton;
            }

            public final boolean getEnabledPreviousButton() {
                return this.enabledPreviousButton;
            }

            @NotNull
            public final Bitmap getRenderedPage() {
                return this.renderedPage;
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$downloadFile$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$downloadFile$1", f = "PdfMapViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PdfMapViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommonsManager commonsManager = PdfMapViewModel.this.manager;
                String str = PdfMapViewModel.this.fileUrl;
                String str2 = PdfMapViewModel.this.fileName;
                this.label = 1;
                obj = commonsManager.downloadFileSync(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                PdfMapViewModel.this.setFile(new File((String) success.getData()));
                PdfMapViewModel.this.isFilePresent = true;
                PdfMapViewModel.this.showPdf();
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                PdfMapViewModel.this.pdfMapStatesMutableLiveData.postValue(State.Error.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onDestroyed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onDestroyed$1", f = "PdfMapViewModel.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02471 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02471(Continuation<? super C02471> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PdfMapViewModel.this.new C02471(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PdfController pdfController = PdfMapViewModel.this.pdfController;
                this.label = 1;
                if (pdfController.closeRenderer(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PdfMapViewModel.this.cleared = true;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onNextPageButtonPressed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onNextPageButtonPressed$1", f = "PdfMapViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02481 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02481(Continuation<? super C02481> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PdfMapViewModel.this.new C02481(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PdfController pdfController = PdfMapViewModel.this.pdfController;
                int i2 = PdfMapViewModel.this.currentPageIndex + 1;
                this.label = 1;
                obj = pdfController.renderPage(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                PdfMapViewModel.this.pdfMapEventsMutableLiveData.postValue(Events.OnNextPageButtonPressed.INSTANCE);
                Result.Success success2 = success;
                PdfMapViewModel.this.onPageRendered((Bitmap) ((Pair) success2.getData()).getFirst(), ((Number) ((Pair) success2.getData()).getSecond()).intValue());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                PdfMapViewModel.this.onFileRenderError();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onPreviousPageButtonPressed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$onPreviousPageButtonPressed$1", f = "PdfMapViewModel.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02491 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02491(Continuation<? super C02491> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PdfMapViewModel.this.new C02491(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PdfController pdfController = PdfMapViewModel.this.pdfController;
                int i2 = PdfMapViewModel.this.currentPageIndex - 1;
                this.label = 1;
                obj = pdfController.renderPage(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                PdfMapViewModel.this.pdfMapEventsMutableLiveData.postValue(Events.OnPreviousPageButtonPressed.INSTANCE);
                Result.Success success2 = success;
                PdfMapViewModel.this.onPageRendered((Bitmap) ((Pair) success2.getData()).getFirst(), ((Number) ((Pair) success2.getData()).getSecond()).intValue());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                PdfMapViewModel.this.onFileRenderError();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$showPdf$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel$showPdf$1", f = "PdfMapViewModel.kt", i = {}, l = {87, 93, 101}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02501 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02501(Continuation<? super C02501> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PdfMapViewModel.this.new C02501(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:27:0x009f  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
        
            if (r6.closeRenderer(r5) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PdfController pdfController = PdfMapViewModel.this.pdfController;
                File file = PdfMapViewModel.this.getFile();
                this.label = 1;
                obj = pdfController.openPdfFile(file, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    Result.Success success2 = success;
                    PdfMapViewModel.this.onPageRendered((Bitmap) ((Pair) success2.getData()).getFirst(), ((Number) ((Pair) success2.getData()).getSecond()).intValue());
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PdfMapViewModel.this.onFileRenderError();
                }
                if (PdfMapViewModel.this.cleared) {
                    PdfController pdfController2 = PdfMapViewModel.this.pdfController;
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result.Success success3 = (Result) obj;
            if (success3 instanceof Result.Success) {
                PdfMapViewModel.this.onPageCountCalculated(((Number) success3.getData()).intValue());
            } else {
                if (!(success3 instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                PdfMapViewModel.this.onFileRenderError();
            }
            PdfController pdfController3 = PdfMapViewModel.this.pdfController;
            int i2 = PdfMapViewModel.this.currentPageIndex;
            this.label = 2;
            obj = pdfController3.renderPage(i2, this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    Result.Success success4 = success;
                    PdfMapViewModel.this.onPageRendered((Bitmap) ((Pair) success4.getData()).getFirst(), ((Number) ((Pair) success4.getData()).getSecond()).intValue());
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PdfMapViewModel.this.onFileRenderError();
                }
                if (PdfMapViewModel.this.cleared) {
                    PdfController pdfController4 = PdfMapViewModel.this.pdfController;
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PdfMapViewModel(@NotNull PdfController pdfController, @NotNull CommonsManager commonsManager) {
        Intrinsics.checkNotNullParameter(pdfController, "pdfController");
        Intrinsics.checkNotNullParameter(commonsManager, "manager");
        this.pdfController = pdfController;
        this.manager = commonsManager;
        this.pdfMapStatesMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.pdfMapEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final void downloadFile() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final String getPdfFilenameFromUrl(String url) {
        if (url == null) {
            return "";
        }
        String strSubstring = url.substring(StringsKt.lastIndexOf$default(url, '/', 0, false, 6, (Object) null) + 1, url.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring == null ? "" : strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPdf() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02501(null), 3, (Object) null);
    }

    public final void checkForFileExistence(@NotNull File filesDir, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        if (fileName == null) {
            fileName = "";
        }
        setFile(new File(filesDir, fileName));
        this.isFilePresent = getFile().isFile();
    }

    @NotNull
    public final File getFile() {
        File file = this.file;
        if (file != null) {
            return file;
        }
        Intrinsics.throwUninitializedPropertyAccessException("file");
        return null;
    }

    @NotNull
    public final m0<Events> getPdfMapEventsLiveData() {
        return this.pdfMapEventsMutableLiveData;
    }

    @NotNull
    public final m0<State> getPdfMapStatesLiveData() {
        return this.pdfMapStatesMutableLiveData;
    }

    public final void onDestroyed() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02471(null), 3, (Object) null);
    }

    public final void onFileExists(boolean exists, @NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.isFilePresent = exists;
        if (exists) {
            setFile(file);
        }
    }

    public final void onFileRenderError() {
        this.isFilePresent = false;
        this.pdfMapStatesMutableLiveData.postValue(State.Error.INSTANCE);
    }

    public final void onNextPageButtonPressed() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02481(null), 3, (Object) null);
    }

    public final void onPageCountCalculated(int pageCount) {
        this.pageCount = pageCount;
        this.pdfMapStatesMutableLiveData.postValue(new State.PreparedPDF(pageCount));
    }

    public final void onPageRendered(@NotNull Bitmap renderedPage, int currentPage) {
        Intrinsics.checkNotNullParameter(renderedPage, "renderedPage");
        this.currentPageIndex = currentPage;
        this.pdfMapStatesMutableLiveData.postValue(new State.ShowPDF(currentPage > 0, currentPage + 1 < this.pageCount, renderedPage));
    }

    public final void onPreviousPageButtonPressed() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02491(null), 3, (Object) null);
    }

    public final void onResumed(@NotNull File filesDir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        this.pdfMapStatesMutableLiveData.postValue(State.Loading.INSTANCE);
        checkForFileExistence(filesDir, this.fileName);
        if (this.isFilePresent) {
            showPdf();
        } else {
            downloadFile();
        }
    }

    public final void onRetryButtonPressed() {
        this.pdfMapStatesMutableLiveData.postValue(State.Loading.INSTANCE);
        downloadFile();
    }

    public final void setFile(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<set-?>");
        this.file = file;
    }

    public final void setViewAndUrl(@Nullable String url) {
        this.fileUrl = url;
        this.fileName = getPdfFilenameFromUrl(url);
    }
}
