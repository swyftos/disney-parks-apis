package com.disney.wdpro.virtualqueue.service.model;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestExternalIdentifier;", "Ljava/io/Serializable;", TtmlNode.ATTR_ID, "", "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIdType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestExternalIdentifier implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final String idType;

    /* JADX WARN: Illegal instructions before constructor call */
    public TripGuestExternalIdentifier() {
        String str = null;
        this(str, str, 3, str);
    }

    @NotNull
    public final String getId() {
        String str = this.id;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getIdType() {
        String str = this.idType;
        return str == null ? "" : str;
    }

    public TripGuestExternalIdentifier(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_ID);
        Intrinsics.checkNotNullParameter(str2, "idType");
        this.id = str;
        this.idType = str2;
    }

    public /* synthetic */ TripGuestExternalIdentifier(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
