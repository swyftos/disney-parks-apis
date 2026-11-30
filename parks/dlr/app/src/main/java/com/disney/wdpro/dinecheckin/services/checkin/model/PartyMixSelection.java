package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;", "Ljava/io/Serializable;", CheckInServiceConstantsKt.PROPERTY_ADULT, "", CheckInServiceConstantsKt.PROPERTY_CHILD, CheckInServiceConstantsKt.PROPERTY_INFANT, "<init>", "(III)V", "getAdult", "()I", "getChild", "getInfant", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PartyMixSelection implements Serializable {
    public static final int $stable = 0;
    private final int adult;
    private final int child;
    private final int infant;

    public PartyMixSelection(int i, int i2, int i3) {
        this.adult = i;
        this.child = i2;
        this.infant = i3;
    }

    public final int getAdult() {
        return this.adult;
    }

    public final int getChild() {
        return this.child;
    }

    public final int getInfant() {
        return this.infant;
    }
}
