package com.disney.wdpro.opp.dine.menu_list.adapters;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.adapter.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/menu_list/adapters/MenuPagerAdapter;", "Lcom/disney/wdpro/support/adapter/d;", "Landroidx/fragment/app/FragmentManager;", "manager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "", "item", "", "getItemPosition", "(Ljava/lang/Object;)I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuPagerAdapter extends d {
    public static final int $stable = 8;

    public MenuPagerAdapter(@Nullable FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public int getItemPosition(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (getCount() != 1) {
            return -2;
        }
        return super/*androidx.viewpager.widget.a*/.getItemPosition(item);
    }
}
