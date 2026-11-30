package com.disney.wdpro.service.model;

import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.disney.wdpro.service.business.APIConstants;
import java.io.IOException;
import java.io.Serializable;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0002#$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b \u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "<init>", "(Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;)V", "modelVersion", "", "xid", "", "getXid", "()Ljava/lang/String;", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "getAvatar", "()Lcom/disney/wdpro/service/model/Avatar;", "setAvatar", "(Lcom/disney/wdpro/service/model/Avatar;)V", "countryCodeDetected", "getCountryCodeDetected", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getCompactAffiliationsSubtypes", "()Ljava/util/EnumSet;", "setCompactAffiliationsSubtypes", "(Ljava/util/EnumSet;)V", APIConstants.UrlParams.REGION, "getRegion", "formattedXid", "getFormattedXid", "isCurrentVersion", "", "()Z", "Builder", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserMinimumProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserMinimumProfile.kt\ncom/disney/wdpro/service/model/UserMinimumProfile\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,110:1\n488#2,11:111\n*S KotlinDebug\n*F\n+ 1 UserMinimumProfile.kt\ncom/disney/wdpro/service/model/UserMinimumProfile\n*L\n51#1:111,11\n*E\n"})
public final class UserMinimumProfile extends UserBaseProfile implements Serializable {
    private static final int MODEL_VERSION = 1;

    @Nullable
    private Avatar avatar;

    @Nullable
    private EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes;

    @Nullable
    private final String countryCodeDetected;
    private final int modelVersion;

    @Nullable
    private final String region;

    @Nullable
    private final String xid;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0016\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile$Builder;", "<init>", "()V", "xid", "", "getXid$profile_services_release", "()Ljava/lang/String;", "setXid$profile_services_release", "(Ljava/lang/String;)V", "avatar", "Lcom/disney/wdpro/service/model/Avatar;", "getAvatar$profile_services_release", "()Lcom/disney/wdpro/service/model/Avatar;", "setAvatar$profile_services_release", "(Lcom/disney/wdpro/service/model/Avatar;)V", "countryCodeDetected", "getCountryCodeDetected$profile_services_release", "setCountryCodeDetected$profile_services_release", APIConstants.UrlParams.REGION, "getRegion$profile_services_release", "setRegion$profile_services_release", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getCompactAffiliationsSubtypes$profile_services_release", "()Ljava/util/EnumSet;", "setCompactAffiliationsSubtypes$profile_services_release", "(Ljava/util/EnumSet;)V", "build", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "code", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends UserBaseProfile.Builder<Builder> {

        @Nullable
        private Avatar avatar;

        @Nullable
        private EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes;

        @Nullable
        private String countryCodeDetected;

        @Nullable
        private String region;

        @Nullable
        private String xid;

        @NotNull
        public final Builder avatar(@Nullable Avatar avatar) {
            this.avatar = avatar;
            return this;
        }

        @NotNull
        public final Builder compactAffiliationsSubtypes(@NotNull EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes) {
            Intrinsics.checkNotNullParameter(compactAffiliationsSubtypes, AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD);
            this.compactAffiliationsSubtypes = compactAffiliationsSubtypes;
            return this;
        }

        @NotNull
        public final Builder countryCodeDetected(@Nullable String code) {
            this.countryCodeDetected = code;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: getAvatar$profile_services_release, reason: from getter */
        public final Avatar getAvatar() {
            return this.avatar;
        }

        @Nullable
        public final EnumSet<Affiliations.Affiliation.AffiliationType> getCompactAffiliationsSubtypes$profile_services_release() {
            return this.compactAffiliationsSubtypes;
        }

        @Nullable
        /* JADX INFO: renamed from: getCountryCodeDetected$profile_services_release, reason: from getter */
        public final String getCountryCodeDetected() {
            return this.countryCodeDetected;
        }

        @Nullable
        /* JADX INFO: renamed from: getRegion$profile_services_release, reason: from getter */
        public final String getRegion() {
            return this.region;
        }

        @Nullable
        /* JADX INFO: renamed from: getXid$profile_services_release, reason: from getter */
        public final String getXid() {
            return this.xid;
        }

        @NotNull
        public final Builder region(@Nullable String code) {
            this.region = code;
            return this;
        }

        public final void setAvatar$profile_services_release(@Nullable Avatar avatar) {
            this.avatar = avatar;
        }

        public final void setCompactAffiliationsSubtypes$profile_services_release(@Nullable EnumSet<Affiliations.Affiliation.AffiliationType> enumSet) {
            this.compactAffiliationsSubtypes = enumSet;
        }

        public final void setCountryCodeDetected$profile_services_release(@Nullable String str) {
            this.countryCodeDetected = str;
        }

        public final void setRegion$profile_services_release(@Nullable String str) {
            this.region = str;
        }

        public final void setXid$profile_services_release(@Nullable String str) {
            this.xid = str;
        }

        @NotNull
        public final Builder xid(@Nullable String xid) {
            this.xid = xid;
            return this;
        }

        @NotNull
        public UserMinimumProfile build() {
            return new UserMinimumProfile(this, null);
        }
    }

    public /* synthetic */ UserMinimumProfile(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public final Avatar getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final EnumSet<Affiliations.Affiliation.AffiliationType> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    @Nullable
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    @Nullable
    public final String getFormattedXid() throws IOException {
        String str = this.xid;
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('-' != cCharAt) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    public final boolean isCurrentVersion() {
        return 1 == this.modelVersion;
    }

    public final void setAvatar(@Nullable Avatar avatar) {
        this.avatar = avatar;
    }

    public final void setCompactAffiliationsSubtypes(@Nullable EnumSet<Affiliations.Affiliation.AffiliationType> enumSet) {
        this.compactAffiliationsSubtypes = enumSet;
    }

    private UserMinimumProfile(Builder builder) {
        super(builder);
        this.modelVersion = 1;
        this.xid = builder.getXid();
        this.avatar = builder.getAvatar();
        this.countryCodeDetected = builder.getCountryCodeDetected();
        this.region = builder.getRegion();
        this.compactAffiliationsSubtypes = builder.getCompactAffiliationsSubtypes$profile_services_release();
    }
}
