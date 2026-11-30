package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017B¡\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J§\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00068"}, d2 = {"Lcom/disney/dpep_profile/ProfileMessage;", C4Constants.LogDomain.DEFAULT, "completeName", C4Constants.LogDomain.DEFAULT, "firstAndLastName", "firstName", "lastName", "suffix", SensitiveDataObfuscator.SharedKeys.EMAIL, "avatarUrl", "isLoggedIn", C4Constants.LogDomain.DEFAULT, "swid", tl.a.XID, "accessToken", "ageBand", "compactAffiliationStrings", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCompleteName", "()Ljava/lang/String;", "getFirstAndLastName", "getFirstName", "getLastName", "getSuffix", "getEmail", "getAvatarUrl", "()Z", "getSwid", "getXid", "getAccessToken", "getAgeBand", "getCompactAffiliationStrings", "()Ljava/util/List;", "toList", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "toString", "Companion", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProfileMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String accessToken;

    @Nullable
    private final String ageBand;

    @Nullable
    private final String avatarUrl;

    @NotNull
    private final List<String> compactAffiliationStrings;

    @Nullable
    private final String completeName;

    @Nullable
    private final String email;

    @Nullable
    private final String firstAndLastName;

    @Nullable
    private final String firstName;
    private final boolean isLoggedIn;

    @Nullable
    private final String lastName;

    @Nullable
    private final String suffix;

    @Nullable
    private final String swid;

    @Nullable
    private final String xid;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/dpep_profile/ProfileMessage$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "fromList", "Lcom/disney/dpep_profile/ProfileMessage;", "pigeonVar_list", C4Constants.LogDomain.DEFAULT, "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProfileMessage fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            String str = (String) pigeonVar_list.get(0);
            String str2 = (String) pigeonVar_list.get(1);
            String str3 = (String) pigeonVar_list.get(2);
            String str4 = (String) pigeonVar_list.get(3);
            String str5 = (String) pigeonVar_list.get(4);
            String str6 = (String) pigeonVar_list.get(5);
            String str7 = (String) pigeonVar_list.get(6);
            Object obj = pigeonVar_list.get(7);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String str8 = (String) pigeonVar_list.get(8);
            String str9 = (String) pigeonVar_list.get(9);
            String str10 = (String) pigeonVar_list.get(10);
            String str11 = (String) pigeonVar_list.get(11);
            Object obj2 = pigeonVar_list.get(12);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new ProfileMessage(str, str2, str3, str4, str5, str6, str7, zBooleanValue, str8, str9, str10, str11, (List) obj2);
        }

        private Companion() {
        }
    }

    public ProfileMessage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "compactAffiliationStrings");
        this.completeName = str;
        this.firstAndLastName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.suffix = str5;
        this.email = str6;
        this.avatarUrl = str7;
        this.isLoggedIn = z;
        this.swid = str8;
        this.xid = str9;
        this.accessToken = str10;
        this.ageBand = str11;
        this.compactAffiliationStrings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileMessage copy$default(ProfileMessage profileMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profileMessage.completeName;
        }
        return profileMessage.copy(str, (i & 2) != 0 ? profileMessage.firstAndLastName : str2, (i & 4) != 0 ? profileMessage.firstName : str3, (i & 8) != 0 ? profileMessage.lastName : str4, (i & 16) != 0 ? profileMessage.suffix : str5, (i & 32) != 0 ? profileMessage.email : str6, (i & 64) != 0 ? profileMessage.avatarUrl : str7, (i & 128) != 0 ? profileMessage.isLoggedIn : z, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? profileMessage.swid : str8, (i & 512) != 0 ? profileMessage.xid : str9, (i & 1024) != 0 ? profileMessage.accessToken : str10, (i & 2048) != 0 ? profileMessage.ageBand : str11, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? profileMessage.compactAffiliationStrings : list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCompleteName() {
        return this.completeName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getXid() {
        return this.xid;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAgeBand() {
        return this.ageBand;
    }

    @NotNull
    public final List<String> component13() {
        return this.compactAffiliationStrings;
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
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    public final ProfileMessage copy(@Nullable String completeName, @Nullable String firstAndLastName, @Nullable String firstName, @Nullable String lastName, @Nullable String suffix, @Nullable String email, @Nullable String avatarUrl, boolean isLoggedIn, @Nullable String swid, @Nullable String xid, @Nullable String accessToken, @Nullable String ageBand, @NotNull List<String> compactAffiliationStrings) {
        Intrinsics.checkNotNullParameter(compactAffiliationStrings, "compactAffiliationStrings");
        return new ProfileMessage(completeName, firstAndLastName, firstName, lastName, suffix, email, avatarUrl, isLoggedIn, swid, xid, accessToken, ageBand, compactAffiliationStrings);
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && Intrinsics.areEqual(other.getClass(), ProfileMessage.class)) {
            if (this == other) {
                return true;
            }
            ProfileMessage profileMessage = (ProfileMessage) other;
            DpepProfileApiPigeonUtils dpepProfileApiPigeonUtils = DpepProfileApiPigeonUtils.INSTANCE;
            if (dpepProfileApiPigeonUtils.deepEquals(this.completeName, profileMessage.completeName) && dpepProfileApiPigeonUtils.deepEquals(this.firstAndLastName, profileMessage.firstAndLastName) && dpepProfileApiPigeonUtils.deepEquals(this.firstName, profileMessage.firstName) && dpepProfileApiPigeonUtils.deepEquals(this.lastName, profileMessage.lastName) && dpepProfileApiPigeonUtils.deepEquals(this.suffix, profileMessage.suffix) && dpepProfileApiPigeonUtils.deepEquals(this.email, profileMessage.email) && dpepProfileApiPigeonUtils.deepEquals(this.avatarUrl, profileMessage.avatarUrl) && dpepProfileApiPigeonUtils.deepEquals(Boolean.valueOf(this.isLoggedIn), Boolean.valueOf(profileMessage.isLoggedIn)) && dpepProfileApiPigeonUtils.deepEquals(this.swid, profileMessage.swid) && dpepProfileApiPigeonUtils.deepEquals(this.xid, profileMessage.xid) && dpepProfileApiPigeonUtils.deepEquals(this.accessToken, profileMessage.accessToken) && dpepProfileApiPigeonUtils.deepEquals(this.ageBand, profileMessage.ageBand) && dpepProfileApiPigeonUtils.deepEquals(this.compactAffiliationStrings, profileMessage.compactAffiliationStrings)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final List<String> getCompactAffiliationStrings() {
        return this.compactAffiliationStrings;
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

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    public int hashCode() {
        int iHashCode = ProfileMessage.class.hashCode() * 31;
        DpepProfileApiPigeonUtils dpepProfileApiPigeonUtils = DpepProfileApiPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((iHashCode + dpepProfileApiPigeonUtils.deepHash(this.completeName)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.firstAndLastName)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.firstName)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.lastName)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.suffix)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.email)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.avatarUrl)) * 31) + dpepProfileApiPigeonUtils.deepHash(Boolean.valueOf(this.isLoggedIn))) * 31) + dpepProfileApiPigeonUtils.deepHash(this.swid)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.xid)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.accessToken)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.ageBand)) * 31) + dpepProfileApiPigeonUtils.deepHash(this.compactAffiliationStrings);
    }

    public final boolean isLoggedIn() {
        return this.isLoggedIn;
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(new Object[]{this.completeName, this.firstAndLastName, this.firstName, this.lastName, this.suffix, this.email, this.avatarUrl, Boolean.valueOf(this.isLoggedIn), this.swid, this.xid, this.accessToken, this.ageBand, this.compactAffiliationStrings});
    }

    @NotNull
    public String toString() {
        return "ProfileMessage(completeName=" + this.completeName + ", firstAndLastName=" + this.firstAndLastName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", suffix=" + this.suffix + ", email=" + this.email + ", avatarUrl=" + this.avatarUrl + ", isLoggedIn=" + this.isLoggedIn + ", swid=" + this.swid + ", xid=" + this.xid + ", accessToken=" + this.accessToken + ", ageBand=" + this.ageBand + ", compactAffiliationStrings=" + this.compactAffiliationStrings + ")";
    }

    public /* synthetic */ ProfileMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, z, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, list);
    }
}
