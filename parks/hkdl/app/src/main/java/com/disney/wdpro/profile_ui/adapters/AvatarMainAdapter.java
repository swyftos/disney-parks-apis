package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.service.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.r;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import r80.h;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001a8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0014\u00107\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "onAvatarClickListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;)V", "", "showLoadingScreen", "()V", "showEmptyScreen", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "uiAvatars", "showAvatars", "(Ljava/util/List;)V", "", "position", "getAvatar", "(I)Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "", Constants.VALUE, "setAvatarChecked", "(IZ)V", "", "uiAvatarId", "getAvatarPosition", "(Ljava/lang/String;)I", "enableAvatarSpinner", "(Z)V", "tag", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "loaderMessage", "getLoaderMessage", "Lr80/g;", "model", "Lr80/g;", "getModel", "()Lr80/g;", "Lr80/a;", "reportingModel", "Lr80/a;", "getReportingModel", "()Lr80/a;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "loaderViewType", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "", "Ljava/util/List;", "getUiAvatarsSize", "()I", "uiAvatarsSize", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarMainAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n360#2,7:92\n*S KotlinDebug\n*F\n+ 1 AvatarMainAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter\n*L\n81#1:92,7\n*E\n"})
public final class AvatarMainAdapter extends ProfileRecyclerViewAdapter implements SelectableAvatarDelegateAdapter.OnAvatarAccessibility {
    private static final int FIRST_AVATAR_POSITION = 0;
    private static final int VIEWS_TYPES_COUNT = 2;
    private final String loaderMessage;
    private final LoadingAdapter.LoadingViewType loaderViewType;
    private final VistaRadialLoaderModel model;
    private final LoaderReportModel reportingModel;
    private final String tag;
    private final List<UiAvatar> uiAvatars;

    public AvatarMainAdapter(Context context, SelectableAvatarDelegateAdapter.OnAvatarClickListener onAvatarClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAvatarClickListener, "onAvatarClickListener");
        this.tag = "AvatarLoader";
        String strAsProfileGlueText = ProfileGlueTextUtilsKt.asProfileGlueText(context.getString(R.string.avatar_loading_message));
        this.loaderMessage = strAsProfileGlueText;
        VistaRadialLoaderModel vistaRadialLoaderModel = new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel(strAsProfileGlueText, strAsProfileGlueText, Integer.valueOf(context.getColor(R.color.black))), h.MEDIUM, r80.f.STACKED, r80.d.LOTTIE, null, null, 96, null);
        this.model = vistaRadialLoaderModel;
        LoaderReportModel loaderReportModel = new LoaderReportModel("AvatarLoader", AvatarMainAdapter.class.getSimpleName(), r.c.PROFILE, r.b.FULL, MapsKt.emptyMap());
        this.reportingModel = loaderReportModel;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(vistaRadialLoaderModel, loaderReportModel);
        this.loaderViewType = loadingViewType;
        this.uiAvatars = new ArrayList();
        m1 m1Var = new m1(2);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.m(loadingViewType.getViewType(), new LoadingAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(12, new SelectableAvatarDelegateAdapter(onAvatarClickListener, this));
    }

    public final void enableAvatarSpinner(boolean value) {
        Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(12);
        SelectableAvatarDelegateAdapter selectableAvatarDelegateAdapter = objE instanceof SelectableAvatarDelegateAdapter ? (SelectableAvatarDelegateAdapter) objE : null;
        if (selectableAvatarDelegateAdapter != null) {
            selectableAvatarDelegateAdapter.setEnableAvatarSpinner(value);
        }
    }

    public final UiAvatar getAvatar(int position) {
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar");
        return (UiAvatar) obj;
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

    public final String getLoaderMessage() {
        return this.loaderMessage;
    }

    public final VistaRadialLoaderModel getModel() {
        return this.model;
    }

    public final LoaderReportModel getReportingModel() {
        return this.reportingModel;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override // com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter.OnAvatarAccessibility
    public int getUiAvatarsSize() {
        return this.uiAvatars.size();
    }

    public final void setAvatarChecked(int position, boolean value) {
        getAvatar(position).setChecked(value);
        notifyItemChanged(position);
    }

    public final void showAvatars(List<UiAvatar> uiAvatars) {
        List<UiAvatar> list = uiAvatars;
        if (list == null || list.isEmpty()) {
            return;
        }
        clearItemsAndNotify();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        this.uiAvatars.clear();
        this.uiAvatars.addAll(list);
        notifyItemRangeInserted(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    public final void showEmptyScreen() {
        clearItemsAndNotify();
    }

    public final void showLoadingScreen() {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }
}
