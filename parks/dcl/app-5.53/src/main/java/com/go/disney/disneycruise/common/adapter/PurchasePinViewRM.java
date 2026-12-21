package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.PurchasePinViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchasePinViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/PurchasePinViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;", "purchasePinViewState", "", "helpUrl", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "helpActionButton", "<init>", "(Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "", "getViewType", "()I", "Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;", "getPurchasePinViewState", "()Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;", "setPurchasePinViewState", "(Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;)V", "Ljava/lang/String;", "getHelpUrl", "()Ljava/lang/String;", "setHelpUrl", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getHelpActionButton", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "setHelpActionButton", "(Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PurchasePinViewRM implements RecyclerViewType, Serializable {
    private AssemblyButtonModel helpActionButton;
    private String helpUrl;
    private PurchasePinViewState purchasePinViewState;

    public int getViewType() {
        return 151;
    }

    public PurchasePinViewRM(PurchasePinViewState purchasePinViewState, String str, AssemblyButtonModel assemblyButtonModel) {
        Intrinsics.checkNotNullParameter(purchasePinViewState, "purchasePinViewState");
        this.purchasePinViewState = purchasePinViewState;
        this.helpUrl = str;
        this.helpActionButton = assemblyButtonModel;
    }

    public /* synthetic */ PurchasePinViewRM(PurchasePinViewState purchasePinViewState, String str, AssemblyButtonModel assemblyButtonModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(purchasePinViewState, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : assemblyButtonModel);
    }

    public final PurchasePinViewState getPurchasePinViewState() {
        return this.purchasePinViewState;
    }

    public final String getHelpUrl() {
        return this.helpUrl;
    }

    public final AssemblyButtonModel getHelpActionButton() {
        return this.helpActionButton;
    }
}
