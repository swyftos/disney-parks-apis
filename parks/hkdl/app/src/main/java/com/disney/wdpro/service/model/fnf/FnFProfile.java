package com.disney.wdpro.service.model.fnf;

import com.disney.wdpro.service.model.Gender;
import com.disney.wdpro.service.model.GuestIdentifier;
import com.disney.wdpro.service.model.GuestType;
import com.disney.wdpro.service.utils.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FnFProfile;", "Lcom/disney/wdpro/service/model/fnf/PersonName;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/service/model/fnf/FnFProfile$Builder;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/FnFProfile$Builder;)V", "gender", "Lcom/disney/wdpro/service/model/Gender;", "getGender", "()Lcom/disney/wdpro/service/model/Gender;", Constants.AGE, "", "getAge", "()Ljava/lang/String;", "dateOfBirth", "getDateOfBirth", "guestType", "Lcom/disney/wdpro/service/model/GuestType;", "getGuestType", "()Lcom/disney/wdpro/service/model/GuestType;", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "getGuestIdentifiers", "Builder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnFProfile extends PersonName implements Serializable {
    private final String age;
    private final String dateOfBirth;
    private final Gender gender;
    private final List<GuestIdentifier> guestIdentifiers;
    private final GuestType guestType;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010#\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0016\u0010$\u001a\u00020\u00002\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FnFProfile$Builder;", "Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "<init>", "()V", Constants.AGE, "", "getAge$profile_services_release", "()Ljava/lang/String;", "setAge$profile_services_release", "(Ljava/lang/String;)V", "dateOfBirth", "getDateOfBirth$profile_services_release", "setDateOfBirth$profile_services_release", "gender", "Lcom/disney/wdpro/service/model/Gender;", "getGender$profile_services_release", "()Lcom/disney/wdpro/service/model/Gender;", "setGender$profile_services_release", "(Lcom/disney/wdpro/service/model/Gender;)V", "guestType", "Lcom/disney/wdpro/service/model/GuestType;", "getGuestType$profile_services_release", "()Lcom/disney/wdpro/service/model/GuestType;", "setGuestType$profile_services_release", "(Lcom/disney/wdpro/service/model/GuestType;)V", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "getGuestIdentifiers$profile_services_release", "()Ljava/util/List;", "setGuestIdentifiers$profile_services_release", "(Ljava/util/List;)V", "setAge", "setDateOfBirth", "setGender", "setGuestType", "setGuestIdentifiers", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends PersonName.Builder {
        private String age;
        private String dateOfBirth;
        private Gender gender;
        private List<GuestIdentifier> guestIdentifiers;
        private GuestType guestType;

        /* JADX INFO: renamed from: getAge$profile_services_release, reason: from getter */
        public final String getAge() {
            return this.age;
        }

        /* JADX INFO: renamed from: getDateOfBirth$profile_services_release, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        /* JADX INFO: renamed from: getGender$profile_services_release, reason: from getter */
        public final Gender getGender() {
            return this.gender;
        }

        public final List<GuestIdentifier> getGuestIdentifiers$profile_services_release() {
            return this.guestIdentifiers;
        }

        /* JADX INFO: renamed from: getGuestType$profile_services_release, reason: from getter */
        public final GuestType getGuestType() {
            return this.guestType;
        }

        public final Builder setAge(String age) {
            this.age = age;
            return this;
        }

        public final void setAge$profile_services_release(String str) {
            this.age = str;
        }

        public final Builder setDateOfBirth(String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public final void setDateOfBirth$profile_services_release(String str) {
            this.dateOfBirth = str;
        }

        public final Builder setGender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public final void setGender$profile_services_release(Gender gender) {
            this.gender = gender;
        }

        public final Builder setGuestIdentifiers(List<GuestIdentifier> guestIdentifiers) {
            this.guestIdentifiers = guestIdentifiers;
            return this;
        }

        public final void setGuestIdentifiers$profile_services_release(List<GuestIdentifier> list) {
            this.guestIdentifiers = list;
        }

        public final Builder setGuestType(GuestType guestType) {
            this.guestType = guestType;
            return this;
        }

        public final void setGuestType$profile_services_release(GuestType guestType) {
            this.guestType = guestType;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FnFProfile(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.gender = builder.getGender();
        this.age = builder.getAge();
        this.dateOfBirth = builder.getDateOfBirth();
        this.guestType = builder.getGuestType();
        this.guestIdentifiers = builder.getGuestIdentifiers$profile_services_release();
    }

    public final String getAge() {
        return this.age;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final Gender getGender() {
        return this.gender;
    }

    public final List<GuestIdentifier> getGuestIdentifiers() {
        List<GuestIdentifier> list = this.guestIdentifiers;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final GuestType getGuestType() {
        return this.guestType;
    }
}
