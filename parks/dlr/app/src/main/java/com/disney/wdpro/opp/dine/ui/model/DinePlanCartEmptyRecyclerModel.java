package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", OppStringUtils.EMPTY_STRING, "title", "message", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getMessage", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanCartEmptyRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;

    @NotNull
    private final String cta;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinePlanCartEmptyRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        super(false, 1, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "cta");
        this.title = str;
        this.message = str2;
        this.cta = str3;
    }

    public static /* synthetic */ DinePlanCartEmptyRecyclerModel copy$default(DinePlanCartEmptyRecyclerModel dinePlanCartEmptyRecyclerModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dinePlanCartEmptyRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = dinePlanCartEmptyRecyclerModel.message;
        }
        if ((i & 4) != 0) {
            str3 = dinePlanCartEmptyRecyclerModel.cta;
        }
        return dinePlanCartEmptyRecyclerModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final DinePlanCartEmptyRecyclerModel copy(@NotNull String title, @NotNull String message, @NotNull String cta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new DinePlanCartEmptyRecyclerModel(title, message, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanCartEmptyRecyclerModel)) {
            return false;
        }
        DinePlanCartEmptyRecyclerModel dinePlanCartEmptyRecyclerModel = (DinePlanCartEmptyRecyclerModel) other;
        return Intrinsics.areEqual(this.title, dinePlanCartEmptyRecyclerModel.title) && Intrinsics.areEqual(this.message, dinePlanCartEmptyRecyclerModel.message) && Intrinsics.areEqual(this.cta, dinePlanCartEmptyRecyclerModel.cta);
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.EMPTY_CART_VIEW_TYPE;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.cta.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanCartEmptyRecyclerModel(title=" + this.title + ", message=" + this.message + ", cta=" + this.cta + ")";
    }
}
