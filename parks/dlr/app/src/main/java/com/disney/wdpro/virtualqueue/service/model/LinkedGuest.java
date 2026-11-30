package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u00108\u001a\u00020\u0003J\u000e\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0003R\u001c\u0010\u0002\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001c\u0010\t\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R\u001c\u0010\n\u001a\u00020\u000b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\f\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R\u001c\u0010\r\u001a\u00020\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001a\"\u0004\b+\u0010\u001cR\u001c\u0010\u000e\u001a\u00020\u000f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0010\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001c\u0010\u0011\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R\u001c\u0010\u0012\u001a\u00020\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b4\u0010\u001cR\u001c\u0010\u0013\u001a\u00020\u00038FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u001a¨\u0006;"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "Ljava/io/Serializable;", "guestId", "", "isInPark", "", "currentQueueIds", "", "firstName", "lastName", "type", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestType;", "sku", "isPreselected", "identifiers", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestIdentifiers;", "avatarImageUrl", "mepSerialNumber", "isPrimaryGuest", "suffix", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestType;Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/LinkedGuestIdentifiers;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "setGuestId", "(Ljava/lang/String;)V", "()Z", "setInPark", "(Z)V", "getCurrentQueueIds", "()Ljava/util/List;", "setCurrentQueueIds", "(Ljava/util/List;)V", "getFirstName", "setFirstName", "getLastName", "setLastName", "getType", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestType;", "setType", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestType;)V", "getSku", "setSku", "setPreselected", "getIdentifiers", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestIdentifiers;", "setIdentifiers", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuestIdentifiers;)V", "getAvatarImageUrl", "setAvatarImageUrl", "getMepSerialNumber", "setMepSerialNumber", "setPrimaryGuest", "getSuffix", "setSuffix", "isGuestPass", "guestIdLast4", "isInQueue", VirtualQueueConstants.QUEUE_ID_PARAM, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkedGuest implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private String avatarImageUrl;

    @NotNull
    private List<String> currentQueueIds;

    @NotNull
    private String firstName;

    @NotNull
    private String guestId;

    @NotNull
    private LinkedGuestIdentifiers identifiers;
    private boolean isInPark;
    private boolean isPreselected;
    private boolean isPrimaryGuest;

    @NotNull
    private String lastName;

    @NotNull
    private String mepSerialNumber;

    @NotNull
    private String sku;

    @NotNull
    private String suffix;

    @NotNull
    private LinkedGuestType type;

    public LinkedGuest() {
        this(null, false, null, null, null, null, null, false, null, null, null, false, null, 8191, null);
    }

    @NotNull
    public final String getAvatarImageUrl() {
        String str = this.avatarImageUrl;
        return str == null ? "" : str;
    }

    @NotNull
    public final List<String> getCurrentQueueIds() {
        List<String> list = this.currentQueueIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final String getFirstName() {
        String str = this.firstName;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getGuestId() {
        String str = this.guestId;
        return str == null ? "" : str;
    }

    @NotNull
    public final LinkedGuestIdentifiers getIdentifiers() {
        LinkedGuestIdentifiers linkedGuestIdentifiers = this.identifiers;
        return linkedGuestIdentifiers == null ? new LinkedGuestIdentifiers(null, null, null, 7, null) : linkedGuestIdentifiers;
    }

    @NotNull
    public final String getLastName() {
        String str = this.lastName;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getMepSerialNumber() {
        String str = this.mepSerialNumber;
        return str == null ? "0" : str;
    }

    @NotNull
    public final String getSku() {
        String str = this.sku;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getSuffix() {
        String str = this.suffix;
        return str == null ? "" : str;
    }

    @NotNull
    public final LinkedGuestType getType() {
        LinkedGuestType linkedGuestType = this.type;
        return linkedGuestType == null ? LinkedGuestType.TICKET : linkedGuestType;
    }

    @NotNull
    public final String guestIdLast4() {
        if (getGuestId().length() < 4) {
            return getGuestId();
        }
        String strSubstring = getGuestId().substring(getGuestId().length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean isGuestPass() {
        return (Intrinsics.areEqual(getMepSerialNumber(), "0") || Intrinsics.areEqual(getMepSerialNumber(), "")) ? false : true;
    }

    /* JADX INFO: renamed from: isInPark, reason: from getter */
    public final boolean getIsInPark() {
        return this.isInPark;
    }

    public final boolean isInQueue(@NotNull String queueId) {
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        Iterator<String> it = getCurrentQueueIds().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), queueId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isPreselected, reason: from getter */
    public final boolean getIsPreselected() {
        return this.isPreselected;
    }

    /* JADX INFO: renamed from: isPrimaryGuest, reason: from getter */
    public final boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    public final void setAvatarImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarImageUrl = str;
    }

    public final void setCurrentQueueIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentQueueIds = list;
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setGuestId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestId = str;
    }

    public final void setIdentifiers(@NotNull LinkedGuestIdentifiers linkedGuestIdentifiers) {
        Intrinsics.checkNotNullParameter(linkedGuestIdentifiers, "<set-?>");
        this.identifiers = linkedGuestIdentifiers;
    }

    public final void setInPark(boolean z) {
        this.isInPark = z;
    }

    public final void setLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final void setMepSerialNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mepSerialNumber = str;
    }

    public final void setPreselected(boolean z) {
        this.isPreselected = z;
    }

    public final void setPrimaryGuest(boolean z) {
        this.isPrimaryGuest = z;
    }

    public final void setSku(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sku = str;
    }

    public final void setSuffix(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.suffix = str;
    }

    public final void setType(@NotNull LinkedGuestType linkedGuestType) {
        Intrinsics.checkNotNullParameter(linkedGuestType, "<set-?>");
        this.type = linkedGuestType;
    }

    public LinkedGuest(@NotNull String str, boolean z, @NotNull List<String> list, @NotNull String str2, @NotNull String str3, @NotNull LinkedGuestType linkedGuestType, @NotNull String str4, boolean z2, @NotNull LinkedGuestIdentifiers linkedGuestIdentifiers, @NotNull String str5, @NotNull String str6, boolean z3, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(list, "currentQueueIds");
        Intrinsics.checkNotNullParameter(str2, "firstName");
        Intrinsics.checkNotNullParameter(str3, "lastName");
        Intrinsics.checkNotNullParameter(linkedGuestType, "type");
        Intrinsics.checkNotNullParameter(str4, "sku");
        Intrinsics.checkNotNullParameter(linkedGuestIdentifiers, "identifiers");
        Intrinsics.checkNotNullParameter(str5, "avatarImageUrl");
        Intrinsics.checkNotNullParameter(str6, "mepSerialNumber");
        Intrinsics.checkNotNullParameter(str7, "suffix");
        this.guestId = str;
        this.isInPark = z;
        this.currentQueueIds = list;
        this.firstName = str2;
        this.lastName = str3;
        this.type = linkedGuestType;
        this.sku = str4;
        this.isPreselected = z2;
        this.identifiers = linkedGuestIdentifiers;
        this.avatarImageUrl = str5;
        this.mepSerialNumber = str6;
        this.isPrimaryGuest = z3;
        this.suffix = str7;
    }

    public /* synthetic */ LinkedGuest(String str, boolean z, List list, String str2, String str3, LinkedGuestType linkedGuestType, String str4, boolean z2, LinkedGuestIdentifiers linkedGuestIdentifiers, String str5, String str6, boolean z3, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? LinkedGuestType.TICKET : linkedGuestType, (i & 64) != 0 ? "" : str4, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? false : z2, (i & 256) != 0 ? new LinkedGuestIdentifiers(null, null, null, 7, null) : linkedGuestIdentifiers, (i & 512) != 0 ? "" : str5, (i & 1024) != 0 ? "0" : str6, (i & 2048) == 0 ? z3 : false, (i & 4096) != 0 ? "" : str7);
    }
}
