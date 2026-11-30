package com.disney.wdpro.digital_key_core.domain.models;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/models/Guest;", "Ljava/io/Serializable;", "guestId", "", "(Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class Guest implements Serializable {
    private final String guestId;

    /* JADX WARN: Illegal instructions before constructor call */
    public Guest() {
        String str = null;
        this(str, 1, str);
    }

    public Guest(String str) {
        this.guestId = str;
    }

    public /* synthetic */ Guest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public final String getGuestId() {
        return this.guestId;
    }
}
