package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006%"}, d2 = {"Lcom/disney/dpep_profile/GuestMessage;", C4Constants.LogDomain.DEFAULT, "completeName", C4Constants.LogDomain.DEFAULT, "firstAndLastName", "firstName", "lastName", "suffix", SensitiveDataObfuscator.SharedKeys.EMAIL, "ageBand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCompleteName", "()Ljava/lang/String;", "getFirstAndLastName", "getFirstName", "getLastName", "getSuffix", "getEmail", "getAgeBand", "toList", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "toString", "Companion", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GuestMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String ageBand;

    @Nullable
    private final String completeName;

    @Nullable
    private final String email;

    @Nullable
    private final String firstAndLastName;

    @Nullable
    private final String firstName;

    @Nullable
    private final String lastName;

    @Nullable
    private final String suffix;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/dpep_profile/GuestMessage$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "fromList", "Lcom/disney/dpep_profile/GuestMessage;", "pigeonVar_list", C4Constants.LogDomain.DEFAULT, "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GuestMessage fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            return new GuestMessage((String) pigeonVar_list.get(0), (String) pigeonVar_list.get(1), (String) pigeonVar_list.get(2), (String) pigeonVar_list.get(3), (String) pigeonVar_list.get(4), (String) pigeonVar_list.get(5), (String) pigeonVar_list.get(6));
        }

        private Companion() {
        }
    }

    public GuestMessage() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ GuestMessage copy$default(GuestMessage guestMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestMessage.completeName;
        }
        if ((i & 2) != 0) {
            str2 = guestMessage.firstAndLastName;
        }
        if ((i & 4) != 0) {
            str3 = guestMessage.firstName;
        }
        if ((i & 8) != 0) {
            str4 = guestMessage.lastName;
        }
        if ((i & 16) != 0) {
            str5 = guestMessage.suffix;
        }
        if ((i & 32) != 0) {
            str6 = guestMessage.email;
        }
        if ((i & 64) != 0) {
            str7 = guestMessage.ageBand;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return guestMessage.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCompleteName() {
        return this.completeName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstAndLastName() {
        return this.firstAndLastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAgeBand() {
        return this.ageBand;
    }

    @NotNull
    public final GuestMessage copy(@Nullable String completeName, @Nullable String firstAndLastName, @Nullable String firstName, @Nullable String lastName, @Nullable String suffix, @Nullable String email, @Nullable String ageBand) {
        return new GuestMessage(completeName, firstAndLastName, firstName, lastName, suffix, email, ageBand);
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && Intrinsics.areEqual(other.getClass(), GuestMessage.class)) {
            if (this == other) {
                return true;
            }
            GuestMessage guestMessage = (GuestMessage) other;
            DxProfileApiPigeonUtils dxProfileApiPigeonUtils = DxProfileApiPigeonUtils.INSTANCE;
            if (dxProfileApiPigeonUtils.deepEquals(this.completeName, guestMessage.completeName) && dxProfileApiPigeonUtils.deepEquals(this.firstAndLastName, guestMessage.firstAndLastName) && dxProfileApiPigeonUtils.deepEquals(this.firstName, guestMessage.firstName) && dxProfileApiPigeonUtils.deepEquals(this.lastName, guestMessage.lastName) && dxProfileApiPigeonUtils.deepEquals(this.suffix, guestMessage.suffix) && dxProfileApiPigeonUtils.deepEquals(this.email, guestMessage.email) && dxProfileApiPigeonUtils.deepEquals(this.ageBand, guestMessage.ageBand)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    public final String getCompleteName() {
        return this.completeName;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getFirstAndLastName() {
        return this.firstAndLastName;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    public int hashCode() {
        int iHashCode = GuestMessage.class.hashCode() * 31;
        DxProfileApiPigeonUtils dxProfileApiPigeonUtils = DxProfileApiPigeonUtils.INSTANCE;
        return ((((((((((((iHashCode + dxProfileApiPigeonUtils.deepHash(this.completeName)) * 31) + dxProfileApiPigeonUtils.deepHash(this.firstAndLastName)) * 31) + dxProfileApiPigeonUtils.deepHash(this.firstName)) * 31) + dxProfileApiPigeonUtils.deepHash(this.lastName)) * 31) + dxProfileApiPigeonUtils.deepHash(this.suffix)) * 31) + dxProfileApiPigeonUtils.deepHash(this.email)) * 31) + dxProfileApiPigeonUtils.deepHash(this.ageBand);
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(new String[]{this.completeName, this.firstAndLastName, this.firstName, this.lastName, this.suffix, this.email, this.ageBand});
    }

    @NotNull
    public String toString() {
        return "GuestMessage(completeName=" + this.completeName + ", firstAndLastName=" + this.firstAndLastName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", suffix=" + this.suffix + ", email=" + this.email + ", ageBand=" + this.ageBand + ")";
    }

    public GuestMessage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.completeName = str;
        this.firstAndLastName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.suffix = str5;
        this.email = str6;
        this.ageBand = str7;
    }

    public /* synthetic */ GuestMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
