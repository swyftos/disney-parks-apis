package com.go.disney.disneycruise.onboard.childpermission.ui.adapter;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenEmptyViewDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenHeaderDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenHeaderRM;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenTermsConditionRM;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionScreenViewRM;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionScreenAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR(\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionScreenAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "onClickPrivacyPolicyLinkListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;)V", "getItem", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "getOnClickPrivacyPolicyLinkListener", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenTermsConditionDA$OnClickPrivacyPolicyLinkListener;", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "getDelegatesMap", "()Landroidx/collection/SparseArrayCompat;", "setDelegatesMap", "(Landroidx/collection/SparseArrayCompat;)V", "AppPermissionViewType", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionScreenAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    private SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap;
    private final MinorPermissionContentInfo item;
    private final ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener;

    /* JADX INFO: compiled from: ChildPermissionScreenAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionScreenAdapter$AppPermissionViewType;", "", "<init>", "(Ljava/lang/String;I)V", "APP_PERMISSION_EMPTY_VIEW", "APP_PERMISSION_HEADER", "APP_PERMISSION_PRIVACY", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum AppPermissionViewType {
        APP_PERMISSION_EMPTY_VIEW,
        APP_PERMISSION_HEADER,
        APP_PERMISSION_PRIVACY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AppPermissionViewType> getEntries() {
            return $ENTRIES;
        }
    }

    public final MinorPermissionContentInfo getItem() {
        return this.item;
    }

    public final ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener getOnClickPrivacyPolicyLinkListener() {
        return this.onClickPrivacyPolicyLinkListener;
    }

    public ChildPermissionScreenAdapter(MinorPermissionContentInfo minorPermissionContentInfo, ChildPermissionScreenTermsConditionDA.OnClickPrivacyPolicyLinkListener onClickPrivacyPolicyLinkListener) {
        Intrinsics.checkNotNullParameter(minorPermissionContentInfo, "item");
        Intrinsics.checkNotNullParameter(onClickPrivacyPolicyLinkListener, "onClickPrivacyPolicyLinkListener");
        this.item = minorPermissionContentInfo;
        this.onClickPrivacyPolicyLinkListener = onClickPrivacyPolicyLinkListener;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        this.delegatesMap = sparseArrayCompat;
        sparseArrayCompat.put(AppPermissionViewType.APP_PERMISSION_EMPTY_VIEW.ordinal(), new ChildPermissionScreenEmptyViewDA());
        this.delegatesMap.put(AppPermissionViewType.APP_PERMISSION_HEADER.ordinal(), new ChildPermissionScreenHeaderDA());
        this.delegatesMap.put(AppPermissionViewType.APP_PERMISSION_PRIVACY.ordinal(), new ChildPermissionScreenTermsConditionDA(onClickPrivacyPolicyLinkListener));
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.putAll(this.delegatesMap);
        setItemsAndNotify(CollectionsKt.mutableListOf(new RecyclerViewType[]{new ChildPermissionScreenViewRM(), new ChildPermissionScreenHeaderRM(minorPermissionContentInfo.getPrivacyInterstitialScreen()), new ChildPermissionScreenTermsConditionRM(minorPermissionContentInfo.getPrivacyDisclosure())}));
    }

    public final SparseArrayCompat<DelegateAdapter<?, ?>> getDelegatesMap() {
        return this.delegatesMap;
    }

    public final void setDelegatesMap(SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat) {
        Intrinsics.checkNotNullParameter(sparseArrayCompat, "<set-?>");
        this.delegatesMap = sparseArrayCompat;
    }
}
