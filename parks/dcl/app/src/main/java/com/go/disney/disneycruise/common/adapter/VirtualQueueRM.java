package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.VirtualQueueCardViewState;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B3\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b&\u0010\u0016R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R,\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/VirtualQueueRM;", "T", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "virtualQueueCardViewState", "data", "", "learnMorePath", "viewTicketPath", "<init>", "(Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "", "playIntroAnimation", "()Z", "", "updateData", "()V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "getVirtualQueueCardViewState", "()Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "setVirtualQueueCardViewState", "(Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;)V", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "Ljava/lang/String;", "getLearnMorePath", "getViewTicketPath", "Lkotlin/Function0;", "updateUi", "Lkotlin/jvm/functions/Function0;", "getUpdateUi", "()Lkotlin/jvm/functions/Function0;", "setUpdateUi", "(Lkotlin/jvm/functions/Function0;)V", "getPlayIntroAnimation", "setPlayIntroAnimation", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VirtualQueueRM<T> implements RecyclerViewType, Serializable {
    private final T data;
    private final String learnMorePath;
    private Function0<Boolean> playIntroAnimation;
    private Function0<Unit> updateUi;
    private final String viewTicketPath;
    private VirtualQueueCardViewState virtualQueueCardViewState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueRM)) {
            return false;
        }
        VirtualQueueRM virtualQueueRM = (VirtualQueueRM) other;
        return Intrinsics.areEqual(this.virtualQueueCardViewState, virtualQueueRM.virtualQueueCardViewState) && Intrinsics.areEqual(this.data, virtualQueueRM.data) && Intrinsics.areEqual(this.learnMorePath, virtualQueueRM.learnMorePath) && Intrinsics.areEqual(this.viewTicketPath, virtualQueueRM.viewTicketPath);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
    }

    public int hashCode() {
        VirtualQueueCardViewState virtualQueueCardViewState = this.virtualQueueCardViewState;
        int iHashCode = (virtualQueueCardViewState == null ? 0 : virtualQueueCardViewState.hashCode()) * 31;
        T t = this.data;
        int iHashCode2 = (iHashCode + (t == null ? 0 : t.hashCode())) * 31;
        String str = this.learnMorePath;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.viewTicketPath;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VirtualQueueRM(virtualQueueCardViewState=" + this.virtualQueueCardViewState + ", data=" + this.data + ", learnMorePath=" + this.learnMorePath + ", viewTicketPath=" + this.viewTicketPath + ')';
    }

    public VirtualQueueRM(VirtualQueueCardViewState virtualQueueCardViewState, T t, String str, String str2) {
        this.virtualQueueCardViewState = virtualQueueCardViewState;
        this.data = t;
        this.learnMorePath = str;
        this.viewTicketPath = str2;
    }

    public final VirtualQueueCardViewState getVirtualQueueCardViewState() {
        return this.virtualQueueCardViewState;
    }

    public final void setVirtualQueueCardViewState(VirtualQueueCardViewState virtualQueueCardViewState) {
        this.virtualQueueCardViewState = virtualQueueCardViewState;
    }

    public final T getData() {
        return this.data;
    }

    public final String getLearnMorePath() {
        return this.learnMorePath;
    }

    public final String getViewTicketPath() {
        return this.viewTicketPath;
    }

    public final void setUpdateUi(Function0<Unit> function0) {
        this.updateUi = function0;
    }

    public final void setPlayIntroAnimation(Function0<Boolean> function0) {
        this.playIntroAnimation = function0;
    }

    public final boolean playIntroAnimation() {
        Boolean boolInvoke;
        Function0<Boolean> function0 = this.playIntroAnimation;
        if (function0 == null || (boolInvoke = function0.invoke()) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }

    public final void updateData() {
        Function0<Unit> function0 = this.updateUi;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
