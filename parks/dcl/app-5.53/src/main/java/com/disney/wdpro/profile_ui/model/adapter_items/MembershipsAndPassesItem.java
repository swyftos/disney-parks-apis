package com.disney.wdpro.profile_ui.model.adapter_items;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R$drawable;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.utils.StringUtils;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.PersonName;
import com.google.common.base.Optional;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipsAndPassesItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u0001:\u0001(B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u001cR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/disney/wdpro/service/model/PersonName;", "personName", "<init>", "(Lcom/disney/wdpro/service/model/PersonName;)V", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "profileName", "(Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;)V", "", "getViewType", "()I", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "firstName", "getFirstName", "middleName", "getMiddleName", "lastName", "getLastName", "suffix", "getSuffix", "userFullName", "getUserFullName", "setUserFullName", "(Ljava/lang/String;)V", "avatarURL", "getAvatarURL", "setAvatarURL", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "listAffiliations", "Ljava/util/List;", "getListAffiliations", "()Ljava/util/List;", "setListAffiliations", "(Ljava/util/List;)V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MembershipsAndPassesItem implements RecyclerViewType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String avatarURL;
    private final String firstName;
    private final String lastName;
    private List<AffiliationItem> listAffiliations = CollectionsKt.emptyList();
    private final String middleName;
    private final String suffix;
    private final String title;
    private String userFullName;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 5;
    }

    public final String getUserFullName() {
        return this.userFullName;
    }

    public final void setUserFullName(String str) {
        this.userFullName = str;
    }

    public final String getAvatarURL() {
        return this.avatarURL;
    }

    public final void setAvatarURL(String str) {
        this.avatarURL = str;
    }

    public final List<AffiliationItem> getListAffiliations() {
        return this.listAffiliations;
    }

    public final void setListAffiliations(List<AffiliationItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listAffiliations = list;
    }

    public MembershipsAndPassesItem(PersonName personName) {
        Optional<String> suffix;
        Optional<String> lastName;
        Optional<String> middleName;
        Optional<String> firstName;
        Optional<String> title;
        String str = null;
        this.title = (personName == null || (title = personName.getTitle()) == null) ? null : (String) title.or("");
        this.firstName = (personName == null || (firstName = personName.getFirstName()) == null) ? null : (String) firstName.or("");
        this.middleName = (personName == null || (middleName = personName.getMiddleName()) == null) ? null : (String) middleName.or("");
        this.lastName = (personName == null || (lastName = personName.getLastName()) == null) ? null : (String) lastName.or("");
        if (personName != null && (suffix = personName.getSuffix()) != null) {
            str = (String) suffix.or("");
        }
        this.suffix = str;
    }

    public MembershipsAndPassesItem(ManagedGuestAffiliation.ManagedGuestProfileName managedGuestProfileName) {
        this.title = managedGuestProfileName != null ? managedGuestProfileName.getTitle() : null;
        this.firstName = managedGuestProfileName != null ? managedGuestProfileName.getFirstName() : null;
        this.middleName = managedGuestProfileName != null ? managedGuestProfileName.getMiddleName() : null;
        this.lastName = managedGuestProfileName != null ? managedGuestProfileName.getLastName() : null;
        this.suffix = managedGuestProfileName != null ? managedGuestProfileName.getSuffix() : null;
    }

    /* JADX INFO: compiled from: MembershipsAndPassesItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "affiliation", "Lcom/disney/wdpro/commons/Time;", "time", "", "expirationDateString", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation;Lcom/disney/wdpro/commons/Time;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "fromAffiliationToAffiliationItem", "(Lcom/disney/wdpro/service/model/Affiliations$Affiliation;Landroid/content/Context;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/profile_ui/MEPConfig;)Lcom/disney/wdpro/profile_ui/model/adapter_items/AffiliationItem;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {

        /* JADX INFO: compiled from: MembershipsAndPassesItem.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public /* synthetic */ class WhenMappings {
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
                    iArr[Affiliations.Affiliation.AffiliationType.D23.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AffiliationItem fromAffiliationToAffiliationItem(Affiliations.Affiliation affiliation, Context context, Time time, MEPConfig mepConfig) {
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(affiliation, "affiliation");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
            String affiliationType = affiliation.getAffiliationType();
            Intrinsics.checkNotNull(affiliationType);
            try {
                switch (WhenMappings.$EnumSwitchMapping$0[Affiliations.Affiliation.AffiliationType.valueOf(affiliationType).ordinal()]) {
                    case 1:
                        return new AffiliationItem(affiliationType, context.getString(R$string.club33_membership_title), null, null, R$drawable.club33, 12, null);
                    case 2:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_florida), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_florida, 8, null);
                    case 3:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_canada), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_canada, 8, null);
                    case 4:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_texas), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_texas, 8, null);
                    case 5:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_california), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_california, 8, null);
                    case 6:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_so_california), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_socal, 8, null);
                    case 7:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_no_california), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_california, 8, null);
                    case 8:
                        return new AffiliationItem(affiliationType, context.getString(R$string.geographic_affiliation_title_baja_california), context.getString(R$string.geographic_affiliation_description), null, R$drawable.ic_affiliation_baja, 8, null);
                    case 9:
                        String string = context.getString(R$string.disney_vacation_club_title);
                        String memberClubId = affiliation.getMemberClubId();
                        if (memberClubId != null) {
                            str = context.getString(R$string.disney_vacation_club_description) + memberClubId;
                        } else {
                            str = null;
                        }
                        return new AffiliationItem(affiliationType, string, str, null, R$drawable.ic_affiliation_dvc, 8, null);
                    case 10:
                        List<String> sites = affiliation.getSites();
                        Intrinsics.checkNotNull(sites);
                        String string2 = context.getString(sites.contains("DLR") ? R$string.annual_passholder_title_dlr : R$string.annual_passholder_title_wdw);
                        String passName = affiliation.getPassName();
                        String strExpirationDateString = expirationDateString(affiliation, time);
                        if (strExpirationDateString != null) {
                            str2 = context.getString(R$string.annual_passholder_expires) + strExpirationDateString;
                        } else {
                            str2 = null;
                        }
                        return new AffiliationItem(affiliationType, string2, passName, str2, R$drawable.ic_affiliation_ap);
                    case 11:
                        return new AffiliationItem(affiliationType, context.getString(R$string.main_entrance_passholder_title), null, null, R$drawable.ic_affiliation_mep, 12, null);
                    case 12:
                        String string3 = context.getString(R$string.castaway_club_title, StringUtils.capitalizeFirstLetter(affiliation.getLevel()));
                        String clubId = affiliation.getClubId();
                        if (clubId != null) {
                            str3 = context.getString(R$string.castaway_club_description) + clubId;
                        } else {
                            str3 = null;
                        }
                        return new AffiliationItem(affiliationType, string3, str3, null, R$drawable.ic_affiliation_castaway_club, 8, null);
                    case 13:
                        return new AffiliationItem(affiliationType, context.getString(R$string.disney_visa_cardmember_title), null, null, R$drawable.ic_affiliation_visa_member, 12, null);
                    case 14:
                        String string4 = context.getString(R$string.disney_plus_subscriber_title);
                        String strExpirationDateString2 = expirationDateString(affiliation, time);
                        if (strExpirationDateString2 != null) {
                            str4 = context.getString(R$string.annual_passholder_expires) + strExpirationDateString2;
                        } else {
                            str4 = null;
                        }
                        return new AffiliationItem(affiliationType, string4, null, str4, R$drawable.disney_plus_logo, 4, null);
                    case 15:
                        return new AffiliationItem(affiliationType, context.getString(R$string.disney_d23_title), null, null, R$drawable.ic_affiliation_d23, 12, null);
                    default:
                        return new AffiliationItem(affiliationType, context.getString(mepConfig.getMepHeaderText()), null, null, R$drawable.default_avatar, 12, null);
                }
            } catch (IllegalArgumentException unused) {
                DLog.e("Unknown affiliation type: " + affiliationType, new Object[0]);
                return null;
            }
        }

        private final String expirationDateString(Affiliations.Affiliation affiliation, Time time) {
            String validityEndDate = affiliation.getValidityEndDate();
            if (validityEndDate != null) {
                return Time.formatDate(validityEndDate, time.getServiceDateFormatter(), time.getFullDateFormatter());
            }
            return null;
        }
    }
}
