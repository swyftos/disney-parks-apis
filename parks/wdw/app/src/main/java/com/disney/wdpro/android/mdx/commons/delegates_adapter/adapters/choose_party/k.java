package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party;

import android.content.Context;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.PartyMemberModel;
import com.google.common.base.t;
import java.util.Comparator;

/* JADX INFO: loaded from: classes32.dex */
public class k<T extends PartyMemberModel> extends com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c<T> {
    private final int accessibilityResId;
    private final boolean countVisible;
    private int fullSubtitle;
    private boolean hasSubtitle;
    private int maxSectionValue;
    private int subTitleResId;
    private final int textResId;

    public k(Context context, com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a aVar, int i, Comparator<T> comparator, int i2, int i3, boolean z) {
        super(context, aVar, i, comparator);
        this.textResId = i2;
        this.accessibilityResId = i3;
        this.countVisible = z;
    }

    public static t<k> q(final PartyMemberModel partyMemberModel) {
        return new t() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.j
            public final boolean apply(Object obj) {
                return ((k) obj).e(partyMemberModel);
            }
        };
    }

    public int n() {
        return this.accessibilityResId;
    }

    public int o() {
        return this.fullSubtitle;
    }

    public int p() {
        return this.maxSectionValue;
    }

    public int r() {
        return this.textResId;
    }

    public int s() {
        return this.subTitleResId;
    }

    public boolean t() {
        return this.hasSubtitle;
    }

    public boolean u() {
        return this.countVisible;
    }
}
