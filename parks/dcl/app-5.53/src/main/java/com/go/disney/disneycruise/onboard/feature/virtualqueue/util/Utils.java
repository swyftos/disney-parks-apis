package com.go.disney.disneycruise.onboard.feature.virtualqueue.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.alertmodel.Buttons;
import com.go.disney.disneycruise.common.model.alertmodel.ContentModel;
import com.go.disney.disneycruise.common.model.alertmodel.CtaNoButton;
import com.go.disney.disneycruise.common.model.alertmodel.CtaYesButton;
import com.go.disney.disneycruise.common.model.alertmodel.LeaveQueueAlertMessage;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/util/Utils;", "", "<init>", "()V", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class Utils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/util/Utils$Companion;", "", "<init>", "()V", "getAlertMessageModel", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "leaveQueueAlertMessage", "Lcom/go/disney/disneycruise/common/model/alertmodel/LeaveQueueAlertMessage;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AlertMessageModel getAlertMessageModel(LeaveQueueAlertMessage leaveQueueAlertMessage) {
            Buttons buttons;
            CtaNoButton ctaNoButton;
            Buttons buttons2;
            CtaYesButton ctaYesButton;
            ContentModel content;
            ContentModel content2;
            AlertMessageModel alertMessageModel = new AlertMessageModel(null, null, null, 7, null);
            com.go.disney.disneycruise.common.model.ContentModel contentModel = new com.go.disney.disneycruise.common.model.ContentModel(null, null, null, null, 15, null);
            String label = null;
            contentModel.setTitle((leaveQueueAlertMessage == null || (content2 = leaveQueueAlertMessage.getContent()) == null) ? null : content2.getTitle());
            contentModel.setSubtitle((leaveQueueAlertMessage == null || (content = leaveQueueAlertMessage.getContent()) == null) ? null : content.getSubtitle());
            alertMessageModel.setContent(contentModel);
            HashMap map = new HashMap();
            AssemblyButtonModel assemblyButtonModel = new AssemblyButtonModel(null, null, null, null, null, null, 63, null);
            assemblyButtonModel.setLabel((leaveQueueAlertMessage == null || (buttons2 = leaveQueueAlertMessage.getButtons()) == null || (ctaYesButton = buttons2.getCtaYesButton()) == null) ? null : ctaYesButton.getLabel());
            map.put("ctaConfirmButton", assemblyButtonModel);
            AssemblyButtonModel assemblyButtonModel2 = new AssemblyButtonModel(null, null, null, null, null, null, 63, null);
            if (leaveQueueAlertMessage != null && (buttons = leaveQueueAlertMessage.getButtons()) != null && (ctaNoButton = buttons.getCtaNoButton()) != null) {
                label = ctaNoButton.getLabel();
            }
            assemblyButtonModel2.setLabel(label);
            map.put("ctaCancelButton", assemblyButtonModel2);
            alertMessageModel.setButtons(map);
            return alertMessageModel;
        }
    }
}
