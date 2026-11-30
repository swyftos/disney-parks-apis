package com.disney.wdpro.hawkeye.ui.link;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment;
import com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingFragment;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ny.a;
import ny.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.g;
import tu.n;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0003\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lny/b;", "<init>", "()V", "", "initDependencyInjection", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "onBackPressed", "onPause", "Lny/a;", "e", "()Lny/a;", "", "finishFromUserAction", "Z", "linkingFlowSubComponent", "Lny/a;", "Companion", "HawkeyePairingData", "PairingFlowResult", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyePairingFlowActivity extends DaggerOptionalFoundationStackActivity implements b {

    @NotNull
    private static final String PAIRING_DATA_KEY = "PAIRING_DATA_KEY";
    private boolean finishFromUserAction;
    private a linkingFlowSubComponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b&\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b+\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "Landroid/os/Parcelable;", "", c.GUEST_ID, "visualId", "displayVisualId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "productId", c.MEDIA_TYPE, "", "launchedFromManageMedia", "isPrimary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "f", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "e", "d", "Z", "c", "()Z", "g", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyePairingData implements Parcelable {

        @Nullable
        private final MAAssetType asset;

        @NotNull
        private final String displayVisualId;

        @NotNull
        private final String guestId;
        private final boolean isPrimary;
        private final boolean launchedFromManageMedia;

        @NotNull
        private final String mediaType;

        @NotNull
        private final String productId;

        @NotNull
        private final String visualId;

        @NotNull
        public static final Parcelable.Creator<HawkeyePairingData> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyePairingData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyePairingData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                MAAssetType parcelable = parcel.readParcelable(HawkeyePairingData.class.getClassLoader());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new HawkeyePairingData(string, string2, string3, parcelable, string4, string5, z, parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyePairingData[] newArray(int i) {
                return new HawkeyePairingData[i];
            }
        }

        public HawkeyePairingData(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType mAAssetType, @NotNull String str4, @NotNull String str5, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, c.GUEST_ID);
            Intrinsics.checkNotNullParameter(str2, "visualId");
            Intrinsics.checkNotNullParameter(str3, "displayVisualId");
            Intrinsics.checkNotNullParameter(str4, "productId");
            Intrinsics.checkNotNullParameter(str5, c.MEDIA_TYPE);
            this.guestId = str;
            this.visualId = str2;
            this.displayVisualId = str3;
            this.asset = mAAssetType;
            this.productId = str4;
            this.mediaType = str5;
            this.launchedFromManageMedia = z;
            this.isPrimary = z2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDisplayVisualId() {
            return this.displayVisualId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLaunchedFromManageMedia() {
            return this.launchedFromManageMedia;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getMediaType() {
            return this.mediaType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyePairingData)) {
                return false;
            }
            HawkeyePairingData hawkeyePairingData = (HawkeyePairingData) other;
            return Intrinsics.areEqual(this.guestId, hawkeyePairingData.guestId) && Intrinsics.areEqual(this.visualId, hawkeyePairingData.visualId) && Intrinsics.areEqual(this.displayVisualId, hawkeyePairingData.displayVisualId) && Intrinsics.areEqual(this.asset, hawkeyePairingData.asset) && Intrinsics.areEqual(this.productId, hawkeyePairingData.productId) && Intrinsics.areEqual(this.mediaType, hawkeyePairingData.mediaType) && this.launchedFromManageMedia == hawkeyePairingData.launchedFromManageMedia && this.isPrimary == hawkeyePairingData.isPrimary;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getVisualId() {
            return this.visualId;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            int iHashCode = ((((this.guestId.hashCode() * 31) + this.visualId.hashCode()) * 31) + this.displayVisualId.hashCode()) * 31;
            MAAssetType mAAssetType = this.asset;
            return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.productId.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + Boolean.hashCode(this.isPrimary);
        }

        @NotNull
        public String toString() {
            return "HawkeyePairingData(guestId=" + this.guestId + ", visualId=" + this.visualId + ", displayVisualId=" + this.displayVisualId + ", asset=" + this.asset + ", productId=" + this.productId + ", mediaType=" + this.mediaType + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", isPrimary=" + this.isPrimary + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.visualId);
            dest.writeString(this.displayVisualId);
            dest.writeParcelable(this.asset, flags);
            dest.writeString(this.productId);
            dest.writeString(this.mediaType);
            dest.writeInt(this.launchedFromManageMedia ? 1 : 0);
            dest.writeInt(this.isPrimary ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult;", "Landroid/os/Parcelable;", "<init>", "()V", "Paired", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult$Paired;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PairingFlowResult implements Parcelable {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult$Paired;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Paired extends PairingFlowResult {

            @NotNull
            public static final Paired INSTANCE = new Paired();

            @NotNull
            public static final Parcelable.Creator<Paired> CREATOR = new a();
            public static final int $stable = 8;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<Paired> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Paired createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Paired.INSTANCE;
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Paired[] newArray(int i) {
                    return new Paired[i];
                }
            }

            private Paired() {
                super(null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        public /* synthetic */ PairingFlowResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PairingFlowResult() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "data", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)Landroid/content/Intent;", "", HawkeyePairingFlowActivity.PAIRING_DATA_KEY, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull HawkeyePairingData data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) HawkeyePairingFlowActivity.class);
            intent.putExtra(HawkeyePairingFlowActivity.PAIRING_DATA_KEY, data);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(HawkeyePairingFlowActivity hawkeyePairingFlowActivity) {
        if (!hawkeyePairingFlowActivity.getSupportFragmentManager().F0().isEmpty()) {
            List listF0 = hawkeyePairingFlowActivity.getSupportFragmentManager().F0();
            Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
            if (!(CollectionsKt.lastOrNull(listF0) instanceof HawkeyeLinkingConfirmationFragment)) {
                return;
            }
        }
        hawkeyePairingFlowActivity.finishFromUserAction = true;
        hawkeyePairingFlowActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initDependencyInjection() {
        l application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        this.linkingFlowSubComponent = application.i().e();
    }

    @Override // ny.b
    @NotNull
    public a e() {
        a aVar = this.linkingFlowSubComponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingFlowSubComponent");
        return null;
    }

    public int getLayoutResourceId() {
        return n.hawkeye_activity_pairing_screen;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        this.finishFromUserAction = true;
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Intent intent;
        HawkeyePairingData hawkeyePairingData;
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        initDependencyInjection();
        if (getSupportFragmentManager().y0() == 0 && (intent = getIntent()) != null && (hawkeyePairingData = (HawkeyePairingData) intent.getParcelableExtra(PAIRING_DATA_KEY)) != null) {
            ((d) this).navigator.o(HawkeyePairingFragment.INSTANCE.a(new HawkeyePairingFragment.PairingParams(hawkeyePairingData.getGuestId(), hawkeyePairingData.getVisualId(), hawkeyePairingData.getDisplayVisualId(), hawkeyePairingData.getAsset(), hawkeyePairingData.getProductId(), hawkeyePairingData.getMediaType(), hawkeyePairingData.getLaunchedFromManageMedia(), hawkeyePairingData.getIsPrimary())));
        }
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: dy.a
            public final void onBackStackChanged() {
                HawkeyePairingFlowActivity.g1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        Intent intent;
        HawkeyePairingData hawkeyePairingData;
        int i;
        int i2;
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (!isFinishing() || !this.finishFromUserAction || (intent = getIntent()) == null || (hawkeyePairingData = (HawkeyePairingData) intent.getParcelableExtra(PAIRING_DATA_KEY)) == null) {
            return;
        }
        if (hawkeyePairingData.getLaunchedFromManageMedia()) {
            i = g.pull_down_to_bottom;
            i2 = 0;
        } else {
            i = g.slide_out_to_right;
            i2 = g.slide_in_from_left;
        }
        overridePendingTransition(i2, i);
    }
}
