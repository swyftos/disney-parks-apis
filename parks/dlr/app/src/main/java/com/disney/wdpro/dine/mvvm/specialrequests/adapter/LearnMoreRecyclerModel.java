package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "contentDescription", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getContentDescription", "()Ljava/lang/String;", "setContentDescription", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LearnMoreRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private String contentDescription;

    /* JADX WARN: Illegal instructions before constructor call */
    public LearnMoreRecyclerModel() {
        String str = null;
        this(str, 1, str);
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 305;
    }

    public final void setContentDescription(@Nullable String str) {
        this.contentDescription = str;
    }

    public LearnMoreRecyclerModel(@Nullable String str) {
        this.contentDescription = str;
    }

    public /* synthetic */ LearnMoreRecyclerModel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
