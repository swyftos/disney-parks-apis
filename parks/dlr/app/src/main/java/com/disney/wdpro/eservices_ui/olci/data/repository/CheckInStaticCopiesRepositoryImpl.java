package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/CheckInStaticCopiesRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;", "olciCopiesConfigurationRepository", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;", "newRelicUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/couchbase/repository/OlciCopiesConfigurationRepository;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;)V", "getCheckInStaticCopies", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "getCheckInStaticCopies-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStaticCopiesRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStaticCopiesRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/CheckInStaticCopiesRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final class CheckInStaticCopiesRepositoryImpl implements CheckInStaticCopiesRepository {
    public static final int $stable = 8;

    @NotNull
    private final OlciNewRelicUtils newRelicUtils;

    @NotNull
    private final OlciCopiesConfigurationRepository olciCopiesConfigurationRepository;

    @Inject
    public CheckInStaticCopiesRepositoryImpl(@NotNull OlciCopiesConfigurationRepository olciCopiesConfigurationRepository, @NotNull OlciNewRelicUtils olciNewRelicUtils) {
        Intrinsics.checkNotNullParameter(olciCopiesConfigurationRepository, "olciCopiesConfigurationRepository");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "newRelicUtils");
        this.olciCopiesConfigurationRepository = olciCopiesConfigurationRepository;
        this.newRelicUtils = olciNewRelicUtils;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInStaticCopiesRepository
    @Nullable
    /* JADX INFO: renamed from: getCheckInStaticCopies-IoAF18A, reason: not valid java name */
    public Object mo173getCheckInStaticCopiesIoAF18A(@NotNull Continuation<? super Result<CheckInStaticCopies>> continuation) {
        CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1 checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1;
        if (continuation instanceof CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1) {
            checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1 = (CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1) continuation;
            int i = checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1.label = i - BluetoothController.ERROR;
            } else {
                checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1 = new CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1(this, continuation);
            }
        } else {
            checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1 = new CheckInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1(this, continuation);
        }
        Object copiesConfiguration = checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(copiesConfiguration);
                OlciCopiesConfigurationRepository olciCopiesConfigurationRepository = this.olciCopiesConfigurationRepository;
                checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1.label = 1;
                copiesConfiguration = olciCopiesConfigurationRepository.getCopiesConfiguration(checkInStaticCopiesRepositoryImpl$getCheckInStaticCopies$1);
                if (copiesConfiguration == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(copiesConfiguration);
            }
            CheckInStaticCopies checkInStaticCopies = (CheckInStaticCopies) copiesConfiguration;
            Result result = Result.box-impl(Result.constructor-impl(checkInStaticCopies));
            result.unbox-impl();
            if (checkInStaticCopies == null) {
                result = null;
            }
            return result != null ? result.unbox-impl() : Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Failed to fetch data")));
        } catch (IllegalStateException e) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }
}
