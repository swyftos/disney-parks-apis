package com.go.disney.disneycruise.athome.model.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DashboardSecondaryCard.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0017J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/secondarycard/DashboardSecondaryCard;", "Lcom/go/disney/disneycruise/athome/dashboard/jounrneytool/cards/Card;", Constants.CARD_TYPE, "", "title", "<init>", "(II)V", "isAcknowledge", "", "()Z", "setAcknowledge", "(Z)V", "getTitle", "getViewLayout", "getCardType", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DashboardSecondaryCard extends Card {
    public static final int $stable = 8;
    private int cardType;
    private boolean isAcknowledge;
    private int title;

    /* JADX WARN: Illegal instructions before constructor call */
    public DashboardSecondaryCard() {
        int i = 0;
        this(i, i, 3, null);
    }

    public /* synthetic */ DashboardSecondaryCard(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public DashboardSecondaryCard(int i, int i2) {
        this.cardType = i;
        this.title = i2;
    }

    /* JADX INFO: renamed from: isAcknowledge, reason: from getter */
    public final boolean getIsAcknowledge() {
        return this.isAcknowledge;
    }

    public final void setAcknowledge(boolean z) {
        this.isAcknowledge = z;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getTitle() {
        return this.title;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getViewLayout() {
        return R.layout.reusable_content_card;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getCardType() {
        return this.cardType;
    }
}
