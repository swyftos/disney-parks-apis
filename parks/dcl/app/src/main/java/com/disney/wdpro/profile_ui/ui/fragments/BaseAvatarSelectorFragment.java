package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.adapters.AvatarMainAdapter;
import com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.SimplifiedChineseAvatarSorter;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.support.activities.TouchSlidingPanelConfig;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.android.gms.common.ConnectionResult;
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

/* JADX INFO: compiled from: BaseAvatarSelectorFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 k2\u00020\u0001:\u0001kB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H$¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH$¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0007H$¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH$¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0003J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0004¢\u0006\u0004\b8\u0010\u0003J#\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0004¢\u0006\u0004\b<\u0010\u0003R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR*\u0010N\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010\u000eR\"\u0010T\u001a\u00020S8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010Z\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u00107\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "createOnAvatarClick", "()Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "", "createOnAvatarScroll", "displayLoaderAvatars", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "payload", "displayAvatarData", "(Ljava/util/List;)V", "", "desiredPosition", "smoothScrollToSelectedAvatar", "(I)V", "uiAvatar", "", "isDefaultAvatar", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)Z", "injectAndExtractArgs", "selectedAvatar", "updateAvatar", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)V", "trackUpdateAvatarAnalytics", "setCurrentAvatarInformation", "guests", "scrollPercentage", "trackScrollAvatarAnalytics", "(II)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStop", "", "getAnalyticsPageName", "()Ljava/lang/String;", "fetchAvatarData", "eventSuccess", "onFetchAllAvatars", "(ZLjava/util/List;)V", "onFailedUpdateAvatar", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "avatarSorter", "Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "getAvatarSorter", "()Lcom/disney/wdpro/profile_ui/model/AvatarSorter;", "setAvatarSorter", "(Lcom/disney/wdpro/profile_ui/model/AvatarSorter;)V", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;)V", "Landroidx/recyclerview/widget/RecyclerView;", "gridRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "sortedAvatars", "Ljava/util/List;", "getSortedAvatars", "()Ljava/util/List;", "setSortedAvatars", "Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "avatarMainAdapter", "Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "getAvatarMainAdapter", "()Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;", "setAvatarMainAdapter", "(Lcom/disney/wdpro/profile_ui/adapters/AvatarMainAdapter;)V", "currentAvatarId", "Ljava/lang/String;", "getCurrentAvatarId", "setCurrentAvatarId", "(Ljava/lang/String;)V", "updating", "Z", "getUpdating", "()Z", "setUpdating", "(Z)V", "Lcom/disney/wdpro/support/activities/TouchSlidingPanelConfig;", "touchSlidingPanelConfig", "Lcom/disney/wdpro/support/activities/TouchSlidingPanelConfig;", "getHeaderTitle", "()I", "headerTitle", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseAvatarSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAvatarSelectorFragment.kt\ncom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n766#2:311\n857#2,2:312\n288#2,2:314\n*S KotlinDebug\n*F\n+ 1 BaseAvatarSelectorFragment.kt\ncom/disney/wdpro/profile_ui/ui/fragments/BaseAvatarSelectorFragment\n*L\n220#1:311\n220#1:312,2\n226#1:314,2\n*E\n"})
public abstract class BaseAvatarSelectorFragment extends ProfileBaseFragment {
    protected AvatarMainAdapter avatarMainAdapter;

    @Inject
    public AvatarSorter avatarSorter;
    private String currentAvatarId;
    private RecyclerView gridRecyclerView;

    @Inject
    public ReachabilityMonitor reachabilityMonitor;
    private List<UiAvatar> sortedAvatars;
    private TouchSlidingPanelConfig touchSlidingPanelConfig;
    private boolean updating;

    protected abstract void injectAndExtractArgs();

    protected abstract void setCurrentAvatarInformation();

    protected abstract void trackScrollAvatarAnalytics(int guests, int scrollPercentage);

    protected abstract void trackUpdateAvatarAnalytics(UiAvatar selectedAvatar);

    protected abstract void updateAvatar(UiAvatar selectedAvatar);

    public final AvatarSorter getAvatarSorter() {
        AvatarSorter avatarSorter = this.avatarSorter;
        if (avatarSorter != null) {
            return avatarSorter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avatarSorter");
        return null;
    }

    public final ReachabilityMonitor getReachabilityMonitor() {
        ReachabilityMonitor reachabilityMonitor = this.reachabilityMonitor;
        if (reachabilityMonitor != null) {
            return reachabilityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    protected final AvatarMainAdapter getAvatarMainAdapter() {
        AvatarMainAdapter avatarMainAdapter = this.avatarMainAdapter;
        if (avatarMainAdapter != null) {
            return avatarMainAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avatarMainAdapter");
        return null;
    }

    protected final void setAvatarMainAdapter(AvatarMainAdapter avatarMainAdapter) {
        Intrinsics.checkNotNullParameter(avatarMainAdapter, "<set-?>");
        this.avatarMainAdapter = avatarMainAdapter;
    }

    protected final String getCurrentAvatarId() {
        return this.currentAvatarId;
    }

    protected final void setCurrentAvatarId(String str) {
        this.currentAvatarId = str;
    }

    protected final boolean getUpdating() {
        return this.updating;
    }

    protected final void setUpdating(boolean z) {
        this.updating = z;
    }

    protected final boolean isDefaultAvatar(UiAvatar uiAvatar) {
        Intrinsics.checkNotNullParameter(uiAvatar, "uiAvatar");
        if (getAvatarSorter() instanceof SimplifiedChineseAvatarSorter) {
            return StringsKt.contains$default((CharSequence) uiAvatar.getId(), (CharSequence) "Default", false, 2, (Object) null);
        }
        String lowerCase = uiAvatar.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "default avatar");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof TouchSlidingPanelConfig) {
            this.touchSlidingPanelConfig = (TouchSlidingPanelConfig) context;
            return;
        }
        throw new ClassCastException(context + " must implement TouchSlidingPanelConfig");
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectAndExtractArgs();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_avatar_selector, container, false);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        setAvatarMainAdapter(new AvatarMainAdapter(fragmentActivityRequireActivity, createOnAvatarClick()));
        View viewFindViewById = viewInflate.findViewById(R$id.grid_avatars);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(getAvatarMainAdapter());
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById<Recycl…atarMainAdapter\n        }");
        this.gridRecyclerView = recyclerView;
        return viewInflate;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getAccessibilityListener().announceScreenName(getString(R$string.profile_accessibility_change_character_screen_name));
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        fetchAvatarData();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        getAvatarMainAdapter().enableAvatarSpinner(false);
        super.onStop();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    protected int getHeaderTitle() {
        return R$string.select_avatar;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "tools/account/profile/changecharacter";
    }

    private final SelectableAvatarDelegateAdapter.OnAvatarClickListener createOnAvatarClick() {
        return new SelectableAvatarDelegateAdapter.OnAvatarClickListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment.createOnAvatarClick.1
            @Override // com.disney.wdpro.profile_ui.adapters.SelectableAvatarDelegateAdapter.OnAvatarClickListener
            public void onAvatarClick(View view, int position) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (BaseAvatarSelectorFragment.this.getReachabilityMonitor().getLastNetworkChangedEvent().hasConnection()) {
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
                    TouchSlidingPanelConfig touchSlidingPanelConfig = BaseAvatarSelectorFragment.this.touchSlidingPanelConfig;
                    if (touchSlidingPanelConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("touchSlidingPanelConfig");
                        touchSlidingPanelConfig = null;
                    }
                    touchSlidingPanelConfig.disableTouchSlidingUpPanel(BaseAvatarSelectorFragment.this.getUpdating());
                    return;
                }
                new Banner.Builder(BaseAvatarSelectorFragment.this.getString(R$string.banner_weak_connection), AnonymousClass1.class.getSimpleName(), BaseAvatarSelectorFragment.this.getActivity()).cancelable().show();
            }
        };
    }

    private final void createOnAvatarScroll() {
        final String userSwid = this.authenticationManager.getUserSwid();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        RecyclerView recyclerView = this.gridRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BaseAvatarSelectorFragment.createOnAvatarScroll$lambda$1(this.f$0, booleanRef, linkedHashSet, userSwid, intRef);
            }
        }, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOnAvatarScroll$lambda$1(final BaseAvatarSelectorFragment this$0, final Ref.BooleanRef hasScrolled, final Set uniqueGuestScroll, final String str, final Ref.IntRef maxScrolledDepthPercentage) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(hasScrolled, "$hasScrolled");
        Intrinsics.checkNotNullParameter(uniqueGuestScroll, "$uniqueGuestScroll");
        Intrinsics.checkNotNullParameter(maxScrolledDepthPercentage, "$maxScrolledDepthPercentage");
        RecyclerView recyclerView = this$0.gridRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment$createOnAvatarScroll$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                int uiAvatarsSize = this.this$0.getAvatarMainAdapter().getUiAvatarsSize();
                RecyclerView recyclerView3 = this.this$0.gridRecyclerView;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                    recyclerView3 = null;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                int iFindLastCompletelyVisibleItemPosition = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
                Ref.BooleanRef booleanRef = hasScrolled;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    Set<String> set = uniqueGuestScroll;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    set.add(str2);
                }
                int i = iFindLastCompletelyVisibleItemPosition != uiAvatarsSize + (-1) ? iFindLastCompletelyVisibleItemPosition + ((1 / uiAvatarsSize) * 100) : 100;
                Ref.IntRef intRef = maxScrolledDepthPercentage;
                if (i > intRef.element) {
                    intRef.element = i;
                    this.this$0.trackScrollAvatarAnalytics(uniqueGuestScroll.size(), i);
                }
            }
        });
    }

    protected final void fetchAvatarData() {
        displayLoaderAvatars();
        getProfileManager().fetchAllAvatars();
    }

    private final void displayLoaderAvatars() {
        RecyclerView recyclerView = this.gridRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getAvatarMainAdapter().showLoadingScreen();
        RecyclerView recyclerView3 = this.gridRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setEnabled(false);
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
        RecyclerView recyclerView2 = this.gridRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setEnabled(true);
        RecyclerView recyclerView3 = this.gridRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setFocusable(false);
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

    private final void smoothScrollToSelectedAvatar(final int desiredPosition) {
        RecyclerView recyclerView = this.gridRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaseAvatarSelectorFragment.smoothScrollToSelectedAvatar$lambda$6(this.f$0, desiredPosition);
            }
        }, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToSelectedAvatar$lambda$6(BaseAvatarSelectorFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView recyclerView = this$0.gridRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView = null;
        }
        View childAt = recyclerView.getChildAt(0);
        if (this$0.getActivity() == null || childAt == null) {
            return;
        }
        RecyclerView recyclerView3 = this$0.gridRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            recyclerView3 = null;
        }
        if (recyclerView3.getLayoutManager() instanceof GridLayoutManager) {
            int i2 = i - 2;
            RecyclerView recyclerView4 = this$0.gridRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                recyclerView4 = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView4.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int height = childAt.getHeight() * (i2 / ((GridLayoutManager) layoutManager).getSpanCount());
            RecyclerView recyclerView5 = this$0.gridRecyclerView;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
                recyclerView5 = null;
            }
            recyclerView5.smoothScrollBy(0, height);
            RecyclerView recyclerView6 = this$0.gridRecyclerView;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gridRecyclerView");
            } else {
                recyclerView2 = recyclerView6;
            }
            recyclerView2.setFocusable(true);
        }
    }

    public final void onFetchAllAvatars(boolean eventSuccess, List<UiAvatar> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (eventSuccess && !payload.isEmpty()) {
            displayAvatarData(payload);
        } else if (getActivity() != null) {
            getAvatarMainAdapter().showEmptyScreen();
            Banner.from(getString(R$string.banner_change_avatar_network_error), "FETCHING_AVATARS_FAILED", getActivity()).cancelable().withRetry().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment.onFetchAllAvatars.1
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    BaseAvatarSelectorFragment.this.fetchAvatarData();
                }

                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    FragmentActivity activity = BaseAvatarSelectorFragment.this.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }).show();
        }
    }

    protected final void onFailedUpdateAvatar() {
        this.updating = false;
        TouchSlidingPanelConfig touchSlidingPanelConfig = this.touchSlidingPanelConfig;
        if (touchSlidingPanelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("touchSlidingPanelConfig");
            touchSlidingPanelConfig = null;
        }
        touchSlidingPanelConfig.disableTouchSlidingUpPanel(this.updating);
        if (getActivity() != null) {
            AvatarMainAdapter avatarMainAdapter = getAvatarMainAdapter();
            String str = this.currentAvatarId;
            Intrinsics.checkNotNull(str);
            int avatarPosition = avatarMainAdapter.getAvatarPosition(str);
            if (avatarPosition != -1) {
                getAvatarMainAdapter().setAvatarChecked(avatarPosition, false);
            }
            Banner.from(getString(R$string.update_avatar_error), "UPDATING_AVATAR_FAILED", getActivity()).withNetworkError().show();
        }
    }
}
