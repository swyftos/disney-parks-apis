package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.widget.q;
import com.google.common.base.s;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0002GHB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/fragment/f;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/reservations_linking_ui/resort/adapters/a$d;", "<init>", "()V", "", "Lcom/disney/wdpro/friendsservices/model/Friend;", "familyAndFriendsList", "", "l0", "(Ljava/util/List;)V", "showErrorBanner", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/reservations_linking_ui/manager/a$d;", "event", "k0", "(Lcom/disney/wdpro/reservations_linking_ui/manager/a$d;)V", "D", "friend", "i", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "c0", "I", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/reservations_linking_ui/manager/a;", "friendManager", "Lcom/disney/wdpro/reservations_linking_ui/manager/a;", "matchedFriends", "Ljava/util/List;", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "guestToMatch", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/RelativeLayout;", "loadingLayout", "Landroid/widget/RelativeLayout;", "Landroid/widget/FrameLayout;", "frameLayoutConfirmButton", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "matchPartyListHeader", "Landroid/widget/TextView;", "Lcom/disney/wdpro/reservations_linking_ui/fragment/f$b;", "findAMatchFragmentListener", "Lcom/disney/wdpro/reservations_linking_ui/fragment/f$b;", "Lcom/disney/wdpro/support/widget/q;", "snowballHeaderActions", "Lcom/disney/wdpro/support/widget/q;", "Companion", "b", "a", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFindMatchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindMatchFragment.kt\ncom/disney/wdpro/reservations_linking_ui/fragment/FindMatchFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n827#2:270\n855#2,2:271\n1563#2:273\n1634#2,3:274\n827#2:277\n855#2,2:278\n*S KotlinDebug\n*F\n+ 1 FindMatchFragment.kt\ncom/disney/wdpro/reservations_linking_ui/fragment/FindMatchFragment\n*L\n180#1:270\n180#1:271,2\n186#1:273\n186#1:274,3\n187#1:277\n187#1:278,2\n*E\n"})
public final class f extends com.disney.wdpro.commons.f implements com.disney.wdpro.reservations_linking_ui.resort.adapters.a.d {

    @NotNull
    private static final String AGE_RANGE_MATCH_ERROR_BANNER_TAG = "AgeRangeMatchError";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String GUEST_TO_MATCH = "guest_to_match";

    @NotNull
    public static final String MATCHED_FRIENDS = "matched_friends";

    @Nullable
    private b findAMatchFragmentListener;

    @Nullable
    private FrameLayout frameLayoutConfirmButton;

    @Nullable
    private com.disney.wdpro.reservations_linking_ui.manager.a friendManager;

    @Nullable
    private com.disney.wdpro.reservations_linking_ui.model.e guestToMatch;

    @Nullable
    private RelativeLayout loadingLayout;

    @Nullable
    private TextView matchPartyListHeader;

    @Nullable
    private List<? extends Friend> matchedFriends;

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    private q snowballHeaderActions;

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.fragment.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/fragment/f$a;", "", "<init>", "()V", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "guestToMatch", "", "Lcom/disney/wdpro/friendsservices/model/Friend;", "matchedFriends", "", "partySize", "Lcom/disney/wdpro/reservations_linking_ui/fragment/f;", "a", "(Lcom/disney/wdpro/reservations_linking_ui/model/e;Ljava/util/List;I)Lcom/disney/wdpro/reservations_linking_ui/fragment/f;", "", "MATCHED_FRIENDS", "Ljava/lang/String;", "AGE_RANGE_MATCH_ERROR_BANNER_TAG", "GUEST_TO_MATCH", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final f a(@Nullable com.disney.wdpro.reservations_linking_ui.model.e guestToMatch, @Nullable List<? extends Friend> matchedFriends, int partySize) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(f.GUEST_TO_MATCH, guestToMatch);
            bundle.putSerializable(f.MATCHED_FRIENDS, (Serializable) matchedFriends);
            bundle.putInt(l.PARTY_SIZE, partySize);
            f fVar = new f();
            fVar.setArguments(bundle);
            return fVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/fragment/f$b;", "", "Lcom/disney/wdpro/friendsservices/model/Friend;", "friend", "", "i", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "H", "()V", "x", "Landroidx/fragment/app/Fragment;", "fragment", "M0", "(Landroidx/fragment/app/Fragment;)V", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void H();

        void M0(@Nullable Fragment fragment);

        void i(@Nullable Friend friend);

