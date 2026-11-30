package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import java.util.Comparator;

/* JADX INFO: loaded from: classes26.dex */
public class q<T extends PartyMemberModel> extends t<T> {
    private final int accessibilityResId;
    private final boolean countVisible;
    private int fullSubtitle;
    private boolean hasSubtitle;
    private int maxSectionValue;
    private int subTitleResId;
    private final int textResId;

    class a implements com.google.common.base.t<q> {
        final /* synthetic */ PartyMemberModel val$item;

        a(PartyMemberModel partyMemberModel) {
            this.val$item = partyMemberModel;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(q qVar) {
            return qVar.e(this.val$item);
        }
    }

    public q(Context context, t.a aVar, int i, Comparator<T> comparator, int i2, int i3, boolean z) {
        super(context, aVar, i, comparator);
        this.textResId = i2;
        this.accessibilityResId = i3;
        this.countVisible = z;
    }

    public static com.google.common.base.t<q> q(PartyMemberModel partyMemberModel) {
        return new a(partyMemberModel);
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

    public void v(int i, int i2, int i3) {
        this.hasSubtitle = true;
        this.maxSectionValue = i;
        this.subTitleResId = i2;
        this.fullSubtitle = i3;
    }
}
