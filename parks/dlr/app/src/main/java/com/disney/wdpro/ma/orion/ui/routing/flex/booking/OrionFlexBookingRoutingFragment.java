package com.disney.wdpro.ma.orion.ui.routing.flex.booking;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.di.OrionFlexBookingRoutingModule;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020+H\u0002J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00105\u001a\u00020+H\u0016J\u001a\u00106\u001a\u00020+2\u0006\u00107\u001a\u0002002\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00108\u001a\u00020+H\u0002J\u0010\u00109\u001a\u00020+2\u0006\u0010:\u001a\u00020;H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "snowballHeader", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeader", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeader", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "somethingWentWrongDebugHelper", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "getSomethingWentWrongDebugHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "setSomethingWentWrongDebugHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "injectDependencies", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", "view", "initViewModel", "showLoadingScreen", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexBookingRoutingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexBookingRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,138:1\n9#2,4:139\n1#3:143\n10#4,3:144\n13#4:148\n10#5:147\n*S KotlinDebug\n*F\n+ 1 OrionFlexBookingRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment\n*L\n107#1:139,4\n50#1:144,3\n50#1:148\n50#1:147\n*E\n"})
public final class OrionFlexBookingRoutingFragment extends OrionFragment {

    @NotNull
    private static final String ARG_ELIGIBILITY_CONFIG = "ARG_ELIGIBILITY_CONFIG";

    @NotNull
    private static final String LOADER_TAG = "OrionFlexBookingRoutingLoader";

    @Inject
    public MADefaultImageLoader imageLoader;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MAHeaderHelper snowballHeader;

