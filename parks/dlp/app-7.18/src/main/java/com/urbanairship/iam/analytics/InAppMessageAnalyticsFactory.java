package com.urbanairship.iam.analytics;

import com.urbanairship.automation.engine.PreparedScheduleInfo;
import com.urbanairship.iam.InAppMessage;
import com.urbanairship.messagecenter.MessageCenter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsFactory;", "", "eventRecorder", "Lcom/urbanairship/iam/analytics/InAppEventRecorderInterface;", "displayHistoryStore", "Lcom/urbanairship/iam/analytics/MessageDisplayHistoryStore;", "displayImpressionRuleProvider", "Lcom/urbanairship/iam/analytics/InAppDisplayImpressionRuleInterface;", "(Lcom/urbanairship/iam/analytics/InAppEventRecorderInterface;Lcom/urbanairship/iam/analytics/MessageDisplayHistoryStore;Lcom/urbanairship/iam/analytics/InAppDisplayImpressionRuleInterface;)V", "makeAnalytics", "Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;", MessageCenter.MESSAGE_DATA_SCHEME, "Lcom/urbanairship/iam/InAppMessage;", "preparedScheduleInfo", "Lcom/urbanairship/automation/engine/PreparedScheduleInfo;", "(Lcom/urbanairship/iam/InAppMessage;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InAppMessageAnalyticsFactory {
    private final MessageDisplayHistoryStore displayHistoryStore;
    private final InAppDisplayImpressionRuleInterface displayImpressionRuleProvider;
    private final InAppEventRecorderInterface eventRecorder;

    /* JADX INFO: renamed from: com.urbanairship.iam.analytics.InAppMessageAnalyticsFactory$makeAnalytics$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InAppMessageAnalyticsFactory.this.makeAnalytics(null, null, this);
        }
    }

    public InAppMessageAnalyticsFactory(@NotNull InAppEventRecorderInterface eventRecorder, @NotNull MessageDisplayHistoryStore displayHistoryStore, @NotNull InAppDisplayImpressionRuleInterface displayImpressionRuleProvider) {
        Intrinsics.checkNotNullParameter(eventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(displayHistoryStore, "displayHistoryStore");
        Intrinsics.checkNotNullParameter(displayImpressionRuleProvider, "displayImpressionRuleProvider");
        this.eventRecorder = eventRecorder;
        this.displayHistoryStore = displayHistoryStore;
        this.displayImpressionRuleProvider = displayImpressionRuleProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object makeAnalytics(@NotNull InAppMessage inAppMessage, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super InAppMessageAnalyticsInterface> continuation) {
        AnonymousClass1 anonymousClass1;
        MessageDisplayHistoryStore messageDisplayHistoryStore;
        InAppDisplayImpressionRule inAppDisplayImpressionRule;
        InAppEventRecorderInterface inAppEventRecorderInterface;
        PreparedScheduleInfo preparedScheduleInfo2;
        InAppMessage inAppMessage2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            InAppDisplayImpressionRule inAppDisplayImpressionRuleImpressionRules = this.displayImpressionRuleProvider.impressionRules(inAppMessage);
            InAppEventRecorderInterface inAppEventRecorderInterface2 = this.eventRecorder;
            MessageDisplayHistoryStore messageDisplayHistoryStore2 = this.displayHistoryStore;
            String scheduleId$urbanairship_automation_release = preparedScheduleInfo.getScheduleId$urbanairship_automation_release();
            anonymousClass1.L$0 = inAppMessage;
            anonymousClass1.L$1 = preparedScheduleInfo;
            anonymousClass1.L$2 = inAppDisplayImpressionRuleImpressionRules;
            anonymousClass1.L$3 = inAppEventRecorderInterface2;
            anonymousClass1.L$4 = messageDisplayHistoryStore2;
            anonymousClass1.label = 1;
            Object obj2 = messageDisplayHistoryStore2.get(scheduleId$urbanairship_automation_release, anonymousClass1);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageDisplayHistoryStore = messageDisplayHistoryStore2;
            inAppDisplayImpressionRule = inAppDisplayImpressionRuleImpressionRules;
            obj = obj2;
            inAppEventRecorderInterface = inAppEventRecorderInterface2;
            preparedScheduleInfo2 = preparedScheduleInfo;
            inAppMessage2 = inAppMessage;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MessageDisplayHistoryStore messageDisplayHistoryStore3 = (MessageDisplayHistoryStore) anonymousClass1.L$4;
            InAppEventRecorderInterface inAppEventRecorderInterface3 = (InAppEventRecorderInterface) anonymousClass1.L$3;
            InAppDisplayImpressionRule inAppDisplayImpressionRule2 = (InAppDisplayImpressionRule) anonymousClass1.L$2;
            PreparedScheduleInfo preparedScheduleInfo3 = (PreparedScheduleInfo) anonymousClass1.L$1;
            InAppMessage inAppMessage3 = (InAppMessage) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            messageDisplayHistoryStore = messageDisplayHistoryStore3;
            inAppEventRecorderInterface = inAppEventRecorderInterface3;
            inAppMessage2 = inAppMessage3;
            inAppDisplayImpressionRule = inAppDisplayImpressionRule2;
            preparedScheduleInfo2 = preparedScheduleInfo3;
        }
        return new InAppMessageAnalytics(preparedScheduleInfo2, inAppMessage2, inAppEventRecorderInterface, messageDisplayHistoryStore, inAppDisplayImpressionRule, (MessageDisplayHistory) obj, null, null, 192, null);
    }
}
