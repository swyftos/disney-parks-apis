package com.go.disney.disneycruise.onboard.folio.data.model;

import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/TabInfo;", "", "tabFragment", "Landroidx/fragment/app/Fragment;", "tabTitle", "", "<init>", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "getTabFragment", "()Landroidx/fragment/app/Fragment;", "setTabFragment", "(Landroidx/fragment/app/Fragment;)V", "getTabTitle", "()Ljava/lang/String;", "setTabTitle", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class TabInfo {
    private Fragment tabFragment;
    private String tabTitle;

    public static /* synthetic */ TabInfo copy$default(TabInfo tabInfo, Fragment fragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            fragment = tabInfo.tabFragment;
        }
        if ((i & 2) != 0) {
            str = tabInfo.tabTitle;
        }
        return tabInfo.copy(fragment, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Fragment getTabFragment() {
        return this.tabFragment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTabTitle() {
        return this.tabTitle;
    }

    public final TabInfo copy(Fragment tabFragment, String tabTitle) {
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        Intrinsics.checkNotNullParameter(tabTitle, "tabTitle");
        return new TabInfo(tabFragment, tabTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabInfo)) {
            return false;
        }
        TabInfo tabInfo = (TabInfo) other;
        return Intrinsics.areEqual(this.tabFragment, tabInfo.tabFragment) && Intrinsics.areEqual(this.tabTitle, tabInfo.tabTitle);
    }

    public int hashCode() {
        return (this.tabFragment.hashCode() * 31) + this.tabTitle.hashCode();
    }

    public String toString() {
        return "TabInfo(tabFragment=" + this.tabFragment + ", tabTitle=" + this.tabTitle + ")";
    }

    public TabInfo(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "tabFragment");
        Intrinsics.checkNotNullParameter(str, "tabTitle");
        this.tabFragment = fragment;
        this.tabTitle = str;
    }

    public final Fragment getTabFragment() {
        return this.tabFragment;
    }

    public final String getTabTitle() {
        return this.tabTitle;
    }

    public final void setTabFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<set-?>");
        this.tabFragment = fragment;
    }

    public final void setTabTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabTitle = str;
    }
}
