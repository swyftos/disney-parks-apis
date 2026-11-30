package com.disney.wdpro.service.model;

import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010;\u001a\u00020<R\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\rR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\rR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0019\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0019\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b+\u0010(R\u0013\u0010,\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u0013\u0010.\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b/\u0010\rR\u0019\u00100\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b2\u0010(R\u0013\u00103\u001a\u0004\u0018\u0001048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0013\u00107\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b8\u0010\rR\u0013\u00109\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b:\u0010\r¨\u0006>"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileResponse;", "Ljava/io/Serializable;", "<init>", "()V", "data", "Lcom/disney/wdpro/service/model/ProfileResponse$DataResponse;", "error", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "getError", "()Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "etag", "", "getEtag", "()Ljava/lang/String;", "userName", "getUserName", "dateOfBirth", "getDateOfBirth", "gender", "getGender", "loginType", "Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "getLoginType", "()Lcom/disney/wdpro/service/model/ProfileData$LoginType;", "email", "getEmail", "languagePreference", "getLanguagePreference", "status", "getStatus", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getCountryCode", "name", "Lcom/disney/wdpro/service/model/PersonName;", "getName", "()Lcom/disney/wdpro/service/model/PersonName;", APIConstants.JsonKeys.ADDRESSES, "", "Lcom/disney/wdpro/service/model/Address;", "getAddresses", "()Ljava/util/List;", APIConstants.JsonKeys.PHONES, "Lcom/disney/wdpro/service/model/Phone;", "getPhones", "registrationDate", "getRegistrationDate", "swid", "getSwid", "subscriptions", "Lcom/disney/wdpro/service/model/Subscription;", "getSubscriptions", "ageBand", "Lcom/disney/wdpro/service/model/AgeBand;", "getAgeBand", "()Lcom/disney/wdpro/service/model/AgeBand;", "communicationPreference", "getCommunicationPreference", "characterVal", "getCharacterVal", "toUserBaseProfile", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "DataResponse", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileResponse.kt\ncom/disney/wdpro/service/model/ProfileResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class ProfileResponse implements Serializable {

    @Nullable
    private final DataResponse data;

    @Nullable
    private final ServiceError error;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileResponse$DataResponse;", "", "<init>", "(Lcom/disney/wdpro/service/model/ProfileResponse;)V", "etag", "", "getEtag", "()Ljava/lang/String;", "profile", "Lcom/disney/wdpro/service/model/ProfileData;", "getProfile", "()Lcom/disney/wdpro/service/model/ProfileData;", "subscriptions", "", "Lcom/disney/wdpro/service/model/Subscription;", "getSubscriptions", "()Ljava/util/List;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class DataResponse {

        @Nullable
        private final String etag;

        @Nullable
        private final ProfileData profile;

        @SerializedName("marketing")
        @Nullable
        private final List<Subscription> subscriptions;

        public DataResponse() {
        }

        @Nullable
        public final String getEtag() {
            return this.etag;
        }

        @Nullable
        public final ProfileData getProfile() {
            return this.profile;
        }

        @Nullable
        public final List<Subscription> getSubscriptions() {
            return this.subscriptions;
        }
    }

    @Nullable
    public final List<Address> getAddresses() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getAddresses();
    }

    @Nullable
    public final AgeBand getAgeBand() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return AgeBand.INSTANCE.getValueOf(profile.getAgeBand());
    }

    @Nullable
    public final String getCharacterVal() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getCharacterVal();
    }

    @Nullable
    public final String getCommunicationPreference() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getCommunicationPreference();
    }

    @Nullable
    public final String getCountryCode() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getCountryCode();
    }

    @Nullable
    public final String getDateOfBirth() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getDateOfBirth();
    }

    @Nullable
    public final String getEmail() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getEmail();
    }

    @Nullable
    public final ServiceError getError() {
        return this.error;
    }

    @Nullable
    public final String getEtag() {
        DataResponse dataResponse = this.data;
        if (dataResponse != null) {
            return dataResponse.getEtag();
        }
        return null;
    }

    @Nullable
    public final String getGender() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getGender();
    }

    @Nullable
    public final String getLanguagePreference() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getLanguagePreference();
    }

    @Nullable
    public final ProfileData.LoginType getLoginType() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getLoginType();
    }

    @NotNull
    public final PersonName getName() {
        ProfileData profile;
        ProfileData profile2;
        ProfileData profile3;
        ProfileData profile4;
        ProfileData profile5;
        DataResponse dataResponse = this.data;
        String suffix = null;
        String title = (dataResponse == null || (profile5 = dataResponse.getProfile()) == null) ? null : profile5.getTitle();
        DataResponse dataResponse2 = this.data;
        String firstName = (dataResponse2 == null || (profile4 = dataResponse2.getProfile()) == null) ? null : profile4.getFirstName();
        DataResponse dataResponse3 = this.data;
        String middleName = (dataResponse3 == null || (profile3 = dataResponse3.getProfile()) == null) ? null : profile3.getMiddleName();
        DataResponse dataResponse4 = this.data;
        String lastName = (dataResponse4 == null || (profile2 = dataResponse4.getProfile()) == null) ? null : profile2.getLastName();
        DataResponse dataResponse5 = this.data;
        if (dataResponse5 != null && (profile = dataResponse5.getProfile()) != null) {
            suffix = profile.getSuffix();
        }
        return new PersonName(title, firstName, middleName, lastName, suffix);
    }

    @Nullable
    public final List<Phone> getPhones() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getPhones();
    }

    @Nullable
    public final String getRegistrationDate() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getRegistrationDate();
    }

    @Nullable
    public final String getStatus() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getStatus();
    }

    @Nullable
    public final List<Subscription> getSubscriptions() {
        DataResponse dataResponse = this.data;
        if (dataResponse != null) {
            return dataResponse.getSubscriptions();
        }
        return null;
    }

    @Nullable
    public final String getSwid() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getSwid();
    }

    @Nullable
    public final String getUserName() {
        ProfileData profile;
        DataResponse dataResponse = this.data;
        if (dataResponse == null || (profile = dataResponse.getProfile()) == null) {
            return null;
        }
        return profile.getUsername();
    }

    @NotNull
    public final UserBaseProfile toUserBaseProfile() {
        return new UserBaseProfile.Builder().swid(getSwid()).title((String) getName().getTitle().h()).firstName((String) getName().getFirstName().h()).middleName((String) getName().getMiddleName().h()).lastName((String) getName().getLastName().h()).suffix((String) getName().getSuffix().h()).adult(AgeBand.ADULT == getAgeBand()).characterVal(getCharacterVal()).build();
    }
}
