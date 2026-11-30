package com.disney.wdpro.sag.tutorial.domain;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.domain.usecase.IsTutorialAlreadySeenUseCase;
import com.disney.wdpro.sag.common.domain.usecase.SetTutorialAsSeenUseCase;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/domain/TutorialUseCases;", "", "isTutorialAlreadySeen", "Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "setTutorialAsSeen", "Lcom/disney/wdpro/sag/common/domain/usecase/SetTutorialAsSeenUseCase;", "<init>", "(Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;Lcom/disney/wdpro/sag/common/domain/usecase/SetTutorialAsSeenUseCase;)V", "()Lcom/disney/wdpro/sag/common/domain/usecase/IsTutorialAlreadySeenUseCase;", "getSetTutorialAsSeen", "()Lcom/disney/wdpro/sag/common/domain/usecase/SetTutorialAsSeenUseCase;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TutorialUseCases {
    public static final int $stable = 8;

    @NotNull
    private final IsTutorialAlreadySeenUseCase isTutorialAlreadySeen;

    @NotNull
    private final SetTutorialAsSeenUseCase setTutorialAsSeen;

    @Inject
    public TutorialUseCases(@NotNull IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase, @NotNull SetTutorialAsSeenUseCase setTutorialAsSeenUseCase) {
        Intrinsics.checkNotNullParameter(isTutorialAlreadySeenUseCase, "isTutorialAlreadySeen");
        Intrinsics.checkNotNullParameter(setTutorialAsSeenUseCase, "setTutorialAsSeen");
        this.isTutorialAlreadySeen = isTutorialAlreadySeenUseCase;
        this.setTutorialAsSeen = setTutorialAsSeenUseCase;
    }

    public static /* synthetic */ TutorialUseCases copy$default(TutorialUseCases tutorialUseCases, IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase, SetTutorialAsSeenUseCase setTutorialAsSeenUseCase, int i, Object obj) {
        if ((i & 1) != 0) {
            isTutorialAlreadySeenUseCase = tutorialUseCases.isTutorialAlreadySeen;
        }
        if ((i & 2) != 0) {
            setTutorialAsSeenUseCase = tutorialUseCases.setTutorialAsSeen;
        }
        return tutorialUseCases.copy(isTutorialAlreadySeenUseCase, setTutorialAsSeenUseCase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IsTutorialAlreadySeenUseCase getIsTutorialAlreadySeen() {
        return this.isTutorialAlreadySeen;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SetTutorialAsSeenUseCase getSetTutorialAsSeen() {
        return this.setTutorialAsSeen;
    }

    @NotNull
    public final TutorialUseCases copy(@NotNull IsTutorialAlreadySeenUseCase isTutorialAlreadySeen, @NotNull SetTutorialAsSeenUseCase setTutorialAsSeen) {
        Intrinsics.checkNotNullParameter(isTutorialAlreadySeen, "isTutorialAlreadySeen");
        Intrinsics.checkNotNullParameter(setTutorialAsSeen, "setTutorialAsSeen");
        return new TutorialUseCases(isTutorialAlreadySeen, setTutorialAsSeen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TutorialUseCases)) {
            return false;
        }
        TutorialUseCases tutorialUseCases = (TutorialUseCases) other;
        return Intrinsics.areEqual(this.isTutorialAlreadySeen, tutorialUseCases.isTutorialAlreadySeen) && Intrinsics.areEqual(this.setTutorialAsSeen, tutorialUseCases.setTutorialAsSeen);
    }

    @NotNull
    public final SetTutorialAsSeenUseCase getSetTutorialAsSeen() {
        return this.setTutorialAsSeen;
    }

    public int hashCode() {
        return (this.isTutorialAlreadySeen.hashCode() * 31) + this.setTutorialAsSeen.hashCode();
    }

    @NotNull
    public final IsTutorialAlreadySeenUseCase isTutorialAlreadySeen() {
        return this.isTutorialAlreadySeen;
    }

    @NotNull
    public String toString() {
        return "TutorialUseCases(isTutorialAlreadySeen=" + this.isTutorialAlreadySeen + ", setTutorialAsSeen=" + this.setTutorialAsSeen + ")";
    }
}
