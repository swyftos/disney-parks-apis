package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileBannerConstant;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.adapters.AvatarMainAdapter;
import com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.activities.u;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 k2\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H$¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH$¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0007H$¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH$¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0004¢\u0006\u0004\b8\u0010\u0003J#\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0014¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0007H\u0004¢\u0006\u0004\b>\u0010\u0003R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR*\u0010P\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u000eR\"\u0010V\u001a\u00020U8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\\\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u00107\"\u0004\b_\u0010`R\"\u0010a\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010=R\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u0002058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bi\u00107¨\u0006l"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "createOnAvatarClick", "()Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "", "createOnAvatarScroll", "displayLoaderAvatars", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "payload", "displayAvatarData", "(Ljava/util/List;)V", "", "desiredPosition", "smoothScrollToSelectedAvatar", "(I)V", "uiAvatar", "", "isDefaultAvatar", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Z", "injectAndExtractArgs", "selectedAvatar", "updateAvatar", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)V", "trackUpdateAvatarAnalytics", "setCurrentAvatarInformation", "guests", "scrollPercentage", "trackScrollAvatarAnalytics", "(II)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStop", "", "getAnalyticsPageName", "()Ljava/lang/String;", "fetchAvatarData", "eventSuccess", "onFetchAllAvatars", "(ZLjava/util/List;)V", "onUpdateAvatar", "(Z)V", "onFailedUpdateAvatar", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "avatarSorter", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "getAvatarSorter", "()Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "setAvatarSorter", "(Lcom/disney/wdpro/profile_ui/model/AvatarSorter;)V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Landroidx/recyclerview/widget/RecyclerView;", "gridRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "sortedAvatars", "Ljava/util/List;", "getSortedAvatars", "()Ljava/util/List;", "setSortedAvatars", "Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "avatarMainAdapter", "Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "getAvatarMainAdapter", "()Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "setAvatarMainAdapter", "(Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;)V", "currentAvatarId", "Ljava/lang/String;", "getCurrentAvatarId", "setCurrentAvatarId", "(Ljava/lang/String;)V", "updating", "Z", "getUpdating", "()Z", "setUpdating", "Lcom/disney/wdpro/support/activities/u;", "touchSlidingPanelConfig", "Lcom/disney/wdpro/support/activities/u;", "getHeaderTitle", "headerTitle", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseAvatarSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAvatarSelectorFragment.kt\ncom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,314:1\n774#2:315\n865#2,2:316\n295#2,2:318\n*S KotlinDebug\n*F\n+ 1 BaseAvatarSelectorFragment.kt\ncom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment\n*L\n224#1:315\n224#1:316,2\n230#1:318,2\n*E\n"})
public abstract class BaseAvatarSelectorFragment extends ProfileBaseFragment {

    @NotNull
    private static final String DEFAULT_AVATAR_ID = "default avatar";

    @NotNull
    private static final String DEFAULT_AVATAR_ID_SC = "Default";
    public static final int GRID_COLUMN_NUMBER = 4;
    protected AvatarMainAdapter avatarMainAdapter;

    @Inject
    public AvatarSorter avatarSorter;

    @Nullable
    private String currentAvatarId;
    private RecyclerView gridRecyclerView;

    @Inject
    public v reachabilityMonitor;

    @Nullable
    private List<UiAvatar> sortedAvatars;
    private u touchSlidingPanelConfig;
    private boolean updating;

