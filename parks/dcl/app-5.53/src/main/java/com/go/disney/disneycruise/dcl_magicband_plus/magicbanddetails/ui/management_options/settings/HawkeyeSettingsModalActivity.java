package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeSettingsModalActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "<init>", "()V", "hasModalDash", "", "getHasModalDash", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "HawkeyeSettingsData", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeSettingsModalActivity extends MABottomSheetActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean hasModalDash = true;

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        HawkeyeSettingsData hawkeyeSettingsData;
        super.onCreate(savedInstanceState);
        BottomSheetBehavior bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        Intent intent = getIntent();
        if (intent == null || (hawkeyeSettingsData = (HawkeyeSettingsData) intent.getParcelableExtra("SETTING_DATA_KEY")) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(getFragmentContainerId(), HawkeyeSettingsModalFragment.INSTANCE.newInstance(hawkeyeSettingsData.getBand(), hawkeyeSettingsData.getGuest())).commit();
    }

    /* JADX INFO: compiled from: HawkeyeSettingsModalActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "Landroid/os/Parcelable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "band", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "guest", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "getBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMagicBandPlus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "getGuest", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeSettingsData implements Parcelable {
        public static final Parcelable.Creator<HawkeyeSettingsData> CREATOR = new Creator();
        private final HawkeyeMediaType.HawkeyeMagicBandPlus band;
        private final HawkeyeHubGuest guest;

        /* JADX INFO: compiled from: HawkeyeSettingsModalActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyeSettingsData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeSettingsData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeSettingsData(HawkeyeMediaType.HawkeyeMagicBandPlus.CREATOR.createFromParcel(parcel), HawkeyeHubGuest.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyeSettingsData[] newArray(int i) {
                return new HawkeyeSettingsData[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeSettingsData)) {
                return false;
            }
            HawkeyeSettingsData hawkeyeSettingsData = (HawkeyeSettingsData) other;
            return Intrinsics.areEqual(this.band, hawkeyeSettingsData.band) && Intrinsics.areEqual(this.guest, hawkeyeSettingsData.guest);
        }

        public int hashCode() {
            return (this.band.hashCode() * 31) + this.guest.hashCode();
        }

        public String toString() {
            return "HawkeyeSettingsData(band=" + this.band + ", guest=" + this.guest + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.band.writeToParcel(dest, flags);
            this.guest.writeToParcel(dest, flags);
        }

        public HawkeyeSettingsData(HawkeyeMediaType.HawkeyeMagicBandPlus hawkeyeMagicBandPlus, HawkeyeHubGuest hawkeyeHubGuest) {
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlus, "band");
            Intrinsics.checkNotNullParameter(hawkeyeHubGuest, "guest");
            this.band = hawkeyeMagicBandPlus;
            this.guest = hawkeyeHubGuest;
        }

        public final HawkeyeMediaType.HawkeyeMagicBandPlus getBand() {
            return this.band;
        }

        public final HawkeyeHubGuest getGuest() {
            return this.guest;
        }
    }

    /* JADX INFO: compiled from: HawkeyeSettingsModalActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalActivity$Companion;", "", "<init>", "()V", "SETTINGS_DATA_KEY", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "data", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalActivity$HawkeyeSettingsData;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, HawkeyeSettingsData data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) HawkeyeSettingsModalActivity.class);
            intent.putExtra("SETTING_DATA_KEY", data);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R.anim.slide_in_from_right, R.anim.slide_out_to_left, R.anim.slide_in_from_left, R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
