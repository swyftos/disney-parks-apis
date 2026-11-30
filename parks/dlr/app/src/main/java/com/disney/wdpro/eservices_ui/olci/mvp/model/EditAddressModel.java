package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditAddressFragment;
import com.disney.wdpro.eservices_ui.olci.utils.AddressUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import java.io.Serializable;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001'B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ-\u0010!\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0019\u0010%\u001a\u00020$2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/EditAddressModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "olciAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "olciNewRelicUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;)V", "Landroid/app/Activity;", "activity", "", "getCountryCode", "(Landroid/app/Activity;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Address;", "address", "", "addressShouldBeValidated", "(Lcom/disney/wdpro/service/model/Address;)Z", "newAddress", "", "saveAddress", "(Lcom/disney/wdpro/service/model/Address;Landroid/app/Activity;)V", "saveAddressOnProfileAddressExtra", "(Landroid/app/Activity;)V", "trackStateAddressScreen", "trackEditAddressBackButton", "trackEditAddressDismissButton", "zip", "state", "trackEditAddressContinueButton", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;)V", "trackAddressSaveToProfileButton", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "getReservationAddressModalSection", "(Landroid/app/Activity;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditAddressModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditAddressModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/EditAddressModel\n+ 2 IntentUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/IntentUtilsKt\n*L\n1#1,104:1\n12#2,3:105\n*S KotlinDebug\n*F\n+ 1 EditAddressModel.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/model/EditAddressModel\n*L\n66#1:105,3\n*E\n"})
public class EditAddressModel extends OlciModel {

    @Nullable
    private static final String EMAIL = null;

    @Nullable
    private static final Phone HOME_PHONE = null;

    @Nullable
    private static final Phone MOBILE_PHONE = null;

    @Nullable
    private static final Address SHIPPING_ADDRESS = null;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditAddressModel(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull v vVar, @NotNull OlciAnalyticsUtils olciAnalyticsUtils, @NotNull OlciNewRelicUtils olciNewRelicUtils) {
        super(vVar, olciAnalyticsUtils, olciNewRelicUtils, profileUserInfoManager);
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "olciAnalyticsUtils");
        Intrinsics.checkNotNullParameter(olciNewRelicUtils, "olciNewRelicUtils");
    }

    public boolean addressShouldBeValidated(@NotNull Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return Intrinsics.areEqual(Locale.US.getCountry(), address.getCountry()) || Intrinsics.areEqual(Locale.CANADA.getCountry(), address.getCountry());
    }

    @NotNull
    public String getCountryCode(@Nullable Activity activity) {
        String countryCode;
        Profile profileExtra = getProfileExtra(activity);
        return (profileExtra == null || (countryCode = profileExtra.getCountryCode()) == null) ? "" : countryCode;
    }

    @NotNull
    public ReservationAddressModalSection getReservationAddressModalSection(@Nullable Activity activity) {
        ReservationAddressModalSection reservationAddressModalSection;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || (reservationAddressModalSection = olciStaticContent.getReservationAddressModalSection()) == null) ? new ReservationAddressModalSection(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null) : reservationAddressModalSection;
    }

    public void saveAddress(@Nullable Address newAddress, @Nullable Activity activity) {
        Intent intent;
        Profile profileExtra = getProfileExtra(activity);
        if (profileExtra != null) {
            Address addressMixAddress = AddressUtils.mixAddress(profileExtra.getBillingAddress(), newAddress);
            if (activity == null || (intent = activity.getIntent()) == null) {
                return;
            }
            intent.putExtra(ResortCheckInActivity.EXTRA_ADDRESS_DATA, (Serializable) addressMixAddress);
        }
    }

    public void saveAddressOnProfileAddressExtra(@Nullable Activity activity) {
        Intent intent;
        Intent intent2;
        Serializable serializableExtra;
        Serializable serializable = null;
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializableExtra = intent2.getSerializableExtra(ResortCheckInActivity.EXTRA_PROFILE_ADDRESS, Address.class);
            } else {
                Serializable serializableExtra2 = intent2.getSerializableExtra(ResortCheckInActivity.EXTRA_PROFILE_ADDRESS);
                serializableExtra = (Address) (serializableExtra2 instanceof Address ? serializableExtra2 : null);
            }
            serializable = (Address) serializableExtra;
        }
        if (activity == null || (intent = activity.getIntent()) == null) {
            return;
        }
        intent.putExtra(ResortCheckInActivity.EXTRA_ADDRESS_DATA, serializable);
    }

    public void trackAddressSaveToProfileButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditAddressSaveToProfileButton(getAnalyticsData(activity));
    }

    public void trackEditAddressBackButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditAddressBackButton(getAnalyticsData(activity));
    }

    public void trackEditAddressContinueButton(@Nullable String zip, @Nullable String state, @Nullable Activity activity) {
        this.analyticsUtils.trackEditAddressContinueButton(zip, state, getAnalyticsData(activity));
    }

    public void trackEditAddressDismissButton(@Nullable Activity activity) {
        this.analyticsUtils.trackEditAddressDismissButton(getAnalyticsData(activity));
    }

    public void trackStateAddressScreen(@Nullable Activity activity) {
        OlciAnalyticsUtils olciAnalyticsUtils = this.analyticsUtils;
        String simpleName = EditAddressFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        olciAnalyticsUtils.trackStateAddressScreen(simpleName, getAnalyticsData(activity));
    }
}
