package com.disney.wdpro.dinecheckin.walkup;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "dateTimeResourceWrapper", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;)V", "Lkotlin/Function0;", "", "block", "onUserIdleMaxReached", "(Lkotlin/jvm/functions/Function0;)V", "", "requestCode", "resultCode", "onActivityResult", "(II)V", "navigateBackToWalkUpList", "()V", "onUserInteraction", "idleTimeLimit", "setIdleTimeLimit", "(I)V", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "", "lastUserInteractionMillis", "J", "getLastUserInteractionMillis$dinecheckin_release", "()J", "setLastUserInteractionMillis$dinecheckin_release", "(J)V", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "maxIdleDuration", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListActivityViewModel extends r1 {

    @NotNull
    private final DateTimeResourceWrapper dateTimeResourceWrapper;
    private long lastUserInteractionMillis;
    private long maxIdleDuration;

    @NotNull
    private final WalkUpListActivityNavigator navigator;

    @NotNull
    private final SingleLiveEventMediator<WalkUpListActivityState> state;
    public static final int $stable = 8;
    private static final long MAX_IDLE_DURATION_IN_MILLIS = x.N(15);

    @Inject
    public WalkUpListActivityViewModel(@NotNull WalkUpListActivityNavigator walkUpListActivityNavigator, @NotNull DateTimeResourceWrapper dateTimeResourceWrapper) {
        Intrinsics.checkNotNullParameter(walkUpListActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dateTimeResourceWrapper, "dateTimeResourceWrapper");
        this.navigator = walkUpListActivityNavigator;
        this.dateTimeResourceWrapper = dateTimeResourceWrapper;
        this.lastUserInteractionMillis = dateTimeResourceWrapper.getSystemCurrentTimeMillis();
        this.state = new SingleLiveEventMediator<>();
        this.maxIdleDuration = MAX_IDLE_DURATION_IN_MILLIS;
    }

    private final void onUserIdleMaxReached(Function0<Unit> block) {
        long j = this.lastUserInteractionMillis;
        long systemCurrentTimeMillis = this.dateTimeResourceWrapper.getSystemCurrentTimeMillis();
        if (systemCurrentTimeMillis - j >= this.maxIdleDuration) {
            block.invoke();
        } else {
            this.lastUserInteractionMillis = systemCurrentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserInteraction$lambda$0(WalkUpListActivityViewModel walkUpListActivityViewModel) {
        walkUpListActivityViewModel.state.setValue(WalkUpListActivityState.IdleMaxReached.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getLastUserInteractionMillis$dinecheckin_release, reason: from getter */
    public final long getLastUserInteractionMillis() {
        return this.lastUserInteractionMillis;
    }

    @NotNull
    public final m0<WalkUpListActivityState> getStateLiveData() {
        return this.state;
    }

    public final void navigateBackToWalkUpList() {
        this.navigator.navigateToWalkUpListScreen();
    }

    public final void onActivityResult(int requestCode, int resultCode) {
        if (requestCode == 3000 && resultCode == -1) {
            this.navigator.finishFlow();
        }
    }

    public final void onUserInteraction() {
        onUserIdleMaxReached(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.e
            public final Object invoke() {
                return WalkUpListActivityViewModel.onUserInteraction$lambda$0(this.a);
            }
        });
    }

    public final void setIdleTimeLimit(int idleTimeLimit) {
        this.maxIdleDuration = x.N(idleTimeLimit);
    }

    public final void setLastUserInteractionMillis$dinecheckin_release(long j) {
        this.lastUserInteractionMillis = j;
    }
}
