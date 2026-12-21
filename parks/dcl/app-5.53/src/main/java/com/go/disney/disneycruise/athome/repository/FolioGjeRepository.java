package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.remote.FolioGjeRemoteSource;
import com.go.disney.disneycruise.data.model.Resource;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FolioGjeRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/repository/FolioGjeRepository;", "", "remoteSource", "Lcom/go/disney/disneycruise/athome/remote/FolioGjeRemoteSource;", "<init>", "(Lcom/go/disney/disneycruise/athome/remote/FolioGjeRemoteSource;)V", "_folioGjePdfFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Ljava/io/InputStream;", "folioGjePdfFlow", "Lkotlinx/coroutines/flow/Flow;", "getFolioGjePdfFlow", "()Lkotlinx/coroutines/flow/Flow;", "downloadFolioGJEPdf", "", "endpoint", "", "confirmationNumber", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioGjeRepository {
    public static final int $stable = 8;
    private final MutableStateFlow<Resource<InputStream>> _folioGjePdfFlow;
    private final Flow<Resource<InputStream>> folioGjePdfFlow;
    private final FolioGjeRemoteSource remoteSource;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.repository.FolioGjeRepository$downloadFolioGJEPdf$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioGjeRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.repository.FolioGjeRepository", f = "FolioGjeRepository.kt", i = {0}, l = {18, 19}, m = "downloadFolioGJEPdf", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FolioGjeRepository.this.downloadFolioGJEPdf(null, null, this);
        }
    }

    @Inject
    public FolioGjeRepository(FolioGjeRemoteSource folioGjeRemoteSource) {
        Intrinsics.checkNotNullParameter(folioGjeRemoteSource, "remoteSource");
        this.remoteSource = folioGjeRemoteSource;
        MutableStateFlow<Resource<InputStream>> MutableStateFlow = StateFlowKt.MutableStateFlow(new Resource.Loading());
        this._folioGjePdfFlow = MutableStateFlow;
        this.folioGjePdfFlow = MutableStateFlow;
    }

    public final Flow<Resource<InputStream>> getFolioGjePdfFlow() {
        return this.folioGjePdfFlow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r5.emit((com.go.disney.disneycruise.data.model.Resource) r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadFolioGJEPdf(String str, String str2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDownloadFolioGjePdf = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDownloadFolioGjePdf);
            FolioGjeRemoteSource folioGjeRemoteSource = this.remoteSource;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objDownloadFolioGjePdf = folioGjeRemoteSource.downloadFolioGjePdf(str, str2, anonymousClass1);
            if (objDownloadFolioGjePdf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (FolioGjeRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDownloadFolioGjePdf);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDownloadFolioGjePdf);
        }
        return Unit.INSTANCE;
        MutableStateFlow<Resource<InputStream>> mutableStateFlow = this._folioGjePdfFlow;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
    }
}
