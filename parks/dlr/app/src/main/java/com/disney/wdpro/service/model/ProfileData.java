package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.utils.Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR$\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\"\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\"\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\"\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\"\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0004\u001a\u0004\u0018\u00010%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R.\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R.\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010)2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\"\u00101\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\bR\"\u00103\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\bR\"\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\b¨\u00069"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileData;", "Ljava/io/Serializable;", "<init>", "()V", Constants.VALUE, "", "swid", "getSwid", "()Ljava/lang/String;", "username", "getUsername", "dateOfBirth", "getDateOfBirth", "gender", "getGender", "ageBand", "getAgeBand", "email", "getEmail", "emailVerified", "getEmailVerified", "status", "getStatus", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getCountryCode", "languagePreference", "getLanguagePreference", CBSpecialEventsConstants.TITLE, "getTitle", Constants.FIRST_NAME, "getFirstName", "middleName", "getMiddleName", Constants.LAST_NAME, "getLastName", "suffix", "getSuffix", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "loginType", "getLoginType", "()Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "", "Lcom/disney/wdpro/service/model/Address;", APIConstants.JsonKeys.ADDRESSES, "getAddresses", "()Ljava/util/List;", "Lcom/disney/wdpro/service/model/Phone;", APIConstants.JsonKeys.PHONES, "getPhones", "registrationDate", "getRegistrationDate", "communicationPreference", "getCommunicationPreference", "characterVal", "getCharacterVal", "LoginType", "ProfileDataBuilder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileData implements Serializable {

    @Nullable
    private List<Address> addresses;

    @Nullable
    private String ageBand;

    @Nullable
    private String characterVal;

    @Nullable
    private String communicationPreference;

    @SerializedName(APIConstants.UrlParams.REGION)
    @Nullable
    private String countryCode;

    @Nullable
    private String dateOfBirth;

    @Nullable
    private String email;

    @Nullable
    private String emailVerified;

    @Nullable
    private String firstName;

    @Nullable
    private String gender;

    @Nullable
    private String languagePreference;

    @Nullable
    private String lastName;

    @Nullable
    private LoginType loginType;

    @Nullable
    private String middleName;

    @Nullable
    private List<Phone> phones;

    @Nullable
    private String registrationDate;

    @Nullable
    private String status;

    @Nullable
    private String suffix;

    @Nullable
    private String swid;

    @SerializedName("prefix")
    @Nullable
    private String title;

    @Nullable
    private String username;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "", "<init>", "(Ljava/lang/String;I)V", Phone.TYPE_MOBILE, "EMAIL", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LoginType {
        MOBILE,
        EMAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LoginType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\"\u001a\u00020\u00002\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0016\u0010#\u001a\u00020\u00002\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011J\u0010\u0010$\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010%\u001a\u00020&R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder;", "", "<init>", "()V", "username", "", "dateOfBirth", "gender", "email", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "languagePreference", CBSpecialEventsConstants.TITLE, Constants.FIRST_NAME, "middleName", Constants.LAST_NAME, "suffix", APIConstants.JsonKeys.ADDRESSES, "", "Lcom/disney/wdpro/service/model/Address;", APIConstants.JsonKeys.PHONES, "Lcom/disney/wdpro/service/model/Phone;", "loginType", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "setUsername", "setDateOfBirth", "setGender", "setEmail", "setCountryCode", "setLanguagePreference", "setTitle", "setFirstName", "setMiddleName", "setLastName", "setSuffix", "setAddresses", "setPhones", "setLoginType", "build", "Lcom/disney/wdpro/service/model/ProfileData;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileData.kt\ncom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1617#2,9:167\n1869#2:176\n1870#2:178\n1626#2:179\n1#3:177\n*S KotlinDebug\n*F\n+ 1 ProfileData.kt\ncom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder\n*L\n128#1:167,9\n128#1:176\n128#1:178\n128#1:179\n128#1:177\n*E\n"})
    public static final class ProfileDataBuilder {

        @Nullable
        private List<Address> addresses;

        @Nullable
        private String countryCode;

        @Nullable
        private String dateOfBirth;

        @Nullable
        private String email;

        @Nullable
        private String firstName;

        @Nullable
        private String gender;

        @Nullable
        private String languagePreference;

        @Nullable
        private String lastName;

        @Nullable
        private LoginType loginType;

        @Nullable
        private String middleName;

        @Nullable
        private List<Phone> phones;

        @Nullable
        private String suffix;

        @Nullable
        private String title;

        @Nullable
        private String username;

        @NotNull
        public final ProfileData build() {
            ProfileData profileData = new ProfileData();
            profileData.username = this.username;
            profileData.dateOfBirth = this.dateOfBirth;
            profileData.gender = this.gender;
            profileData.email = this.email;
            profileData.countryCode = this.countryCode;
            profileData.languagePreference = this.languagePreference;
            profileData.title = this.title;
            profileData.firstName = this.firstName;
            profileData.middleName = this.middleName;
            profileData.lastName = this.lastName;
            profileData.suffix = this.suffix;
            profileData.addresses = this.addresses;
            profileData.phones = this.phones;
            profileData.loginType = this.loginType;
            return profileData;
        }

        @NotNull
        public final ProfileDataBuilder setAddresses(@Nullable List<Address> addresses) {
            List<Address> list = addresses;
            if (list != null && !list.isEmpty()) {
                this.addresses = addresses;
            }
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setCountryCode(@Nullable String countryCode) {
            this.countryCode = countryCode;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setDateOfBirth(@Nullable String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setEmail(@Nullable String email) {
            this.email = email;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setFirstName(@Nullable String firstName) {
            this.firstName = firstName;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setGender(@Nullable String gender) {
            this.gender = gender;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setLanguagePreference(@Nullable String languagePreference) {
            this.languagePreference = languagePreference;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setLastName(@Nullable String lastName) {
            this.lastName = lastName;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setLoginType(@Nullable LoginType loginType) {
            if (loginType != null) {
                this.loginType = loginType;
            }
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setMiddleName(@Nullable String middleName) {
            this.middleName = middleName;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setPhones(@Nullable List<Phone> phones) {
            List<Phone> list = phones;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Phone phone : phones) {
                    String number = phone.getNumber();
                    if (number == null || number.length() == 0) {
                        phone = phone.getId().length() > 0 ? new Phone(phone.getId(), null, null, null) : null;
                    }
                    if (phone != null) {
                        arrayList.add(phone);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.phones = arrayList;
                }
            }
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setSuffix(@Nullable String suffix) {
            this.suffix = suffix;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setTitle(@Nullable String title) {
            this.title = title;
            return this;
        }

        @NotNull
        public final ProfileDataBuilder setUsername(@Nullable String username) {
            this.username = username;
            return this;
        }
    }

    @Nullable
    public final List<Address> getAddresses() {
        return this.addresses;
    }

    @Nullable
    public final String getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    public final String getCharacterVal() {
        return this.characterVal;
    }

    @Nullable
    public final String getCommunicationPreference() {
        return this.communicationPreference;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getEmailVerified() {
        return this.emailVerified;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final LoginType getLoginType() {
        return this.loginType;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final List<Phone> getPhones() {
        return this.phones;
    }

    @Nullable
    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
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
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }
}
