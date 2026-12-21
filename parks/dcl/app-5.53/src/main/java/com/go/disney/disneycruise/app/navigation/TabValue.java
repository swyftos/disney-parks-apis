package com.go.disney.disneycruise.app.navigation;

import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TabValue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/TabValue;", "", "tabId", "", "<init>", "(Ljava/lang/String;II)V", "getTabId", "()I", "DASHBOARD", "EXPLORE", "ADD_PLANS", "MY_PLANS", "MORE", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public enum TabValue {
    DASHBOARD(R$id.home_menu),
    EXPLORE(R$id.explore_menu),
    ADD_PLANS(R$id.add_plans_menu),
    MY_PLANS(R$id.my_plans_menu),
    MORE(R$id.more_menu);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int tabId;

    TabValue(int i) {
        this.tabId = i;
    }

    public final int getTabId() {
        return this.tabId;
    }
}
