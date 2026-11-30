package com.disney.wdpro.ma.detail.ui.detail.nav_outputs;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.q;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.ui.cancel.MACancelActivity;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.common.MADetailConstants;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment;
import com.disney.wdpro.support.anim.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\b\u0019\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;", "mapper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;", "parkMapper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;)V", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "entitlementGuests", "", "onCancel", "(Ljava/util/List;)V", "", "facilityId", "onGetDirections", "(Ljava/lang/String;)V", "onNavigateToFinderDetails", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "parkModel", "onFindWhereYouWantToGo", "deeplinkUriString", "onNavigateToDeeplink", "Landroid/content/Context;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMADetailNavigationOutputs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADetailNavigationOutputs.kt\ncom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1642#2,10:61\n1915#2:71\n1916#2:73\n1652#2:74\n1#3:72\n*S KotlinDebug\n*F\n+ 1 MADetailNavigationOutputs.kt\ncom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs\n*L\n32#1:61,10\n32#1:71\n32#1:73\n32#1:74\n32#1:72\n*E\n"})
public final class MADetailNavigationOutputs {

    @NotNull
    private final Context context;

    @NotNull
    private final EntitlementGuestDetailsToMAEntitlementPartyGuest mapper;

    @Nullable
    private final c navigator;

    @NotNull
    private final MAEntitlementParkModelToMAReplacementParkInfoMapper parkMapper;

    @Inject
    public MADetailNavigationOutputs(@NotNull Context context, @Nullable c cVar, @NotNull EntitlementGuestDetailsToMAEntitlementPartyGuest entitlementGuestDetailsToMAEntitlementPartyGuest, @NotNull MAEntitlementParkModelToMAReplacementParkInfoMapper mAEntitlementParkModelToMAReplacementParkInfoMapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementGuestDetailsToMAEntitlementPartyGuest, "mapper");
        Intrinsics.checkNotNullParameter(mAEntitlementParkModelToMAReplacementParkInfoMapper, "parkMapper");
        this.context = context;
        this.navigator = cVar;
        this.mapper = entitlementGuestDetailsToMAEntitlementPartyGuest;
        this.parkMapper = mAEntitlementParkModelToMAReplacementParkInfoMapper;
    }

    public final void onCancel(@NotNull List<EntitlementGuestDetails> entitlementGuests) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarV;
        IntentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(entitlementGuests, "entitlementGuests");
        c cVar = this.navigator;
        if (cVar != null) {
            MACancelActivity.Companion companion = MACancelActivity.INSTANCE;
            Activity activityH = cVar.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = entitlementGuests.iterator();
            while (it.hasNext()) {
                MAEntitlementPartyGuest mAEntitlementPartyGuestInvoke = this.mapper.invoke((EntitlementGuestDetails) it.next());
                if (mAEntitlementPartyGuestInvoke != null) {
                    arrayList.add(mAEntitlementPartyGuestInvoke);
                }
            }
            IntentNavigationEntry.b bVarW2 = cVar.w(companion.createIntent(activityH, arrayList));
            if (bVarW2 == null || (bVarW = bVarW2.w(d.STACK)) == null || (bVarV = bVarW.v(MADetailConstants.MA_DETAIL_REQUEST_CODE)) == null || (bVarWithAnimations = bVarV.withAnimations(new com.disney.wdpro.support.anim.d())) == null) {
                return;
            }
            bVarWithAnimations.navigate();
        }
    }

    public final void onFindWhereYouWantToGo(@NotNull List<EntitlementParkModel> parkModel) {
        FragmentNavigationEntry.b bVarV;
        FragmentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(parkModel, "parkModel");
        MAReplacementOptionsFragment.Config config = new MAReplacementOptionsFragment.Config(this.parkMapper.invoke(parkModel));
        c cVar = this.navigator;
        if (cVar == null || (bVarV = cVar.v(MAReplacementOptionsFragment.INSTANCE.newInstance(config))) == null || (bVarWithAnimations = bVarV.withAnimations(new e())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    public final void onGetDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Uri uriA = com.disney.wdpro.commons.deeplink.o0.a(this.context, q.DIRECTIONS.getLink() + "?facilityId=" + facilityId);
        c cVar = this.navigator;
        if (cVar != null) {
            cVar.o(new DeepLinkNavigationEntry.b(uriA).withAnimations(new e()).k());
        }
    }

    public final void onNavigateToDeeplink(@NotNull String deeplinkUriString) {
        Intrinsics.checkNotNullParameter(deeplinkUriString, "deeplinkUriString");
        c cVar = this.navigator;
        if (cVar != null) {
            cVar.o(new DeepLinkNavigationEntry.b(deeplinkUriString).k());
        }
    }

    public final void onNavigateToFinderDetails(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Uri uriA = com.disney.wdpro.commons.deeplink.o0.a(this.context, q.DETAIL.getLink() + "?facilityId=" + facilityId);
        c cVar = this.navigator;
        if (cVar != null) {
            cVar.o(new DeepLinkNavigationEntry.b(uriA).k());
        }
    }
}
