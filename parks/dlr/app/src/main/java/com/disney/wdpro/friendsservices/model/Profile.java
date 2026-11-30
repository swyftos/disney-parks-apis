package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.facility.model.Avatar;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 u2\u00020\u00012\u00020\u0002:\u0003vwuBË\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020 2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020 2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u0010(J\u0017\u0010,\u001a\u00020 2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010/H\u0096\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010.J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u00105R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u00106R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u00106R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00107\u001a\u0004\b8\u0010$\"\u0004\b9\u0010&R\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00106R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00106R$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010=\u001a\u0004\b>\u0010.\"\u0004\b?\u0010@R\"\u0010\u0013\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\bA\u0010.\"\u0004\bB\u0010@R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010C\u001a\u0004\b\u0015\u00105\"\u0004\bD\u0010ER\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00106R\"\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010C\u001a\u0004\b\u0017\u00105\"\u0004\bF\u0010ER\"\u0010\u0018\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010C\u001a\u0004\b\u0018\u00105\"\u0004\bG\u0010ER\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u00106R(\u0010J\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010(\"\u0004\bI\u0010*R(\u0010K\u001a\u0004\u0018\u00010\u00062\b\u0010K\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010P\u001a\u0004\u0018\u00010\u00042\b\u0010P\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010*R(\u0010U\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010(\"\u0004\bT\u0010*R(\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010(\"\u0004\bW\u0010*R(\u0010[\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010(\"\u0004\bZ\u0010*R\u0013\u0010]\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\\\u0010(R\u0013\u0010_\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b^\u0010(R(\u0010b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010(\"\u0004\ba\u0010*R\u0011\u0010c\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bc\u00105R\u0011\u0010d\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bd\u00105R\u0011\u0010e\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\be\u00105R\u0011\u0010f\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bf\u00105R\u0011\u0010g\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bg\u00105R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00040\r8F¢\u0006\u0006\u001a\u0004\bh\u0010$R\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020j0\r8F¢\u0006\u0006\u001a\u0004\bk\u0010$R\u0011\u0010m\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bm\u00105R(\u0010n\u001a\u0004\u0018\u00010\u00042\b\u0010n\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010(\"\u0004\bp\u0010*R\u0011\u0010q\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bq\u00105R\u0011\u0010r\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\br\u00105R\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8F¢\u0006\u0006\u001a\u0004\bs\u0010$¨\u0006x"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Profile;", "Lcom/disney/wdpro/friendsservices/model/PersonName;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", StringUtils.EMPTY, "dateOfBirthOptional", "Lcom/disney/wdpro/facility/model/Avatar;", "avatarOptional", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "contactInformations", "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "guestIdentifiers", StringUtils.EMPTY, "roles", "relationship", "guestType", StringUtils.EMPTY, "redemptionsAllowed", "redemptionsRemaining", StringUtils.EMPTY, "isSelected", "notification", "isMepPartner", "isAddedParkAdmission", "mepSerialNumberOptional", "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Ljava/util/List;Ljava/util/List;Lcom/google/common/base/p;Lcom/google/common/base/p;Ljava/lang/String;IIZLcom/google/common/base/p;ZZLcom/google/common/base/p;)V", "type", "getGuestIdentifier", "(Ljava/lang/String;)Ljava/lang/String;", "value", StringUtils.EMPTY, "setGuestIdentifier", "(Ljava/lang/String;Ljava/lang/String;)V", "getRoles", "()Ljava/util/List;", "setRoles", "(Ljava/util/List;)V", "getNotification", "()Ljava/lang/String;", "setNotification", "(Ljava/lang/String;)V", "getRelationship", "setRelationship", "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "calculateAge", "hasCustomAvatar", "()Z", "Lcom/google/common/base/p;", "Ljava/util/List;", "getGuestIdentifiers", "setGuestIdentifiers", "Ljava/lang/String;", "getGuestType", "setGuestType", "I", "getRedemptionsAllowed", "setRedemptionsAllowed", "(I)V", "getRedemptionsRemaining", "setRedemptionsRemaining", "Z", "setSelected", "(Z)V", "setMepPartner", "setAddedParkAdmission", "getMepSerialNumber", "setMepSerialNumber", "mepSerialNumber", "avatar", "getAvatar", "()Lcom/disney/wdpro/facility/model/Avatar;", "setAvatar", "(Lcom/disney/wdpro/facility/model/Avatar;)V", "dateOfBirth", "getDateOfBirth", "setDateOfBirth", "getGuid", "setGuid", GuestIdentifier.ID_TYPE_GUID, "getSwid", "setSwid", "swid", "getXid", "setXid", GuestIdentifier.ID_TYPE_XID, "getFormattedXid", "formattedXid", "getGxpLinkId", "gxpLinkId", "getChildSwid", "setChildSwid", "childSwid", "isMep", "isAdult", "isChild", "isInfant", "isAgeOverTen", "getEmails", "emails", "Lcom/disney/wdpro/friendsservices/model/Address;", "getAddresses", "addresses", "isUserFromCanada", "email", "getEmail", "setEmail", "isParticipant", "isOwner", "getPernrs", "pernrs", "Companion", "Role", "ProfileByXIdPredicate", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/friendsservices/model/Profile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1869#2,2:300\n1869#2,2:302\n1761#2,3:304\n774#2:307\n865#2,2:308\n1#3:310\n*S KotlinDebug\n*F\n+ 1 Profile.kt\ncom/disney/wdpro/friendsservices/model/Profile\n*L\n147#1:300,2\n159#1:302,2\n172#1:304,3\n204#1:307\n204#1:308,2\n*E\n"})
public class Profile extends PersonName implements Serializable {
    protected static final int ADULT_AGE = 18;
    protected static final int AGE_INFANT = 2;
    private static final int AGE_TEN = 10;

