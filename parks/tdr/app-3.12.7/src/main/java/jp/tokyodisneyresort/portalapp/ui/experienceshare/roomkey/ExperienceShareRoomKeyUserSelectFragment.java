package jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey;

import A7.OnlineCheckinGroupAssignRequest;
import A8.b;
import Ka.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p010a9.a;
import p024b9.G;
import p128j9.x;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC4982j5;
import p283v8.ActionCreate;
import p296w8.U;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.s1;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006G"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/roomkey/ExperienceShareRoomKeyUserSelectFragment;", "La7/b;", "La9/a;", "Lj9/x;", "<init>", "()V", "", "", "selectedUserUuIds", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "Lza/G;", "e0", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "d0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/j5;", "b", "Lt7/j5;", "binding", "Lb9/G;", "c", "Lb9/G;", "userListAdapter", "Lv8/d;", "d", "Lv8/d;", "H", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "L", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lw8/U;", "f", "Lw8/U;", "K", "()Lw8/U;", "setSharedActionCreator", "(Lw8/U;)V", "sharedActionCreator", "Ls7/U;", "g", "Ls7/U;", "J", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "h", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareRoomKeyUserSelectFragment extends p008a7.b implements a, x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4982j5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private G userListAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p243s7.U gaTracker;

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44035a;

        static {
            int[] iArr = new int[Companion.EnumC0378a.values().length];
            try {
                iArr[Companion.EnumC0378a.TAG_DISPATCH_PULL_REFRESH_ONLINE_CHECK_IN_GROUP_AND_EXPERIENCE_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44035a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExperienceShareRoomKeyUserSelectFragment f44037b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44038a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f44039b;

            public a(View view, c cVar) {
                this.f44038a = view;
                this.f44039b = cVar;
            }

            public final void a(Long l10) {
                this.f44038a.setOnClickListener(this.f44039b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public c(View view, ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
            this.f44036a = view;
            this.f44037b = experienceShareRoomKeyUserSelectFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            G g10 = null;
            this.f44036a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44036a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44036a, this)));
            String strE = this.f44037b.L().Y().e();
            if (strE != null) {
                G g11 = this.f44037b.userListAdapter;
                if (g11 == null) {
                    C4448t.w("userListAdapter");
                } else {
                    g10 = g11;
                }
                p283v8.d.c(this.f44037b.H(), new ActionCreate[]{this.f44037b.K().o(new OnlineCheckinGroupAssignRequest(strE, 1, g10.o()))}, null, "TAG_DISPATCH_PUSH_CONFIRM_BUTTON", 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((OnlineCheckinAssignedMember) t10).Fn(), ((OnlineCheckinAssignedMember) t11).Fn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((PartyGroupMember) t10).Jn(), ((PartyGroupMember) t11).Jn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, View view) {
        experienceShareRoomKeyUserSelectFragment.d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G N(final ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, final OnlineCheckinGroup onlineCheckinGroup) {
        ArrayList arrayList;
        List<PartyGroupMember> listR;
        AbstractC4982j5 abstractC4982j5 = null;
        if (onlineCheckinGroup != null) {
            SmartKeyRealmObject smartKeyRealmObjectE = experienceShareRoomKeyUserSelectFragment.L().Z().e();
            if (smartKeyRealmObjectE == null) {
                smartKeyRealmObjectE = new SmartKeyRealmObject(null, null, null, null, null, false, false, null, null, false, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, 16777215, null);
            }
            List<PartyGroup> listE = experienceShareRoomKeyUserSelectFragment.L().T().e();
            if (listE == null || (listR = experienceShareRoomKeyUserSelectFragment.r(listE, smartKeyRealmObjectE.In(), smartKeyRealmObjectE.Jn())) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : listR) {
                    PartyGroupMember partyGroupMember = (PartyGroupMember) obj;
                    W<OnlineCheckinAssignedMember> wGn = onlineCheckinGroup.Gn();
                    if (wGn == null || !wGn.isEmpty()) {
                        Iterator<OnlineCheckinAssignedMember> it = wGn.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (C4448t.a(it.next().Mn(), partyGroupMember.Nn())) {
                                }
                            }
                        }
                    }
                    if (!partyGroupMember.Ln()) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (!onlineCheckinGroup.Gn().isEmpty()) {
                String string = experienceShareRoomKeyUserSelectFragment.getString(R$string.label_experience_share_room_key_user_select_section_assigned);
                C4448t.e(string, "getString(...)");
                arrayList2.add(string);
                arrayList2.addAll(C4423q.T0(onlineCheckinGroup.Gn(), new d()));
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                String string2 = experienceShareRoomKeyUserSelectFragment.getString(R$string.label_experience_share_room_key_user_select_section_assignable);
                C4448t.e(string2, "getString(...)");
                arrayList2.add(string2);
                arrayList2.addAll(C4423q.T0(arrayList, new e()));
            }
            G g10 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g10 == null) {
                C4448t.w("userListAdapter");
                g10 = null;
            }
            g10.s(onlineCheckinGroup.Fn());
            AbstractC4982j5 abstractC4982j6 = experienceShareRoomKeyUserSelectFragment.binding;
            if (abstractC4982j6 == null) {
                C4448t.w("binding");
                abstractC4982j6 = null;
            }
            if (!abstractC4982j6.f53547y.l()) {
                G g11 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
                if (g11 == null) {
                    C4448t.w("userListAdapter");
                    g11 = null;
                }
                W<OnlineCheckinAssignedMember> wGn2 = onlineCheckinGroup.Gn();
                ArrayList arrayList3 = new ArrayList(C4423q.v(wGn2, 10));
                Iterator<OnlineCheckinAssignedMember> it2 = wGn2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(it2.next().Mn());
                }
                g11.u(arrayList3);
            }
            G g12 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g12 == null) {
                C4448t.w("userListAdapter");
                g12 = null;
            }
            g12.r(arrayList2);
            G g13 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g13 == null) {
                C4448t.w("userListAdapter");
                g13 = null;
            }
            g13.t(new l() { // from class: b9.t
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return ExperienceShareRoomKeyUserSelectFragment.O(this.f22830a, onlineCheckinGroup, (List) obj2);
                }
            });
            G g14 = experienceShareRoomKeyUserSelectFragment.userListAdapter;
            if (g14 == null) {
                C4448t.w("userListAdapter");
                g14 = null;
            }
            experienceShareRoomKeyUserSelectFragment.e0(g14.o(), onlineCheckinGroup);
        }
        AbstractC4982j5 abstractC4982j7 = experienceShareRoomKeyUserSelectFragment.binding;
        if (abstractC4982j7 == null) {
            C4448t.w("binding");
        } else {
            abstractC4982j5 = abstractC4982j7;
        }
        abstractC4982j5.f53547y.setRefreshing(false);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G O(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, OnlineCheckinGroup onlineCheckinGroup, List selectedUsers) {
        C4448t.f(selectedUsers, "selectedUsers");
        experienceShareRoomKeyUserSelectFragment.e0(selectedUsers, onlineCheckinGroup);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Q(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, OnlineCheckinGroup onlineCheckinGroup) {
        if (onlineCheckinGroup != null) {
            p283v8.d.c(experienceShareRoomKeyUserSelectFragment.H(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.K().v(onlineCheckinGroup)}, null, null, 6, null);
            experienceShareRoomKeyUserSelectFragment.d0();
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R(final ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, final A8.b it) {
        C4448t.f(it, "it");
        Context contextRequireContext = experienceShareRoomKeyUserSelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        AbstractC4982j5 abstractC4982j5 = experienceShareRoomKeyUserSelectFragment.binding;
        if (abstractC4982j5 == null) {
            C4448t.w("binding");
            abstractC4982j5 = null;
        }
        abstractC4982j5.f53547y.setRefreshing(false);
        Companion.EnumC0378a enumC0378aA = Companion.EnumC0378a.INSTANCE.a(it.getErrorTag());
        String strH = C5742s.h(it.getError(), contextRequireContext, false, null, 6, null);
        if (C5742s.g0(it.getError()) || C5742s.f0(it.getError()) || C5742s.h0(it.getError()) || C5742s.b0(it.getError()) || C5742s.c0(it.getError())) {
            if ((enumC0378aA != null ? b.f44035a[enumC0378aA.ordinal()] : -1) == 1) {
                M.E(strH, null, 2, null);
            } else {
                M.H(contextRequireContext, null, strH, null, 8, null);
            }
        } else if (C5742s.Q(it.getError()) || (it.getError() instanceof UnavailableException) || (it.getError() instanceof OfflineException) || (it.getError() instanceof SocketTimeoutException)) {
            if ((enumC0378aA != null ? b.f44035a[enumC0378aA.ordinal()] : -1) == 1) {
                M.A(contextRequireContext, C5742s.h(it.getError(), contextRequireContext, false, null, 6, null), null, new Ka.a() { // from class: b9.z
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.T(this.f22837a, it);
                    }
                }, 4, null);
            } else {
                String string = experienceShareRoomKeyUserSelectFragment.getString(R$string.label_dialog_title_error);
                C4448t.e(string, "getString(...)");
                M.O(contextRequireContext, string, C5742s.h(it.getError(), contextRequireContext, false, null, 6, null), new Ka.a() { // from class: b9.A
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.V(this.f22777a, it);
                    }
                }, new Ka.a() { // from class: b9.B
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareRoomKeyUserSelectFragment.W();
                    }
                }, false, 32, null);
            }
        } else {
            Ka.a aVar = new Ka.a() { // from class: b9.C
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserSelectFragment.Y(this.f22779a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: b9.s
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserSelectFragment.Z();
                }
            };
            N n10 = N.DIALOG;
            String string2 = experienceShareRoomKeyUserSelectFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.s(contextRequireContext, error, aVar2, aVar, n10, string2, false, 64, null);
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G T(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, A8.b bVar) {
        p283v8.d dVarH = experienceShareRoomKeyUserSelectFragment.H();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarH, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G V(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, A8.b bVar) {
        p283v8.d dVarH = experienceShareRoomKeyUserSelectFragment.H();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarH, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Y(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, A8.b bVar) {
        p283v8.d dVarH = experienceShareRoomKeyUserSelectFragment.H();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarH, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Z() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment) {
        String strE = experienceShareRoomKeyUserSelectFragment.L().Y().e();
        if (strE != null) {
            p283v8.d.c(experienceShareRoomKeyUserSelectFragment.H(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.K().n(), experienceShareRoomKeyUserSelectFragment.K().i(strE)}, null, "TAG_DISPATCH_PULL_REFRESH_ONLINE_CHECK_IN_GROUP_AND_EXPERIENCE_GROUP", 2, null);
            return;
        }
        AbstractC4982j5 abstractC4982j5 = experienceShareRoomKeyUserSelectFragment.binding;
        if (abstractC4982j5 == null) {
            C4448t.w("binding");
            abstractC4982j5 = null;
        }
        abstractC4982j5.f53547y.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G c0(ExperienceShareRoomKeyUserSelectFragment experienceShareRoomKeyUserSelectFragment, String reservationNumber) {
        C4448t.f(reservationNumber, "reservationNumber");
        p283v8.d.c(experienceShareRoomKeyUserSelectFragment.H(), new ActionCreate[]{experienceShareRoomKeyUserSelectFragment.K().f(reservationNumber)}, null, null, 6, null);
        return p337za.G.f62060a;
    }

    private final void d0() {
        requireActivity().onBackPressed();
    }

    private final void e0(List<String> selectedUserUuIds, OnlineCheckinGroup onlineCheckInGroup) {
        AbstractC4982j5 abstractC4982j5 = this.binding;
        if (abstractC4982j5 == null) {
            C4448t.w("binding");
            abstractC4982j5 = null;
        }
        Button button = abstractC4982j5.f53545w;
        int i10 = R$string.label_experience_share_room_key_user_select_confirm_button;
        int size = selectedUserUuIds.size();
        W<OnlineCheckinAssignedMember> wGn = onlineCheckInGroup.Gn();
        int i11 = 0;
        if (wGn == null || !wGn.isEmpty()) {
            Iterator<OnlineCheckinAssignedMember> it = wGn.iterator();
            while (it.hasNext()) {
                if (it.next().Kn() && (i11 = i11 + 1) < 0) {
                    C4423q.t();
                }
            }
        }
        button.setText(getString(i10, Integer.valueOf(size - i11), Integer.valueOf(I(onlineCheckInGroup))));
    }

    public final p283v8.d H() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public int I(OnlineCheckinGroup onlineCheckinGroup) {
        return a.C0175a.a(this, onlineCheckinGroup);
    }

    public final p243s7.U J() {
        p243s7.U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final U K() {
        U u10 = this.sharedActionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore L() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // p010a9.a
    public String d(Context context, String str, String str2, boolean z10, boolean z11) {
        return a.C0175a.b(this, context, str, str2, z10, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        this.userListAdapter = new G(contextRequireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4982j5 abstractC4982j5 = (AbstractC4982j5) f.e(inflater, R$layout.fragment_experience_share_room_key_user_select, container, false);
        this.binding = abstractC4982j5;
        if (abstractC4982j5 == null) {
            C4448t.w("binding");
            abstractC4982j5 = null;
        }
        return abstractC4982j5.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4982j5 abstractC4982j5 = this.binding;
        if (abstractC4982j5 == null) {
            C4448t.w("binding");
            abstractC4982j5 = null;
        }
        abstractC4982j5.f53548z.setOnClickListener(new View.OnClickListener() { // from class: b9.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExperienceShareRoomKeyUserSelectFragment.M(this.f22829a, view2);
            }
        });
        AbstractC4982j5 abstractC4982j6 = this.binding;
        if (abstractC4982j6 == null) {
            C4448t.w("binding");
            abstractC4982j6 = null;
        }
        RecyclerView recyclerView = abstractC4982j6.f53546x;
        G g10 = this.userListAdapter;
        if (g10 == null) {
            C4448t.w("userListAdapter");
            g10 = null;
        }
        recyclerView.setAdapter(g10);
        AbstractC4982j5 abstractC4982j7 = this.binding;
        if (abstractC4982j7 == null) {
            C4448t.w("binding");
            abstractC4982j7 = null;
        }
        abstractC4982j7.f53547y.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: b9.u
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                ExperienceShareRoomKeyUserSelectFragment.b0(this.f22832a);
            }
        });
        AbstractC4982j5 abstractC4982j8 = this.binding;
        if (abstractC4982j8 == null) {
            C4448t.w("binding");
            abstractC4982j8 = null;
        }
        Button buttonConfirm = abstractC4982j8.f53545w;
        C4448t.e(buttonConfirm, "buttonConfirm");
        buttonConfirm.setOnClickListener(new c(buttonConfirm, this));
        LiveData<String> liveDataY = L().Y();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: b9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.c0(this.f22833a, (String) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataV = L().V();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.B(liveDataV, viewLifecycleOwner2, new l() { // from class: b9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.N(this.f22834a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataB0 = L().b0();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataB0, viewLifecycleOwner3, new l() { // from class: b9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.Q(this.f22835a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<A8.b> liveDataA = L().a();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner4, new l() { // from class: b9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserSelectFragment.R(this.f22836a, (b) obj);
            }
        });
        p243s7.U.x1(J(), "PartyGroup_RoomkeyAssign", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PARTY_SELECT_ROOM_KEY_USER);
    }

    @Override // p128j9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
