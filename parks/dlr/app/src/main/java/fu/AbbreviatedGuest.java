package fu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u0004¨\u0006 "}, d2 = {"Lfu/a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "c", "castMainEntrancePassNumber", "getCastMainEntrancePassNumber", "characterId", "a", "displayName", "b", "primary", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "Lfu/a$a;", "ticketType", "Lfu/a$a;", "f", "()Lfu/a$a;", "ticketName", "e", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AbbreviatedGuest {

    @Nullable
    private final String castMainEntrancePassNumber;

    @Nullable
    private final String characterId;

    @Nullable
    private final String displayName;

    @Nullable
    private final String id;

    @Nullable
    private final Boolean primary;

    @Nullable
    private final String ticketName;

    @Nullable
    private final EnumC0082a ticketType;

    /* JADX INFO: renamed from: fu.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lfu/a$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0082a {
        TICKET,
        PASS,
        SPECIAL_EVENT,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0082a> getEntries() {
            return $ENTRIES;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCharacterId() {
        return this.characterId;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbbreviatedGuest)) {
            return false;
        }
        AbbreviatedGuest abbreviatedGuest = (AbbreviatedGuest) other;
        return Intrinsics.areEqual(this.id, abbreviatedGuest.id) && Intrinsics.areEqual(this.castMainEntrancePassNumber, abbreviatedGuest.castMainEntrancePassNumber) && Intrinsics.areEqual(this.characterId, abbreviatedGuest.characterId) && Intrinsics.areEqual(this.displayName, abbreviatedGuest.displayName) && Intrinsics.areEqual(this.primary, abbreviatedGuest.primary) && this.ticketType == abbreviatedGuest.ticketType && Intrinsics.areEqual(this.ticketName, abbreviatedGuest.ticketName);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final EnumC0082a getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.castMainEntrancePassNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.characterId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.primary;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        EnumC0082a enumC0082a = this.ticketType;
        int iHashCode6 = (iHashCode5 + (enumC0082a == null ? 0 : enumC0082a.hashCode())) * 31;
        String str5 = this.ticketName;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AbbreviatedGuest(id=" + this.id + ", castMainEntrancePassNumber=" + this.castMainEntrancePassNumber + ", characterId=" + this.characterId + ", displayName=" + this.displayName + ", primary=" + this.primary + ", ticketType=" + this.ticketType + ", ticketName=" + this.ticketName + ")";
    }
}
