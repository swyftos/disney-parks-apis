package jp.tokyodisneyresort.portalapp.ui.experienceshare.group;

import B8.b;
import D8.User;
import L8.Y;
import U7.C1946s;
import U7.C1960z0;
import Ua.s;
import Y8.ShowBeforeLoginDialogEvent;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import io.realm.W;
import java.io.Serializable;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.group.ExperienceShareGroupMemberListFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC1270a0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p000a9.C0621a;
import p000a9.J;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p070x8.U;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;
import x7.h5;

/* JADX INFO: compiled from: ExperienceShareGroupMemberListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001iB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J7\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010^\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010`R\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/ExperienceShareGroupMemberListFragment;", "Le7/b;", "Lb9/a;", "<init>", "()V", "", "invitationCode", "m0", "(Ljava/lang/String;)Ljava/lang/String;", "Lza/G;", "Y0", "i0", "Ljava/lang/Exception;", "exception", "Ljava/util/Date;", "date", "Ljp/tokyodisneyresort/portalapp/utils/L;", "showType", "Lkotlin/Function0;", "onClose", "c1", "(Ljava/lang/Exception;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/utils/L;LKa/a;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "deleteMembers", "Z0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/h5;", "b", "Lx7/h5;", "binding", "La9/a;", "c", "La9/a;", "memberListAdapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "s0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw8/d;", "e", "Lw8/d;", "o0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "r0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lx8/U;", "g", "Lx8/U;", "q0", "()Lx8/U;", "setSharedActionCreator", "(Lx8/U;)V", "sharedActionCreator", "Lw7/U;", "h", "Lw7/U;", "p0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "i", "Lza/k;", "n0", "()Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "args", "j", "LKa/a;", "inviteAndDeleteButtonClickListener", "k", "cancelDeleteModeButtonClickListener", "Landroidx/appcompat/widget/Toolbar$h;", "l", "Landroidx/appcompat/widget/Toolbar$h;", "menuItemClickListener", "m", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ExperienceShareGroupMemberListFragment extends e7.b implements p003b9.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private h5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private C0621a memberListAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final k args = l.a(new Ka.a() { // from class: a9.m
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.h0(this.a);
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Ka.a<G> inviteAndDeleteButtonClickListener = new Ka.a() { // from class: a9.x
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.u0(this.a);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Ka.a<G> cancelDeleteModeButtonClickListener = new Ka.a() { // from class: a9.B
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.j0(this.a);
        }
    };

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Toolbar.h menuItemClickListener = new Toolbar.h() { // from class: a9.C
        public final boolean onMenuItemClick(MenuItem menuItem) {
            return ExperienceShareGroupMemberListFragment.v0(this.a, menuItem);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExperienceShareGroupMemberListFragment.this.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    public static final G A0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, final PartyGroupMember member) {
        C0621a c0621a;
        C1346t.f(member, "member");
        C0621a c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        C0621a c0621a3 = null;
        if (c0621a2 == null) {
            C1346t.w("memberListAdapter");
            c0621a2 = null;
        }
        List<PartyGroupMember> listM = c0621a2.m();
        if (listM == null || !listM.isEmpty()) {
            Iterator<T> it = listM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c0621a == null) {
                        C1346t.w("memberListAdapter");
                        c0621a = null;
                    }
                    c0621a.m().add(member);
                } else if (C1346t.a(((PartyGroupMember) it.next()).hn(), member.hn())) {
                    C0621a c0621a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c0621a4 == null) {
                        C1346t.w("memberListAdapter");
                        c0621a4 = null;
                    }
                    List<PartyGroupMember> listM2 = c0621a4.m();
                    final Ka.l lVar = new Ka.l() { // from class: a9.h
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ExperienceShareGroupMemberListFragment.B0(member, (PartyGroupMember) obj));
                        }
                    };
                    listM2.removeIf(new Predicate() { // from class: a9.i
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ExperienceShareGroupMemberListFragment.C0(lVar, obj);
                        }
                    });
                }
            }
        } else {
            c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a == null) {
                C1346t.w("memberListAdapter");
                c0621a = null;
            }
            c0621a.m().add(member);
        }
        h5 h5Var = experienceShareGroupMemberListFragment.binding;
        if (h5Var == null) {
            C1346t.w("binding");
            h5Var = null;
        }
        AppCompatTextView appCompatTextView = h5Var.x;
        C0621a c0621a5 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a5 == null) {
            C1346t.w("memberListAdapter");
        } else {
            c0621a3 = c0621a5;
        }
        appCompatTextView.setEnabled(!c0621a3.m().isEmpty());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B0(PartyGroupMember partyGroupMember, PartyGroupMember it) {
        C1346t.f(it, "it");
        return C1346t.a(it.hn(), partyGroupMember.hn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C0(Ka.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc A[SYNTHETIC] */
    public static final G D0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z) {
        C0621a c0621a;
        C0621a c0621a2;
        ArrayList arrayList;
        C0621a c0621a3;
        PartyGroupMember partyGroupMember;
        C0621a c0621a4;
        List<PartyGroupMember> listM;
        Iterator<T> it;
        C0621a c0621a5 = experienceShareGroupMemberListFragment.memberListAdapter;
        C0621a c0621a6 = null;
        if (c0621a5 == null) {
            C1346t.w("memberListAdapter");
            c0621a5 = null;
        }
        List<PartyGroupMember> listM2 = c0621a5.m();
        if (listM2 == null || !listM2.isEmpty()) {
            Iterator<T> it2 = listM2.iterator();
            while (it2.hasNext()) {
                if (((PartyGroupMember) it2.next()).fn()) {
                    experienceShareGroupMemberListFragment.i0();
                    experienceShareGroupMemberListFragment.p0().l0();
                    C0621a c0621a7 = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c0621a7 == null) {
                        C1346t.w("memberListAdapter");
                    } else {
                        c0621a6 = c0621a7;
                    }
                    List<PartyGroupMember> listM3 = c0621a6.m();
                    if (listM3 == null || !listM3.isEmpty()) {
                        Iterator<T> it3 = listM3.iterator();
                        while (it3.hasNext()) {
                            if (!((PartyGroupMember) it3.next()).fn()) {
                                experienceShareGroupMemberListFragment.p0().h0();
                                break;
                            }
                        }
                    }
                }
            }
            c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a == null) {
                C1346t.w("memberListAdapter");
                c0621a = null;
            }
            List<PartyGroupMember> listK = c0621a.k();
            c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a2 == null) {
                C1346t.w("memberListAdapter");
                c0621a2 = null;
            }
            arrayList = new ArrayList();
            for (Object obj : listK) {
                partyGroupMember = (PartyGroupMember) obj;
                c0621a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                if (c0621a4 == null) {
                    C1346t.w("memberListAdapter");
                    c0621a4 = null;
                }
                listM = c0621a4.m();
                if (listM != null || !listM.isEmpty()) {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!C1346t.a(((PartyGroupMember) it.next()).hn(), partyGroupMember.hn()));
                }
                arrayList.add(obj);
                break;
            }
            c0621a2.q(arrayList);
            c0621a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a3 == null) {
                C1346t.w("memberListAdapter");
            } else {
                c0621a6 = c0621a3;
            }
            c0621a6.notifyDataSetChanged();
            experienceShareGroupMemberListFragment.p0().h0();
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        } else {
            c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a == null) {
                C1346t.w("memberListAdapter");
                c0621a = null;
            }
            List<PartyGroupMember> listK2 = c0621a.k();
            c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a2 == null) {
                C1346t.w("memberListAdapter");
                c0621a2 = null;
            }
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                partyGroupMember = (PartyGroupMember) obj;
                c0621a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                if (c0621a4 == null) {
                    C1346t.w("memberListAdapter");
                    c0621a4 = null;
                }
                listM = c0621a4.m();
                if (listM != null) {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                            arrayList.add(obj);
                            break;
                        }
                    } while (!C1346t.a(((PartyGroupMember) it.next()).hn(), partyGroupMember.hn()));
                } else {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                            arrayList.add(obj);
                            break;
                            break;
                        }
                    } while (!C1346t.a(((PartyGroupMember) it.next()).hn(), partyGroupMember.hn()));
                }
            }
            c0621a2.q(arrayList);
            c0621a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a3 == null) {
                C1346t.w("memberListAdapter");
            } else {
                c0621a6 = c0621a3;
            }
            c0621a6.notifyDataSetChanged();
            experienceShareGroupMemberListFragment.p0().h0();
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z) {
        if (z) {
            experienceShareGroupMemberListFragment.i0();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().p(experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), z)}, null, null, 6, null);
        experienceShareGroupMemberListFragment.p0().d0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String it) {
        C1346t.f(it, "it");
        String strM0 = experienceShareGroupMemberListFragment.m0(it);
        Intent intent = new Intent();
        intent.setType("text/plain");
        intent.setAction("android.intent.action.SEND");
        intent.setFlags(268435456);
        intent.putExtra("android.intent.extra.TEXT", strM0);
        experienceShareGroupMemberListFragment.startActivity(Intent.createChooser(intent, ""));
        experienceShareGroupMemberListFragment.p0().j0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, J mode) {
        C1346t.f(mode, "mode");
        h5 h5Var = experienceShareGroupMemberListFragment.binding;
        C0621a c0621a = null;
        if (h5Var == null) {
            C1346t.w("binding");
            h5Var = null;
        }
        OlcToolbar olcToolbar = h5Var.B;
        J j = J.DELETE;
        int i = mode == j ? R.menu.toolbar_experience_share_group_member_list_delete_group_button : R.menu.toolbar_experience_share_group_member_list_toggle_delete_button;
        olcToolbar.getMenu().clear();
        olcToolbar.x(i);
        if (mode == j) {
            olcToolbar.setNavigationText(experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_cancel));
            olcToolbar.setNavigationTextClicks(experienceShareGroupMemberListFragment.cancelDeleteModeButtonClickListener);
        } else {
            olcToolbar.setNavigationIcon(androidx.core.content.a.e(experienceShareGroupMemberListFragment.requireContext(), R.drawable.icon_back_01));
        }
        h5 h5Var2 = experienceShareGroupMemberListFragment.binding;
        if (h5Var2 == null) {
            C1346t.w("binding");
            h5Var2 = null;
        }
        TextView textDescription = h5Var2.A;
        C1346t.e(textDescription, "textDescription");
        J j2 = J.INVITE;
        textDescription.setVisibility(mode == j2 ? 0 : 8);
        h5 h5Var3 = experienceShareGroupMemberListFragment.binding;
        if (h5Var3 == null) {
            C1346t.w("binding");
            h5Var3 = null;
        }
        h5Var3.x.setText(mode == j2 ? experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_invite_member_button) : experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_delete_member_button));
        h5 h5Var4 = experienceShareGroupMemberListFragment.binding;
        if (h5Var4 == null) {
            C1346t.w("binding");
            h5Var4 = null;
        }
        h5Var4.x.setEnabled(mode == j2);
        C0621a c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a2 == null) {
            C1346t.w("memberListAdapter");
            c0621a2 = null;
        }
        c0621a2.m().clear();
        C0621a c0621a3 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a3 == null) {
            C1346t.w("memberListAdapter");
            c0621a3 = null;
        }
        c0621a3.p(mode);
        C0621a c0621a4 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a4 == null) {
            C1346t.w("memberListAdapter");
        } else {
            c0621a = c0621a4;
        }
        c0621a.notifyDataSetChanged();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, final B8.b it) {
        C1346t.f(it, "it");
        final Context contextRequireContext = experienceShareGroupMemberListFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        h5 h5Var = experienceShareGroupMemberListFragment.binding;
        if (h5Var == null) {
            C1346t.w("binding");
            h5Var = null;
        }
        h5Var.z.setRefreshing(false);
        final boolean zA = C1346t.a(it.getErrorTag(), "tag_dispatch_group_register");
        boolean zA2 = C1346t.a(it.getErrorTag(), "tag_pull_refresh_dispatch_actions");
        String strH = C1946s.h(it.getError(), contextRequireContext, false, null, 6, null);
        if (C1946s.b0(it.getError()) || C1946s.X(it.getError())) {
            K.G(contextRequireContext, null, strH, new Ka.a() { // from class: a9.p
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.J0(zA, experienceShareGroupMemberListFragment);
                }
            });
        } else if (C1946s.Z(it.getError()) || C1946s.a0(it.getError()) || C1946s.Y(it.getError())) {
            K.H(contextRequireContext, null, strH, null, 8, null);
        } else if (C1946s.O(it.getError())) {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: a9.q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return ExperienceShareGroupMemberListFragment.K0(contextRequireContext, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: a9.r
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return ExperienceShareGroupMemberListFragment.L0((String) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: a9.s
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.M0(zA, yB);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        } else if (C1946s.R(it.getError()) || (it.getError() instanceof UnavailableException) || (it.getError() instanceof OfflineException) || (it.getError() instanceof SocketTimeoutException)) {
            String strH2 = C1946s.h(it.getError(), contextRequireContext, true, null, 4, null);
            if (zA2) {
                K.A(contextRequireContext, strH2, null, new Ka.a() { // from class: a9.t
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.O0(this.a, it);
                    }
                }, 4, null);
            } else {
                K.O(contextRequireContext, null, strH2, new Ka.a() { // from class: a9.u
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.P0(this.a, it);
                    }
                }, new Ka.a() { // from class: a9.v
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.Q0(zA, experienceShareGroupMemberListFragment);
                    }
                }, false, 34, null);
            }
        } else {
            Ka.a aVar = new Ka.a() { // from class: a9.w
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.R0(this.a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: a9.y
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.S0(zA, experienceShareGroupMemberListFragment);
                }
            };
            L l = L.DIALOG;
            String string = experienceShareGroupMemberListFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(contextRequireContext, error, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(boolean z, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_invalid_refresh_token));
        build.c(true);
        String string = context.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(String it) {
        C1346t.f(it, "it");
        X8.a.a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(boolean z, Y y) {
        if (z) {
            y.requireActivity().finish();
        } else {
            X8.a.a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, B8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, B8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(boolean z, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, B8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(boolean z, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().h(date, false), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, null, "tag_pull_refresh_dispatch_actions", 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        experienceShareGroupMemberListFragment.Y0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date, q qVar) {
        C1346t.f(qVar, "<destruct>");
        PartyGroup partyGroup = (PartyGroup) qVar.a();
        Exception exc = (Exception) qVar.b();
        h5 h5Var = experienceShareGroupMemberListFragment.binding;
        C0621a c0621a = null;
        if (h5Var == null) {
            C1346t.w("binding");
            h5Var = null;
        }
        boolean zL = h5Var.z.l();
        h5 h5Var2 = experienceShareGroupMemberListFragment.binding;
        if (h5Var2 == null) {
            C1346t.w("binding");
            h5Var2 = null;
        }
        h5Var2.z.setRefreshing(false);
        if (partyGroup != null && exc == null) {
            C0621a c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a2 == null) {
                C1346t.w("memberListAdapter");
                c0621a2 = null;
            }
            c0621a2.q(partyGroup.bn());
            C0621a c0621a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a3 == null) {
                C1346t.w("memberListAdapter");
                c0621a3 = null;
            }
            c0621a3.notifyDataSetChanged();
            if (zL) {
                W wBn = partyGroup.bn();
                if (wBn == null || !wBn.isEmpty()) {
                    Iterator it = wBn.iterator();
                    while (it.hasNext()) {
                        if (((PartyGroupMember) it.next()).fn()) {
                        }
                    }
                    experienceShareGroupMemberListFragment.i0();
                } else {
                    experienceShareGroupMemberListFragment.i0();
                }
            } else {
                d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{U.q(experienceShareGroupMemberListFragment.q0(), date, false, 2, null)}, null, null, 6, null);
            }
        } else if (partyGroup != null && exc != null) {
            C0621a c0621a4 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a4 == null) {
                C1346t.w("memberListAdapter");
                c0621a4 = null;
            }
            c0621a4.q(partyGroup.bn());
            C0621a c0621a5 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a5 == null) {
                C1346t.w("memberListAdapter");
            } else {
                c0621a = c0621a5;
            }
            c0621a.notifyDataSetChanged();
            d1(experienceShareGroupMemberListFragment, exc, date, L.SNACKBAR, null, 8, null);
        } else if (partyGroup == null && exc != null) {
            experienceShareGroupMemberListFragment.c1(exc, date, L.DIALOG, new Ka.a() { // from class: a9.j
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.W0(this.a);
                }
            });
        } else if (partyGroup == null && exc == null) {
            if (zL) {
                experienceShareGroupMemberListFragment.i0();
            } else {
                experienceShareGroupMemberListFragment.o0().b(new ActionCreate[]{experienceShareGroupMemberListFragment.q0().m(date)}, u.FULL_SCREEN, "tag_dispatch_group_register");
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        experienceShareGroupMemberListFragment.requireActivity().finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date, PartyGroup it) {
        C1346t.f(it, "it");
        C0621a c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a == null) {
            C1346t.w("memberListAdapter");
            c0621a = null;
        }
        c0621a.q(it.bn());
        C0621a c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a2 == null) {
            C1346t.w("memberListAdapter");
            c0621a2 = null;
        }
        c0621a2.notifyDataSetChanged();
        String string = experienceShareGroupMemberListFragment.getString(R.string.label_date_format_13);
        C1346t.e(string, "getString(...)");
        String strH = s.H(M.a(date, string), "May.", "May", false, 4, null);
        if (strH == null) {
            strH = "";
        }
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        ViewDataBinding viewDataBinding = experienceShareGroupMemberListFragment.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        String string2 = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_registered_group, new Object[]{strH});
        C1346t.e(string2, "getString(...)");
        ShortMessage.Companion.e(companion, viewO, string2, -1, 0, 8, null).Q();
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().t(it), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        J j = (J) r0().R().e();
        if (j == null) {
            j = J.INVITE;
        }
        if (j == J.DELETE) {
            d.c(o0(), new ActionCreate[]{q0().u(J.INVITE)}, null, null, 6, null);
        } else {
            i0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    private final void Z0(final List<? extends PartyGroupMember> deleteMembers) {
        boolean z;
        final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment;
        final String string;
        final String string2;
        ArrayList<PartyGroupMember> arrayList = new ArrayList();
        for (Object obj : deleteMembers) {
            if (((PartyGroupMember) obj).Zm()) {
                arrayList.add(obj);
            }
        }
        if (deleteMembers != null && deleteMembers.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = deleteMembers.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((PartyGroupMember) it.next()).fn()) {
                    z = true;
                    if (deleteMembers.size() != 1) {
                        break;
                    } else {
                        break;
                    }
                }
            }
            z = false;
            break;
        }
        final String string3 = z ? getString(R.string.label_experience_share_group_member_list_leave_group_dialog_title_only_myself) : getString(R.string.label_experience_share_group_member_list_leave_group_dialog_title);
        C1346t.c(string3);
        if (arrayList.isEmpty() && z) {
            string = getString(R.string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_not_exist_only_myself);
        } else {
            if (!arrayList.isEmpty()) {
                if (arrayList.isEmpty() || !z) {
                    ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
                    for (PartyGroupMember partyGroupMember : arrayList) {
                        Context contextRequireContext = this.requireContext();
                        C1346t.e(contextRequireContext, "requireContext(...)");
                        ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment2 = this;
                        arrayList2.add(p003b9.a.C0071a.c(experienceShareGroupMemberListFragment2, contextRequireContext, partyGroupMember.en(), partyGroupMember.cn(), true, false, 16, null));
                        this = experienceShareGroupMemberListFragment2;
                    }
                    experienceShareGroupMemberListFragment = this;
                    int i = R.string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_exist;
                    String string4 = experienceShareGroupMemberListFragment.getString(R.string.label_separator);
                    C1346t.e(string4, "getString(...)");
                    string = experienceShareGroupMemberListFragment.getString(i, new Object[]{C1321q.v0(arrayList2, string4, null, null, 0, null, null, 62, null)});
                } else {
                    string = getString(R.string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_exist_only_myself);
                }
                C1346t.c(string);
                if (z) {
                    string2 = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_leave_group_dialog_button_only_myself);
                } else {
                    string2 = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_leave_group_dialog_button);
                }
                C1346t.c(string2);
                Y yB = Y.INSTANCE.b(new Ka.l() { // from class: a9.n
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return ExperienceShareGroupMemberListFragment.a1(string3, string, string2, (Y.a) obj2);
                    }
                });
                yB.o(new Ka.l() { // from class: a9.o
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return ExperienceShareGroupMemberListFragment.b1(this.a, deleteMembers, (String) obj2);
                    }
                });
                yB.N(experienceShareGroupMemberListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
            string = getString(R.string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_not_exist);
        }
        experienceShareGroupMemberListFragment = this;
        C1346t.c(string);
        if (z) {
            string2 = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_leave_group_dialog_button_only_myself);
        } else {
            string2 = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_leave_group_dialog_button);
        }
        C1346t.c(string2);
        Y yB2 = Y.INSTANCE.b(new Ka.l() { // from class: a9.n
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.a1(string3, string, string2, (Y.a) obj2);
            }
        });
        yB2.o(new Ka.l() { // from class: a9.o
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.b1(this.a, deleteMembers, (String) obj2);
            }
        });
        yB2.N(experienceShareGroupMemberListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(String str, String str2, String str3, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(true);
        build.a(str3, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, List list, String it) {
        String strAn;
        C1346t.f(it, "it");
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        U uQ0 = experienceShareGroupMemberListFragment.q0();
        PartyGroup partyGroup = (PartyGroup) experienceShareGroupMemberListFragment.r0().S().e();
        if (partyGroup == null || (strAn = partyGroup.an()) == null) {
            strAn = "";
        }
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((PartyGroupMember) it2.next()).hn());
        }
        d.c(dVarO0, new ActionCreate[]{uQ0.l(strAn, arrayList), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    private final void c1(Exception exception, final Date date, L showType, Ka.a<G> onClose) {
        Ka.a aVar = new Ka.a() { // from class: a9.A
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareGroupMemberListFragment.f1(this.a, date);
            }
        };
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(contextRequireContext, exception, onClose, aVar, showType, string, false, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void d1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Exception exc, Date date, L l, Ka.a aVar, int i, Object obj) {
        if ((i & 8) != 0) {
            aVar = new Ka.a() { // from class: a9.z
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.e1();
                }
            };
        }
        experienceShareGroupMemberListFragment.c1(exc, date, l, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().h(date, true)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExperienceShareGroupMemberListFragmentArgs h0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        ExperienceShareGroupMemberListFragmentArgs.Companion companion = ExperienceShareGroupMemberListFragmentArgs.INSTANCE;
        Bundle arguments = experienceShareGroupMemberListFragment.getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final void i0() {
        X8.a.a.b(new Y8.u());
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        return G.a;
    }

    private final String m0(String invitationCode) {
        C0621a c0621a = this.memberListAdapter;
        Object obj = null;
        if (c0621a == null) {
            C1346t.w("memberListAdapter");
            c0621a = null;
        }
        for (Object obj2 : c0621a.k()) {
            if (((PartyGroupMember) obj2).fn()) {
                obj = obj2;
                break;
            }
        }
        PartyGroupMember partyGroupMember = (PartyGroupMember) obj;
        if (partyGroupMember == null) {
            partyGroupMember = new PartyGroupMember((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Date) null, false, false, 511, (C1338k) null);
        }
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R.string.label_experience_share_group_invite_message, new Object[]{p003b9.a.C0071a.c(this, contextRequireContext, partyGroupMember.en(), partyGroupMember.cn(), false, false, 24, null)});
        C1346t.e(string, "getString(...)");
        String string2 = getString(R.string.label_experience_share_group_invite_format, new Object[]{string, new Uri.Builder().scheme(getString(R.string.scheme)).authority(getString(R.string.host_name)).path(getString(R.string.app_link_path_prefix_group_invite)).build() + "?linkType%3Dgroup" + invitationCode});
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    private final ExperienceShareGroupMemberListFragmentArgs n0() {
        return (ExperienceShareGroupMemberListFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        String strAn;
        J j = (J) experienceShareGroupMemberListFragment.r0().R().e();
        if (j == null) {
            j = J.INVITE;
        }
        if (j == J.INVITE) {
            d dVarO0 = experienceShareGroupMemberListFragment.o0();
            U uQ0 = experienceShareGroupMemberListFragment.q0();
            PartyGroup partyGroup = (PartyGroup) experienceShareGroupMemberListFragment.r0().S().e();
            if (partyGroup == null || (strAn = partyGroup.an()) == null) {
                strAn = "";
            }
            d.c(dVarO0, new ActionCreate[]{uQ0.k(strAn)}, u.FULL_SCREEN, null, 4, null);
        } else {
            C0621a c0621a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c0621a == null) {
                C1346t.w("memberListAdapter");
                c0621a = null;
            }
            experienceShareGroupMemberListFragment.Z0(c0621a.m());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, MenuItem menuItem) {
        final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment2;
        final String string;
        C0621a c0621a = null;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i = R.id.delete;
        if (numValueOf != null && numValueOf.intValue() == i) {
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.DELETE)}, null, null, 6, null);
            return true;
        }
        int i2 = R.id.delete_group;
        if (numValueOf == null || numValueOf.intValue() != i2) {
            return false;
        }
        C0621a c0621a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c0621a2 == null) {
            C1346t.w("memberListAdapter");
        } else {
            c0621a = c0621a2;
        }
        List<PartyGroupMember> listK = c0621a.k();
        ArrayList<PartyGroupMember> arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((PartyGroupMember) obj).Zm()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            string = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_delete_group_dialog_message_assigned_not_exist);
            experienceShareGroupMemberListFragment2 = experienceShareGroupMemberListFragment;
        } else {
            ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
            for (PartyGroupMember partyGroupMember : arrayList) {
                Context contextRequireContext = experienceShareGroupMemberListFragment.requireContext();
                C1346t.e(contextRequireContext, "requireContext(...)");
                ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment3 = experienceShareGroupMemberListFragment;
                arrayList2.add(p003b9.a.C0071a.c(experienceShareGroupMemberListFragment3, contextRequireContext, partyGroupMember.en(), partyGroupMember.cn(), true, false, 16, null));
                experienceShareGroupMemberListFragment = experienceShareGroupMemberListFragment3;
            }
            experienceShareGroupMemberListFragment2 = experienceShareGroupMemberListFragment;
            int i3 = R.string.label_experience_share_group_member_list_delete_group_dialog_message_assigned_exist;
            String string2 = experienceShareGroupMemberListFragment2.getString(R.string.label_separator);
            C1346t.e(string2, "getString(...)");
            string = experienceShareGroupMemberListFragment2.getString(i3, new Object[]{C1321q.v0(arrayList2, string2, null, null, 0, null, null, 62, null)});
        }
        C1346t.c(string);
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: a9.k
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.x0(this.a, string, (Y.a) obj2);
            }
        });
        yB.o(new Ka.l() { // from class: a9.l
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.y0(this.a, (String) obj2);
            }
        });
        yB.N(experienceShareGroupMemberListFragment2.getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_delete_group_dialog_title));
        build.f(str);
        build.c(true);
        String string = experienceShareGroupMemberListFragment.getString(R.string.label_experience_share_group_member_list_delete_group_dialog_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String it) {
        String strAn;
        C1346t.f(it, "it");
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        U uQ0 = experienceShareGroupMemberListFragment.q0();
        PartyGroup partyGroup = (PartyGroup) experienceShareGroupMemberListFragment.r0().S().e();
        if (partyGroup == null || (strAn = partyGroup.an()) == null) {
            strAn = "";
        }
        d.c(dVarO0, new ActionCreate[]{uQ0.j(strAn)}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return p003b9.a.C0071a.b(this, context, str, str2, z, z2);
    }

    public final d o0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        UserInfoRealmObject userInfo = ((User) s0().getUserStore().b()).getUserInfo();
        C0621a c0621a = null;
        this.memberListAdapter = new C0621a(contextRequireContext, userInfo != null ? userInfo.bn() : null, new Ka.l() { // from class: a9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.A0(this.a, (PartyGroupMember) obj);
            }
        });
        d.c(o0(), new ActionCreate[]{q0().h(n0().getKeySelectedDate(), true)}, u.FULL_SCREEN, null, 4, null);
        C0621a c0621a2 = this.memberListAdapter;
        if (c0621a2 == null) {
            C1346t.w("memberListAdapter");
        } else {
            c0621a = c0621a2;
        }
        J j = (J) r0().R().e();
        if (j == null) {
            j = J.INVITE;
        }
        c0621a.p(j);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBinding = (h5) f.e(inflater, R.layout.fragment_experience_share_group_member_list, container, false);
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
        final Date keySelectedDate = n0().getKeySelectedDate();
        Serializable keyTransitionType = n0().getKeyTransitionType();
        C1346t.d(keyTransitionType, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        n nVar = (n) keyTransitionType;
        LiveData liveDataU = C1960z0.u(r0().S(), r0().X());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU, viewLifecycleOwner, new Ka.l() { // from class: a9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.V0(this.a, keySelectedDate, (q) obj);
            }
        });
        LiveData<PartyGroup> liveDataW = r0().W();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW, viewLifecycleOwner2, new Ka.l() { // from class: a9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.X0(this.a, keySelectedDate, (PartyGroup) obj);
            }
        });
        LiveData<Boolean> liveDataH0 = r0().h0();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH0, viewLifecycleOwner3, new Ka.l() { // from class: a9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.D0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataJ0 = r0().j0();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ0, viewLifecycleOwner4, new Ka.l() { // from class: a9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.E0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataF0 = r0().f0();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF0, viewLifecycleOwner5, new Ka.l() { // from class: a9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.F0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<String> liveDataU2 = r0().U();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU2, viewLifecycleOwner6, new Ka.l() { // from class: a9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.G0(this.a, (String) obj);
            }
        });
        LiveData<J> liveDataR = r0().R();
        m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR, viewLifecycleOwner7, new Ka.l() { // from class: a9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.H0(this.a, (J) obj);
            }
        });
        C1960z0.z(r0().a(), this, new Ka.l() { // from class: a9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.I0(this.a, (b) obj);
            }
        });
        h5 h5Var = this.binding;
        h5 h5Var2 = null;
        if (h5Var == null) {
            C1346t.w("binding");
            h5Var = null;
        }
        OlcToolbar olcToolbar = h5Var.B;
        olcToolbar.setNavigationIcon(nVar.getNaviIconResId());
        olcToolbar.setTitle(getString(R.string.label_experience_share_group_member_list_title));
        olcToolbar.x(R.menu.toolbar_experience_share_group_member_list_toggle_delete_button);
        olcToolbar.setOnMenuItemClickListener(this.menuItemClickListener);
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new b());
        h5 h5Var3 = this.binding;
        if (h5Var3 == null) {
            C1346t.w("binding");
            h5Var3 = null;
        }
        AppCompatTextView inviteAndDeleteButton = h5Var3.x;
        C1346t.e(inviteAndDeleteButton, "inviteAndDeleteButton");
        inviteAndDeleteButton.setOnClickListener(new ViewOnClickListenerC1270a0(inviteAndDeleteButton, this.inviteAndDeleteButtonClickListener));
        h5 h5Var4 = this.binding;
        if (h5Var4 == null) {
            C1346t.w("binding");
            h5Var4 = null;
        }
        RecyclerView recyclerView = h5Var4.y;
        C0621a c0621a = this.memberListAdapter;
        if (c0621a == null) {
            C1346t.w("memberListAdapter");
            c0621a = null;
        }
        recyclerView.setAdapter(c0621a);
        h5 h5Var5 = this.binding;
        if (h5Var5 == null) {
            C1346t.w("binding");
        } else {
            h5Var2 = h5Var5;
        }
        h5Var2.z.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: a9.f
            public final void onRefresh() {
                ExperienceShareGroupMemberListFragment.T0(this.a, keySelectedDate);
            }
        });
        U7.G.a(this, new Ka.a() { // from class: a9.g
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareGroupMemberListFragment.U0(this.a);
            }
        });
        p0().w1("PartyGroup_MemberList");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.B1);
    }

    public final w7.U p0() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final U q0() {
        U u = this.sharedActionCreator;
        if (u != null) {
            return u;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore r0() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final UserStoreWrapper s0() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }
}
