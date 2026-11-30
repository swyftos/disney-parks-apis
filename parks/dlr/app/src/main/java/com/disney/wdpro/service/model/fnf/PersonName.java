package com.disney.wdpro.service.model.fnf;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0015B;\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/PersonName;", "Ljava/io/Serializable;", CBSpecialEventsConstants.TITLE, "", Constants.FIRST_NAME, "middleName", Constants.LAST_NAME, "suffix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "(Lcom/disney/wdpro/service/model/fnf/PersonName;)V", "builder", "Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "(Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;)V", "getTitle", "()Ljava/lang/String;", "getFirstName", "getMiddleName", "getLastName", "getSuffix", "Builder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonName implements Serializable {

    @Nullable
    private final String firstName;

    @Nullable
    private final String lastName;

    @Nullable
    private final String middleName;

    @Nullable
    private final String suffix;

    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "", "<init>", "()V", CBSpecialEventsConstants.TITLE, "", "getTitle$profile_services_release", "()Ljava/lang/String;", "setTitle$profile_services_release", "(Ljava/lang/String;)V", Constants.FIRST_NAME, "getFirstName$profile_services_release", "setFirstName$profile_services_release", "middleName", "getMiddleName$profile_services_release", "setMiddleName$profile_services_release", Constants.LAST_NAME, "getLastName$profile_services_release", "setLastName$profile_services_release", "suffix", "getSuffix$profile_services_release", "setSuffix$profile_services_release", "setTitle", "setFirstName", "setMiddleName", "setLastName", "setSuffix", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class Builder {

        @Nullable
        private String firstName;

        @Nullable
        private String lastName;

        @Nullable
        private String middleName;

        @Nullable
        private String suffix;

        @Nullable
        private String title;

        @Nullable
        /* JADX INFO: renamed from: getFirstName$profile_services_release, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        /* JADX INFO: renamed from: getLastName$profile_services_release, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        /* JADX INFO: renamed from: getMiddleName$profile_services_release, reason: from getter */
        public final String getMiddleName() {
            return this.middleName;
        }

        @Nullable
        /* JADX INFO: renamed from: getSuffix$profile_services_release, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        /* JADX INFO: renamed from: getTitle$profile_services_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Builder setFirstName(@Nullable String firstName) {
            this.firstName = firstName;
            return this;
        }

        public final void setFirstName$profile_services_release(@Nullable String str) {
            this.firstName = str;
        }

        @NotNull
        public final Builder setLastName(@Nullable String lastName) {
            this.lastName = lastName;
            return this;
        }

        public final void setLastName$profile_services_release(@Nullable String str) {
            this.lastName = str;
        }

        @NotNull
        public final Builder setMiddleName(@Nullable String middleName) {
            this.middleName = middleName;
            return this;
        }

        public final void setMiddleName$profile_services_release(@Nullable String str) {
            this.middleName = str;
        }

        @NotNull
        public final Builder setSuffix(@Nullable String suffix) {
            this.suffix = suffix;
            return this;
        }

        public final void setSuffix$profile_services_release(@Nullable String str) {
            this.suffix = str;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            this.title = title;
            return this;
        }

        public final void setTitle$profile_services_release(@Nullable String str) {
            this.title = str;
        }
    }

    public PersonName(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.title = str;
        this.firstName = str2;
        this.middleName = str3;
        this.lastName = str4;
        this.suffix = str5;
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
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public PersonName(@NotNull PersonName personName) {
        Intrinsics.checkNotNullParameter(personName, APIConstants.JsonKeys.NAME);
        this.title = personName.title;
        this.firstName = personName.firstName;
        this.middleName = personName.middleName;
        this.lastName = personName.lastName;
        this.suffix = personName.suffix;
    }

    public PersonName(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.title = builder.getTitle();
        this.firstName = builder.getFirstName();
        this.middleName = builder.getMiddleName();
        this.lastName = builder.getLastName();
        this.suffix = builder.getSuffix();
    }
}