    private final SelectableAvatarDelegateAdapter.OnAvatarClickListener createOnAvatarClick() {
        return new SelectableAvatarDelegateAdapter.OnAvatarClickListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment.createOnAvatarClick.1
            @Override // com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter.OnAvatarClickListener
            public void onAvatarClick(View view, int position) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (!BaseAvatarSelectorFragment.this.getReachabilityMonitor().r().b()) {
                    new com.disney.wdpro.support.dialog.c.b(BaseAvatarSelectorFragment.this.getString(R.string.banner_weak_connection), AnonymousClass1.class.getSimpleName(), BaseAvatarSelectorFragment.this.getActivity()).g().y();
                    return;
                }
                if (BaseAvatarSelectorFragment.this.getUpdating()) {
                    return;
                }
                BaseAvatarSelectorFragment.this.setUpdating(true);
                BaseAvatarSelectorFragment.this.getAvatarMainAdapter().enableAvatarSpinner(true);
                String currentAvatarId = BaseAvatarSelectorFragment.this.getCurrentAvatarId();
                if (currentAvatarId != null) {
                    BaseAvatarSelectorFragment baseAvatarSelectorFragment = BaseAvatarSelectorFragment.this;
                    baseAvatarSelectorFragment.getAvatarMainAdapter().setAvatarChecked(baseAvatarSelectorFragment.getAvatarMainAdapter().getAvatarPosition(currentAvatarId), false);
                }
                BaseAvatarSelectorFragment.this.getAvatarMainAdapter().setAvatarChecked(position, true);
                UiAvatar avatar = BaseAvatarSelectorFragment.this.getAvatarMainAdapter().getAvatar(position);
                BaseAvatarSelectorFragment baseAvatarSelectorFragment2 = BaseAvatarSelectorFragment.this;
                baseAvatarSelectorFragment2.setCurrentAvatarId(avatar.getId());
                baseAvatarSelectorFragment2.updateAvatar(avatar);
                baseAvatarSelectorFragment2.trackUpdateAvatarAnalytics(avatar);
                u uVar = BaseAvatarSelectorFragment.this.touchSlidingPanelConfig;
                if (uVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("touchSlidingPanelConfig");
                    uVar = null;
                }
                uVar.disableTouchSlidingUpPanel(BaseAvatarSelectorFragment.this.getUpdating());
            }
        };
    }

    private final void createOnAvatarScroll() {
        final String userSwid = ((f) this).authenticationManager.getUserSwid();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        View view = this.gridRecyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            view = null;
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.b
            @Override // java.lang.Runnable
            public final void run() {
                BaseAvatarSelectorFragment.createOnAvatarScroll$lambda$0(this.a, booleanRef, linkedHashSet, userSwid, intRef);
            }
        }, 1500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOnAvatarScroll$lambda$0(final BaseAvatarSelectorFragment baseAvatarSelectorFragment, final Ref.BooleanRef booleanRef, final Set set, final String str, final Ref.IntRef intRef) {
        RecyclerView recyclerView = baseAvatarSelectorFragment.gridRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment$createOnAvatarScroll$1$1
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                RecyclerView recyclerView3 = this.this$0.gridRecyclerView;
                RecyclerView recyclerView4 = null;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                    recyclerView3 = null;
                }
                if (recyclerView3.getLayoutManager() instanceof GridLayoutManager) {
                    int uiAvatarsSize = this.this$0.getAvatarMainAdapter().getUiAvatarsSize();
                    RecyclerView recyclerView5 = this.this$0.gridRecyclerView;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                    } else {
                        recyclerView4 = recyclerView5;
                    }
                    GridLayoutManager layoutManager = recyclerView4.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                    int iFindLastCompletelyVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!booleanRef2.element) {
                        booleanRef2.element = true;
                        Set<String> set2 = set;
                        String str2 = str;
                        Intrinsics.checkNotNull(str2);
                        set2.add(str2);
                    }
                    int i = iFindLastCompletelyVisibleItemPosition != uiAvatarsSize + (-1) ? iFindLastCompletelyVisibleItemPosition + ((1 / uiAvatarsSize) * 100) : 100;
                    Ref.IntRef intRef2 = intRef;
                    if (i > intRef2.element) {
                        intRef2.element = i;
                        this.this$0.trackScrollAvatarAnalytics(set.size(), i);
                    }
                }
            }
        });
    }

    private final void displayAvatarData(List<UiAvatar> payload) {
        List<UiAvatar> list;
        RecyclerView recyclerView = this.gridRecyclerView;
        Object obj = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        View view = this.gridRecyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            view = null;
        }
        view.setEnabled(true);
        View view2 = this.gridRecyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            view2 = null;
        }
        view2.setFocusable(false);
        AvatarSorter avatarSorter = getAvatarSorter();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : payload) {
            if (!isDefaultAvatar((UiAvatar) obj2)) {
                arrayList.add(obj2);
            }
        }
        this.sortedAvatars = avatarSorter.sort(arrayList);
        setCurrentAvatarInformation();
        if (this.currentAvatarId != null && (list = this.sortedAvatars) != null) {
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((UiAvatar) obj3).getId(), this.currentAvatarId)) {
                    obj = obj3;
                    break;
                }
            }
            UiAvatar uiAvatar = (UiAvatar) obj;
            if (uiAvatar != null) {
                uiAvatar.setChecked(true);
            }
        }
        getAvatarMainAdapter().showAvatars(this.sortedAvatars);
        createOnAvatarScroll();
        String str = this.currentAvatarId;
        if (str != null) {
            smoothScrollToSelectedAvatar(getAvatarMainAdapter().getAvatarPosition(str));
        }
    }

    private final void displayLoaderAvatars() {
        RecyclerView recyclerView = this.gridRecyclerView;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getAvatarMainAdapter().showLoadingScreen();
        View view2 = this.gridRecyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
        } else {
            view = view2;
        }
        view.setEnabled(false);
    }

    private final void smoothScrollToSelectedAvatar(final int desiredPosition) {
        View view = this.gridRecyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            view = null;
        }
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseAvatarSelectorFragment.smoothScrollToSelectedAvatar$lambda$0(this.a, desiredPosition);
            }
        }, Constants.MILLIS_PER_SECOND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToSelectedAvatar$lambda$0(BaseAvatarSelectorFragment baseAvatarSelectorFragment, int i) {
        ViewGroup viewGroup = baseAvatarSelectorFragment.gridRecyclerView;
        View view = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            viewGroup = null;
        }
        View childAt = viewGroup.getChildAt(0);
        if (baseAvatarSelectorFragment.getActivity() == null || childAt == null) {
            return;
        }
        RecyclerView recyclerView = baseAvatarSelectorFragment.gridRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            int i2 = i - 2;
            RecyclerView recyclerView2 = baseAvatarSelectorFragment.gridRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                recyclerView2 = null;
            }
            GridLayoutManager layoutManager = recyclerView2.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int height = childAt.getHeight() * (i2 / layoutManager.A());
            RecyclerView recyclerView3 = baseAvatarSelectorFragment.gridRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.smoothScrollBy(0, height);
            View view2 = baseAvatarSelectorFragment.gridRecyclerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            } else {
                view = view2;
            }
            view.setFocusable(true);
        }
    }

    protected final void fetchAvatarData() {
        displayLoaderAvatars();
        getProfileManager().fetchAllAvatars();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_AVATAR_CHANGE_CHARACTER;
    }

    @NotNull
    protected final AvatarMainAdapter getAvatarMainAdapter() {
        AvatarMainAdapter avatarMainAdapter = this.avatarMainAdapter;
        if (avatarMainAdapter != null) {
            return avatarMainAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avatarMainAdapter");
        return null;
    }

    @NotNull
    public final AvatarSorter getAvatarSorter() {
        AvatarSorter avatarSorter = this.avatarSorter;
        if (avatarSorter != null) {
            return avatarSorter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avatarSorter");
        return null;
    }

    @Nullable
    protected final String getCurrentAvatarId() {
        return this.currentAvatarId;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.select_avatar, new String[0]);
    }

    @NotNull
    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    @Nullable
    protected final List<UiAvatar> getSortedAvatars() {
        return this.sortedAvatars;
    }

    protected final boolean getUpdating() {
        return this.updating;
    }

    protected abstract void injectAndExtractArgs();

    protected final boolean isDefaultAvatar(@NotNull UiAvatar uiAvatar) {
        Intrinsics.checkNotNullParameter(uiAvatar, "uiAvatar");
        if (getAvatarSorter() instanceof SimplifiedChineseAvatarSorter) {
            return StringsKt.contains$default(uiAvatar.getId(), "Default", false, 2, (Object) null);
        }
        String lowerCase = uiAvatar.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, DEFAULT_AVATAR_ID);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof u) {
            this.touchSlidingPanelConfig = (u) context;
            return;
        }
        throw new ClassCastException(context + " must implement TouchSlidingPanelConfig");
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectAndExtractArgs();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_avatar_selector, container, false);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        setAvatarMainAdapter(new AvatarMainAdapter(rVarRequireActivity, createOnAvatarClick()));
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.grid_avatars);
        RecyclerView recyclerView = recyclerViewFindViewById;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(getAvatarMainAdapter());
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "apply(...)");
        this.gridRecyclerView = recyclerView;
        return viewInflate;
    }

    protected final void onFailedUpdateAvatar() {
        this.updating = false;
        u uVar = this.touchSlidingPanelConfig;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("touchSlidingPanelConfig");
            uVar = null;
        }
        uVar.disableTouchSlidingUpPanel(this.updating);
        if (getActivity() != null) {
            AvatarMainAdapter avatarMainAdapter = getAvatarMainAdapter();
            String str = this.currentAvatarId;
            Intrinsics.checkNotNull(str);
            int avatarPosition = avatarMainAdapter.getAvatarPosition(str);
            if (avatarPosition != -1) {
                getAvatarMainAdapter().setAvatarChecked(avatarPosition, false);
            }
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.update_avatar_error)), ProfileBannerConstant.UPDATING_AVATAR_FAILED_TAG, getActivity()).A().y();
        }
    }

    public final void onFetchAllAvatars(boolean eventSuccess, @NotNull List<UiAvatar> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (eventSuccess && !payload.isEmpty()) {
            displayAvatarData(payload);
        } else if (getActivity() != null) {
            getAvatarMainAdapter().showEmptyScreen();
            com.disney.wdpro.support.dialog.c.i(getString(R.string.banner_change_avatar_network_error), ProfileBannerConstant.FETCHING_AVATARS_FAILED_TAG, getActivity()).g().B().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment.onFetchAllAvatars.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    r activity = BaseAvatarSelectorFragment.this.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    BaseAvatarSelectorFragment.this.fetchAvatarData();
                }
            }).y();
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onResume() {
        super.onResume();
        fetchAvatarData();
    }

    public void onStop() {
        getAvatarMainAdapter().enableAvatarSpinner(false);
        super.onStop();
    }

    public final void onUpdateAvatar(boolean eventSuccess) {
        if (eventSuccess) {
            requireActivity().finish();
        } else {
            onFailedUpdateAvatar();
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getAccessibilityListener().announceScreenName(getString(R.string.profile_accessibility_change_character_screen_name));
    }

    protected final void setAvatarMainAdapter(@NotNull AvatarMainAdapter avatarMainAdapter) {
        Intrinsics.checkNotNullParameter(avatarMainAdapter, "<set-?>");
        this.avatarMainAdapter = avatarMainAdapter;
    }

    public final void setAvatarSorter(@NotNull AvatarSorter avatarSorter) {
        Intrinsics.checkNotNullParameter(avatarSorter, "<set-?>");
        this.avatarSorter = avatarSorter;
    }

    protected final void setCurrentAvatarId(@Nullable String str) {
        this.currentAvatarId = str;
    }

    protected abstract void setCurrentAvatarInformation();

    public final void setReachabilityMonitor(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<set-?>");
        this.reachabilityMonitor = vVar;
    }

    protected final void setSortedAvatars(@Nullable List<UiAvatar> list) {
        this.sortedAvatars = list;
    }

    protected final void setUpdating(boolean z) {
        this.updating = z;
    }

    protected abstract void trackScrollAvatarAnalytics(int guests, int scrollPercentage);

    protected abstract void trackUpdateAvatarAnalytics(@NotNull UiAvatar selectedAvatar);

    protected abstract void updateAvatar(@NotNull UiAvatar selectedAvatar);
}
