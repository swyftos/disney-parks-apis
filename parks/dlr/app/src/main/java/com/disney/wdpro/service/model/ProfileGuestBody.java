package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR&\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileGuestBody;", "Lcom/disney/wdpro/service/model/GuestBody;", "Ljava/io/Serializable;", "<init>", "()V", "", "etag", "Ljava/lang/String;", "Lcom/disney/wdpro/service/model/ProfileData;", "profileData", "Lcom/disney/wdpro/service/model/ProfileData;", "Lcom/google/common/base/p;", "", "Lcom/disney/wdpro/service/model/Subscription;", "subscriptions", "Lcom/google/common/base/p;", "legalAssertions", "Lcom/disney/wdpro/service/model/Address;", "getAddresses", "()Ljava/util/List;", APIConstants.JsonKeys.ADDRESSES, "getCountryCode", "()Ljava/lang/String;", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "ProfileGuestBodyBuilder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileGuestBody implements GuestBody, Serializable {

    @Nullable
    private String etag;

    @Nullable
    private p<List<String>> legalAssertions;

    @SerializedName("profile")
    @Nullable
    private ProfileData profileData;

    @SerializedName("marketing")
    @Nullable
    private p<List<Subscription>> subscriptions;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001b\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00002\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0018¢\u0006\u0004\b\u001f\u0010\u001cJ\u001b\u0010\"\u001a\u00020\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0018¢\u0006\u0004\b\"\u0010\u001cJ\u001b\u0010$\u001a\u00020\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\tJ\u0017\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010\tJ\u0017\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010\tJ\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R&\u0010!\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0018\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00104R&\u0010#\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0018\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileGuestBody$ProfileGuestBodyBuilder;", "", "Lcom/disney/wdpro/service/model/Profile;", "profile", "<init>", "(Lcom/disney/wdpro/service/model/Profile;)V", "", "gender", "setGender", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/ProfileGuestBody$ProfileGuestBodyBuilder;", "dateOfBirth", "setDateOfBirth", "email", "setEmail", CBSpecialEventsConstants.TITLE, "setTitle", Constants.FIRST_NAME, "setFirstName", "middleName", "setMiddleName", Constants.LAST_NAME, "setLastName", "suffix", "setSuffix", "", "Lcom/disney/wdpro/service/model/Address;", APIConstants.JsonKeys.ADDRESSES, "setAddresses", "(Ljava/util/List;)Lcom/disney/wdpro/service/model/ProfileGuestBody$ProfileGuestBodyBuilder;", "Lcom/disney/wdpro/service/model/Phone;", APIConstants.JsonKeys.PHONES, "setPhones", "Lcom/disney/wdpro/service/model/Subscription;", "subscriptions", "setSubscriptions", "legalAssertions", "setLegalAssertions", "username", "setUsername", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "setCountryCode", "languagePreference", "setLanguagePreference", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "build", "()Lcom/disney/wdpro/service/model/ProfileGuestBody;", "Lcom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder;", "profileDataBuilder", "Lcom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder;", "etag", "Ljava/lang/String;", "Lcom/google/common/base/p;", "Lcom/google/common/base/p;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileGuestBodyBuilder {

        @NotNull
        private final String etag;

        @Nullable
        private p<List<String>> legalAssertions;

        @NotNull
        private final ProfileData.ProfileDataBuilder profileDataBuilder;

        @Nullable
        private p<List<Subscription>> subscriptions;

        public ProfileGuestBodyBuilder(@NotNull Profile profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            String etag = profile.getEtag();
            Intrinsics.checkNotNull(etag);
            this.etag = etag;
            this.profileDataBuilder = new ProfileData.ProfileDataBuilder();
        }

        @NotNull
        public final ProfileGuestBody build() {
            ProfileGuestBody profileGuestBody = new ProfileGuestBody(null);
            profileGuestBody.etag = this.etag;
            profileGuestBody.profileData = this.profileDataBuilder.build();
            profileGuestBody.subscriptions = this.subscriptions;
            profileGuestBody.legalAssertions = this.legalAssertions;
            return profileGuestBody;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setAddresses(@Nullable List<Address> addresses) {
            this.profileDataBuilder.setAddresses(addresses);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setCountryCode(@Nullable String countryCode) {
            this.profileDataBuilder.setCountryCode(countryCode);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setDateOfBirth(@Nullable String dateOfBirth) {
            this.profileDataBuilder.setDateOfBirth(dateOfBirth);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setEmail(@Nullable String email) {
            this.profileDataBuilder.setEmail(email);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setFirstName(@Nullable String firstName) {
            this.profileDataBuilder.setFirstName(firstName);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setGender(@Nullable String gender) {
            this.profileDataBuilder.setGender(gender);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setLanguagePreference(@Nullable String languagePreference) {
            this.profileDataBuilder.setLanguagePreference(languagePreference);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setLastName(@Nullable String lastName) {
            this.profileDataBuilder.setLastName(lastName);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setLegalAssertions(@NotNull List<String> legalAssertions) {
            Intrinsics.checkNotNullParameter(legalAssertions, "legalAssertions");
            if (!legalAssertions.isEmpty()) {
                this.legalAssertions = p.b(legalAssertions);
            }
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setMiddleName(@Nullable String middleName) {
            this.profileDataBuilder.setMiddleName(middleName);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setPhones(@Nullable List<Phone> phones) {
            this.profileDataBuilder.setPhones(phones);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setSubscriptions(@NotNull List<Subscription> subscriptions) {
            Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
            if (!subscriptions.isEmpty()) {
                this.subscriptions = p.b(subscriptions);
            }
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setSuffix(@Nullable String suffix) {
            this.profileDataBuilder.setSuffix(suffix);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setTitle(@Nullable String title) {
            this.profileDataBuilder.setTitle(title);
            return this;
        }

        @NotNull
        public final ProfileGuestBodyBuilder setUsername(@Nullable String username) {
            this.profileDataBuilder.setUsername(username);
            return this;
        }
    }

    public /* synthetic */ ProfileGuestBody(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final List<Address> getAddresses() {
        ProfileData profileData = this.profileData;
        Intrinsics.checkNotNull(profileData);
        return profileData.getAddresses();
    }

    @Nullable
    public final String getCountryCode() {
        ProfileData profileData = this.profileData;
        Intrinsics.checkNotNull(profileData);
        return profileData.getCountryCode();
    }

    private ProfileGuestBody() {
    }
}