        void x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(f fVar, View view) {
        ((com.disney.wdpro.commons.f) fVar).analyticsHelper.e("MatchGuest", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
        b bVar = fVar.findAMatchFragmentListener;
        if (bVar != null) {
            bVar.x();
        }
    }

    private final void l0(List<? extends Friend> familyAndFriendsList) {
        int size = familyAndFriendsList != null ? familyAndFriendsList.size() : 0;
        int i = size == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(com.disney.wdpro.commons.utils.m.a(getString(i)), Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView = this.matchPartyListHeader;
        if (textView != null) {
            textView.setContentDescription(com.disney.wdpro.commons.utils.m.a(getString(s60.h.accessibility_party_unselected_header)) + ", " + str);
        }
    }

    private final void showErrorBanner() {
        Banner.showBanner(new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_error_retrieving_friends)), f.class.getSimpleName(), getActivity()).g().C(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_we_are_sorry))), getFragmentManager(), f.class.getSimpleName());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.resort.adapters.a.d
    public void D() {
        FrameLayout frameLayout = this.frameLayoutConfirmButton;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.resort.adapters.a.d
    public void I() {
        Banner.b bVar = new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_guest_age_range_match_error_message)), AGE_RANGE_MATCH_ERROR_BANNER_TAG, getActivity());
        bVar.s();
        bVar.d();
        bVar.y();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.resort.adapters.a.d
    public void c0() {
        b bVar = this.findAMatchFragmentListener;
        if (bVar != null) {
            bVar.M0(this);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.reservations_linking_ui.resort.adapters.a.d
    public void i(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        b bVar = this.findAMatchFragmentListener;
        if (bVar != null) {
            bVar.i(friend);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    @Subscribe
    public final void k0(@NotNull com.disney.wdpro.reservations_linking_ui.manager.a.d event) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(event, "event");
        RelativeLayout relativeLayout = this.loadingLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (!event.isSuccess()) {
            showErrorBanner();
            return;
        }
        if (event.getPayload() == null) {
            showErrorBanner();
            return;
        }
        List entries = ((FriendEntries) event.getPayload()).getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            String mepSerialNumber = ((Friend) obj).getMepSerialNumber();
            if (mepSerialNumber == null || mepSerialNumber.length() == 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            showErrorBanner();
            return;
        }
        List<? extends Friend> list = this.matchedFriends;
        if (list != null) {
            List<? extends Friend> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Friend) it.next()).getXid());
            }
            setEmptySet = CollectionsKt.toSet(arrayList2);
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!setEmptySet.contains(((Friend) obj2).getXid())) {
                arrayList3.add(obj2);
            }
        }
        b bVar = this.findAMatchFragmentListener;
        if (bVar != null) {
            bVar.H();
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(new com.disney.wdpro.reservations_linking_ui.resort.adapters.a(getContext(), this, arrayList3, this.guestToMatch));
        }
        l0(arrayList3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof b, context + " must implement FindAmatchFragmentListener", new Object[0]);
        s.F(context instanceof q, context + " must implement SnowballHeaderActionsListener", new Object[0]);
        this.findAMatchFragmentListener = (b) context;
        this.snowballHeaderActions = (q) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.reservations_linking_ui.di.ReservationsLinkingComponentProvider");
        this.friendManager = ((p) application).f().getFriendManager();
        Bundle arguments = getArguments();
        this.guestToMatch = (com.disney.wdpro.reservations_linking_ui.model.e) (arguments != null ? arguments.getSerializable(GUEST_TO_MATCH) : null);
        this.matchedFriends = (List) (arguments != null ? arguments.getSerializable(MATCHED_FRIENDS) : null);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/claim/resort/selectparty/match", f.class.getSimpleName(), new Map.Entry[]{t1.m("Search.partysize", String.valueOf(arguments != null ? Integer.valueOf(arguments.getInt(l.PARTY_SIZE)) : null))});
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(s60.g.fragment_find_a_match, container, false);
        View viewFindViewById = viewInflate.findViewById(s60.e.match_party_member_name);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        com.disney.wdpro.reservations_linking_ui.model.e eVar = this.guestToMatch;
        String strB = null;
        textView.setText(eVar != null ? eVar.getName() : null);
        View viewFindViewById2 = viewInflate.findViewById(s60.e.match_party_member_age_group);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById2;
        com.disney.wdpro.reservations_linking_ui.model.e eVar2 = this.guestToMatch;
        if (eVar2 != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            strB = w60.b.b(eVar2, contextRequireContext);
        }
        textView2.setText(strB);
        View viewFindViewById3 = viewInflate.findViewById(s60.e.loading_change_party);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.loadingLayout = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(s60.e.container_btn_change_party_continue);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.frameLayoutConfirmButton = (FrameLayout) viewFindViewById4;
        Button button = (Button) viewInflate.findViewById(s60.e.btn_change_party_continue);
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.change_party_cta)));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.reservations_linking_ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.j0(this.a, view);
            }
        });
        ((TextView) viewInflate.findViewById(s60.e.main_text)).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_please_match)));
        this.matchPartyListHeader = (TextView) viewInflate.findViewById(s60.e.resort_reservation_match_party_list_header);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(s60.e.scrollable_child);
        Intrinsics.checkNotNull(recyclerViewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.recyclerView = recyclerViewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        RelativeLayout relativeLayout = this.loadingLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        com.disney.wdpro.reservations_linking_ui.manager.a aVar = this.friendManager;
        if (aVar != null) {
            aVar.retrieveFriends();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        q qVar = this.snowballHeaderActions;
        if (qVar != null) {
            qVar.setScreenTitle(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_find_a_match)));
        }
        TextView textView = this.matchPartyListHeader;
        if (textView != null) {
            textView.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_your_ffs)));
        }
    }
}
