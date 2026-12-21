package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.id.android.Guest;
import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileGuestBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0005\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/service/model/ProfileGuestBody;", "Lcom/disney/wdpro/service/model/GuestBody;", "Ljava/io/Serializable;", "()V", com.disney.id.android.Profile.ADDRESSES, "", "Lcom/disney/wdpro/service/model/Address;", "getAddresses", "()Ljava/util/List;", "countryCode", "", "getCountryCode", "()Ljava/lang/String;", Guest.ETAG, "legalAssertions", "Lcom/google/common/base/Optional;", "profileData", "Lcom/disney/wdpro/service/model/ProfileData;", "subscriptions", "Lcom/disney/wdpro/service/model/Subscription;", "ProfileGuestBodyBuilder", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileGuestBody implements GuestBody, Serializable {
    private String etag;
    private Optional<List<String>> legalAssertions;

    @SerializedName(Guest.PROFILE)
    private ProfileData profileData;

    @SerializedName("marketing")
    private Optional<List<Subscription>> subscriptions;

    public /* synthetic */ ProfileGuestBody(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProfileGuestBody() {
    }

    public final List<Address> getAddresses() {
        ProfileData profileData = this.profileData;
        Intrinsics.checkNotNull(profileData);
        return profileData.getAddresses();
    }

    public final String getCountryCode() {
        ProfileData profileData = this.profileData;
        Intrinsics.checkNotNull(profileData);
        return profileData.getCountryCode();
    }

    /* JADX INFO: compiled from: ProfileGuestBody.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\tJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0006J\u0014\u0010!\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\tJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0006J\u0016\u0010$\u001a\u00020\u00002\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\tJ\u0014\u0010'\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\tJ\u0010\u0010(\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0006J\u0010\u0010*\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0006J\u0010\u0010,\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/service/model/ProfileGuestBody$ProfileGuestBodyBuilder;", "", Guest.PROFILE, "Lcom/disney/wdpro/service/model/Profile;", "(Lcom/disney/wdpro/service/model/Profile;)V", Guest.ETAG, "", "legalAssertions", "Lcom/google/common/base/Optional;", "", "profileDataBuilder", "Lcom/disney/wdpro/service/model/ProfileData$ProfileDataBuilder;", "subscriptions", "Lcom/disney/wdpro/service/model/Subscription;", "build", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "setAddresses", com.disney.id.android.Profile.ADDRESSES, "Lcom/disney/wdpro/service/model/Address;", "setCountryCode", "countryCode", "setDateOfBirth", "dateOfBirth", "setEmail", "email", "setFirstName", "firstName", "setGender", "gender", "setLanguagePreference", "languagePreference", "setLastName", "lastName", "setLegalAssertions", "setMiddleName", "middleName", "setPhones", com.disney.id.android.Profile.PHONES, "Lcom/disney/wdpro/service/model/Phone;", "setSubscriptions", "setSuffix", "suffix", "setTitle", "title", "setUsername", C4Replicator.REPLICATOR_AUTH_USER_NAME, "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ProfileGuestBodyBuilder {
        private final String etag;
        private Optional<List<String>> legalAssertions;
        private final ProfileData.ProfileDataBuilder profileDataBuilder;
        private Optional<List<Subscription>> subscriptions;

        public ProfileGuestBodyBuilder(Profile profile) {
            Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
            String etag = profile.getEtag();
            Intrinsics.checkNotNull(etag);
            this.etag = etag;
            this.profileDataBuilder = new ProfileData.ProfileDataBuilder();
        }

        public final ProfileGuestBodyBuilder setGender(String gender) {
            this.profileDataBuilder.setGender(gender);
            return this;
        }

        public final ProfileGuestBodyBuilder setDateOfBirth(String dateOfBirth) {
            this.profileDataBuilder.setDateOfBirth(dateOfBirth);
            return this;
        }

        public final ProfileGuestBodyBuilder setEmail(String email) {
            this.profileDataBuilder.setEmail(email);
            return this;
        }

        public final ProfileGuestBodyBuilder setTitle(String title) {
            this.profileDataBuilder.setTitle(title);
            return this;
        }

        public final ProfileGuestBodyBuilder setFirstName(String firstName) {
            this.profileDataBuilder.setFirstName(firstName);
            return this;
        }

        public final ProfileGuestBodyBuilder setMiddleName(String middleName) {
            this.profileDataBuilder.setMiddleName(middleName);
            return this;
        }

        public final ProfileGuestBodyBuilder setLastName(String lastName) {
            this.profileDataBuilder.setLastName(lastName);
            return this;
        }

        public final ProfileGuestBodyBuilder setSuffix(String suffix) {
            this.profileDataBuilder.setSuffix(suffix);
            return this;
        }

        public final ProfileGuestBodyBuilder setAddresses(List<Address> addresses) {
            this.profileDataBuilder.setAddresses(addresses);
            return this;
        }

        public final ProfileGuestBodyBuilder setPhones(List<Phone> phones) {
            this.profileDataBuilder.setPhones(phones);
            return this;
        }

        public final ProfileGuestBodyBuilder setSubscriptions(List<Subscription> subscriptions) {
            Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
            if (!subscriptions.isEmpty()) {
                this.subscriptions = Optional.fromNullable(subscriptions);
            }
            return this;
        }

        public final ProfileGuestBodyBuilder setLegalAssertions(List<String> legalAssertions) {
            Intrinsics.checkNotNullParameter(legalAssertions, "legalAssertions");
            if (!legalAssertions.isEmpty()) {
                this.legalAssertions = Optional.fromNullable(legalAssertions);
            }
            return this;
        }

        public final ProfileGuestBodyBuilder setUsername(String username) {
            this.profileDataBuilder.setUsername(username);
            return this;
        }

        public final ProfileGuestBodyBuilder setCountryCode(String countryCode) {
            this.profileDataBuilder.setCountryCode(countryCode);
            return this;
        }

        public final ProfileGuestBodyBuilder setLanguagePreference(String languagePreference) {
            this.profileDataBuilder.setLanguagePreference(languagePreference);
            return this;
        }

        public final ProfileGuestBody build() {
            ProfileGuestBody profileGuestBody = new ProfileGuestBody(null);
            profileGuestBody.etag = this.etag;
            profileGuestBody.profileData = this.profileDataBuilder.build();
            profileGuestBody.subscriptions = this.subscriptions;
            profileGuestBody.legalAssertions = this.legalAssertions;
            return profileGuestBody;
        }
    }
}
