package com.disney.wdpro.hawkeye.ui.link.confirmation;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.s;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.k;
import tu.j;
import tu.l;
import v1.v;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000278B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00105\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u0006>²\u0006\u000e\u0010:\u001a\u0004\u0018\u0001098\nX\u008a\u0084\u0002²\u0006\u0014\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment;", "Landroidx/fragment/app/Fragment;", "Ltu/f;", "<init>", "()V", "", "initDependencyInjection", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;", "navState", "q0", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;)V", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "params", "r0", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "m0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "p0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "o0", "()Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f;", "viewModel", "Companion", "LinkingConfirmationParams", "a", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "uiState", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/a;", "fireworksEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeLinkingConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLinkingConfirmationFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n106#2,15:161\n1282#3,6:176\n85#4:182\n85#4:183\n*S KotlinDebug\n*F\n+ 1 HawkeyeLinkingConfirmationFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment\n*L\n51#1:161,15\n71#1:176,6\n61#1:182\n62#1:183\n*E\n"})
public final class HawkeyeLinkingConfirmationFragment extends Fragment implements tu.f, TraceFieldInterface {

    @NotNull
    private static final String LINKING_CONFIRMATION_DATA_ARG = "LINKING_CONFIRMATION_DATA_ARG";
    public Trace _nr_trace;

