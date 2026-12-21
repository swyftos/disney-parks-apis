package com.go.disney.disneycruise.onboard.childpermission.ui.adapter;

import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderRM;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleListDA;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleListRM;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionToggleAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002%&B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\u001a\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$OnClickPrivacyDisclosureLinkListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "onClickChildPrivacyDisclosureListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$OnClickChildPrivacyDisclosureListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$OnClickChildPrivacyDisclosureListener;)V", "getItem", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "getOnClickChildPrivacyDisclosureListener", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$OnClickChildPrivacyDisclosureListener;", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "childPermissionToggleListDa", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA;", "getChildPermissionToggleListDa", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA;", "setChildPermissionToggleListDa", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA;)V", "childPermissionsScreen", "getChildPermissionsScreen", "setChildPermissionsScreen", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;)V", "onPrivacyDisclosureClick", "", "onMasterToggleChange", "getAppItem", "onClickEvent", "actionEventId", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "ChildPermissionToggleViewType", "OnClickChildPrivacyDisclosureListener", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionToggleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleAdapter.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class ChildPermissionToggleAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> implements ChildPermissionToggleHeaderDA.OnClickPrivacyDisclosureLinkListener, DelegateClickEventListener {
    private ChildPermissionToggleListDA childPermissionToggleListDa;
    private ChildPermissionsScreen.Apps childPermissionsScreen;
    private SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap;
    private final ChildPermissionsScreen.Apps item;
    private final OnClickChildPrivacyDisclosureListener onClickChildPrivacyDisclosureListener;

    /* JADX INFO: compiled from: ChildPermissionToggleAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$ChildPermissionToggleViewType;", "", "<init>", "(Ljava/lang/String;I)V", "CHILD_PERMISSION_TOGGLE_HEADER", "CHILD_PERMISSION_TOGGLE_LIST", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum ChildPermissionToggleViewType {
        CHILD_PERMISSION_TOGGLE_HEADER,
        CHILD_PERMISSION_TOGGLE_LIST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ChildPermissionToggleViewType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChildPermissionToggleAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionToggleAdapter$OnClickChildPrivacyDisclosureListener;", "", "onChildPrivacyDisclosureClick", "", "onToggleChange", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnClickChildPrivacyDisclosureListener {
        void onChildPrivacyDisclosureClick();

        void onToggleChange();
    }

    public final ChildPermissionsScreen.Apps getItem() {
        return this.item;
    }

    public final OnClickChildPrivacyDisclosureListener getOnClickChildPrivacyDisclosureListener() {
        return this.onClickChildPrivacyDisclosureListener;
    }

    public ChildPermissionToggleAdapter(ChildPermissionsScreen.Apps apps, OnClickChildPrivacyDisclosureListener onClickChildPrivacyDisclosureListener) {
        Intrinsics.checkNotNullParameter(apps, "item");
        Intrinsics.checkNotNullParameter(onClickChildPrivacyDisclosureListener, "onClickChildPrivacyDisclosureListener");
        this.item = apps;
        this.onClickChildPrivacyDisclosureListener = onClickChildPrivacyDisclosureListener;
        this.delegatesMap = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        this.childPermissionToggleListDa = new ChildPermissionToggleListDA(this);
        this.delegatesMap.put(ChildPermissionToggleViewType.CHILD_PERMISSION_TOGGLE_HEADER.ordinal(), new ChildPermissionToggleHeaderDA(this));
        ChildPermissionToggleListDA childPermissionToggleListDA = this.childPermissionToggleListDa;
        if (childPermissionToggleListDA != null) {
            this.delegatesMap.put(ChildPermissionToggleViewType.CHILD_PERMISSION_TOGGLE_LIST.ordinal(), childPermissionToggleListDA);
        }
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.putAll(this.delegatesMap);
        setItemsAndNotify(CollectionsKt.mutableListOf(new RecyclerViewType[]{new ChildPermissionToggleHeaderRM(apps), new ChildPermissionToggleListRM(apps)}));
    }

    public final ChildPermissionToggleListDA getChildPermissionToggleListDa() {
        return this.childPermissionToggleListDa;
    }

    public final void setChildPermissionToggleListDa(ChildPermissionToggleListDA childPermissionToggleListDA) {
        this.childPermissionToggleListDa = childPermissionToggleListDA;
    }

    public final ChildPermissionsScreen.Apps getChildPermissionsScreen() {
        return this.childPermissionsScreen;
    }

    public final void setChildPermissionsScreen(ChildPermissionsScreen.Apps apps) {
        this.childPermissionsScreen = apps;
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA.OnClickPrivacyDisclosureLinkListener
    public void onPrivacyDisclosureClick() {
        this.onClickChildPrivacyDisclosureListener.onChildPrivacyDisclosureClick();
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA.OnClickPrivacyDisclosureLinkListener
    public void onMasterToggleChange() {
        ChildPermissionToggleListDA childPermissionToggleListDA = this.childPermissionToggleListDa;
        if (childPermissionToggleListDA != null) {
            childPermissionToggleListDA.notifyUi();
        }
        this.onClickChildPrivacyDisclosureListener.onToggleChange();
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA.OnClickPrivacyDisclosureLinkListener
    public void getAppItem(ChildPermissionsScreen.Apps item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.childPermissionsScreen = item;
    }

    /* JADX INFO: renamed from: getAppItem, reason: from getter */
    public final ChildPermissionsScreen.Apps getChildPermissionsScreen() {
        return this.childPermissionsScreen;
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        if (actionEventId == 0) {
            notifyDataSetChanged();
            this.onClickChildPrivacyDisclosureListener.onToggleChange();
        }
    }
}