    @NotNull
    private static final Set<String> CANADA_COUNTRIES_UPPERCASE_NAMES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final SimpleDateFormat DEFAULT_FORMATTER;

    @NotNull
    public static final String FIRST_NAME = "Guest";

    @NotNull
    public static final String LAST_NAME = "Pass";

    @NotNull
    private static final String MONTH_DAY_YEAR = "MMMM d, yyyy";

    @NotNull
    private static final SimpleDateFormat SERVICE_DATE_FORMATTER;

    @NotNull
    private static final String SERVICE_YEAR_MONTH_DAY = "yyyy-MM-dd";

    @SerializedName("avatar")
    @NotNull
    private p<Avatar> avatarOptional;

    @NotNull
    private final List<ContactInfo> contactInformations;

    @SerializedName("dateOfBirth")
    @NotNull
    private p<String> dateOfBirthOptional;

    @NotNull
    private List<GuestIdentifier> guestIdentifiers;

    @Nullable
    private String guestType;
    private boolean isAddedParkAdmission;
    private boolean isMepPartner;
    private boolean isSelected;

    @SerializedName("MEPSerialNumber")
    @NotNull
    private p<String> mepSerialNumberOptional;

    @NotNull
    private p<String> notification;
    private int redemptionsAllowed;
    private int redemptionsRemaining;

    @NotNull
    private p<String> relationship;

