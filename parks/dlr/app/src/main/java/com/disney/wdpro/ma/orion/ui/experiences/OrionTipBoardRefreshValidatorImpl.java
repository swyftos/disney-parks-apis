package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.time.Duration;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\u000e\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0015R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidatorImpl;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "timeProvider", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardLocalTimeProvider;", "parkPreselectionChannel", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardLocalTimeProvider;Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;)V", "timeElapsedSinceLastRefresh", "Ljava/time/LocalTime;", "forceRefreshDueToNavigation", "", "resetTimeElapsedSinceRefresh", "", "prepareForceRefresh", "getAndResetForceRefreshDueToNavigation", "shouldRefresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardRefreshValidatorImpl implements OrionTipBoardRefreshValidator {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> dynamicData;
    private boolean forceRefreshDueToNavigation;

    @NotNull
    private final OrionParkPreselectionChannel parkPreselectionChannel;

    @Nullable
    private LocalTime timeElapsedSinceLastRefresh;

    @NotNull
    private final OrionTipBoardLocalTimeProvider timeProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidatorImpl$shouldRefresh$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidatorImpl", f = "OrionTipBoardRefreshValidator.kt", i = {}, l = {49}, m = "shouldRefresh", n = {}, s = {}, v = 1)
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
            return OrionTipBoardRefreshValidatorImpl.this.shouldRefresh(this);
        }
    }

    @Inject
    public OrionTipBoardRefreshValidatorImpl(@NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData, @NotNull OrionTipBoardLocalTimeProvider orionTipBoardLocalTimeProvider, @NotNull OrionParkPreselectionChannel orionParkPreselectionChannel) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(orionTipBoardLocalTimeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(orionParkPreselectionChannel, "parkPreselectionChannel");
        this.dynamicData = magicAccessDynamicData;
        this.timeProvider = orionTipBoardLocalTimeProvider;
        this.parkPreselectionChannel = orionParkPreselectionChannel;
    }

    private final boolean getAndResetForceRefreshDueToNavigation() {
        boolean z = this.forceRefreshDueToNavigation;
        if (z) {
            this.forceRefreshDueToNavigation = false;
        }
        return z;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator
    public void prepareForceRefresh() {
        this.forceRefreshDueToNavigation = true;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator
    public void resetTimeElapsedSinceRefresh() {
        this.timeElapsedSinceLastRefresh = this.timeProvider.getCurrentTime();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator
    @Nullable
    public Object shouldRefresh(@NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Long tipBoardRefreshIntervalInSeconds;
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
        Object objPeek = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPeek);
            if (this.timeElapsedSinceLastRefresh == null) {
                return Boxing.boxBoolean(false);
            }
            OrionParkPreselectionChannel orionParkPreselectionChannel = this.parkPreselectionChannel;
            anonymousClass1.label = 1;
            objPeek = orionParkPreselectionChannel.peek(anonymousClass1);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeek);
        }
        boolean z = objPeek != null;
        long seconds = Duration.between(this.timeElapsedSinceLastRefresh, this.timeProvider.getCurrentTime()).getSeconds();
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.dynamicData.getDocument();
        long jLongValue = (orionRawCmsConfiguration == null || (tipBoardRefreshIntervalInSeconds = orionRawCmsConfiguration.getTipBoardRefreshIntervalInSeconds()) == null) ? -1L : tipBoardRefreshIntervalInSeconds.longValue();
        return Boxing.boxBoolean(getAndResetForceRefreshDueToNavigation() || (seconds > jLongValue && jLongValue != -1) || z);
    }
}
