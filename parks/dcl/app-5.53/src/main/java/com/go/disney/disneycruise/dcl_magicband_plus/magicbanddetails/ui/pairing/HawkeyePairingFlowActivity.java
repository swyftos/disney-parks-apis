package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandManageBandContent;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyePairingFlowActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFlowActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "HawkeyePairingData", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyePairingFlowActivity extends DclActivity {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        HawkeyePairingData hawkeyePairingData;
        overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        super.onCreate(savedInstanceState);
        applySnowballBlueSystemBars();
        Intent intent = getIntent();
        if (intent == null || (hawkeyePairingData = (HawkeyePairingData) intent.getParcelableExtra("PAIRING_DATA_KEY")) == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.fragment_container;
        HawkeyePairingFragment.Companion companion = HawkeyePairingFragment.INSTANCE;
        boolean booleanExtra = getIntent().getBooleanExtra("PAIRING_CELEBRATION_FLAG", true);
        Serializable serializableExtra = getIntent().getSerializableExtra("PAIRING_MEDIA_KEY");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandManageBandContent");
        MagicBandManageBandContent magicBandManageBandContent = (MagicBandManageBandContent) serializableExtra;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("PAIRING_CONFIG_KEY");
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration");
        MagicBandConfiguration magicBandConfiguration = (MagicBandConfiguration) serializableExtra2;
        Serializable serializableExtra3 = getIntent().getSerializableExtra("MAGICBAND_VERSION");
        fragmentTransactionBeginTransaction.add(i, companion.newInstance(hawkeyePairingData, booleanExtra, magicBandManageBandContent, magicBandConfiguration, serializableExtra3 instanceof MagicBandUpdateMediaInformationResponse ? (MagicBandUpdateMediaInformationResponse) serializableExtra3 : null)).commit();
    }

    /* JADX INFO: compiled from: HawkeyePairingFlowActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFlowActivity$HawkeyePairingData;", "Landroid/os/Parcelable;", "", "guestId", "visualId", "displayVisualId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "hawkeyeMbpSoftwareInfo", "", "launchedFromManageMedia", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "getVisualId", "getDisplayVisualId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "getHawkeyeMbpSoftwareInfo", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Z", "getLaunchedFromManageMedia", "()Z", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyePairingData implements Parcelable {
        public static final Parcelable.Creator<HawkeyePairingData> CREATOR = new Creator();
        private final String displayVisualId;
        private final String guestId;
        private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo;
        private final boolean launchedFromManageMedia;
        private final String visualId;

        /* JADX INFO: compiled from: HawkeyePairingFlowActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<HawkeyePairingData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyePairingData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyePairingData(parcel.readString(), parcel.readString(), parcel.readString(), HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HawkeyePairingData[] newArray(int i) {
                return new HawkeyePairingData[i];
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
            if (!(other instanceof HawkeyePairingData)) {
                return false;
            }
            HawkeyePairingData hawkeyePairingData = (HawkeyePairingData) other;
            return Intrinsics.areEqual(this.guestId, hawkeyePairingData.guestId) && Intrinsics.areEqual(this.visualId, hawkeyePairingData.visualId) && Intrinsics.areEqual(this.displayVisualId, hawkeyePairingData.displayVisualId) && Intrinsics.areEqual(this.hawkeyeMbpSoftwareInfo, hawkeyePairingData.hawkeyeMbpSoftwareInfo) && this.launchedFromManageMedia == hawkeyePairingData.launchedFromManageMedia;
        }

        public int hashCode() {
            return (((((((this.guestId.hashCode() * 31) + this.visualId.hashCode()) * 31) + this.displayVisualId.hashCode()) * 31) + this.hawkeyeMbpSoftwareInfo.hashCode()) * 31) + Boolean.hashCode(this.launchedFromManageMedia);
        }

        public String toString() {
            return "HawkeyePairingData(guestId=" + this.guestId + ", visualId=" + this.visualId + ", displayVisualId=" + this.displayVisualId + ", hawkeyeMbpSoftwareInfo=" + this.hawkeyeMbpSoftwareInfo + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.visualId);
            dest.writeString(this.displayVisualId);
            this.hawkeyeMbpSoftwareInfo.writeToParcel(dest, flags);
            dest.writeInt(this.launchedFromManageMedia ? 1 : 0);
        }

        public HawkeyePairingData(String str, String str2, String str3, HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo, boolean z) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            Intrinsics.checkNotNullParameter(str2, "visualId");
            Intrinsics.checkNotNullParameter(str3, "displayVisualId");
            Intrinsics.checkNotNullParameter(hawkeyeMbpSoftwareInfo, "hawkeyeMbpSoftwareInfo");
            this.guestId = str;
            this.visualId = str2;
            this.displayVisualId = str3;
            this.hawkeyeMbpSoftwareInfo = hawkeyeMbpSoftwareInfo;
            this.launchedFromManageMedia = z;
        }

        public /* synthetic */ HawkeyePairingData(String str, String str2, String str3, HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, hawkeyeMbpSoftwareInfo, (i & 16) != 0 ? false : z);
        }

        public final String getGuestId() {
            return this.guestId;
        }

        public final String getVisualId() {
            return this.visualId;
        }

        public final String getDisplayVisualId() {
            return this.displayVisualId;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.pull_down_to_bottom);
    }
}