    @Inject
    public MABannerFactory bannerFactory;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.link.confirmation.f> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0001-BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b(\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "Landroid/os/Parcelable;", "", uy.c.GUEST_ID, "deviceVid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "", "launchedFromManageMedia", "productId", "isPrimary", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "mediaState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;ZLjava/lang/String;ZLcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Z", "c", "()Z", "e", "f", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "d", "()Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "MediaState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LinkingConfirmationParams implements Parcelable {

        @Nullable
        private final MAAssetType asset;

        @NotNull
        private final String deviceVid;

        @NotNull
        private final String guestId;
        private final boolean isPrimary;
        private final boolean launchedFromManageMedia;

        @NotNull
        private final MediaState mediaState;

        @NotNull
        private final String productId;

        @NotNull
        public static final Parcelable.Creator<LinkingConfirmationParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "LINKED", "PAIRED", "UPDATED", "PAIRING_NOT_REQUIRED", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum MediaState implements Parcelable {
            LINKED,
            PAIRED,
            UPDATED,
            PAIRING_NOT_REQUIRED;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static final Parcelable.Creator<MediaState> CREATOR = new a();

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<MediaState> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MediaState createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return MediaState.valueOf(parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MediaState[] newArray(int i) {
                    return new MediaState[i];
                }
            }

            @NotNull
            public static EnumEntries<MediaState> getEntries() {
                return $ENTRIES;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(name());
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<LinkingConfirmationParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LinkingConfirmationParams createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                MAAssetType parcelable = parcel.readParcelable(LinkingConfirmationParams.class.getClassLoader());
                boolean z2 = false;
                if (parcel.readInt() != 0) {
                    z2 = true;
                    z = true;
                } else {
                    z = true;
                }
                String string3 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new LinkingConfirmationParams(string, string2, parcelable, z2, string3, z, MediaState.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LinkingConfirmationParams[] newArray(int i) {
                return new LinkingConfirmationParams[i];
            }
        }

        public LinkingConfirmationParams(@NotNull String str, @NotNull String str2, @Nullable MAAssetType mAAssetType, boolean z, @NotNull String str3, boolean z2, @NotNull MediaState mediaState) {
            Intrinsics.checkNotNullParameter(str, uy.c.GUEST_ID);
            Intrinsics.checkNotNullParameter(str2, "deviceVid");
            Intrinsics.checkNotNullParameter(str3, "productId");
            Intrinsics.checkNotNullParameter(mediaState, "mediaState");
            this.guestId = str;
            this.deviceVid = str2;
            this.asset = mAAssetType;
            this.launchedFromManageMedia = z;
            this.productId = str3;
            this.isPrimary = z2;
            this.mediaState = mediaState;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeviceVid() {
            return this.deviceVid;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLaunchedFromManageMedia() {
            return this.launchedFromManageMedia;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MediaState getMediaState() {
            return this.mediaState;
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
            if (!(other instanceof LinkingConfirmationParams)) {
                return false;
            }
            LinkingConfirmationParams linkingConfirmationParams = (LinkingConfirmationParams) other;
            return Intrinsics.areEqual(this.guestId, linkingConfirmationParams.guestId) && Intrinsics.areEqual(this.deviceVid, linkingConfirmationParams.deviceVid) && Intrinsics.areEqual(this.asset, linkingConfirmationParams.asset) && this.launchedFromManageMedia == linkingConfirmationParams.launchedFromManageMedia && Intrinsics.areEqual(this.productId, linkingConfirmationParams.productId) && this.isPrimary == linkingConfirmationParams.isPrimary && this.mediaState == linkingConfirmationParams.mediaState;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            int iHashCode = ((this.guestId.hashCode() * 31) + this.deviceVid.hashCode()) * 31;
            MAAssetType mAAssetType = this.asset;
            return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + this.productId.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + this.mediaState.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkingConfirmationParams(guestId=" + this.guestId + ", deviceVid=" + this.deviceVid + ", asset=" + this.asset + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", productId=" + this.productId + ", isPrimary=" + this.isPrimary + ", mediaState=" + this.mediaState + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.deviceVid);
            dest.writeParcelable(this.asset, flags);
            dest.writeInt(this.launchedFromManageMedia ? 1 : 0);
            dest.writeString(this.productId);
            dest.writeInt(this.isPrimary ? 1 : 0);
            this.mediaState.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "params", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", HawkeyeLinkingConfirmationFragment.LINKING_CONFIRMATION_DATA_ARG, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull LinkingConfirmationParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment = new HawkeyeLinkingConfirmationFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeLinkingConfirmationFragment.LINKING_CONFIRMATION_DATA_ARG, params);
            hawkeyeLinkingConfirmationFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(hawkeyeLinkingConfirmationFragment).withAnimations(new com.disney.wdpro.support.anim.g()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.disney.wdpro.hawkeye.ui.link.confirmation.f.a, Unit> {
        b(Object obj) {
            super(1, obj, HawkeyeLinkingConfirmationFragment.class, "handleExitNavigation", "handleExitNavigation(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationViewModel$ActivityNavigationActionState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(com.disney.wdpro.hawkeye.ui.link.confirmation.f.a aVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((HawkeyeLinkingConfirmationFragment) ((CallableReference) this).receiver).q0(aVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((com.disney.wdpro.hawkeye.ui.link.confirmation.f.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c;", MMEConstants.CUSTOM_INFO_LOG, "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment$initViewModel$2", f = "HawkeyeLinkingConfirmationFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.ui.link.confirmation.f.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.ui.link.confirmation.f.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = HawkeyeLinkingConfirmationFragment.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.hawkeye.ui.link.confirmation.f.c cVar = (com.disney.wdpro.hawkeye.ui.link.confirmation.f.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!(cVar instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.c.ContentErrorEvent)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeLinkingConfirmationFragment.this.m0().showBanner(((com.disney.wdpro.hawkeye.ui.link.confirmation.f.c.ContentErrorEvent) cVar).getBannerConfig());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m446invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m447invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m448invoke() {
            return androidx.fragment.app.s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class h extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            s sVarA = androidx.fragment.app.s0.a(this.$owner$delegate);
            s sVar = sVarA instanceof s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public HawkeyeLinkingConfirmationFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.confirmation.b
            public final Object invoke() {
                return HawkeyeLinkingConfirmationFragment.w0(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e(this)));
        this.viewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.hawkeye.ui.link.confirmation.f.class), new g(lazy), new h(null, lazy), function0);
    }

    private final void initDependencyInjection() {
        ny.b bVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(bVarRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ny.b bVar = (androidx.appcompat.app.d) bVarRequireActivity;
        SnowballHeader snowballHeaderFindViewById = bVar.findViewById(l.toolbar);
        if (snowballHeaderFindViewById != null) {
            snowballHeaderFindViewById.setVisibility(8);
        }
        bVar.e().a().a(new my.d(bVar, getViewLifecycleOwner().getLifecycle())).build().a(this);
    }

    private final com.disney.wdpro.hawkeye.ui.link.confirmation.f o0() {
        return (com.disney.wdpro.hawkeye.ui.link.confirmation.f) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q0(com.disney.wdpro.hawkeye.ui.link.confirmation.f.a navState) throws NoWhenBranchMatchedException {
        r activity;
        if (navState.getIsMediaPaired() && (activity = getActivity()) != null) {
            activity.setResult(-1);
        }
        if (!(navState instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.a.BackPress)) {
            if (!(navState instanceof com.disney.wdpro.hawkeye.ui.link.confirmation.f.a.Finish)) {
                throw new NoWhenBranchMatchedException();
            }
            requireActivity().finish();
        } else {
            r activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
            }
        }
    }

    private final void r0(LinkingConfirmationParams params) {
        o0().A().observe(getViewLifecycleOwner(), new d(new b(this)));
        k.P(k.U(o0().getEventsFlow(), new c(null)), f0.a(this));
        o0().D(params.getGuestId(), params.getDeviceVid(), params.getLaunchedFromManageMedia(), params.getProductId(), params.getIsPrimary(), params.getMediaState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(final HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, LinkingConfirmationParams linkingConfirmationParams, m mVar, int i) {
        MAAssetType mAImageAsset;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1847275236, i, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment.onCreateView.<anonymous> (HawkeyeLinkingConfirmationFragment.kt:60)");
            }
            v4 v4VarD = w1.c.d(hawkeyeLinkingConfirmationFragment.o0().getUiStateLiveData(), mVar, 0);
            v4 v4VarD2 = w1.c.d(hawkeyeLinkingConfirmationFragment.o0().C(), mVar, 0);
            if (linkingConfirmationParams == null || (mAImageAsset = linkingConfirmationParams.getAsset()) == null) {
                mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(j.hawkeye_mbp_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
            com.disney.wdpro.hawkeye.ui.link.confirmation.f.d dVarT0 = t0(v4VarD);
            if (dVarT0 == null) {
                mVar.s(-760217547);
            } else {
                mVar.s(-760217546);
                MAConsumeOnceEvent<FireworksGestureModel> mAConsumeOnceEventU0 = u0(v4VarD2);
                boolean zP = mVar.P(hawkeyeLinkingConfirmationFragment);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.confirmation.d
                        public final Object invoke(Object obj) {
                            return HawkeyeLinkingConfirmationFragment.v0(this.a, (f.b) obj);
                        }
                    };
                    mVar.G(objN);
                }
                ly.r.v(dVarT0, mAImageAsset, mAConsumeOnceEventU0, (Function1) objN, null, mVar, 0, 16);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final com.disney.wdpro.hawkeye.ui.link.confirmation.f.d t0(v4<? extends com.disney.wdpro.hawkeye.ui.link.confirmation.f.d> v4Var) {
        return (com.disney.wdpro.hawkeye.ui.link.confirmation.f.d) v4Var.getValue();
    }

    private static final MAConsumeOnceEvent<FireworksGestureModel> u0(v4<MAConsumeOnceEvent<FireworksGestureModel>> v4Var) {
        return (MAConsumeOnceEvent) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, com.disney.wdpro.hawkeye.ui.link.confirmation.f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "action");
        hawkeyeLinkingConfirmationFragment.o0().E(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c w0(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment) {
        return hawkeyeLinkingConfirmationFragment.p0();
    }

    @NotNull
    public final MABannerFactory m0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    public boolean onBackPressed() {
        r activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeLinkingConfirmationFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeLinkingConfirmationFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        final LinkingConfirmationParams linkingConfirmationParams = arguments != null ? (LinkingConfirmationParams) arguments.getParcelable(LINKING_CONFIRMATION_DATA_ARG) : null;
        if (linkingConfirmationParams != null) {
            initDependencyInjection();
            r0(linkingConfirmationParams);
        }
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-1847275236, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.link.confirmation.c
            public final Object invoke(Object obj, Object obj2) {
                return HawkeyeLinkingConfirmationFragment.s0(this.a, linkingConfirmationParams, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.link.confirmation.f> p0() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.link.confirmation.f> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
