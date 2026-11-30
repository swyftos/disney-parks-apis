package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/CompleteFiltersUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CompleteFiltersUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final MobileOrderLocationsRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.CompleteFiltersUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.CompleteFiltersUseCase", f = "CompleteFiltersUseCase.kt", i = {}, l = {20}, m = "invoke", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CompleteFiltersUseCase.this.invoke(this);
        }
    }

    @Inject
    public CompleteFiltersUseCase(@NotNull MobileOrderLocationsRepository mobileOrderLocationsRepository, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationsRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        this.repository = mobileOrderLocationsRepository;
        this.filtersRepository = mobileOrderFiltersRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super Unit> continuation) {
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
        Object allLocationWithNoArrivalWindows = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(allLocationWithNoArrivalWindows);
            if (!this.filtersRepository.isFilterSheetCompleted()) {
                MobileOrderLocationsRepository mobileOrderLocationsRepository = this.repository;
                anonymousClass1.label = 1;
                allLocationWithNoArrivalWindows = mobileOrderLocationsRepository.getAllLocationWithNoArrivalWindows(anonymousClass1);
                if (allLocationWithNoArrivalWindows == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(allLocationWithNoArrivalWindows);
        this.filtersRepository.createLocationsAndResortsFilters((List) allLocationWithNoArrivalWindows);
        return Unit.INSTANCE;
    }
}
