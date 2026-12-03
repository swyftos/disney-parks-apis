package jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey;

import B8.b;
import D7.r;
import Ka.l;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import io.realm.W;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p003b9.a;
import p005c9.G;
import p029k9.x;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.U;
import x7.l5;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006G"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/roomkey/ExperienceShareRoomKeyUserSelectFragment;", "Le7/b;", "Lb9/a;", "Lk9/x;", "<init>", "()V", "", "", "selectedUserUuIds", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "e0", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "d0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/l5;", "b", "Lx7/l5;", "binding", "Lc9/G;", "c", "Lc9/G;", "userListAdapter", "Lw8/d;", "d", "Lw8/d;", "J", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "N", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lx8/U;", "f", "Lx8/U;", "M", "()Lx8/U;", "setSharedActionCreator", "(Lx8/U;)V", "sharedActionCreator", "Lw7/U;", "g", "Lw7/U;", "L", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "h", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ExperienceShareRoomKeyUserSelectFragment extends e7.b implements a, x {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private l5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private G userListAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Companion.EnumC0109a.values().length];
            try {
                iArr[Companion.EnumC0109a.TAG_DISPATCH_PULL_REFRESH_ONLINE_CHECK_IN_GROUP_AND_EXPERIENCE_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ ExperienceShareRoomKeyUserSelectFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public c(View view, ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            this.a = view;
            this.b = experienceShareRoomKeyUserSelectFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            G g = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            String str = (String) this.b.N().Y().e();
            if (str != null) {
                G g2 = this.b.userListAdapter;
                if (g2 == null) {
                    C1346t.w("userListAdapter");
                } else {
                    g = g2;
                }
                p066w8.d.c(this.b.J(), new ActionCreate[]{this.b.M().o(new r(str, 1, g.o()))}, null, "TAG_DISPATCH_PUSH_CONFIRM_BUTTON", 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((OnlineCheckinAssignedMember) t).Zm(), ((OnlineCheckinAssignedMember) t2).Zm());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((PartyGroupMember) t).dn(), ((PartyGroupMember) t2).dn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, View view) {
        experienceShareRoomKeyUserSelectFragment.d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P(final ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, final OnlineCheckinGroup onlineCheckinGroup) {
        ArrayList arrayList;
        List<PartyGroupMember> listR;
        l5 l5Var = null;
        if (onlineCheckinGroup != null) {
            SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) experienceShareRoomKeyUserSelectFragment.N().Z().e();
            if (smartKeyRealmObject == null) {
                smartKeyRealmObject = new SmartKeyRealmObject((String) null, (String) null, (String) null, (String) null, (String) null, false, false, (Date) null, (Long) null, false, false, (W) null, (W) null, (Integer) null, (String) null, (Date) null, (Date) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (W) null, 16777215, (C1338k) null);
            }
            List<? extends PartyGroup> list = (List) experienceShareRoomKeyUserSelectFragment.N().T().e();
            if (list == null || (listR = experienceShareRoomKeyUserSelectFragment.r(list, smartKeyRealmObject.cn(), smartKeyRealmObject.dn())) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : listR) {
                    PartyGroupMember partyGroupMember = (PartyGroupMember) obj;
                    W wAn = onlineCheckinGroup.an();
                    if (wAn == null || !wAn.isEmpty()) {
                        Iterator it = wAn.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (C1346t.a(((OnlineCheckinAssignedMember) it.next()).gn(), partyGroupMember.hn())) {
                                }
                            }
                        }
                    }
                    if (!partyGroupMember.fn()) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (!onlineCheckinGroup.an().isEmpty()) {
                String string = experienceShareRoomKeyUserSelectFragment.getString(R.string.label_experience_share_room_key_user_select_section_assigned);
                C1346t.e(string, "getString(...)");
                arrayList2.add(string);
                arrayList2.addAll(C1321q.T0(onlineCheckinGroup.an(), new d()));
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                String string2 = experienceShareRoomKeyUserSelectFragment.getString(R.string.label_experience_share_room_key_user_select_section_assignable);
                C1346t.e(string2, "getString(...)");
                arrayList2.add(string2);
                arrayList2.addAll(C1321q.T0(arrayList, new e()));
            }
            G g = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g == null) {
                C1346t.w("userListAdapter");
                g = null;
            }
            g.s(onlineCheckinGroup.Zm());
            l5 l5Var2 = experienceShareRoomKeyUserSelectFragment.binding;
            if (l5Var2 == null) {
                C1346t.w("binding");
                l5Var2 = null;
            }
            if (!l5Var2.y.l()) {
                G g2 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
                if (g2 == null) {
                    C1346t.w("userListAdapter");
                    g2 = null;
                }
                W wAn2 = onlineCheckinGroup.an();
                ArrayList arrayList3 = new ArrayList(C1321q.v(wAn2, 10));
                Iterator it2 = wAn2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((OnlineCheckinAssignedMember) it2.next()).gn());
                }
                g2.u(arrayList3);
            }
            G g3 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g3 == null) {
                C1346t.w("userListAdapter");
                g3 = null;
            }
            g3.r(arrayList2);
            G g4 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g4 == null) {
                C1346t.w("userListAdapter");
                g4 = null;
            }
            g4.t(new l() { // from class: c9.t
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return ExperienceShareRoomKeyUserSelectFragment.Q(this.a, onlineCheckinGroup, (List) obj2);
                }
            });
            G g5 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g5 == null) {
                C1346t.w("userListAdapter");
                g5 = null;
            }
            experienceShareRoomKeyUserSelectFragment.e0(g5.o(), onlineCheckinGroup);
        }
        l5 l5Var3 = experienceShareRoomKeyUserSelectFragment.binding;
        if (l5Var3 == null) {
            C1346t.w("binding");
        } else {
            l5Var = l5Var3;
        }
        l5Var.y.setRefreshing(false);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, OnlineCheckinGroup onlineCheckinGroup, List selectedUsers) {
        C1346t.f(selectedUsers, "selectedUsers");
        experienceShareRoomKeyUserSelectFragment.e0(selectedUsers, onlineCheckinGroup);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, OnlineCheckinGroup onlineCheckinGroup) {
        if (onlineCheckinGroup != null) {
            p066w8.d.c(experienceShareRoomKeyUserSelectFragment.J(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.M().v(onlineCheckinGroup)}, null, null, 6, null);
            experienceShareRoomKeyUserSelectFragment.d0();
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S(final ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, final B8.b it) {
        C1346t.f(it, "it");
        Context contextRequireContext = experienceShareRoomKeyUserSelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        l5 l5Var = experienceShareRoomKeyUserSelectFragment.binding;
        if (l5Var == null) {
            C1346t.w("binding");
            l5Var = null;
        }
        l5Var.y.setRefreshing(false);
        Companion.EnumC0109a enumC0109aA = Companion.EnumC0109a.INSTANCE.a(it.getErrorTag());
        String strH = C1946s.h(it.getError(), contextRequireContext, false, null, 6, null);
        if (C1946s.h0(it.getError()) || C1946s.g0(it.getError()) || C1946s.i0(it.getError()) || C1946s.c0(it.getError()) || C1946s.d0(it.getError())) {
            if ((enumC0109aA != null ? b.a[enumC0109aA.ordinal()] : -1) == 1) {
                K.E(strH, null, 2, null);
            } else {
                K.H(contextRequireContext, null, strH, null, 8, null);
            }
        } else if (C1946s.R(it.getError()) || (it.getError() instanceof UnavailableException) || (it.getError() instanceof OfflineException) || (it.getError() instanceof SocketTimeoutException)) {
            if ((enumC0109aA != null ? b.a[enumC0109aA.ordinal()] : -1) == 1) {
                K.A(contextRequireContext, C1946s.h(it.getError(), contextRequireContext, false, null, 6, null), null, new Ka.a() { // from class: c9.z
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.V(this.a, it);
                    }
                }, 4, null);
            } else {
                String string = experienceShareRoomKeyUserSelectFragment.getString(R.string.label_dialog_title_error);
                C1346t.e(string, "getString(...)");
                K.O(contextRequireContext, string, C1946s.h(it.getError(), contextRequireContext, false, null, 6, null), new Ka.a() { // from class: c9.A
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.X(this.a, it);
                    }
                }, new Ka.a() { // from class: c9.B
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.Y();
                    }
                }, false, 32, null);
            }
        } else {
            Ka.a aVar = new Ka.a() { // from class: c9.C
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserSelectFragment.Z(this.a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: c9.s
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserSelectFragment.a0();
                }
            };
            L l = L.DIALOG;
            String string2 = experienceShareRoomKeyUserSelectFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.s(contextRequireContext, error, aVar2, aVar, l, string2, false, 64, null);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G V(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, B8.b bVar) {
        p066w8.d dVarJ = experienceShareRoomKeyUserSelectFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, B8.b bVar) {
        p066w8.d dVarJ = experienceShareRoomKeyUserSelectFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, B8.b bVar) {
        p066w8.d dVarJ = experienceShareRoomKeyUserSelectFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a0() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
        String str = (String) experienceShareRoomKeyUserSelectFragment.N().Y().e();
        if (str != null) {
            p066w8.d.c(experienceShareRoomKeyUserSelectFragment.J(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.M().n(), experienceShareRoomKeyUserSelectFragment.M().i(str)}, null, "TAG_DISPATCH_PULL_REFRESH_ONLINE_CHECK_IN_GROUP_AND_EXPERIENCE_GROUP", 2, null);
            return;
        }
        l5 l5Var = experienceShareRoomKeyUserSelectFragment.binding;
        if (l5Var == null) {
            C1346t.w("binding");
            l5Var = null;
        }
        l5Var.y.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c0(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, String reservationNumber) {
        C1346t.f(reservationNumber, "reservationNumber");
        p066w8.d.c(experienceShareRoomKeyUserSelectFragment.J(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.M().f(reservationNumber)}, null, null, 6, null);
        return p079za.G.a;
    }

    private final void d0() {
        requireActivity().onBackPressed();
    }

    private final void e0(List<String> selectedUserUuIds, OnlineCheckinGroup onlineCheckInGroup) {
        l5 l5Var = this.binding;
        if (l5Var == null) {
            C1346t.w("binding");
            l5Var = null;
        }
        Button button = l5Var.w;
        int i = R.string.label_experience_share_room_key_user_select_confirm_button;
        int size = selectedUserUuIds.size();
        W wAn = onlineCheckInGroup.an();
        int i2 = 0;
        if (wAn == null || !wAn.isEmpty()) {
            Iterator it = wAn.iterator();
            while (it.hasNext()) {
                if (((OnlineCheckinAssignedMember) it.next()).en() && (i2 = i2 + 1) < 0) {
                    C1321q.t();
                }
            }
        }
        button.setText(getString(i, new Object[]{Integer.valueOf(size - i2), Integer.valueOf(K(onlineCheckInGroup))}));
    }

    public final p066w8.d J() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public int K(OnlineCheckinGroup onlineCheckinGroup) {
        return a.C0071a.a(this, onlineCheckinGroup);
    }

    public final w7.U L() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final U M() {
        U u = this.sharedActionCreator;
        if (u != null) {
            return u;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore N() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return a.C0071a.b(this, context, str, str2, z, z2);
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        this.userListAdapter = new G(contextRequireContext);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBinding = (l5) f.e(inflater, R.layout.fragment_experience_share_room_key_user_select, container, false);
        this.binding = viewDataBinding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        l5 l5Var = this.binding;
        l5 l5Var2 = null;
        if (l5Var == null) {
            C1346t.w("binding");
            l5Var = null;
        }
        l5Var.z.setOnClickListener(new View.OnClickListener() { // from class: c9.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExperienceShareRoomKeyUserSelectFragment.O(this.a, view2);
            }
        });
        l5 l5Var3 = this.binding;
        if (l5Var3 == null) {
            C1346t.w("binding");
            l5Var3 = null;
        }
        RecyclerView recyclerView = l5Var3.x;
        G g = this.userListAdapter;
        if (g == null) {
            C1346t.w("userListAdapter");
            g = null;
        }
        recyclerView.setAdapter(g);
        l5 l5Var4 = this.binding;
        if (l5Var4 == null) {
            C1346t.w("binding");
            l5Var4 = null;
        }
        l5Var4.y.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: c9.u
            public final void onRefresh() {
                ExperienceShareRoomKeyUserSelectFragment.b0(this.a);
            }
        });
        l5 l5Var5 = this.binding;
        if (l5Var5 == null) {
            C1346t.w("binding");
        } else {
            l5Var2 = l5Var5;
        }
        Button buttonConfirm = l5Var2.w;
        C1346t.e(buttonConfirm, "buttonConfirm");
        buttonConfirm.setOnClickListener(new c(buttonConfirm, this));
        LiveData<String> liveDataY = N().Y();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: c9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.c0(this.a, (String) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataV = N().V();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataV, viewLifecycleOwner2, new l() { // from class: c9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.P(this.a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataB0 = N().b0();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataB0, viewLifecycleOwner3, new l() { // from class: c9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.R(this.a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<B8.b> liveDataA = N().a();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner4, new l() { // from class: c9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.S(this.a, (b) obj);
            }
        });
        L().w1("PartyGroup_RoomkeyAssign");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.D1);
    }

    @Override // p029k9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
