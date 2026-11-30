package com.disney.wdpro.profile_ui.model.adapter_items;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.RecyclerViewConstants;
import com.disney.wdpro.profile_ui.utils.StringUtils;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.base.k;
import com.google.common.base.p;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007B\u0013\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001eR(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/service/model/PersonName;", "personName", "<init>", "(Lcom/disney/wdpro/service/model/PersonName;)V", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)V", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "profileName", "(Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;)V", "", "getViewType", "()I", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "firstName", "getFirstName", "middleName", "getMiddleName", "lastName", "getLastName", "suffix", "getSuffix", "userFullName", "getUserFullName", "setUserFullName", "(Ljava/lang/String;)V", "avatarURL", "getAvatarURL", "setAvatarURL", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "listAffiliations", "Ljava/util/List;", "getListAffiliations", "()Ljava/util/List;", "setListAffiliations", "(Ljava/util/List;)V", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MembershipsAndPassesItem implements g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String avatarURL;

    @Nullable
    private final String firstName;

    @Nullable
    private final String lastName;

    @NotNull
    private List<AffiliationItem> listAffiliations;

    @Nullable
    private final String middleName;

    @Nullable
    private final String suffix;

    @Nullable
    private final String title;

    @Nullable
    private String userFullName;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "affiliation", "Lcom/disney/wdpro/commons/x;", "time", "", "expirationDateString", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/google/common/base/k;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "transformAffiliationForModel", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/profile_ui/MEPConfig;)Lcom/google/common/base/k;", "fromAffiliationToAffiliationItem", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation;Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/profile_ui/MEPConfig;)Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Affiliations.Affiliation.AffiliationType.values().length];
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.CLUB33.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.FL_RESIDENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.CANADA_RESIDENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.TX_RESIDENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.CAL_RESIDENT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.SOCAL_RESIDENT.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.NOCAL_RESIDENT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.BAJA_RESIDENT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.DVC.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.PASSHOLDER.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.CASTAWAYCLUB.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.DISNEY_CARD_MEMBER.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.DISNEY_STREAMING.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.DISNEY_STREAMING_PERKS.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[Affiliations.Affiliation.AffiliationType.D23.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String expirationDateString(Affiliations.Affiliation affiliation, x time) {
            String validityEndDate = affiliation.getValidityEndDate();
            if (validityEndDate != null) {
                return x.g(validityEndDate, time.y(), time.n());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AffiliationItem transformAffiliationForModel$lambda$0(Context context, x xVar, MEPConfig mEPConfig, Affiliations.Affiliation affiliation) {
            Companion companion = MembershipsAndPassesItem.INSTANCE;
            Intrinsics.checkNotNull(affiliation);
            return companion.fromAffiliationToAffiliationItem(affiliation, context, xVar, mEPConfig);
        }

        @Nullable
        public final AffiliationItem fromAffiliationToAffiliationItem(@NotNull Affiliations.Affiliation affiliation, @NotNull Context context, @NotNull x time, @NotNull MEPConfig mepConfig) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            Intrinsics.checkNotNullParameter(affiliation, "affiliation");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
            String affiliationType = affiliation.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType);
            try {
                switch (WhenMappings.$EnumSwitchMapping$0[Affiliations.Affiliation.AffiliationType.valueOf(affiliationType).ordinal()]) {
                    case 1:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.club33_membership_title)), null, null, R.drawable.club33, 12, null);
                    case 2:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.geographic_affiliation_title_florida, new String[0]), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_florida, 8, null);
                    case 3:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_title_canada)), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_canada, 8, null);
                    case 4:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_title_texas)), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_texas, 8, null);
                    case 5:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_title_california)), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_california, 8, null);
                    case 6:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_title_so_california)), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_socal, 8, null);
                    case 7:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_title_no_california)), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_california, 8, null);
                    case 8:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.geographic_affiliation_title_baja_california, new String[0]), ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.geographic_affiliation_description)), null, R.drawable.ic_affiliation_baja, 8, null);
                    case 9:
                        String strAsProfileGlueText = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_vacation_club_title));
                        String memberClubId = affiliation.getMemberClubId();
                        if (memberClubId != null) {
                            str = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_vacation_club_description)) + memberClubId;
                        } else {
                            str = null;
                        }
                        return new AffiliationItem(affiliationType, strAsProfileGlueText, str, null, R.drawable.ic_affiliation_dvc, 8, null);
                    case 10:
                        List sites = affiliation.getSites();
                        Intrinsics.checkNotNull(sites);
                        String strAsProfileGlueText2 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(sites.contains(AnalyticsConstants.APP_DLR) ? R.string.annual_passholder_title_dlr : R.string.annual_passholder_title_wdw));
                        String passName = affiliation.getPassName();
                        String strExpirationDateString = expirationDateString(affiliation, time);
                        if (strExpirationDateString != null) {
                            str2 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.annual_passholder_expires)) + strExpirationDateString;
                        } else {
                            str2 = null;
                        }
                        return new AffiliationItem(affiliationType, strAsProfileGlueText2, passName, str2, R.drawable.ic_affiliation_ap);
                    case RecyclerViewConstants.VIEW_MEMBERSHIPS_AND_PASSES_LINK_MEP_TYPE /* 11 */:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.main_entrance_passholder_title)), null, null, R.drawable.ic_affiliation_mep, 12, null);
                    case RecyclerViewConstants.VIEW_AVATAR_SELECTOR_TYPE /* 12 */:
                        String strAsProfileGlueText3 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.castaway_club_title));
                        String strCapitalizeFirstLetter = StringUtils.capitalizeFirstLetter(affiliation.getLevel());
                        if (strCapitalizeFirstLetter == null) {
                            strCapitalizeFirstLetter = "";
                        }
                        String strReplacePlaceholdersSequential = ProfileGlueTextUtilsKt.replacePlaceholdersSequential(strAsProfileGlueText3, strCapitalizeFirstLetter);
                        String clubId = affiliation.getClubId();
                        if (clubId != null) {
                            str3 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.castaway_club_description)) + clubId;
                        } else {
                            str3 = null;
                        }
                        return new AffiliationItem(affiliationType, strReplacePlaceholdersSequential, str3, null, R.drawable.ic_affiliation_castaway_club, 8, null);
                    case 13:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_visa_cardmember_title)), null, null, R.drawable.ic_affiliation_visa_member, 12, null);
                    case 14:
                        String strAsProfileGlueText4 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_plus_subscriber_title));
                        String strExpirationDateString2 = expirationDateString(affiliation, time);
                        if (strExpirationDateString2 != null) {
                            str4 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.annual_passholder_expires)) + strExpirationDateString2;
                        } else {
                            str4 = null;
                        }
                        return new AffiliationItem(affiliationType, strAsProfileGlueText4, null, str4, R.drawable.disney_plus_logo, 4, null);
                    case 15:
                        String strAsProfileGlueText5 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_plus_perks_title));
                        String strExpirationDateString3 = expirationDateString(affiliation, time);
                        if (strExpirationDateString3 != null) {
                            str5 = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.annual_passholder_expires)) + strExpirationDateString3;
                        } else {
                            str5 = null;
                        }
                        return new AffiliationItem(affiliationType, strAsProfileGlueText5, null, str5, R.drawable.disney_plus_logo, 4, null);
                    case 16:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.disney_d23_title)), null, null, R.drawable.ic_affiliation_d23, 12, null);
                    default:
                        return new AffiliationItem(affiliationType, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, mepConfig.getMepHeaderText(), new String[0]), null, null, R.drawable.default_avatar, 12, null);
                }
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @NotNull
        public final k<Affiliations.Affiliation, AffiliationItem> transformAffiliationForModel(@NotNull final Context context, @NotNull final x time, @NotNull final MEPConfig mepConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
            return new k() { // from class: b50.a
                public final Object apply(Object obj) {
                    return MembershipsAndPassesItem.Companion.transformAffiliationForModel$lambda$0(context, time, mepConfig, (Affiliations.Affiliation) obj);
                }
            };
        }

        private Companion() {
        }
    }

    public MembershipsAndPassesItem(@Nullable PersonName personName) {
        p suffix;
        p lastName;
        p middleName;
        p firstName;
        p title;
        this.listAffiliations = CollectionsKt.emptyList();
        String str = null;
        this.title = (personName == null || (title = personName.getTitle()) == null) ? null : (String) title.g("");
        this.firstName = (personName == null || (firstName = personName.getFirstName()) == null) ? null : (String) firstName.g("");
        this.middleName = (personName == null || (middleName = personName.getMiddleName()) == null) ? null : (String) middleName.g("");
        this.lastName = (personName == null || (lastName = personName.getLastName()) == null) ? null : (String) lastName.g("");
        if (personName != null && (suffix = personName.getSuffix()) != null) {
            str = (String) suffix.g("");
        }
        this.suffix = str;
    }

    @Nullable
    public final String getAvatarURL() {
        return this.avatarURL;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final List<AffiliationItem> getListAffiliations() {
        return this.listAffiliations;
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

    @Nullable
    public final String getUserFullName() {
        return this.userFullName;
    }

    public int getViewType() {
        return 5;
    }

    public final void setAvatarURL(@Nullable String str) {
        this.avatarURL = str;
    }

    public final void setListAffiliations(@NotNull List<AffiliationItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listAffiliations = list;
    }

    public final void setUserFullName(@Nullable String str) {
        this.userFullName = str;
    }

    @Deprecated(message = "")
    public MembershipsAndPassesItem(@NotNull UserMinimumProfile userMinimumProfile) {
        Intrinsics.checkNotNullParameter(userMinimumProfile, "personName");
        this.listAffiliations = CollectionsKt.emptyList();
        this.title = userMinimumProfile.getTitle();
        this.firstName = userMinimumProfile.getFirstName();
        this.middleName = userMinimumProfile.getMiddleName();
        this.lastName = userMinimumProfile.getLastName();
        this.suffix = userMinimumProfile.getSuffix();
    }

    public MembershipsAndPassesItem(@Nullable ManagedGuestAffiliation.ManagedGuestProfileName managedGuestProfileName) {
        this.listAffiliations = CollectionsKt.emptyList();
        this.title = managedGuestProfileName != null ? managedGuestProfileName.getTitle() : null;
        this.firstName = managedGuestProfileName != null ? managedGuestProfileName.getFirstName() : null;
        this.middleName = managedGuestProfileName != null ? managedGuestProfileName.getMiddleName() : null;
        this.lastName = managedGuestProfileName != null ? managedGuestProfileName.getLastName() : null;
        this.suffix = managedGuestProfileName != null ? managedGuestProfileName.getSuffix() : null;
    }
}
