package com.disney.cruise.disneycruise.adapters;

import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.adapters.delegates.MinorPermissionsTutorialHeaderDA;
import com.disney.cruise.disneycruise.adapters.delegates.MinorPermissionsTutorialImageDA;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinorPermissionsTutorialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR0\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter$OnCloseClickListener;", "listener", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter$OnCloseClickListener;)V", "", "showMandatoryComponents", "()V", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "getDelegatesMap", "()Landroidx/collection/SparseArrayCompat;", "setDelegatesMap", "(Landroidx/collection/SparseArrayCompat;)V", "MinorPermissionsTutorialViewType", "OnCloseClickListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MinorPermissionsTutorialAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    private SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap;

    /* JADX INFO: compiled from: MinorPermissionsTutorialAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter$MinorPermissionsTutorialViewType;", "", "<init>", "(Ljava/lang/String;I)V", "MINOR_PERMISSION_TUTORIAL_HEADER", "MINOR_PERMISSION_TUTORIAL_IMAGE", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum MinorPermissionsTutorialViewType {
        MINOR_PERMISSION_TUTORIAL_HEADER,
        MINOR_PERMISSION_TUTORIAL_IMAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: MinorPermissionsTutorialAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter$OnCloseClickListener;", "", "onCloseViewClicked", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnCloseClickListener {
        void onCloseViewClicked();
    }

    public MinorPermissionsTutorialAdapter(final OnCloseClickListener onCloseClickListener) {
        Intrinsics.checkNotNullParameter(onCloseClickListener, "listener");
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        this.delegatesMap = sparseArrayCompat;
        sparseArrayCompat.put(MinorPermissionsTutorialViewType.MINOR_PERMISSION_TUTORIAL_HEADER.ordinal(), new MinorPermissionsTutorialHeaderDA(new MinorPermissionsTutorialHeaderDA.OnCloseViewClickListener() { // from class: com.disney.cruise.disneycruise.adapters.MinorPermissionsTutorialAdapter.1
            @Override // com.disney.cruise.disneycruise.adapters.delegates.MinorPermissionsTutorialHeaderDA.OnCloseViewClickListener
            public void onCloseViewClicked() {
                onCloseClickListener.onCloseViewClicked();
            }
        }));
        this.delegatesMap.put(MinorPermissionsTutorialViewType.MINOR_PERMISSION_TUTORIAL_IMAGE.ordinal(), new MinorPermissionsTutorialImageDA());
        showMandatoryComponents();
    }

    private final void showMandatoryComponents() {
        this.delegateAdapters.putAll(this.delegatesMap);
        setItemsAndNotify(CollectionsKt.mutableListOf(new RecyclerViewType[]{new MinorPermissionsTutorialHeaderRM(), new MinorPermissionsTutorialImageRM()}));
    }
}
