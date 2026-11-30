package com.disney.wdpro.dine.host;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0002\u001e\u001fBY\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dine/host/DineConfiguration;", "", "isFriendsEnabled", "", "isWayFindingEnabled", "cakeBannerUrl", "", "cakeBannerPhoneNumber", "diningAssistancePhoneNumber", "specialDietaryRestrictionsLink", "timeRangeSearchResultsDisclaimerNumberOfMinutes", "", "navigation", "Lcom/disney/wdpro/dine/host/DineConfiguration$Navigation;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/dine/host/DineConfiguration$Navigation;Lcom/disney/wdpro/service/business/DestinationCode;)V", "()Z", "getCakeBannerUrl", "()Ljava/lang/String;", "getCakeBannerPhoneNumber", "getDiningAssistancePhoneNumber", "getSpecialDietaryRestrictionsLink", "getTimeRangeSearchResultsDisclaimerNumberOfMinutes", "()I", "getNavigation", "()Lcom/disney/wdpro/dine/host/DineConfiguration$Navigation;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "Navigation", "Builder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineConfiguration {

    @Nullable
    private final String cakeBannerPhoneNumber;

    @Nullable
    private final String cakeBannerUrl;

    @Nullable
    private final DestinationCode destinationCode;

    @NotNull
    private final String diningAssistancePhoneNumber;
    private final boolean isFriendsEnabled;
    private final boolean isWayFindingEnabled;

    @Nullable
    private final Navigation navigation;

    @NotNull
    private final String specialDietaryRestrictionsLink;
    private final int timeRangeSearchResultsDisclaimerNumberOfMinutes;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dine/host/DineConfiguration$Builder;", "", "<init>", "()V", "isFriendsEnabled", "", "isWayFindingEnabled", "cakeBannerUrl", "", "cakeBannerPhoneNumber", "diningAssistancePhoneNumber", "specialDietaryRestrictionsLink", "timeRangeSearchResultsDisclaimerNumberOfMinutes", "", "navigation", "Lcom/disney/wdpro/dine/host/DineConfiguration$Navigation;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "setIsFriendsEnabled", "setIsWayFindingEnabled", "setCakeBannerUrl", "setCakeBannerPhoneNumber", "setDiningAssistancePhoneNumber", "setSpecialDietaryRestrictionsLink", "setTimeRangeSearchResultsDisclaimerNumberOfMinutes", "setNavigation", "setDestinationCode", "build", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "throwRequiredField", "", "fieldName", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDineConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineConfiguration.kt\ncom/disney/wdpro/dine/host/DineConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    public static final class Builder {

        @Nullable
        private String cakeBannerPhoneNumber;

        @Nullable
        private String cakeBannerUrl;

        @Nullable
        private DestinationCode destinationCode;

        @Nullable
        private String diningAssistancePhoneNumber;
        private boolean isFriendsEnabled;
        private boolean isWayFindingEnabled;

        @Nullable
        private Navigation navigation;

        @Nullable
        private String specialDietaryRestrictionsLink;
        private int timeRangeSearchResultsDisclaimerNumberOfMinutes;

        private final Void throwRequiredField(String fieldName) {
            throw new IllegalArgumentException("The field '" + fieldName + "' is mandatory. Please provide a value.");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @NotNull
        public final DineConfiguration build() throws KotlinNothingValueException {
            boolean z = this.isFriendsEnabled;
            boolean z2 = this.isWayFindingEnabled;
            int i = this.timeRangeSearchResultsDisclaimerNumberOfMinutes;
            String str = this.cakeBannerPhoneNumber;
            String str2 = this.cakeBannerUrl;
            Navigation navigation = this.navigation;
            String str3 = this.diningAssistancePhoneNumber;
            if (str3 == null) {
                throwRequiredField("diningAssistancePhoneNumber");
                throw new KotlinNothingValueException();
            }
            String str4 = this.specialDietaryRestrictionsLink;
            if (str4 != null) {
                return new DineConfiguration(z, z2, str2, str, str3, str4, i, navigation, this.destinationCode, null);
            }
            throwRequiredField("specialDietaryRestrictionsLink");
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder setCakeBannerPhoneNumber(@NotNull String cakeBannerPhoneNumber) {
            Intrinsics.checkNotNullParameter(cakeBannerPhoneNumber, "cakeBannerPhoneNumber");
            this.cakeBannerPhoneNumber = cakeBannerPhoneNumber;
            return this;
        }

        @NotNull
        public final Builder setCakeBannerUrl(@NotNull String cakeBannerUrl) {
            Intrinsics.checkNotNullParameter(cakeBannerUrl, "cakeBannerUrl");
            this.cakeBannerUrl = cakeBannerUrl;
            return this;
        }

        @NotNull
        public final Builder setDestinationCode(@Nullable DestinationCode destinationCode) {
            this.destinationCode = destinationCode;
            return this;
        }

        @NotNull
        public final Builder setDiningAssistancePhoneNumber(@NotNull String diningAssistancePhoneNumber) {
            Intrinsics.checkNotNullParameter(diningAssistancePhoneNumber, "diningAssistancePhoneNumber");
            this.diningAssistancePhoneNumber = diningAssistancePhoneNumber;
            return this;
        }

        @NotNull
        public final Builder setIsFriendsEnabled(boolean isFriendsEnabled) {
            this.isFriendsEnabled = isFriendsEnabled;
            return this;
        }

        @NotNull
        public final Builder setIsWayFindingEnabled(boolean isWayFindingEnabled) {
            this.isWayFindingEnabled = isWayFindingEnabled;
            return this;
        }

        @NotNull
        public final Builder setNavigation(@Nullable Navigation navigation) {
            this.navigation = navigation;
            return this;
        }

        @NotNull
        public final Builder setSpecialDietaryRestrictionsLink(@NotNull String specialDietaryRestrictionsLink) {
            Intrinsics.checkNotNullParameter(specialDietaryRestrictionsLink, "specialDietaryRestrictionsLink");
            this.specialDietaryRestrictionsLink = specialDietaryRestrictionsLink;
            return this;
        }

        @NotNull
        public final Builder setTimeRangeSearchResultsDisclaimerNumberOfMinutes(int timeRangeSearchResultsDisclaimerNumberOfMinutes) {
            this.timeRangeSearchResultsDisclaimerNumberOfMinutes = timeRangeSearchResultsDisclaimerNumberOfMinutes;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bH\u0016¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/host/DineConfiguration$Navigation;", "", "getWayFindingIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "facilityId", "", "getAddGuestIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "friends", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Navigation {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            @Nullable
            public static IntentNavigationEntry getAddGuestIntentNavigationEntry(@NotNull Navigation navigation, @Nullable List<? extends UIPerson> list) {
                return Navigation.super.getAddGuestIntentNavigationEntry(list);
            }

            @Deprecated
            @Nullable
            public static Intent getWayFindingIntent(@NotNull Navigation navigation, @NotNull Context context, @NotNull String str) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                return Navigation.super.getWayFindingIntent(context, str);
            }
        }

        @Nullable
        default IntentNavigationEntry getAddGuestIntentNavigationEntry(@Nullable List<? extends UIPerson> friends) {
            return null;
        }

        @Nullable
        default Intent getWayFindingIntent(@NotNull Context context, @NotNull String facilityId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            return null;
        }
    }

    public /* synthetic */ DineConfiguration(boolean z, boolean z2, String str, String str2, String str3, String str4, int i, Navigation navigation, DestinationCode destinationCode, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, str, str2, str3, str4, i, navigation, destinationCode);
    }

    @Nullable
    public final String getCakeBannerPhoneNumber() {
        return this.cakeBannerPhoneNumber;
    }

    @Nullable
    public final String getCakeBannerUrl() {
        return this.cakeBannerUrl;
    }

    @Nullable
    public final DestinationCode getDestinationCode() {
        return this.destinationCode;
    }

    @NotNull
    public final String getDiningAssistancePhoneNumber() {
        return this.diningAssistancePhoneNumber;
    }

    @Nullable
    public final Navigation getNavigation() {
        return this.navigation;
    }

    @NotNull
    public final String getSpecialDietaryRestrictionsLink() {
        return this.specialDietaryRestrictionsLink;
    }

    public final int getTimeRangeSearchResultsDisclaimerNumberOfMinutes() {
        return this.timeRangeSearchResultsDisclaimerNumberOfMinutes;
    }

    /* JADX INFO: renamed from: isFriendsEnabled, reason: from getter */
    public final boolean getIsFriendsEnabled() {
        return this.isFriendsEnabled;
    }

    /* JADX INFO: renamed from: isWayFindingEnabled, reason: from getter */
    public final boolean getIsWayFindingEnabled() {
        return this.isWayFindingEnabled;
    }

    private DineConfiguration(boolean z, boolean z2, String str, String str2, String str3, String str4, int i, Navigation navigation, DestinationCode destinationCode) {
        this.isFriendsEnabled = z;
        this.isWayFindingEnabled = z2;
        this.cakeBannerUrl = str;
        this.cakeBannerPhoneNumber = str2;
        this.diningAssistancePhoneNumber = str3;
        this.specialDietaryRestrictionsLink = str4;
        this.timeRangeSearchResultsDisclaimerNumberOfMinutes = i;
        this.navigation = navigation;
        this.destinationCode = destinationCode;
    }
}
