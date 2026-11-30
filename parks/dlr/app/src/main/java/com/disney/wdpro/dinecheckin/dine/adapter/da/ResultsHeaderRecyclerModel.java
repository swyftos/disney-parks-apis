package com.disney.wdpro.dinecheckin.dine.adapter.da;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/ResultsHeaderRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "titleHeader", "", "focusOnAccessibility", "<init>", "(Ljava/lang/String;Z)V", "", "getViewType", "()I", "Ljava/lang/String;", "getTitleHeader", "()Ljava/lang/String;", "setTitleHeader", "(Ljava/lang/String;)V", "Z", "getFocusOnAccessibility", "()Z", "setFocusOnAccessibility", "(Z)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResultsHeaderRecyclerModel implements g {
    public static final int $stable = 8;
    private boolean focusOnAccessibility;

    @NotNull
    private String titleHeader;

    public ResultsHeaderRecyclerModel(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "titleHeader");
        this.titleHeader = str;
        this.focusOnAccessibility = z;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @NotNull
    public final String getTitleHeader() {
        return this.titleHeader;
    }

    public int getViewType() {
        return 2005;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public final void setTitleHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleHeader = str;
    }

    public /* synthetic */ ResultsHeaderRecyclerModel(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
