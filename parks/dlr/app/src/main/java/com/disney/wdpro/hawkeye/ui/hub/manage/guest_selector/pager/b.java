package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager;

import android.content.Context;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import gu.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l4.h;
import org.jetbrains.annotations.NotNull;
import tv.HawkeyeGuestSelectorItem;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/b;", "Lcom/google/android/material/tabs/d$b;", "<init>", "()V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "position", "", "onConfigureTab", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "", "Ltv/a;", "tabDataList", "Ljava/util/List;", "getTabDataList", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements d.b {
    public static final int $stable = 8;

    @NotNull
    private List<HawkeyeGuestSelectorItem> tabDataList = CollectionsKt.emptyList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TabLayout.f fVar) {
        fVar.i.setPadding(0, 0, 0, 0);
    }

    public final void c(@NotNull List<HawkeyeGuestSelectorItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tabDataList = list;
    }

    public void onConfigureTab(@NotNull final TabLayout.f tab, int position) {
        Context context;
        Intrinsics.checkNotNullParameter(tab, "tab");
        HawkeyeGuestSelectorItem hawkeyeGuestSelectorItem = (HawkeyeGuestSelectorItem) CollectionsKt.getOrNull(this.tabDataList, position);
        if (hawkeyeGuestSelectorItem == null || (context = tab.i.getContext()) == null) {
            return;
        }
        tab.n(hawkeyeGuestSelectorItem.getName().getAccessibilityText());
        tab.r(h.f(context.getResources(), j.hawkeye_guest_indicator_selector, context.getTheme()));
        tab.i.post(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.a
            @Override // java.lang.Runnable
            public final void run() {
                b.b(tab);
            }
        });
    }
}
