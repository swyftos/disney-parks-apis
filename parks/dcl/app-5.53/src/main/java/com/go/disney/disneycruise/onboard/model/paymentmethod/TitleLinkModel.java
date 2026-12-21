package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleLinkModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/TitleLinkModel;", "", "button", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "title", "", "titleAccessibility", "<init>", "(Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;Ljava/lang/String;Ljava/lang/String;)V", "getButton", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TitleLinkModel {
    private final AssemblyButtonModel button;
    private final String title;
    private final String titleAccessibility;

    public TitleLinkModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TitleLinkModel copy$default(TitleLinkModel titleLinkModel, AssemblyButtonModel assemblyButtonModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            assemblyButtonModel = titleLinkModel.button;
        }
        if ((i & 2) != 0) {
            str = titleLinkModel.title;
        }
        if ((i & 4) != 0) {
            str2 = titleLinkModel.titleAccessibility;
        }
        return titleLinkModel.copy(assemblyButtonModel, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssemblyButtonModel getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public final TitleLinkModel copy(AssemblyButtonModel button, String title, String titleAccessibility) {
        return new TitleLinkModel(button, title, titleAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleLinkModel)) {
            return false;
        }
        TitleLinkModel titleLinkModel = (TitleLinkModel) other;
        return Intrinsics.areEqual(this.button, titleLinkModel.button) && Intrinsics.areEqual(this.title, titleLinkModel.title) && Intrinsics.areEqual(this.titleAccessibility, titleLinkModel.titleAccessibility);
    }

    public int hashCode() {
        AssemblyButtonModel assemblyButtonModel = this.button;
        int iHashCode = (assemblyButtonModel == null ? 0 : assemblyButtonModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleAccessibility;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TitleLinkModel(button=" + this.button + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
    }

    public TitleLinkModel(AssemblyButtonModel assemblyButtonModel, String str, String str2) {
        this.button = assemblyButtonModel;
        this.title = str;
        this.titleAccessibility = str2;
    }

    public /* synthetic */ TitleLinkModel(AssemblyButtonModel assemblyButtonModel, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : assemblyButtonModel, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final AssemblyButtonModel getButton() {
        return this.button;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }
}
