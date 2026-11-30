package com.disney.wdpro.park.morescreen.linking;

import androidx.lifecycle.m0;
import com.disney.wdpro.facility.model.LinkToAccountHeader;
import com.disney.wdpro.support.dashboard.CTA;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\n¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/morescreen/linking/g;", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "item", "", "h", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Landroidx/lifecycle/m0;", "", "getItems", "()Landroidx/lifecycle/m0;", "items", "Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "j", "()Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "setLinkToAccountHeader", "(Lcom/disney/wdpro/facility/model/LinkToAccountHeader;)V", "linkToAccountHeader", "m", "navigate", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g {
    @NotNull
    m0<List<CTA>> getItems();

    void h(@NotNull CTA item);

    @Nullable
    LinkToAccountHeader j();

    @NotNull
    m0<CTA> m();
}
