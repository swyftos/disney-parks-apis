package com.disney.wdpro.recommender.ui.common.peptasia;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.util.o;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/peptasia/PeptasiaIconConverter;", "", "<init>", "()V", "getIcon", "", "iconInHex", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PeptasiaIconConverter {
    public static final int $stable = 0;

    @NotNull
    public static final PeptasiaIconConverter INSTANCE = new PeptasiaIconConverter();

    private PeptasiaIconConverter() {
    }

    @NotNull
    public final String getIcon(@Nullable String iconInHex) {
        try {
            String strC = o.c(iconInHex, (String) null, 1, (Object) null);
            return strC == null ? "\uf8fe" : strC;
        } catch (Exception unused) {
            return "\uf8fe";
        }
    }
}
