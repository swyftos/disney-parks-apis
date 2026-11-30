package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u0000 !2\u00020\u0001:\u0003\u001f !Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001d\u001a\u00020\u001eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "", Constants.AGE, "", APIConstants.JsonKeys.AVATAR_ID, "", "errors", "Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Error;", "id", APIConstants.JsonKeys.NAME, "Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Name;", "swid", "type", "serialNumber", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Error;Ljava/lang/String;Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Name;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAvatarId", "()Ljava/lang/String;", "getErrors", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Error;", "getId", "getName", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Name;", "getSwid", "getType", "getSerialNumber", "isManaged", "", "Error", "Name", "Companion", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ItineraryProfile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Integer age;

    @Nullable
    private final String avatarId;

    @Nullable
    private final Error errors;

    @Nullable
    private final String id;

    @Nullable
    private final Name name;

    @Nullable
    private final String serialNumber;

    @Nullable
    private final String swid;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Companion;", "", "<init>", "()V", "Lcom/google/common/base/p;", "", Constants.VALUE, "getStringFromOptional", "(Lcom/google/common/base/p;)Ljava/lang/String;", "Lcom/disney/wdpro/service/dto/ProfileDTO;", "profileDTO", "Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "fromProfileDTO", "(Lcom/disney/wdpro/service/dto/ProfileDTO;)Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getStringFromOptional(p<String> value) {
            if (value.d()) {
                return (String) value.c();
            }
            return null;
        }

        @JvmStatic
        @NotNull
        public final ItineraryProfile fromProfileDTO(@Nullable ProfileDTO profileDTO) {
            Name name;
            p<ProfileDTO.NameDTO> name2;
            if (profileDTO == null || (name2 = profileDTO.getName()) == null || !name2.d()) {
                String str = null;
                name = new Name(str, str, 3, str);
            } else {
                p<String> firstName = ((ProfileDTO.NameDTO) profileDTO.getName().c()).getFirstName();
                Intrinsics.checkNotNullExpressionValue(firstName, "getFirstName(...)");
                String stringFromOptional = getStringFromOptional(firstName);
                p<String> lastName = ((ProfileDTO.NameDTO) profileDTO.getName().c()).getLastName();
                Intrinsics.checkNotNullExpressionValue(lastName, "getLastName(...)");
                name = new Name(stringFromOptional, getStringFromOptional(lastName));
            }
            Name name3 = name;
            if (profileDTO == null) {
                return new ItineraryProfile(null, null, null, null, null, null, null, null, 255, null);
            }
            Integer numValueOf = Integer.valueOf(profileDTO.getAge());
            String avatarId = profileDTO.getAvatarId();
            String id = profileDTO.getId();
            String swid = profileDTO.getSwid();
            String type = profileDTO.getType();
            Companion companion = ItineraryProfile.INSTANCE;
            p<String> mepSerialNumber = profileDTO.getMepSerialNumber();
            Intrinsics.checkNotNullExpressionValue(mepSerialNumber, "getMepSerialNumber(...)");
            return new ItineraryProfile(numValueOf, avatarId, null, id, name3, swid, type, companion.getStringFromOptional(mepSerialNumber));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Error;", "", CBSpecialEventsConstants.MESSAGE, "", "typeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTypeId", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error {

        @Nullable
        private final String message;

        @Nullable
        private final String typeId;

        /* JADX WARN: Illegal instructions before constructor call */
        public Error() {
            String str = null;
            this(str, str, 3, str);
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTypeId() {
            return this.typeId;
        }

        public Error(@Nullable String str, @Nullable String str2) {
            this.message = str;
            this.typeId = str2;
        }

        public /* synthetic */ Error(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile$Name;", "", Constants.FIRST_NAME, "", Constants.LAST_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Name {

        @Nullable
        private final String firstName;

        @Nullable
        private final String lastName;

        /* JADX WARN: Illegal instructions before constructor call */
        public Name() {
            String str = null;
            this(str, str, 3, str);
        }

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        public Name(@Nullable String str, @Nullable String str2) {
            this.firstName = str;
            this.lastName = str2;
        }

        public /* synthetic */ Name(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    public ItineraryProfile() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @JvmStatic
    @NotNull
    public static final ItineraryProfile fromProfileDTO(@Nullable ProfileDTO profileDTO) {
        return INSTANCE.fromProfileDTO(profileDTO);
    }

    @Nullable
    public final Integer getAge() {
        return this.age;
    }

    @Nullable
    public final String getAvatarId() {
        return this.avatarId;
    }

    @Nullable
    public final Error getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Name getName() {
        return this.name;
    }

    @Nullable
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final boolean isManaged() {
        String str = this.type;
        return str != null && StringsKt.equals(str, Constants.MANAGED, true);
    }

    public ItineraryProfile(@Nullable Integer num, @Nullable String str, @Nullable Error error, @Nullable String str2, @Nullable Name name, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.age = num;
        this.avatarId = str;
        this.errors = error;
        this.id = str2;
        this.name = name;
        this.swid = str3;
        this.type = str4;
        this.serialNumber = str5;
    }

    public /* synthetic */ ItineraryProfile(Integer num, String str, Error error, String str2, Name name, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : error, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : name, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5);
    }
}
