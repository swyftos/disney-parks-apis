package com.disney.wdpro.dinecheckin.monitoring.partymix;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorderImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xq.b;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "recorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "showQuestionnaire", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire;", "submitForm", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInQuestionnaireEventRecorderImpl implements DineCheckInQuestionnaireEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    @NotNull
    private final DineCheckInEventRecorderResourceWrapper resourceWrapper;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public DineCheckInQuestionnaireEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = dineCheckInEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: tn.a
            public final Object invoke() {
                return DineCheckInQuestionnaireEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(DineCheckInQuestionnaireEventRecorderImpl dineCheckInQuestionnaireEventRecorderImpl) {
        return a.a(dineCheckInQuestionnaireEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder
    public void showQuestionnaire(@NotNull DineCheckInQuestionnaireEventRecorder.ShowQuestionnaire params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof DineCheckInQuestionnaireEventRecorder.ShowQuestionnaire.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = ar.a.Questionnaire.getSection();
        String eventName = params.getEventName();
        DineCheckInQuestionnaireEventRecorder.ShowQuestionnaire.Begin begin = (DineCheckInQuestionnaireEventRecorder.ShowQuestionnaire.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.getQuestionnaireSubmitBeginDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = yq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        map.put(yq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
        String key2 = yq.a.QuestionnaireType.getKey();
        String questionnaireType = begin.getQuestionnaireType();
        map.put(key2, questionnaireType != null ? questionnaireType : "");
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder
    public void submitForm(@NotNull DineCheckInQuestionnaireEventRecorder.SubmitForm params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInQuestionnaireEventRecorder.SubmitForm.Begin) {
            String swid = getSwid();
            String section = ar.a.Questionnaire.getSection();
            String eventName = params.getEventName();
            DineCheckInQuestionnaireEventRecorder.SubmitForm.Begin begin = (DineCheckInQuestionnaireEventRecorder.SubmitForm.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.getQuestionnaireSubmitBeginDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = yq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            map.put(yq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            String key2 = yq.a.QuestionnaireType.getKey();
            String questionnaireType = begin.getQuestionnaireType();
            map.put(key2, questionnaireType != null ? questionnaireType : "");
            map.put(yq.a.AcceptedNotificationsByPhone.getKey(), String.valueOf(begin.getAcceptedNotificationsByPhone()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInQuestionnaireEventRecorder.SubmitForm.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.Questionnaire.getSection();
            String eventName2 = params.getEventName();
            DineCheckInQuestionnaireEventRecorder.SubmitForm.Success success = (DineCheckInQuestionnaireEventRecorder.SubmitForm.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), this.resourceWrapper.questionnaireSubmitSuccessDescription(success.getReservationId()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = yq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            map2.put(yq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            String key4 = yq.a.QuestionnaireType.getKey();
            String questionnaireType2 = success.getQuestionnaireType();
            if (questionnaireType2 == null) {
                questionnaireType2 = "";
            }
            map2.put(key4, questionnaireType2);
            String key5 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber = success.getConfirmationNumber();
            if (confirmationNumber == null) {
                confirmationNumber = "";
            }
            map2.put(key5, confirmationNumber);
            String key6 = yq.a.Status.getKey();
            String status = success.getStatus();
            map2.put(key6, status != null ? status : "");
            map2.put(yq.a.AcceptedNotificationsByPhone.getKey(), String.valueOf(success.getAcceptedNotificationsByPhone()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInQuestionnaireEventRecorder.SubmitForm.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.Questionnaire.getSection();
            String eventName3 = params.getEventName();
            DineCheckInQuestionnaireEventRecorder.SubmitForm.Failure failure = (DineCheckInQuestionnaireEventRecorder.SubmitForm.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), this.resourceWrapper.questionnaireSubmitFailureDescription(failure.getTypeId()), failure.getErrorDescription(), (String) null, 258, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key7 = yq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key7, facilityId3);
            map3.put(yq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
            String key8 = yq.a.QuestionnaireType.getKey();
            String questionnaireType3 = failure.getQuestionnaireType();
            map3.put(key8, questionnaireType3 != null ? questionnaireType3 : "");
            map3.put(yq.a.AcceptedNotificationsByPhone.getKey(), String.valueOf(failure.getAcceptedNotificationsByPhone()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