    @SerializedName("role")
    @NotNull
    private p<List<String>> roles;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Profile$Companion;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "dateOfBirth", StringUtils.EMPTY, "isAdult", "(Ljava/lang/String;)Z", StringUtils.EMPTY, "calculateAge", "(Ljava/lang/String;)I", GuestIdentifier.ID_TYPE_XID, "Lcom/google/common/base/t;", "Lcom/disney/wdpro/friendsservices/model/Profile;", "getInstanceOfProfileByXIdPredicate", "(Ljava/lang/String;)Lcom/google/common/base/t;", "Ljava/text/SimpleDateFormat;", "SERVICE_DATE_FORMATTER", "Ljava/text/SimpleDateFormat;", "getSERVICE_DATE_FORMATTER", "()Ljava/text/SimpleDateFormat;", "DEFAULT_FORMATTER", "getDEFAULT_FORMATTER", "ADULT_AGE", "I", "AGE_TEN", "AGE_INFANT", "SERVICE_YEAR_MONTH_DAY", "Ljava/lang/String;", "MONTH_DAY_YEAR", "FIRST_NAME", "LAST_NAME", StringUtils.EMPTY, "CANADA_COUNTRIES_UPPERCASE_NAMES", "Ljava/util/Set;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int calculateAge(@Nullable String dateOfBirth) {
            try {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(Profile.INSTANCE.getSERVICE_DATE_FORMATTER().parse(dateOfBirth).getTime());
                int i = calendar.get(1) - calendar2.get(1);
                calendar.get(6);
                calendar2.get(6);
                return i;
            } catch (ParseException unused) {
                return 0;
            }
        }

        @NotNull
        public final SimpleDateFormat getDEFAULT_FORMATTER() {
            return Profile.DEFAULT_FORMATTER;
        }

        @JvmStatic
        @NotNull
        public final t<Profile> getInstanceOfProfileByXIdPredicate(@NotNull String xid) {
            Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
            return new ProfileByXIdPredicate(xid);
        }

        @NotNull
        public final SimpleDateFormat getSERVICE_DATE_FORMATTER() {
            return Profile.SERVICE_DATE_FORMATTER;
        }

        @JvmStatic
        public final boolean isAdult(@Nullable String dateOfBirth) {
            return calculateAge(dateOfBirth) >= 18;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Profile$ProfileByXIdPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/friendsservices/model/Profile;", StringUtils.EMPTY, GuestIdentifier.ID_TYPE_XID, "<init>", "(Ljava/lang/String;)V", "profile", StringUtils.EMPTY, "apply", "(Lcom/disney/wdpro/friendsservices/model/Profile;)Z", "Ljava/lang/String;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ProfileByXIdPredicate implements t<Profile> {

        @NotNull
        private final String xid;

        public ProfileByXIdPredicate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, GuestIdentifier.ID_TYPE_XID);
            this.xid = str;
        }

        public boolean apply(@Nullable Profile profile) {
            return Intrinsics.areEqual(this.xid, profile != null ? profile.getXid() : null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Profile$Role;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "OWNER", "PARTICIPANT", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Role {
        OWNER,
        PARTICIPANT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        Locale locale = Locale.US;
        SERVICE_DATE_FORMATTER = new SimpleDateFormat("yyyy-MM-dd", locale);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM d, yyyy", locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/New_York"));
        DEFAULT_FORMATTER = simpleDateFormat;
        CANADA_COUNTRIES_UPPERCASE_NAMES = SetsKt.setOf(new String[]{"CA", "CANADA", "CAN"});
    }

    public Profile() {
        this(null, null, null, null, null, null, null, 0, 0, false, null, false, false, null, 16383, null);
    }

    @JvmStatic
    public static final int calculateAge(@Nullable String str) {
        return INSTANCE.calculateAge(str);
    }

    private final String getGuestIdentifier(String type) {
        Object next;
        Iterator<T> it = this.guestIdentifiers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((GuestIdentifier) next).getType(), type, true));
        GuestIdentifier guestIdentifier = (GuestIdentifier) next;
        if (guestIdentifier != null) {
            return guestIdentifier.getValue();
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final t<Profile> getInstanceOfProfileByXIdPredicate(@NotNull String str) {
        return INSTANCE.getInstanceOfProfileByXIdPredicate(str);
    }

    @JvmStatic
    public static final boolean isAdult(@Nullable String str) {
        return INSTANCE.isAdult(str);
    }

    private final void setGuestIdentifier(String type, String value) {
        Object next;
        if (value != null) {
            Iterator<T> it = this.guestIdentifiers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((GuestIdentifier) next).getType(), type, true));
            GuestIdentifier guestIdentifier = (GuestIdentifier) next;
            if (guestIdentifier != null) {
                guestIdentifier.setValue(value);
            } else {
                this.guestIdentifiers.add(new GuestIdentifier(type, value));
            }
        }
    }

    public boolean equals(@Nullable Object other) {
        String xid;
        if (!(other instanceof Profile) || (xid = getXid()) == null) {
            return false;
        }
        return xid.equals(((Profile) other).getXid());
    }

    @NotNull
    public final List<Address> getAddresses() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.contactInformations.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((ContactInfo) it.next()).getAddresses());
        }
        return arrayList;
    }

    @Nullable
    public final Avatar getAvatar() {
        return (Avatar) this.avatarOptional.h();
    }

    @Nullable
    public final String getChildSwid() {
        return getGuestIdentifier(GuestIdentifier.ID_TYPE_CHILD_SWID);
    }

    @Nullable
    public final String getDateOfBirth() {
        return (String) this.dateOfBirthOptional.h();
    }

    @Nullable
    public final String getEmail() {
        return (String) CollectionsKt.firstOrNull(getEmails());
    }

    @NotNull
    public final List<String> getEmails() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.contactInformations.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((ContactInfo) it.next()).getEmails());
        }
        return arrayList;
    }

    @Nullable
    public final String getFormattedXid() {
        String xid = getXid();
        if (xid != null) {
            return StringsKt.replace$default(xid, "-", StringUtils.EMPTY, false, 4, (Object) null);
        }
        return null;
    }

    @NotNull
    public final List<GuestIdentifier> getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    @Nullable
    public final String getGuestType() {
        return this.guestType;
    }

    @Nullable
    public final String getGuid() {
        return getGuestIdentifier(GuestIdentifier.ID_TYPE_GUID);
    }

    @Nullable
    public final String getGxpLinkId() {
        return getGuestIdentifier(GuestIdentifier.ID_TYPE_GXP_LINK);
    }

    @Nullable
    public final String getMepSerialNumber() {
        return (String) this.mepSerialNumberOptional.h();
    }

    @Nullable
    public final String getNotification() {
        return (String) this.notification.h();
    }

    @NotNull
    public final List<GuestIdentifier> getPernrs() {
        List<GuestIdentifier> list = this.guestIdentifiers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (GuestIdentifier.GuestIdentifierPredicate.INSTANCE.getPernrPredicate().apply((GuestIdentifier) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getRedemptionsAllowed() {
        return this.redemptionsAllowed;
    }

    public final int getRedemptionsRemaining() {
        return this.redemptionsRemaining;
    }

    @Nullable
    public final String getRelationship() {
        return (String) this.relationship.h();
    }

    @Nullable
    public final List<String> getRoles() {
        return (List) this.roles.h();
    }

    @Nullable
    public final String getSwid() {
        return getGuestIdentifier("swid");
    }

    @Nullable
    public String getXid() {
        return getGuestIdentifier(GuestIdentifier.ID_TYPE_XID);
    }

    public final boolean hasCustomAvatar() {
        Avatar avatar = getAvatar();
        return !(avatar != null ? avatar.isDefault() : true);
    }

    public int hashCode() {
        String xid = getXid();
        if (xid != null) {
            return xid.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: isAddedParkAdmission, reason: from getter */
    public final boolean getIsAddedParkAdmission() {
        return this.isAddedParkAdmission;
    }

    public final boolean isAgeOverTen() {
        return calculateAge() >= 10;
    }

    public final boolean isChild() {
        int iCalculateAge = calculateAge();
        return 2 <= iCalculateAge && iCalculateAge < 18;
    }

    public final boolean isInfant() {
        return calculateAge() < 2;
    }

    public final boolean isMep() {
        return getGuestIdentifier(GuestIdentifier.ID_TYPE_PERNR) != null;
    }

    /* JADX INFO: renamed from: isMepPartner, reason: from getter */
    public final boolean getIsMepPartner() {
        return this.isMepPartner;
    }

    public final boolean isOwner() {
        List<String> roles = getRoles();
        return (roles != null && roles.contains("OWNER")) || Intrinsics.areEqual(getRelationship(), "OWNER");
    }

    public final boolean isParticipant() {
        List<String> roles = getRoles();
        return (roles != null && roles.contains("PARTICIPANT")) || Intrinsics.areEqual(getRelationship(), "PARTICIPANT");
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final boolean isUserFromCanada() {
        String upperCase;
        List<Address> addresses = getAddresses();
        if ((addresses instanceof Collection) && addresses.isEmpty()) {
            return false;
        }
        for (Address address : addresses) {
            Set<String> set = CANADA_COUNTRIES_UPPERCASE_NAMES;
            String country = address.getCountry();
            if (country != null) {
                upperCase = country.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
            if (CollectionsKt.contains(set, upperCase)) {
                return true;
            }
        }
        return false;
    }

    public final void setAddedParkAdmission(boolean z) {
        this.isAddedParkAdmission = z;
    }

    public final void setAvatar(@Nullable Avatar avatar) {
        p<Avatar> pVarB = p.b(avatar);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.avatarOptional = pVarB;
    }

    public final void setChildSwid(@Nullable String str) {
        setGuestIdentifier(GuestIdentifier.ID_TYPE_CHILD_SWID, str);
    }

    public final void setDateOfBirth(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.dateOfBirthOptional = pVarB;
    }

    public final void setEmail(@Nullable String str) {
        if (str != null) {
            if (!this.contactInformations.isEmpty()) {
                this.contactInformations.get(0).getEmails().add(0, str);
                return;
            }
            List<ContactInfo> list = this.contactInformations;
            ContactInfo contactInfo = new ContactInfo(null, null, null, 7, null);
            contactInfo.getEmails().add(str);
            list.add(contactInfo);
        }
    }

    public final void setGuestIdentifiers(@NotNull List<GuestIdentifier> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guestIdentifiers = list;
    }

    public final void setGuestType(@Nullable String str) {
        this.guestType = str;
    }

    public final void setGuid(@Nullable String str) {
        setGuestIdentifier(GuestIdentifier.ID_TYPE_GUID, str);
    }

    public final void setMepPartner(boolean z) {
        this.isMepPartner = z;
    }

    public final void setMepSerialNumber(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.mepSerialNumberOptional = pVarB;
    }

    public final void setNotification(@Nullable String notification) {
        p<String> pVarB = p.b(notification);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.notification = pVarB;
    }

    public final void setRedemptionsAllowed(int i) {
        this.redemptionsAllowed = i;
    }

    public final void setRedemptionsRemaining(int i) {
        this.redemptionsRemaining = i;
    }

    public final void setRelationship(@Nullable String relationship) {
        p<String> pVarB = p.b(relationship);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.relationship = pVarB;
    }

    public final void setRoles(@Nullable List<String> roles) {
        p<List<String>> pVarB = p.b(roles);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.roles = pVarB;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setSwid(@Nullable String str) {
        setGuestIdentifier("swid", str);
    }

    public void setXid(@Nullable String str) {
        setGuestIdentifier(GuestIdentifier.ID_TYPE_XID, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Profile(@NotNull p<String> pVar, @NotNull p<Avatar> pVar2, @NotNull List<ContactInfo> list, @NotNull List<GuestIdentifier> list2, @NotNull p<List<String>> pVar3, @NotNull p<String> pVar4, @Nullable String str, int i, int i2, boolean z, @NotNull p<String> pVar5, boolean z2, boolean z3, @NotNull p<String> pVar6) {
        super(null, null, null, null, null, 31, null);
        Intrinsics.checkNotNullParameter(pVar, "dateOfBirthOptional");
        Intrinsics.checkNotNullParameter(pVar2, "avatarOptional");
        Intrinsics.checkNotNullParameter(list, "contactInformations");
        Intrinsics.checkNotNullParameter(list2, "guestIdentifiers");
        Intrinsics.checkNotNullParameter(pVar3, "roles");
        Intrinsics.checkNotNullParameter(pVar4, "relationship");
        Intrinsics.checkNotNullParameter(pVar5, "notification");
        Intrinsics.checkNotNullParameter(pVar6, "mepSerialNumberOptional");
        this.dateOfBirthOptional = pVar;
        this.avatarOptional = pVar2;
        this.contactInformations = list;
        this.guestIdentifiers = list2;
        this.roles = pVar3;
        this.relationship = pVar4;
        this.guestType = str;
        this.redemptionsAllowed = i;
        this.redemptionsRemaining = i2;
        this.isSelected = z;
        this.notification = pVar5;
        this.isMepPartner = z2;
        this.isAddedParkAdmission = z3;
        this.mepSerialNumberOptional = pVar6;
    }

    public int calculateAge() {
        return INSTANCE.calculateAge(getDateOfBirth());
    }

    public final boolean isAdult() {
        return calculateAge() >= 18;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Profile(p pVar, p pVar2, List list, List list2, p pVar3, p pVar4, String str, int i, int i2, boolean z, p pVar5, boolean z2, boolean z3, p pVar6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        p pVarA;
        p pVarA2;
        p pVarA3;
        p pVarA4;
        p pVarA5;
        p pVar7;
        if ((i3 & 1) != 0) {
            pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        } else {
            pVarA = pVar;
        }
        if ((i3 & 2) != 0) {
            pVarA2 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        } else {
            pVarA2 = pVar2;
        }
        List arrayList = (i3 & 4) != 0 ? new ArrayList() : list;
        List arrayList2 = (i3 & 8) != 0 ? new ArrayList() : list2;
        if ((i3 & 16) != 0) {
            pVarA3 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
        } else {
            pVarA3 = pVar3;
        }
        if ((i3 & 32) != 0) {
            pVarA4 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA4, "absent(...)");
        } else {
            pVarA4 = pVar4;
        }
        String str2 = (i3 & 64) != 0 ? null : str;
        int i4 = (i3 & 128) != 0 ? 0 : i;
        int i5 = (i3 & 256) != 0 ? 0 : i2;
        boolean z4 = (i3 & 512) != 0 ? false : z;
        if ((i3 & 1024) != 0) {
            pVarA5 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA5, "absent(...)");
        } else {
            pVarA5 = pVar5;
        }
        boolean z5 = (i3 & 2048) != 0 ? false : z2;
        boolean z6 = (i3 & 4096) == 0 ? z3 : false;
        if ((i3 & 8192) != 0) {
            p pVarA6 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA6, "absent(...)");
            pVar7 = pVarA6;
        } else {
            pVar7 = pVar6;
        }
        this(pVarA, pVarA2, arrayList, arrayList2, pVarA3, pVarA4, str2, i4, i5, z4, pVarA5, z5, z6, pVar7);
    }
}
