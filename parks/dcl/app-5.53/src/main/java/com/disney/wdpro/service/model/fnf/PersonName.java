package com.disney.wdpro.service.model.fnf;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonName.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0014B9\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0002\u0010\nB\u000f\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/PersonName;", "Ljava/io/Serializable;", "title", "", "firstName", "middleName", "lastName", "suffix", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "name", "(Lcom/disney/wdpro/service/model/fnf/PersonName;)V", "builder", "Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "(Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getMiddleName", "getSuffix", "getTitle", "Builder", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class PersonName implements Serializable {
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final String suffix;
    private final String title;

    public final String getTitle() {
        return this.title;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public PersonName(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.firstName = str2;
        this.middleName = str3;
        this.lastName = str4;
        this.suffix = str5;
    }

    public PersonName(PersonName personName) {
        Intrinsics.checkNotNullParameter(personName, "name");
        this.title = personName.title;
        this.firstName = personName.firstName;
        this.middleName = personName.middleName;
        this.lastName = personName.lastName;
        this.suffix = personName.suffix;
    }

    public PersonName(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.title = builder.getTitle();
        this.firstName = builder.getFirstName();
        this.middleName = builder.getMiddleName();
        this.lastName = builder.getLastName();
        this.suffix = builder.getSuffix();
    }

    /* JADX INFO: compiled from: PersonName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "", "()V", "firstName", "", "getFirstName$profile_services_release", "()Ljava/lang/String;", "setFirstName$profile_services_release", "(Ljava/lang/String;)V", "lastName", "getLastName$profile_services_release", "setLastName$profile_services_release", "middleName", "getMiddleName$profile_services_release", "setMiddleName$profile_services_release", "suffix", "getSuffix$profile_services_release", "setSuffix$profile_services_release", "title", "getTitle$profile_services_release", "setTitle$profile_services_release", "setFirstName", "setLastName", "setMiddleName", "setSuffix", "setTitle", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static class Builder {
        private String firstName;
        private String lastName;
        private String middleName;
        private String suffix;
        private String title;

        /* JADX INFO: renamed from: getTitle$profile_services_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final void setTitle$profile_services_release(String str) {
            this.title = str;
        }

        /* JADX INFO: renamed from: getFirstName$profile_services_release, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        public final void setFirstName$profile_services_release(String str) {
            this.firstName = str;
        }

        /* JADX INFO: renamed from: getMiddleName$profile_services_release, reason: from getter */
        public final String getMiddleName() {
            return this.middleName;
        }

        public final void setMiddleName$profile_services_release(String str) {
            this.middleName = str;
        }

        /* JADX INFO: renamed from: getLastName$profile_services_release, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        public final void setLastName$profile_services_release(String str) {
            this.lastName = str;
        }

        /* JADX INFO: renamed from: getSuffix$profile_services_release, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }

        public final void setSuffix$profile_services_release(String str) {
            this.suffix = str;
        }

        public final Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public final Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public final Builder setMiddleName(String middleName) {
            this.middleName = middleName;
            return this;
        }

        public final Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public final Builder setSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }
    }
}
