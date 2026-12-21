package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AvatarMainAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\u00122\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "context", "Landroid/content/Context;", "onAvatarClickListener", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;)V", "loaderViewType", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "uiAvatars", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "uiAvatarsSize", "", "getUiAvatarsSize", "()I", "enableAvatarSpinner", "", "value", "", "getAvatar", "position", "getAvatarPosition", "uiAvatarId", "", "setAvatarChecked", "showAvatars", "", "showEmptyScreen", "showLoadingScreen", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAvatarMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarMainAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n350#2,7:68\n*S KotlinDebug\n*F\n+ 1 AvatarMainAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter\n*L\n57#1:68,7\n*E\n"})
public final class AvatarMainAdapter extends ProfileRecyclerViewAdapter implements SelectableAvatarDelegateAdapter.OnAvatarAccessibility {
    private final LoadingAdapter.LoadingViewType loaderViewType;
    private final List<UiAvatar> uiAvatars;

    public AvatarMainAdapter(Context context, SelectableAvatarDelegateAdapter.OnAvatarClickListener onAvatarClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAvatarClickListener, "onAvatarClickListener");
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(context.getString(R$string.avatar_loading_message));
        this.loaderViewType = loadingViewType;
        this.uiAvatars = new ArrayList();
        SparseArrayCompat<DelegateAdapter> sparseArrayCompat = new SparseArrayCompat<>(2);
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(loadingViewType.getViewType(), new LoadingAdapter());
        this.delegateAdapters.put(12, new SelectableAvatarDelegateAdapter(onAvatarClickListener, this));
    }

    @Override // com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter.OnAvatarAccessibility
    public int getUiAvatarsSize() {
        return this.uiAvatars.size();
    }

    public final void showLoadingScreen() {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }

    public final void showEmptyScreen() {
        clearItemsAndNotify();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void showAvatars(List<UiAvatar> uiAvatars) {
        List<UiAvatar> list = uiAvatars;
        if (list == null || list.isEmpty()) {
            return;
        }
        clearItemsAndNotify();
        this.items.addAll(list);
        this.uiAvatars.clear();
        this.uiAvatars.addAll(list);
        notifyItemRangeInserted(0, this.items.size());
    }

    public final UiAvatar getAvatar(int position) {
        Object obj = this.items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar");
        return (UiAvatar) obj;
    }

    public final void setAvatarChecked(int position, boolean value) {
        getAvatar(position).setChecked(value);
        notifyItemChanged(position);
    }

    public final int getAvatarPosition(String uiAvatarId) {
        Intrinsics.checkNotNullParameter(uiAvatarId, "uiAvatarId");
        Iterator<UiAvatar> it = this.uiAvatars.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), uiAvatarId)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void enableAvatarSpinner(boolean value) {
        Object obj = this.delegateAdapters.get(12);
        SelectableAvatarDelegateAdapter selectableAvatarDelegateAdapter = obj instanceof SelectableAvatarDelegateAdapter ? (SelectableAvatarDelegateAdapter) obj : null;
        if (selectableAvatarDelegateAdapter != null) {
            selectableAvatarDelegateAdapter.setEnableAvatarSpinner(value);
        }
    }
}