    @Inject
    public SomethingWentWrongDebugHelper somethingWentWrongDebugHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.routing.flex.booking.c
        public final Object invoke() {
            return OrionFlexBookingRoutingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexBookingRoutingViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", OrionFlexBookingRoutingFragment.ARG_ELIGIBILITY_CONFIG, "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "OrionFlexBookingRoutingFragmentNavData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jc\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020*HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "geniePlusCompletionDeepLink", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "onboardedIds", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", "showCloseOnGeniePurchaseFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/time/LocalTime;ZZ)V", "getCompletionDeepLink", "()Ljava/lang/String;", "getGeniePlusCompletionDeepLink", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getOnboardedIds", "()Ljava/util/List;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getAvailTime", "()Ljava/time/LocalTime;", "getHasSeenIntro", "()Z", "getShowCloseOnGeniePurchaseFlow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexBookingRoutingFragmentNavData implements Parcelable {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<OrionFlexBookingRoutingFragmentNavData> CREATOR = new Creator();

            @NotNull
            private final LocalTime availTime;

            @Nullable
            private final String completionDeepLink;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @Nullable
            private final String geniePlusCompletionDeepLink;
            private final boolean hasSeenIntro;

            @NotNull
            private final List<String> onboardedIds;

            @NotNull
            private final OrionProductType productType;
            private final boolean showCloseOnGeniePurchaseFlow;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<OrionFlexBookingRoutingFragmentNavData> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OrionFlexBookingRoutingFragmentNavData createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                    ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                    OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                    LocalTime localTime = (LocalTime) parcel.readSerializable();
                    boolean z = false;
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    return new OrionFlexBookingRoutingFragmentNavData(string, string2, orionFacilityInfoCreateFromParcel, arrayListCreateStringArrayList, orionProductTypeValueOf, localTime, z, parcel.readInt() != 0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OrionFlexBookingRoutingFragmentNavData[] newArray(int i) {
                    return new OrionFlexBookingRoutingFragmentNavData[i];
                }
            }

            public OrionFlexBookingRoutingFragmentNavData(@Nullable String str, @Nullable String str2, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull List<String> list, @NotNull OrionProductType orionProductType, @NotNull LocalTime localTime, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(list, "onboardedIds");
                Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
                this.completionDeepLink = str;
                this.geniePlusCompletionDeepLink = str2;
                this.facilityInfo = orionFacilityInfo;
                this.onboardedIds = list;
                this.productType = orionProductType;
                this.availTime = localTime;
                this.hasSeenIntro = z;
                this.showCloseOnGeniePurchaseFlow = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionFlexBookingRoutingFragmentNavData copy$default(OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData, String str, String str2, OrionFacilityInfo orionFacilityInfo, List list, OrionProductType orionProductType, LocalTime localTime, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexBookingRoutingFragmentNavData.completionDeepLink;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexBookingRoutingFragmentNavData.geniePlusCompletionDeepLink;
                }
                if ((i & 4) != 0) {
                    orionFacilityInfo = orionFlexBookingRoutingFragmentNavData.facilityInfo;
                }
                if ((i & 8) != 0) {
                    list = orionFlexBookingRoutingFragmentNavData.onboardedIds;
                }
                if ((i & 16) != 0) {
                    orionProductType = orionFlexBookingRoutingFragmentNavData.productType;
                }
                if ((i & 32) != 0) {
                    localTime = orionFlexBookingRoutingFragmentNavData.availTime;
                }
                if ((i & 64) != 0) {
                    z = orionFlexBookingRoutingFragmentNavData.hasSeenIntro;
                }
                if ((i & 128) != 0) {
                    z2 = orionFlexBookingRoutingFragmentNavData.showCloseOnGeniePurchaseFlow;
                }
                boolean z3 = z;
                boolean z4 = z2;
                OrionProductType orionProductType2 = orionProductType;
                LocalTime localTime2 = localTime;
                return orionFlexBookingRoutingFragmentNavData.copy(str, str2, orionFacilityInfo, list, orionProductType2, localTime2, z3, z4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGeniePlusCompletionDeepLink() {
                return this.geniePlusCompletionDeepLink;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final List<String> component4() {
                return this.onboardedIds;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final OrionProductType getProductType() {
                return this.productType;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getHasSeenIntro() {
                return this.hasSeenIntro;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getShowCloseOnGeniePurchaseFlow() {
                return this.showCloseOnGeniePurchaseFlow;
            }

            @NotNull
            public final OrionFlexBookingRoutingFragmentNavData copy(@Nullable String completionDeepLink, @Nullable String geniePlusCompletionDeepLink, @NotNull OrionFacilityInfo facilityInfo, @NotNull List<String> onboardedIds, @NotNull OrionProductType productType, @NotNull LocalTime availTime, boolean hasSeenIntro, boolean showCloseOnGeniePurchaseFlow) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
                return new OrionFlexBookingRoutingFragmentNavData(completionDeepLink, geniePlusCompletionDeepLink, facilityInfo, onboardedIds, productType, availTime, hasSeenIntro, showCloseOnGeniePurchaseFlow);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexBookingRoutingFragmentNavData)) {
                    return false;
                }
                OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData = (OrionFlexBookingRoutingFragmentNavData) other;
                return Intrinsics.areEqual(this.completionDeepLink, orionFlexBookingRoutingFragmentNavData.completionDeepLink) && Intrinsics.areEqual(this.geniePlusCompletionDeepLink, orionFlexBookingRoutingFragmentNavData.geniePlusCompletionDeepLink) && Intrinsics.areEqual(this.facilityInfo, orionFlexBookingRoutingFragmentNavData.facilityInfo) && Intrinsics.areEqual(this.onboardedIds, orionFlexBookingRoutingFragmentNavData.onboardedIds) && this.productType == orionFlexBookingRoutingFragmentNavData.productType && Intrinsics.areEqual(this.availTime, orionFlexBookingRoutingFragmentNavData.availTime) && this.hasSeenIntro == orionFlexBookingRoutingFragmentNavData.hasSeenIntro && this.showCloseOnGeniePurchaseFlow == orionFlexBookingRoutingFragmentNavData.showCloseOnGeniePurchaseFlow;
            }

            @NotNull
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            @Nullable
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Nullable
            public final String getGeniePlusCompletionDeepLink() {
                return this.geniePlusCompletionDeepLink;
            }

            public final boolean getHasSeenIntro() {
                return this.hasSeenIntro;
            }

            @NotNull
            public final List<String> getOnboardedIds() {
                return this.onboardedIds;
            }

            @NotNull
            public final OrionProductType getProductType() {
                return this.productType;
            }

            public final boolean getShowCloseOnGeniePurchaseFlow() {
                return this.showCloseOnGeniePurchaseFlow;
            }

            public int hashCode() {
                String str = this.completionDeepLink;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.geniePlusCompletionDeepLink;
                return ((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.facilityInfo.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.availTime.hashCode()) * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + Boolean.hashCode(this.showCloseOnGeniePurchaseFlow);
            }

            @NotNull
            public String toString() {
                return "OrionFlexBookingRoutingFragmentNavData(completionDeepLink=" + this.completionDeepLink + ", geniePlusCompletionDeepLink=" + this.geniePlusCompletionDeepLink + ", facilityInfo=" + this.facilityInfo + ", onboardedIds=" + this.onboardedIds + ", productType=" + this.productType + ", availTime=" + this.availTime + ", hasSeenIntro=" + this.hasSeenIntro + ", showCloseOnGeniePurchaseFlow=" + this.showCloseOnGeniePurchaseFlow + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.completionDeepLink);
                dest.writeString(this.geniePlusCompletionDeepLink);
                this.facilityInfo.writeToParcel(dest, flags);
                dest.writeStringList(this.onboardedIds);
                dest.writeString(this.productType.name());
                dest.writeSerializable(this.availTime);
                dest.writeInt(this.hasSeenIntro ? 1 : 0);
                dest.writeInt(this.showCloseOnGeniePurchaseFlow ? 1 : 0);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionFlexBookingRoutingFragment createNewInstance(@NotNull OrionFlexBookingRoutingFragmentNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment = new OrionFlexBookingRoutingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexBookingRoutingFragment.ARG_ELIGIBILITY_CONFIG, config);
            orionFlexBookingRoutingFragment.setArguments(bundle);
            return orionFlexBookingRoutingFragment;
        }

        private Companion() {
        }
    }

    private final OrionFlexBookingRoutingViewModel getViewModel() {
        return (OrionFlexBookingRoutingViewModel) this.viewModel.getValue();
    }

    private final void initViewModel() {
        Parcelable parcelable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_ELIGIBILITY_CONFIG, Companion.OrionFlexBookingRoutingFragmentNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_ELIGIBILITY_CONFIG);
                if (!(parcelable2 instanceof Companion.OrionFlexBookingRoutingFragmentNavData)) {
                    parcelable2 = null;
                }
                parcelable = (Companion.OrionFlexBookingRoutingFragmentNavData) parcelable2;
            }
            Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData = (Companion.OrionFlexBookingRoutingFragmentNavData) parcelable;
            if (orionFlexBookingRoutingFragmentNavData != null) {
                getViewModel().initFlow(orionFlexBookingRoutingFragmentNavData);
            }
        }
    }

    private final void injectDependencies() {
        OrionFlexBookingActivitySubcomponentProvider orionFlexBookingActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexBookingActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider");
        orionFlexBookingActivitySubcomponentProviderRequireActivity.getFlexBookingActivitySubcomponent().getOrionFlexBookingRoutingSubcomponentBuilder().flexBookingRoutingModule(new OrionFlexBookingRoutingModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(final OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, OrionFlexBookingRoutingViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        if (uIState instanceof OrionFlexBookingRoutingViewModel.UIState.Failure) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexBookingRoutingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
            }
            OrionFlexBookingRoutingViewModel.UIState.Failure failure = (OrionFlexBookingRoutingViewModel.UIState.Failure) uIState;
            orionFlexBookingRoutingFragment.getSomethingWentWrongDebugHelper$orion_ui_release().log(new SomethingWentWrongDebugHelper.DebugInfo(failure.getThrowable()));
            orionFlexBookingRoutingFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(new OrionErrors.General(false), failure.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.routing.flex.booking.b
                public final Object invoke(Object obj) {
                    return OrionFlexBookingRoutingFragment.onViewCreated$lambda$0$0(this.a, (BannerAction) obj);
                }
            });
        } else if (Intrinsics.areEqual(uIState, OrionFlexBookingRoutingViewModel.UIState.DismissLoader.INSTANCE)) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionFlexBookingRoutingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay2, false, 1, null);
            }
        } else {
            if (!(uIState instanceof OrionFlexBookingRoutingViewModel.UIState.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            orionFlexBookingRoutingFragment.showLoadingScreen(((OrionFlexBookingRoutingViewModel.UIState.Loading) uIState).getLoaderConfig());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        r activity = orionFlexBookingRoutingFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void showLoadingScreen(OrionFullScreenLoaderConfig loaderConfig) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            orionVistaLoaderOverlay.show(loaderConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexBookingRoutingViewModel viewModel_delegate$lambda$0(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment) {
        return (OrionFlexBookingRoutingViewModel) v1.d(orionFlexBookingRoutingFragment, orionFlexBookingRoutingFragment.getViewModelFactory()).a(OrionFlexBookingRoutingViewModel.class);
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getSnowballHeader() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeader;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public final SomethingWentWrongDebugHelper getSomethingWentWrongDebugHelper$orion_ui_release() {
        SomethingWentWrongDebugHelper somethingWentWrongDebugHelper = this.somethingWentWrongDebugHelper;
        if (somethingWentWrongDebugHelper != null) {
            return somethingWentWrongDebugHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("somethingWentWrongDebugHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionFlexBookingRoutingViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionFlexBookingRoutingViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_routing_loader, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) viewInflate.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionFlexBookingRoutingFragment.class).getSimpleName(), null, null, 12, null);
        } else {
            orionVistaLoaderOverlay = null;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        return viewInflate;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionFlexBookingRoutingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.routing.flex.booking.a
            public final Object invoke(Object obj) {
                return OrionFlexBookingRoutingFragment.onViewCreated$lambda$0(this.a, (OrionFlexBookingRoutingViewModel.UIState) obj);
            }
        }));
        initViewModel();
    }

    public final void setImageLoader(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setSnowballHeader(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeader = mAHeaderHelper;
    }

    public final void setSomethingWentWrongDebugHelper$orion_ui_release(@NotNull SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "<set-?>");
        this.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionFlexBookingRoutingViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
