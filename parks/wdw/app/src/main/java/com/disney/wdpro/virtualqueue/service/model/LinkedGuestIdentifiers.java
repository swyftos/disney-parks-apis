package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.virtualqueue.core.fragments.FragmentConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestIdentifiers;", "Ljava/io/Serializable;", FragmentConstants.SWID_COPY, "", "vqLinkId", "ticketVisualId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", "getVqLinkId", "setVqLinkId", "getTicketVisualId", "setTicketVisualId", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkedGuestIdentifiers implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private String swid;

    @NotNull
    private String ticketVisualId;

    @NotNull
    private String vqLinkId;

    public LinkedGuestIdentifiers() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final String getSwid() {
        String str = this.swid;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getTicketVisualId() {
        String str = this.ticketVisualId;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getVqLinkId() {
        String str = this.vqLinkId;
        return str == null ? "" : str;
    }

    public final void setSwid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    public final void setTicketVisualId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketVisualId = str;
    }

    public final void setVqLinkId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqLinkId = str;
    }

    public LinkedGuestIdentifiers(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, FragmentConstants.SWID_COPY);
        Intrinsics.checkNotNullParameter(str2, "vqLinkId");
        Intrinsics.checkNotNullParameter(str3, "ticketVisualId");
        this.swid = str;
        this.vqLinkId = str2;
        this.ticketVisualId = str3;
    }

    public /* synthetic */ LinkedGuestIdentifiers(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
