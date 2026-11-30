package com.disney.wdpro.support.badging;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.Mockable;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeCounterViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Mockable
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0012\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0012J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0012J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u001b\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0016¢\u0006\u0002\u0010\u001dJ\u0012\u0010\u001e\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0012J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "Landroidx/lifecycle/ViewModel;", "badgeCounterRepository", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "(Lcom/disney/wdpro/support/badging/BadgeCounterRepository;)V", "badgeForAsyncMessages", "Landroidx/lifecycle/LiveData;", "", "badgeForVPW", "badgeInBottomBar", "", "badgeStringForVPWFeatureMenu", "", "getBadgeForAsyncMessages", "getBadgeInBottomBar", "getBadgeStringVPWFeatureMenuTile", "getBadgeVPW", "getDetailedMessage", "subscriber", "getMessages", "messageString", "badgeCounterEntity", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "messages", "resetAllBadges", "", "resetBadgeCounter", "subscribers", "", "([Ljava/lang/String;)V", "showBadge", "updateBadgeCounter", "badgeCounter", "Lcom/disney/wdpro/support/badging/BadgeCounter;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BadgeCounterViewModel extends ViewModel {
    private final BadgeCounterRepository badgeCounterRepository;
    private LiveData<Integer> badgeForAsyncMessages;
    private LiveData<Integer> badgeForVPW;
    private LiveData<Boolean> badgeInBottomBar;
    private LiveData<String> badgeStringForVPWFeatureMenu;

    @Inject
    public BadgeCounterViewModel(BadgeCounterRepository badgeCounterRepository) {
        Intrinsics.checkNotNullParameter(badgeCounterRepository, "badgeCounterRepository");
        this.badgeCounterRepository = badgeCounterRepository;
        this.badgeInBottomBar = new MutableLiveData<>();
        this.badgeForAsyncMessages = new MutableLiveData<>();
        this.badgeForVPW = new MutableLiveData<>();
        this.badgeStringForVPWFeatureMenu = new MutableLiveData<>();
        LiveData<Boolean> map = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_BOTTOM_BAR), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda0
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$0(this.f$0, (BadgeCounterEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(badgeCounterReposito…M_BAR)) { showBadge(it) }");
        this.badgeInBottomBar = map;
        LiveData<Integer> map2 = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_ASYNC_MESSAGES), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda1
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$1(this.f$0, (BadgeCounterEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(badgeCounterReposito…SSAGES)) { messages(it) }");
        this.badgeForAsyncMessages = map2;
        LiveData<Integer> map3 = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_VPW), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda2
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$2(this.f$0, (BadgeCounterEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map3, "map(badgeCounterReposito…IN_VPW)) { messages(it) }");
        this.badgeForVPW = map3;
        LiveData<String> map4 = Transformations.map(badgeCounterRepository.getBadgeCounterById(BadgeCounterRepositoryImpl.BADGE_IN_VPW), new Function() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel$$ExternalSyntheticLambda3
            public final Object apply(Object obj) {
                return BadgeCounterViewModel._init_$lambda$3(this.f$0, (BadgeCounterEntity) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map4, "map(badgeCounterReposito…W)) { messageString(it) }");
        this.badgeStringForVPWFeatureMenu = map4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean _init_$lambda$0(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "this$0");
        return Boolean.valueOf(badgeCounterViewModel.showBadge(badgeCounterEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer _init_$lambda$1(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "this$0");
        return Integer.valueOf(badgeCounterViewModel.messages(badgeCounterEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer _init_$lambda$2(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "this$0");
        return Integer.valueOf(badgeCounterViewModel.messages(badgeCounterEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$3(BadgeCounterViewModel badgeCounterViewModel, BadgeCounterEntity badgeCounterEntity) {
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "this$0");
        return badgeCounterViewModel.messageString(badgeCounterEntity);
    }

    private boolean showBadge(BadgeCounterEntity badgeCounterEntity) {
        return badgeCounterEntity != null && badgeCounterEntity.getMessages() > 0;
    }

    private int messages(BadgeCounterEntity badgeCounterEntity) {
        if (badgeCounterEntity != null) {
            return badgeCounterEntity.getMessages();
        }
        return 0;
    }

    private String messageString(BadgeCounterEntity badgeCounterEntity) {
        String badgeMessageString;
        return (badgeCounterEntity == null || (badgeMessageString = badgeCounterEntity.getBadgeMessageString()) == null) ? "" : badgeMessageString;
    }

    public LiveData<Boolean> getBadgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    public LiveData<Integer> getBadgeForAsyncMessages() {
        return this.badgeForAsyncMessages;
    }

    public LiveData<Integer> getBadgeVPW() {
        return this.badgeForVPW;
    }

    public LiveData<String> getBadgeStringVPWFeatureMenuTile() {
        return this.badgeStringForVPWFeatureMenu;
    }

    public void updateBadgeCounter(BadgeCounter badgeCounter) {
        Intrinsics.checkNotNullParameter(badgeCounter, "badgeCounter");
        this.badgeCounterRepository.updateBadgeCounter(badgeCounter);
    }

    public void resetBadgeCounter(String[] subscribers) {
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        this.badgeCounterRepository.resetBadgeCounter(subscribers);
    }

    public int getMessages(String subscriber) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Integer num = this.badgeCounterRepository.getBadgeCounterMessages(subscriber).get();
        Intrinsics.checkNotNullExpressionValue(num, "badgeCounterRepository.g…essages(subscriber).get()");
        return num.intValue();
    }

    public String getDetailedMessage(String subscriber) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        String str = this.badgeCounterRepository.getBadgeCounterDetailedMessage(subscriber).get();
        Intrinsics.checkNotNullExpressionValue(str, "badgeCounterRepository.g…Message(subscriber).get()");
        return str;
    }

    public void resetAllBadges() {
        resetBadgeCounter(new String[]{BadgeCounterRepositoryImpl.BADGE_IN_ASYNC_MESSAGES, BadgeCounterRepositoryImpl.BADGE_IN_VPW, BadgeCounterRepositoryImpl.BADGE_IN_BOTTOM_BAR});
    }
}
