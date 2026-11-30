package com.disney.wdpro.eservices_ui.resort.domain;

import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u001bB-\b\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0010J\u0011\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "Ljava/io/Serializable;", "", "firstName", "", "lastName", "age", "", "isCurrentUser", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/service/model/itinerary/Guest;", "avatar", "Lcom/disney/wdpro/facility/model/Avatar;", "(Lcom/disney/wdpro/service/model/itinerary/Guest;Lcom/disney/wdpro/facility/model/Avatar;Z)V", "()Z", "getFirstName", "()Ljava/lang/String;", "getLastName", "value", "imageAvatar", "getImageAvatar", "isAdult", "compareTo", "other", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TravelPartyMember implements Serializable, Comparable<TravelPartyMember> {
    private static final int ADULT_AGE = 18;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int age;

    @Nullable
    private final String firstName;

    @Nullable
    private String imageAvatar;
    private final boolean isCurrentUser;

    @Nullable
    private final String lastName;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember$Companion;", "", "<init>", "()V", "ADULT_AGE", "", "compareNames", "name1", "", "name2", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int compareNames(String name1, String name2) {
            if (name1 == null) {
                return name2 == null ? 0 : 1;
            }
            if (name2 == null) {
                return -1;
            }
            return StringsKt.compareTo(name1, name2, true);
        }

        private Companion() {
        }
    }

    public TravelPartyMember(@Nullable String str, @Nullable String str2, int i, boolean z) {
        this.firstName = str;
        this.lastName = str2;
        this.age = i;
        this.isCurrentUser = z;
    }

    private final boolean isAdult() {
        return this.age >= ADULT_AGE;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getImageAvatar() {
        return this.imageAvatar;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: isCurrentUser, reason: from getter */
    public final boolean getIsCurrentUser() {
        return this.isCurrentUser;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull TravelPartyMember other) {
        Intrinsics.checkNotNullParameter(other, "other");
        String str = other.firstName;
        String str2 = other.lastName;
        Companion companion = INSTANCE;
        int iCompareNames = companion.compareNames(this.lastName, str2);
        if (this.isCurrentUser) {
            return -1;
        }
        if (other.isCurrentUser) {
            return 1;
        }
        if (isAdult() && !other.isAdult()) {
            return -1;
        }
        if (isAdult() || !other.isAdult()) {
            return iCompareNames != 0 ? iCompareNames : companion.compareNames(this.firstName, str);
        }
        return 1;
    }

    public TravelPartyMember(@NotNull Guest guest, @Nullable Avatar avatar, boolean z) {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        this.firstName = guest.getFirstName();
        this.lastName = guest.getLastName();
        this.age = guest.getAge();
        this.imageAvatar = avatar != null ? avatar.getImageAvatar() : null;
        this.isCurrentUser = z;
    }
}
