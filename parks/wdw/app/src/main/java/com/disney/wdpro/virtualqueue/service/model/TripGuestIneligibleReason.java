package com.disney.wdpro.virtualqueue.service.model;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleReason;", "Ljava/io/Serializable;", "ineligibleReason", "", "isSoftConflict", "", TtmlNode.TAG_METADATA, "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleMetadata;", "<init>", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleMetadata;)V", "getIneligibleReason", "()Ljava/lang/String;", "()Z", "getMetadata", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleMetadata;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestIneligibleReason implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String ineligibleReason;
    private final boolean isSoftConflict;

    @Nullable
    private final TripGuestIneligibleMetadata metadata;

    public TripGuestIneligibleReason() {
        this(null, false, null, 7, null);
    }

    @NotNull
    public final String getIneligibleReason() {
        String str = this.ineligibleReason;
        return str == null ? "" : str;
    }

    @Nullable
    public final TripGuestIneligibleMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: isSoftConflict, reason: from getter */
    public final boolean getIsSoftConflict() {
        return this.isSoftConflict;
    }

    public TripGuestIneligibleReason(@NotNull String str, boolean z, @Nullable TripGuestIneligibleMetadata tripGuestIneligibleMetadata) {
        Intrinsics.checkNotNullParameter(str, "ineligibleReason");
        this.ineligibleReason = str;
        this.isSoftConflict = z;
        this.metadata = tripGuestIneligibleMetadata;
    }

    public /* synthetic */ TripGuestIneligibleReason(String str, boolean z, TripGuestIneligibleMetadata tripGuestIneligibleMetadata, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : tripGuestIneligibleMetadata);
    }
}
