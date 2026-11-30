package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/GetOlciCopiesUseCase;", "", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "checkInStaticCopiesRepository", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "invoke-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetOlciCopiesUseCase {
    public static final int $stable = 0;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesRepository checkInStaticCopiesRepository;

    @Inject
    public GetOlciCopiesUseCase(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInStaticCopiesRepository checkInStaticCopiesRepository) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesRepository, "checkInStaticCopiesRepository");
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
        this.checkInStaticCopiesRepository = checkInStaticCopiesRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m241invokeIoAF18A(@NotNull Continuation<? super Result<CheckInStaticCopies>> continuation) {
        GetOlciCopiesUseCase$invoke$1 getOlciCopiesUseCase$invoke$1;
        Object objMo173getCheckInStaticCopiesIoAF18A;
        if (continuation instanceof GetOlciCopiesUseCase$invoke$1) {
            getOlciCopiesUseCase$invoke$1 = (GetOlciCopiesUseCase$invoke$1) continuation;
            int i = getOlciCopiesUseCase$invoke$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                getOlciCopiesUseCase$invoke$1.label = i - BluetoothController.ERROR;
            } else {
                getOlciCopiesUseCase$invoke$1 = new GetOlciCopiesUseCase$invoke$1(this, continuation);
            }
        } else {
            getOlciCopiesUseCase$invoke$1 = new GetOlciCopiesUseCase$invoke$1(this, continuation);
        }
        Object obj = getOlciCopiesUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = getOlciCopiesUseCase$invoke$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies() != null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies());
            }
            CheckInStaticCopiesRepository checkInStaticCopiesRepository = this.checkInStaticCopiesRepository;
            getOlciCopiesUseCase$invoke$1.label = 1;
            objMo173getCheckInStaticCopiesIoAF18A = checkInStaticCopiesRepository.mo173getCheckInStaticCopiesIoAF18A(getOlciCopiesUseCase$invoke$1);
            if (objMo173getCheckInStaticCopiesIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo173getCheckInStaticCopiesIoAF18A = ((Result) obj).unbox-impl();
        }
        if (Result.isSuccess-impl(objMo173getCheckInStaticCopiesIoAF18A)) {
            this.checkInStaticCopiesLocalDataSource.setOlciCouchbaseStaticContent((CheckInStaticCopies) objMo173getCheckInStaticCopiesIoAF18A);
        }
        return objMo173getCheckInStaticCopiesIoAF18A;
    }
}
