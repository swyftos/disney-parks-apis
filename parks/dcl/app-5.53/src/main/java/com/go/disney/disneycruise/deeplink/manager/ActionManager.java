package com.go.disney.disneycruise.deeplink.manager;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.navigation.DclRouter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/manager/ActionManager;", "", "deepLinkActionManager", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkActionManager;", "localActionManager", "Lcom/go/disney/disneycruise/deeplink/manager/LocalActionManager;", "<init>", "(Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkActionManager;Lcom/go/disney/disneycruise/deeplink/manager/LocalActionManager;)V", "handleAction", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ActionManager {
    private final DeepLinkActionManager deepLinkActionManager;
    private final LocalActionManager localActionManager;

    /* JADX INFO: compiled from: ActionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionEvent.ActionType.values().length];
            try {
                iArr[ActionEvent.ActionType.DEEPLINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ActionManager(DeepLinkActionManager deepLinkActionManager, LocalActionManager localActionManager) {
        Intrinsics.checkNotNullParameter(deepLinkActionManager, "deepLinkActionManager");
        Intrinsics.checkNotNullParameter(localActionManager, "localActionManager");
        this.deepLinkActionManager = deepLinkActionManager;
        this.localActionManager = localActionManager;
    }

    public final Object handleAction(ActionEvent actionEvent, DclRouter dclRouter) {
        ActionEvent.ActionType actionType = actionEvent != null ? actionEvent.getActionType() : null;
        if ((actionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[actionType.ordinal()]) == 1) {
            return this.deepLinkActionManager.handleAction(actionEvent, dclRouter);
        }
        return this.localActionManager.handleAction(actionEvent);
    }
}
