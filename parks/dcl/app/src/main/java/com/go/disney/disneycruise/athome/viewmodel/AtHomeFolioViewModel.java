package com.go.disney.disneycruise.athome.viewmodel;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.FileProvider;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.repository.FolioGjeRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeError;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeLoading;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjePdfViewState;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.FolioGjeSuccess;
import com.go.disney.disneycruise.data.model.Resource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: AtHomeFolioViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020!H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010'J&\u0010(\u001a\u00020!2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020!2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0.H\u0082@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020+2\u0006\u0010\"\u001a\u00020#J\u0016\u00102\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeFolioViewModel;", "Landroidx/lifecycle/ViewModel;", "folioGjeRepository", "Lcom/go/disney/disneycruise/athome/repository/FolioGjeRepository;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/FolioGjeRepository;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_pdfGjeFolioDownloadState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/FolioGjePdfViewState;", "pdfGjeFolioDownloadState", "Landroidx/lifecycle/LiveData;", "getPdfGjeFolioDownloadState", "()Landroidx/lifecycle/LiveData;", "value", "", "folioPdfServiceExecuting", "getFolioPdfServiceExecuting", "()Z", "folioTokenRetry", "getFolioTokenRetry", "setFolioTokenRetry", "(Z)V", "folioConfirmationNumber", "", "getFolioConfirmationNumber", "()Ljava/lang/String;", "setFolioConfirmationNumber", "(Ljava/lang/String;)V", "getFolioGjePdf", "", "context", "Landroid/content/Context;", "downloadFolio", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFolioDownloadResult", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processSuccessResult", MamElements.MamResultExtension.ELEMENT, "Lcom/go/disney/disneycruise/data/model/Resource$Success;", "Ljava/io/InputStream;", "(Lcom/go/disney/disneycruise/data/model/Resource$Success;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processErrorResult", "Lcom/go/disney/disneycruise/data/model/Resource$Error;", "(Lcom/go/disney/disneycruise/data/model/Resource$Error;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePDFileToDirectory", "responseBody", "openPdf", JingleFileTransferChild.ELEMENT, "Ljava/io/File;", "clearPdfDownloadState", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAtHomeFolioViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeFolioViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomeFolioViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
public final class AtHomeFolioViewModel extends ViewModel {
    public static final String DOWNLOAD_FOLIO_PDF_NAME = "GuestFolio.pdf";
    public static final String PDF_AUTHORITY = ".provider";
    private static final String PDF_CONTENT_TYPE = "application/pdf";
    private static final String PDF_TITLE_CHOOSER = "Open Download Folder";
    public static final String POST_VOYAGE_DOWNLOAD_FOLIO_URL_KEY = "postCruiseFolioDownload";
    public static final String TOKEN_EXPIRE_ERROR_CODE = "403";
    private final MutableStateFlow<FolioGjePdfViewState> _pdfGjeFolioDownloadState;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final CoroutineDispatcher dispatcher;
    private String folioConfirmationNumber;
    private final FolioGjeRepository folioGjeRepository;
    private boolean folioPdfServiceExecuting;
    private boolean folioTokenRetry;
    private final LiveData<FolioGjePdfViewState> pdfGjeFolioDownloadState;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel$processErrorResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeFolioViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel", f = "AtHomeFolioViewModel.kt", i = {0}, l = {84}, m = "processErrorResult", n = {"this"}, s = {"L$0"})
    static final class C13131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13131(Continuation<? super C13131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AtHomeFolioViewModel.this.processErrorResult(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel$processSuccessResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeFolioViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel", f = "AtHomeFolioViewModel.kt", i = {0}, l = {76}, m = "processSuccessResult", n = {"this"}, s = {"L$0"})
    static final class C13141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13141(Continuation<? super C13141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AtHomeFolioViewModel.this.processSuccessResult(null, null, this);
        }
    }

    public /* synthetic */ AtHomeFolioViewModel(FolioGjeRepository folioGjeRepository, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(folioGjeRepository, atHomeConfigPreference, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    @Inject
    public AtHomeFolioViewModel(FolioGjeRepository folioGjeRepository, AtHomeConfigPreference atHomeConfigPreference, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(folioGjeRepository, "folioGjeRepository");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.folioGjeRepository = folioGjeRepository;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.dispatcher = dispatcher;
        MutableStateFlow<FolioGjePdfViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._pdfGjeFolioDownloadState = MutableStateFlow;
        this.pdfGjeFolioDownloadState = FlowLiveDataConversions.asLiveData$default(MutableStateFlow, null, 0L, 3, null);
        this.folioConfirmationNumber = "";
    }

    public final LiveData<FolioGjePdfViewState> getPdfGjeFolioDownloadState() {
        return this.pdfGjeFolioDownloadState;
    }

    public final boolean getFolioPdfServiceExecuting() {
        return this.folioPdfServiceExecuting;
    }

    public final boolean getFolioTokenRetry() {
        return this.folioTokenRetry;
    }

    public final void setFolioTokenRetry(boolean z) {
        this.folioTokenRetry = z;
    }

    public final String getFolioConfirmationNumber() {
        return this.folioConfirmationNumber;
    }

    public final void setFolioConfirmationNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.folioConfirmationNumber = str;
    }

    public final void getFolioGjePdf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.folioPdfServiceExecuting) {
            return;
        }
        this.folioPdfServiceExecuting = true;
        this.folioTokenRetry = false;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, null, new AnonymousClass1(context, null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel$getFolioGjePdf$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeFolioViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel$getFolioGjePdf$1", f = "AtHomeFolioViewModel.kt", i = {}, l = {52, 53, 54}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeFolioViewModel.this.new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r6.handleFolioDownloadResult(r1, r5) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = AtHomeFolioViewModel.this._pdfGjeFolioDownloadState;
                FolioGjeLoading folioGjeLoading = FolioGjeLoading.INSTANCE;
                this.label = 1;
                if (mutableStateFlow.emit(folioGjeLoading, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                AtHomeFolioViewModel atHomeFolioViewModel = AtHomeFolioViewModel.this;
                Context context = this.$context;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            AtHomeFolioViewModel atHomeFolioViewModel2 = AtHomeFolioViewModel.this;
            this.label = 2;
            if (atHomeFolioViewModel2.downloadFolio(this) != coroutine_suspended) {
                AtHomeFolioViewModel atHomeFolioViewModel3 = AtHomeFolioViewModel.this;
                Context context2 = this.$context;
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadFolio(Continuation<? super Unit> continuation) {
        Object objDownloadFolioGJEPdf;
        String str = this.atHomeConfigPreference.getFlutterUrls().get(POST_VOYAGE_DOWNLOAD_FOLIO_URL_KEY);
        return (str == null || (objDownloadFolioGJEPdf = this.folioGjeRepository.downloadFolioGJEPdf(str, this.folioConfirmationNumber, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objDownloadFolioGJEPdf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleFolioDownloadResult(final Context context, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.take(this.folioGjeRepository.getFolioGjePdfFlow(), 1).collect(new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel.handleFolioDownloadResult.2
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Resource<? extends InputStream>) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(Resource<? extends InputStream> resource, Continuation<? super Unit> continuation2) {
                if (resource instanceof Resource.Success) {
                    Object objProcessSuccessResult = AtHomeFolioViewModel.this.processSuccessResult((Resource.Success) resource, context, continuation2);
                    return objProcessSuccessResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessSuccessResult : Unit.INSTANCE;
                }
                if (resource instanceof Resource.Error) {
                    Object objProcessErrorResult = AtHomeFolioViewModel.this.processErrorResult((Resource.Error) resource, continuation2);
                    return objProcessErrorResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessErrorResult : Unit.INSTANCE;
                }
                if (!(resource instanceof Resource.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processSuccessResult(Resource.Success<InputStream> success, Context context, Continuation<? super Unit> continuation) {
        C13141 c13141;
        if (continuation instanceof C13141) {
            c13141 = (C13141) continuation;
            int i = c13141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13141.label = i - Integer.MIN_VALUE;
            } else {
                c13141 = new C13141(continuation);
            }
        } else {
            c13141 = new C13141(continuation);
        }
        Object obj = c13141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            InputStream data = success.getData();
            boolean zSavePDFileToDirectory = data != null ? savePDFileToDirectory(data, context) : false;
            MutableStateFlow<FolioGjePdfViewState> mutableStateFlow = this._pdfGjeFolioDownloadState;
            FolioGjePdfViewState folioGjePdfViewState = zSavePDFileToDirectory ? FolioGjeSuccess.INSTANCE : FolioGjeError.INSTANCE;
            c13141.L$0 = this;
            c13141.label = 1;
            if (mutableStateFlow.emit(folioGjePdfViewState, c13141) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AtHomeFolioViewModel) c13141.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.folioPdfServiceExecuting = false;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processErrorResult(Resource.Error<InputStream> error, Continuation<? super Unit> continuation) {
        C13131 c13131;
        if (continuation instanceof C13131) {
            c13131 = (C13131) continuation;
            int i = c13131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13131.label = i - Integer.MIN_VALUE;
            } else {
                c13131 = new C13131(continuation);
            }
        } else {
            c13131 = new C13131(continuation);
        }
        Object obj = c13131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(error.getMessage(), TOKEN_EXPIRE_ERROR_CODE)) {
                this.folioTokenRetry = true;
            }
            MutableStateFlow<FolioGjePdfViewState> mutableStateFlow = this._pdfGjeFolioDownloadState;
            FolioGjeError folioGjeError = FolioGjeError.INSTANCE;
            c13131.L$0 = this;
            c13131.label = 1;
            if (mutableStateFlow.emit(folioGjeError, c13131) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AtHomeFolioViewModel) c13131.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.folioPdfServiceExecuting = false;
        return Unit.INSTANCE;
    }

    public final boolean savePDFileToDirectory(InputStream responseBody, Context context) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file = new File(context.getExternalFilesDir(null), DOWNLOAD_FOLIO_PDF_NAME);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = responseBody.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    responseBody.close();
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final void openPdf(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(1342177281);
            intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + PDF_AUTHORITY, file), PDF_CONTENT_TYPE);
            context.startActivity(Intent.createChooser(intent, PDF_TITLE_CHOOSER));
        }
    }

    public final void clearPdfDownloadState() {
        this._pdfGjeFolioDownloadState.setValue(null);
    }
}
