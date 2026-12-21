package com.go.disney.disneycruise.common.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinScreenModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/model/PinScreenModel;", "", "labels", "Lcom/go/disney/disneycruise/common/model/PinLabelsModel;", "buttons", "", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "helpAlertMessage", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/PinLabelsModel;Ljava/util/Map;Lcom/go/disney/disneycruise/common/model/AlertMessageModel;)V", "getLabels", "()Lcom/go/disney/disneycruise/common/model/PinLabelsModel;", "getButtons", "()Ljava/util/Map;", "getHelpAlertMessage", "()Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PinScreenModel {
    public static final int $stable = 8;
    private final Map<String, AssemblyButtonModel> buttons;
    private final AlertMessageModel helpAlertMessage;
    private final PinLabelsModel labels;

    public PinScreenModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinScreenModel copy$default(PinScreenModel pinScreenModel, PinLabelsModel pinLabelsModel, Map map, AlertMessageModel alertMessageModel, int i, Object obj) {
        if ((i & 1) != 0) {
            pinLabelsModel = pinScreenModel.labels;
        }
        if ((i & 2) != 0) {
            map = pinScreenModel.buttons;
        }
        if ((i & 4) != 0) {
            alertMessageModel = pinScreenModel.helpAlertMessage;
        }
        return pinScreenModel.copy(pinLabelsModel, map, alertMessageModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PinLabelsModel getLabels() {
        return this.labels;
    }

    public final Map<String, AssemblyButtonModel> component2() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AlertMessageModel getHelpAlertMessage() {
        return this.helpAlertMessage;
    }

    public final PinScreenModel copy(PinLabelsModel labels, Map<String, AssemblyButtonModel> buttons, AlertMessageModel helpAlertMessage) {
        return new PinScreenModel(labels, buttons, helpAlertMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinScreenModel)) {
            return false;
        }
        PinScreenModel pinScreenModel = (PinScreenModel) other;
        return Intrinsics.areEqual(this.labels, pinScreenModel.labels) && Intrinsics.areEqual(this.buttons, pinScreenModel.buttons) && Intrinsics.areEqual(this.helpAlertMessage, pinScreenModel.helpAlertMessage);
    }

    public int hashCode() {
        PinLabelsModel pinLabelsModel = this.labels;
        int iHashCode = (pinLabelsModel == null ? 0 : pinLabelsModel.hashCode()) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        AlertMessageModel alertMessageModel = this.helpAlertMessage;
        return iHashCode2 + (alertMessageModel != null ? alertMessageModel.hashCode() : 0);
    }

    public String toString() {
        return "PinScreenModel(labels=" + this.labels + ", buttons=" + this.buttons + ", helpAlertMessage=" + this.helpAlertMessage + ')';
    }

    public PinScreenModel(PinLabelsModel pinLabelsModel, Map<String, AssemblyButtonModel> map, AlertMessageModel alertMessageModel) {
        this.labels = pinLabelsModel;
        this.buttons = map;
        this.helpAlertMessage = alertMessageModel;
    }

    public /* synthetic */ PinScreenModel(PinLabelsModel pinLabelsModel, Map map, AlertMessageModel alertMessageModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pinLabelsModel, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : alertMessageModel);
    }

    public final PinLabelsModel getLabels() {
        return this.labels;
    }

    public final Map<String, AssemblyButtonModel> getButtons() {
        return this.buttons;
    }

    public final AlertMessageModel getHelpAlertMessage() {
        return this.helpAlertMessage;
    }
}
