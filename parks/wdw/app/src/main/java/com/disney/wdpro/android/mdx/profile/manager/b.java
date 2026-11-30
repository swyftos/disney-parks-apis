package com.disney.wdpro.android.mdx.profile.manager;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.model.ProfileLandingRows;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/android/mdx/profile/manager/b;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "profileConfigurationBuilder", "<init>", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;)V", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "profileLandingRows", "Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "getProfileLandingRows", "()Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "setProfileLandingRows", "(Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;)V", "a", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends ProfileConfiguration {

    @NotNull
    private ProfileLandingRows profileLandingRows;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/android/mdx/profile/manager/b$a;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration$Builder;", "<init>", "()V", "Lcom/disney/wdpro/android/mdx/profile/manager/b;", "a", "()Lcom/disney/wdpro/android/mdx/profile/manager/b;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ProfileConfiguration.Builder {
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b build() {
            return new b(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull ProfileConfiguration.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "profileConfigurationBuilder");
        ProfileLandingRows profileLandingRowsAddItemWithIcon = new ProfileLandingRows().addItemWithoutIcon(vk.b.profile_row_memberships_and_passes_header, 3).addItemWithIcon(vk.b.profile_row_magicbands_and_more_header, 1).addItemWithIcon(vk.b.profile_row_account_settings_header, 0);
        profileLandingRowsAddItemWithIcon.addItemWithIcon(vk.b.profile_row_push_notification_preferences_header, 4);
        profileLandingRowsAddItemWithIcon.addItemWithIcon(vk.b.profile_row_payment_method_header, 2);
        if (getQrCodeLinkingConfig().isAdultLinkingEnabled()) {
            profileLandingRowsAddItemWithIcon.addItemWithIcon(vk.b.profile_row_qr_code, 5);
        }
        this.profileLandingRows = profileLandingRowsAddItemWithIcon;
    }

    @NotNull
    public ProfileLandingRows getProfileLandingRows() {
        return this.profileLandingRows;
    }

    public void setProfileLandingRows(@NotNull ProfileLandingRows profileLandingRows) {
        Intrinsics.checkNotNullParameter(profileLandingRows, "<set-?>");
        this.profileLandingRows = profileLandingRows;
    }
}
