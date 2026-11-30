package com.disney.wdpro.park.checklist.adapters;

import com.disney.wdpro.support.dashboard.CTA;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import q30.Group;
import q30.Item;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/checklist/adapters/g;", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "itemId", "", "d", "(Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;)V", "Lq30/d;", "item", "", com.disney.wdpro.park.analytics.a.STATUS, "b", "(Lq30/d;Z)V", "Lq30/c;", "group", "isExpanded", "c", "(Lq30/c;Z)V", "a", "(Lq30/d;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g {
    void a(@NotNull Item item);

    void b(@NotNull Item item, boolean status);

    void c(@NotNull Group group, boolean isExpanded);

    void d(@NotNull CTA cta, @NotNull String itemId);
}
