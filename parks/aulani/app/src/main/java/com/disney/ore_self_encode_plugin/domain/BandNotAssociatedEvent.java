package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedEvent;", "", "action", "Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;", Guest.DATA, "Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedData;", "<init>", "(Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedData;)V", "getAction", "()Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;", "getData", "()Lcom/disney/ore_self_encode_plugin/domain/BandNotAssociatedData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class BandNotAssociatedEvent {
    private final SelfEncodeActions action;
    private final BandNotAssociatedData data;

    public static /* synthetic */ BandNotAssociatedEvent copy$default(BandNotAssociatedEvent bandNotAssociatedEvent, SelfEncodeActions selfEncodeActions, BandNotAssociatedData bandNotAssociatedData, int i, Object obj) {
        if ((i & 1) != 0) {
            selfEncodeActions = bandNotAssociatedEvent.action;
        }
        if ((i & 2) != 0) {
            bandNotAssociatedData = bandNotAssociatedEvent.data;
        }
        return bandNotAssociatedEvent.copy(selfEncodeActions, bandNotAssociatedData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SelfEncodeActions getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BandNotAssociatedData getData() {
        return this.data;
    }

    public final BandNotAssociatedEvent copy(SelfEncodeActions action, BandNotAssociatedData data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        return new BandNotAssociatedEvent(action, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BandNotAssociatedEvent)) {
            return false;
        }
        BandNotAssociatedEvent bandNotAssociatedEvent = (BandNotAssociatedEvent) other;
        return this.action == bandNotAssociatedEvent.action && Intrinsics.areEqual(this.data, bandNotAssociatedEvent.data);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "BandNotAssociatedEvent(action=" + this.action + ", data=" + this.data + ")";
    }

    public BandNotAssociatedEvent(SelfEncodeActions selfEncodeActions, BandNotAssociatedData bandNotAssociatedData) {
        Intrinsics.checkNotNullParameter(selfEncodeActions, "action");
        Intrinsics.checkNotNullParameter(bandNotAssociatedData, Guest.DATA);
        this.action = selfEncodeActions;
        this.data = bandNotAssociatedData;
    }

    public /* synthetic */ BandNotAssociatedEvent(SelfEncodeActions selfEncodeActions, BandNotAssociatedData bandNotAssociatedData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SelfEncodeActions.BandNotAssociated : selfEncodeActions, bandNotAssociatedData);
    }

    public final SelfEncodeActions getAction() {
        return this.action;
    }

    public final BandNotAssociatedData getData() {
        return this.data;
    }
}
