package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestPhoto;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "", "Loading", "ShowPhoto", "ShowErrorBanner", "EditName", "NavigateToChooseAnExperience", "LinkTicket", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$EditName;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$Loading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$NavigateToChooseAnExperience;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$ShowErrorBanner;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$ShowPhoto;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CreatePartyEvent {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$EditName;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "nickname", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNickname", "()Ljava/lang/String;", "getId", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class EditName implements CreatePartyEvent {
        private final String id;
        private final String nickname;

        public EditName(String str, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.nickname = str;
            this.id = id;
        }

        public static /* synthetic */ EditName copy$default(EditName editName, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = editName.nickname;
            }
            if ((i & 2) != 0) {
                str2 = editName.id;
            }
            return editName.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNickname() {
            return this.nickname;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final EditName copy(String nickname, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new EditName(nickname, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditName)) {
                return false;
            }
            EditName editName = (EditName) other;
            return Intrinsics.areEqual(this.nickname, editName.nickname) && Intrinsics.areEqual(this.id, editName.id);
        }

        public final String getId() {
            return this.id;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public int hashCode() {
            String str = this.nickname;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.id.hashCode();
        }

        public String toString() {
            return "EditName(nickname=" + this.nickname + ", id=" + this.id + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "<init>", "()V", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LinkTicket implements CreatePartyEvent {
        public static final LinkTicket INSTANCE = new LinkTicket();

        private LinkTicket() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$Loading;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "isLoading", "", "<init>", "(Z)V", "()Z", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading implements CreatePartyEvent {
        private final boolean isLoading;

        public Loading(boolean z) {
            this.isLoading = z;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = loading.isLoading;
            }
            return loading.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public final Loading copy(boolean isLoading) {
            return new Loading(isLoading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && this.isLoading == ((Loading) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public String toString() {
            return "Loading(isLoading=" + this.isLoading + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$NavigateToChooseAnExperience;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "<init>", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;)V", "getArguments", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateToChooseAnExperience implements CreatePartyEvent {
        private final SHDRChooseAnExperienceArguments arguments;

        public NavigateToChooseAnExperience(SHDRChooseAnExperienceArguments arguments) {
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            this.arguments = arguments;
        }

        public static /* synthetic */ NavigateToChooseAnExperience copy$default(NavigateToChooseAnExperience navigateToChooseAnExperience, SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments, int i, Object obj) {
            if ((i & 1) != 0) {
                sHDRChooseAnExperienceArguments = navigateToChooseAnExperience.arguments;
            }
            return navigateToChooseAnExperience.copy(sHDRChooseAnExperienceArguments);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SHDRChooseAnExperienceArguments getArguments() {
            return this.arguments;
        }

        public final NavigateToChooseAnExperience copy(SHDRChooseAnExperienceArguments arguments) {
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            return new NavigateToChooseAnExperience(arguments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToChooseAnExperience) && Intrinsics.areEqual(this.arguments, ((NavigateToChooseAnExperience) other).arguments);
        }

        public final SHDRChooseAnExperienceArguments getArguments() {
            return this.arguments;
        }

        public int hashCode() {
            return this.arguments.hashCode();
        }

        public String toString() {
            return "NavigateToChooseAnExperience(arguments=" + this.arguments + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$ShowErrorBanner;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "banner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "<init>", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;)V", "getBanner", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowErrorBanner implements CreatePartyEvent {
        private final SHDRErrorBanner banner;

        public ShowErrorBanner(SHDRErrorBanner banner) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            this.banner = banner;
        }

        public static /* synthetic */ ShowErrorBanner copy$default(ShowErrorBanner showErrorBanner, SHDRErrorBanner sHDRErrorBanner, int i, Object obj) {
            if ((i & 1) != 0) {
                sHDRErrorBanner = showErrorBanner.banner;
            }
            return showErrorBanner.copy(sHDRErrorBanner);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SHDRErrorBanner getBanner() {
            return this.banner;
        }

        public final ShowErrorBanner copy(SHDRErrorBanner banner) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            return new ShowErrorBanner(banner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowErrorBanner) && Intrinsics.areEqual(this.banner, ((ShowErrorBanner) other).banner);
        }

        public final SHDRErrorBanner getBanner() {
            return this.banner;
        }

        public int hashCode() {
            return this.banner.hashCode();
        }

        public String toString() {
            return "ShowErrorBanner(banner=" + this.banner + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent$ShowPhoto;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "photo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;", "<init>", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;)V", "getPhoto", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowPhoto implements CreatePartyEvent {
        private final SHDRGuestPhoto photo;

        public ShowPhoto(SHDRGuestPhoto photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            this.photo = photo;
        }

        public static /* synthetic */ ShowPhoto copy$default(ShowPhoto showPhoto, SHDRGuestPhoto sHDRGuestPhoto, int i, Object obj) {
            if ((i & 1) != 0) {
                sHDRGuestPhoto = showPhoto.photo;
            }
            return showPhoto.copy(sHDRGuestPhoto);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SHDRGuestPhoto getPhoto() {
            return this.photo;
        }

        public final ShowPhoto copy(SHDRGuestPhoto photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            return new ShowPhoto(photo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowPhoto) && Intrinsics.areEqual(this.photo, ((ShowPhoto) other).photo);
        }

        public final SHDRGuestPhoto getPhoto() {
            return this.photo;
        }

        public int hashCode() {
            return this.photo.hashCode();
        }

        public String toString() {
            return "ShowPhoto(photo=" + this.photo + ")";
        }
    }
}
