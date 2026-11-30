package com.disney.wdpro.support.badging;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "Landroidx/lifecycle/ViewModel;", "badgeCounterRepository", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "<init>", "(Lcom/disney/wdpro/support/badging/BadgeCounterRepository;)V", "badgeInBottomBar", "Landroidx/lifecycle/LiveData;", "", "badgeForAsyncMessages", "", "showBadge", "badgeCounterEntity", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "messages", "getBadgeInBottomBar", "getBadgeForAsyncMessages", "updateBadgeCounter", "", "badgeCounter", "Lcom/disney/wdpro/support/badging/BadgeCounter;", "resetBadgeCounter", "subscriber", "", "getMessages", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BadgeCounterViewModel extends ViewModel {
    private final BadgeCounterRepository badgeCounterRepository;
    private LiveData badgeForAsyncMessages;
    private LiveData badgeInBottomBar;

    @Inject
    public BadgeCounterViewModel(BadgeCounterRepository badgeCounterRepository) {
        Intrinsics.checkNotNullParameter(badgeCounterRepository, "badgeCounterRepository");
        this.badgeCounterRepository = badgeCounterRepository;
        this.badgeInBottomBar = new MutableLiveData();
        this.badgeForAsyncMessages = new MutableLiveData();
        this.badgeInBottomBar = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_BOTTOM_BAR), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$0(this.f$0, (BadgeCounterEntity) obj);
            }
        });
        this.badgeForAsyncMessages = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_ASYNC_MESSAGES), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$1(this.f$0, (BadgeCounterEntity) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean _init_$lambda$0(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        return Boolean.valueOf(badgeCounterViewModel.showBadge(badgeCounterEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer _init_$lambda$1(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        return Integer.valueOf(badgeCounterViewModel.messages(badgeCounterEntity));
    }

    private final int messages(BadgeCounterEntity badgeCounterEntity) {
        if (badgeCounterEntity != null) {
            return badgeCounterEntity.getMessages();
        }
        return 0;
    }

    private final boolean showBadge(BadgeCounterEntity badgeCounterEntity) {
        return badgeCounterEntity != null && badgeCounterEntity.getMessages() > 0;
    }

    public final LiveData getBadgeForAsyncMessages() {
        return this.badgeForAsyncMessages;
    }

    public final LiveData getBadgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    public final int getMessages(String subscriber) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Integer num = this.badgeCounterRepository.getBadgeCounterMessages(subscriber).get();
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        return num.intValue();
    }

    public final void resetBadgeCounter(String subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.badgeCounterRepository.resetBadgeCounter(subscriber);
    }

    public final void updateBadgeCounter(BadgeCounter badgeCounter) {
        Intrinsics.checkNotNullParameter(badgeCounter, "badgeCounter");
        this.badgeCounterRepository.updateBadgeCounter(badgeCounter);
    }
}
