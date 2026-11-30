package com.disney.ore_self_encode_plugin.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfEncodeEvents.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/ore_self_encode_plugin/domain/RetrieveTrackInfoEvent;", "", "action", "Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;", Guest.DATA, "Lcom/disney/ore_self_encode_plugin/domain/RetrieveTrackData;", "<init>", "(Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;Lcom/disney/ore_self_encode_plugin/domain/RetrieveTrackData;)V", "getAction", "()Lcom/disney/ore_self_encode_plugin/domain/SelfEncodeActions;", "getData", "()Lcom/disney/ore_self_encode_plugin/domain/RetrieveTrackData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ore_self_encode_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RetrieveTrackInfoEvent {
    private final SelfEncodeActions action;
    private final RetrieveTrackData data;

    public static /* synthetic */ RetrieveTrackInfoEvent copy$default(RetrieveTrackInfoEvent retrieveTrackInfoEvent, SelfEncodeActions selfEncodeActions, RetrieveTrackData retrieveTrackData, int i, Object obj) {
        if ((i & 1) != 0) {
            selfEncodeActions = retrieveTrackInfoEvent.action;
        }
        if ((i & 2) != 0) {
            retrieveTrackData = retrieveTrackInfoEvent.data;
        }
        return retrieveTrackInfoEvent.copy(selfEncodeActions, retrieveTrackData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SelfEncodeActions getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RetrieveTrackData getData() {
        return this.data;
    }

    public final RetrieveTrackInfoEvent copy(SelfEncodeActions action, RetrieveTrackData data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        return new RetrieveTrackInfoEvent(action, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetrieveTrackInfoEvent)) {
            return false;
        }
        RetrieveTrackInfoEvent retrieveTrackInfoEvent = (RetrieveTrackInfoEvent) other;
        return this.action == retrieveTrackInfoEvent.action && Intrinsics.areEqual(this.data, retrieveTrackInfoEvent.data);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "RetrieveTrackInfoEvent(action=" + this.action + ", data=" + this.data + ")";
    }

    public RetrieveTrackInfoEvent(SelfEncodeActions selfEncodeActions, RetrieveTrackData retrieveTrackData) {
        Intrinsics.checkNotNullParameter(selfEncodeActions, "action");
        Intrinsics.checkNotNullParameter(retrieveTrackData, Guest.DATA);
        this.action = selfEncodeActions;
        this.data = retrieveTrackData;
    }

    public /* synthetic */ RetrieveTrackInfoEvent(SelfEncodeActions selfEncodeActions, RetrieveTrackData retrieveTrackData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SelfEncodeActions.RetrieveTrackInfo : selfEncodeActions, retrieveTrackData);
    }

    public final SelfEncodeActions getAction() {
        return this.action;
    }

    public final RetrieveTrackData getData() {
        return this.data;
    }
}
