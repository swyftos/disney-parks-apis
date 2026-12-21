package jp.tokyodisneyresort.portalapp.ui.experienceshare.group;

import K8.Z;
import Ua.s;
import X8.ShowBeforeLoginDialogEvent;
import X8.ShowDialogEvent;
import X8.u;
import Z8.C2117a;
import Z8.J;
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
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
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
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.group.ExperienceShareGroupMemberListFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4365c0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p246sa.n;
import p256t7.AbstractC4946f5;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.U;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: ExperienceShareGroupMemberListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001iB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J7\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010^\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010`R\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/ExperienceShareGroupMemberListFragment;", "La7/b;", "La9/a;", "<init>", "()V", "", "invitationCode", "m0", "(Ljava/lang/String;)Ljava/lang/String;", "Lza/G;", "Y0", "i0", "Ljava/lang/Exception;", "exception", "Ljava/util/Date;", "date", "Ljp/tokyodisneyresort/portalapp/utils/N;", "showType", "Lkotlin/Function0;", "onClose", "c1", "(Ljava/lang/Exception;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/utils/N;LKa/a;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "deleteMembers", "Z0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/f5;", "b", "Lt7/f5;", "binding", "LZ8/a;", "c", "LZ8/a;", "memberListAdapter", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "t0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lv8/d;", "e", "Lv8/d;", "o0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "s0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lw8/U;", "g", "Lw8/U;", "q0", "()Lw8/U;", "setSharedActionCreator", "(Lw8/U;)V", "sharedActionCreator", "Ls7/U;", "h", "Ls7/U;", "p0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "i", "Lza/k;", "n0", "()Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "args", "j", "LKa/a;", "inviteAndDeleteButtonClickListener", "k", "cancelDeleteModeButtonClickListener", "Landroidx/appcompat/widget/Toolbar$h;", "l", "Landroidx/appcompat/widget/Toolbar$h;", "menuItemClickListener", "m", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareGroupMemberListFragment extends p008a7.b implements p010a9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4946f5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C2117a memberListAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p243s7.U gaTracker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final k args = l.a(new Ka.a() { // from class: Z8.m
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.h0(this.f14187a);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> inviteAndDeleteButtonClickListener = new Ka.a() { // from class: Z8.x
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.u0(this.f14206a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> cancelDeleteModeButtonClickListener = new Ka.a() { // from class: Z8.B
        @Override // Ka.a
        public final Object invoke() {
            return ExperienceShareGroupMemberListFragment.l0(this.f14148a);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Toolbar.h menuItemClickListener = new Toolbar.h() { // from class: Z8.C
        @Override // androidx.appcompat.widget.Toolbar.h
        public final boolean onMenuItemClick(MenuItem menuItem) {
            return ExperienceShareGroupMemberListFragment.w0(this.f14149a, menuItem);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExperienceShareGroupMemberListFragment.this.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(PartyGroupMember partyGroupMember, PartyGroupMember it) {
        C4448t.f(it, "it");
        return C4448t.a(it.Nn(), partyGroupMember.Nn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B0(Ka.l lVar, Object obj) {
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
    public static final G C0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z10) {
        C2117a c2117a;
        C2117a c2117a2;
        ArrayList arrayList;
        C2117a c2117a3;
        PartyGroupMember partyGroupMember;
        C2117a c2117a4;
        List<PartyGroupMember> listM;
        Iterator<T> it;
        C2117a c2117a5 = experienceShareGroupMemberListFragment.memberListAdapter;
        C2117a c2117a6 = null;
        if (c2117a5 == null) {
            C4448t.w("memberListAdapter");
            c2117a5 = null;
        }
        List<PartyGroupMember> listM2 = c2117a5.m();
        if (listM2 == null || !listM2.isEmpty()) {
            Iterator<T> it2 = listM2.iterator();
            while (it2.hasNext()) {
                if (((PartyGroupMember) it2.next()).Ln()) {
                    experienceShareGroupMemberListFragment.i0();
                    experienceShareGroupMemberListFragment.p0().l0();
                    C2117a c2117a7 = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c2117a7 == null) {
                        C4448t.w("memberListAdapter");
                    } else {
                        c2117a6 = c2117a7;
                    }
                    List<PartyGroupMember> listM3 = c2117a6.m();
                    if (listM3 == null || !listM3.isEmpty()) {
                        Iterator<T> it3 = listM3.iterator();
                        while (it3.hasNext()) {
                            if (!((PartyGroupMember) it3.next()).Ln()) {
                                experienceShareGroupMemberListFragment.p0().h0();
                                break;
                            }
                        }
                    }
                }
            }
            c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a == null) {
                C4448t.w("memberListAdapter");
                c2117a = null;
            }
            List<PartyGroupMember> listK = c2117a.k();
            c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a2 == null) {
                C4448t.w("memberListAdapter");
                c2117a2 = null;
            }
            arrayList = new ArrayList();
            for (Object obj : listK) {
                partyGroupMember = (PartyGroupMember) obj;
                c2117a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                if (c2117a4 == null) {
                    C4448t.w("memberListAdapter");
                    c2117a4 = null;
                }
                listM = c2117a4.m();
                if (listM != null || !listM.isEmpty()) {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!C4448t.a(((PartyGroupMember) it.next()).Nn(), partyGroupMember.Nn()));
                }
                arrayList.add(obj);
                break;
            }
            c2117a2.q(arrayList);
            c2117a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a3 == null) {
                C4448t.w("memberListAdapter");
            } else {
                c2117a6 = c2117a3;
            }
            c2117a6.notifyDataSetChanged();
            experienceShareGroupMemberListFragment.p0().h0();
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        } else {
            c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a == null) {
                C4448t.w("memberListAdapter");
                c2117a = null;
            }
            List<PartyGroupMember> listK2 = c2117a.k();
            c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a2 == null) {
                C4448t.w("memberListAdapter");
                c2117a2 = null;
            }
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                partyGroupMember = (PartyGroupMember) obj;
                c2117a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                if (c2117a4 == null) {
                    C4448t.w("memberListAdapter");
                    c2117a4 = null;
                }
                listM = c2117a4.m();
                if (listM != null) {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                            arrayList.add(obj);
                            break;
                        }
                    } while (!C4448t.a(((PartyGroupMember) it.next()).Nn(), partyGroupMember.Nn()));
                } else {
                    it = listM.iterator();
                    do {
                        if (it.hasNext()) {
                            arrayList.add(obj);
                            break;
                            break;
                        }
                    } while (!C4448t.a(((PartyGroupMember) it.next()).Nn(), partyGroupMember.Nn()));
                }
            }
            c2117a2.q(arrayList);
            c2117a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a3 == null) {
                C4448t.w("memberListAdapter");
            } else {
                c2117a6 = c2117a3;
            }
            c2117a6.notifyDataSetChanged();
            experienceShareGroupMemberListFragment.p0().h0();
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z10) {
        if (z10) {
            experienceShareGroupMemberListFragment.i0();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, boolean z10) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().p(experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), z10)}, null, null, 6, null);
        experienceShareGroupMemberListFragment.p0().d0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String it) {
        C4448t.f(it, "it");
        String strM0 = experienceShareGroupMemberListFragment.m0(it);
        Intent intent = new Intent();
        intent.setType("text/plain");
        intent.setAction("android.intent.action.SEND");
        intent.setFlags(268435456);
        intent.putExtra("android.intent.extra.TEXT", strM0);
        experienceShareGroupMemberListFragment.startActivity(Intent.createChooser(intent, ""));
        experienceShareGroupMemberListFragment.p0().j0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, J mode) {
        C4448t.f(mode, "mode");
        AbstractC4946f5 abstractC4946f5 = experienceShareGroupMemberListFragment.binding;
        C2117a c2117a = null;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        OlcToolbar olcToolbar = abstractC4946f5.f53391B;
        J j10 = J.DELETE;
        int i10 = mode == j10 ? R$menu.toolbar_experience_share_group_member_list_delete_group_button : R$menu.toolbar_experience_share_group_member_list_toggle_delete_button;
        olcToolbar.getMenu().clear();
        olcToolbar.x(i10);
        if (mode == j10) {
            olcToolbar.setNavigationText(experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_cancel));
            olcToolbar.setNavigationTextClicks(experienceShareGroupMemberListFragment.cancelDeleteModeButtonClickListener);
        } else {
            olcToolbar.setNavigationIcon(androidx.core.content.a.e(experienceShareGroupMemberListFragment.requireContext(), R$drawable.icon_back_01));
        }
        AbstractC4946f5 abstractC4946f6 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f6 == null) {
            C4448t.w("binding");
            abstractC4946f6 = null;
        }
        TextView textDescription = abstractC4946f6.f53390A;
        C4448t.e(textDescription, "textDescription");
        J j11 = J.INVITE;
        textDescription.setVisibility(mode == j11 ? 0 : 8);
        AbstractC4946f5 abstractC4946f7 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f7 == null) {
            C4448t.w("binding");
            abstractC4946f7 = null;
        }
        abstractC4946f7.f53393x.setText(mode == j11 ? experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_invite_member_button) : experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_delete_member_button));
        AbstractC4946f5 abstractC4946f8 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f8 == null) {
            C4448t.w("binding");
            abstractC4946f8 = null;
        }
        abstractC4946f8.f53393x.setEnabled(mode == j11);
        C2117a c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a2 == null) {
            C4448t.w("memberListAdapter");
            c2117a2 = null;
        }
        c2117a2.m().clear();
        C2117a c2117a3 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a3 == null) {
            C4448t.w("memberListAdapter");
            c2117a3 = null;
        }
        c2117a3.p(mode);
        C2117a c2117a4 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a4 == null) {
            C4448t.w("memberListAdapter");
        } else {
            c2117a = c2117a4;
        }
        c2117a.notifyDataSetChanged();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, final A8.b it) {
        C4448t.f(it, "it");
        final Context contextRequireContext = experienceShareGroupMemberListFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        AbstractC4946f5 abstractC4946f5 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        abstractC4946f5.f53395z.setRefreshing(false);
        final boolean zA = C4448t.a(it.getErrorTag(), "tag_dispatch_group_register");
        boolean zA2 = C4448t.a(it.getErrorTag(), "tag_pull_refresh_dispatch_actions");
        String strH = C5742s.h(it.getError(), contextRequireContext, false, null, 6, null);
        if (C5742s.a0(it.getError()) || C5742s.W(it.getError())) {
            M.G(contextRequireContext, null, strH, new Ka.a() { // from class: Z8.p
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.I0(zA, experienceShareGroupMemberListFragment);
                }
            });
        } else if (C5742s.Y(it.getError()) || C5742s.Z(it.getError()) || C5742s.X(it.getError())) {
            M.H(contextRequireContext, null, strH, null, 8, null);
        } else if (C5742s.N(it.getError())) {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: Z8.q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return ExperienceShareGroupMemberListFragment.J0(contextRequireContext, (Z.a) obj);
                }
            });
            zB.p(new Ka.l() { // from class: Z8.r
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return ExperienceShareGroupMemberListFragment.K0((String) obj);
                }
            });
            zB.f0(new Ka.a() { // from class: Z8.s
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.L0(zA, zB);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        } else if (C5742s.Q(it.getError()) || (it.getError() instanceof UnavailableException) || (it.getError() instanceof OfflineException) || (it.getError() instanceof SocketTimeoutException)) {
            String strH2 = C5742s.h(it.getError(), contextRequireContext, true, null, 4, null);
            if (zA2) {
                M.A(contextRequireContext, strH2, null, new Ka.a() { // from class: Z8.t
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.N0(this.f14198a, it);
                    }
                }, 4, null);
            } else {
                M.O(contextRequireContext, null, strH2, new Ka.a() { // from class: Z8.u
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.P0(this.f14200a, it);
                    }
                }, new Ka.a() { // from class: Z8.v
                    @Override // Ka.a
                    public final Object invoke() {
                        return ExperienceShareGroupMemberListFragment.Q0(zA, experienceShareGroupMemberListFragment);
                    }
                }, false, 34, null);
            }
        } else {
            Ka.a aVar = new Ka.a() { // from class: Z8.w
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.R0(this.f14204a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: Z8.y
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.S0(zA, experienceShareGroupMemberListFragment);
                }
            };
            N n10 = N.DIALOG;
            String string = experienceShareGroupMemberListFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(contextRequireContext, error, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(boolean z10, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z10) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_invalid_refresh_token));
        build.c(true);
        String string = context.getString(R$string.label_dialog_button_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(String it) {
        C4448t.f(it, "it");
        W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(boolean z10, Z z11) {
        if (z10) {
            z11.requireActivity().finish();
        } else {
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(null, 1, null));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, A8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, A8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(boolean z10, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z10) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, A8.b bVar) {
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(boolean z10, ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        if (z10) {
            experienceShareGroupMemberListFragment.requireActivity().finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().h(date, false), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, null, "tag_pull_refresh_dispatch_actions", 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        experienceShareGroupMemberListFragment.Y0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date, q qVar) {
        C4448t.f(qVar, "<destruct>");
        PartyGroup partyGroup = (PartyGroup) qVar.a();
        Exception exc = (Exception) qVar.b();
        AbstractC4946f5 abstractC4946f5 = experienceShareGroupMemberListFragment.binding;
        C2117a c2117a = null;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        boolean zL = abstractC4946f5.f53395z.l();
        AbstractC4946f5 abstractC4946f6 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f6 == null) {
            C4448t.w("binding");
            abstractC4946f6 = null;
        }
        abstractC4946f6.f53395z.setRefreshing(false);
        if (partyGroup != null && exc == null) {
            C2117a c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a2 == null) {
                C4448t.w("memberListAdapter");
                c2117a2 = null;
            }
            c2117a2.q(partyGroup.Hn());
            C2117a c2117a3 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a3 == null) {
                C4448t.w("memberListAdapter");
                c2117a3 = null;
            }
            c2117a3.notifyDataSetChanged();
            if (zL) {
                W<PartyGroupMember> wHn = partyGroup.Hn();
                if (wHn == null || !wHn.isEmpty()) {
                    Iterator<PartyGroupMember> it = wHn.iterator();
                    while (it.hasNext()) {
                        if (it.next().Ln()) {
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
            C2117a c2117a4 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a4 == null) {
                C4448t.w("memberListAdapter");
                c2117a4 = null;
            }
            c2117a4.q(partyGroup.Hn());
            C2117a c2117a5 = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a5 == null) {
                C4448t.w("memberListAdapter");
            } else {
                c2117a = c2117a5;
            }
            c2117a.notifyDataSetChanged();
            d1(experienceShareGroupMemberListFragment, exc, date, N.SNACKBAR, null, 8, null);
        } else if (partyGroup == null && exc != null) {
            experienceShareGroupMemberListFragment.c1(exc, date, N.DIALOG, new Ka.a() { // from class: Z8.j
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.W0(this.f14183a);
                }
            });
        } else if (partyGroup == null && exc == null) {
            if (zL) {
                experienceShareGroupMemberListFragment.i0();
            } else {
                experienceShareGroupMemberListFragment.o0().b(new ActionCreate[]{experienceShareGroupMemberListFragment.q0().m(date)}, v.FULL_SCREEN, "tag_dispatch_group_register");
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        experienceShareGroupMemberListFragment.requireActivity().finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date, PartyGroup it) {
        C4448t.f(it, "it");
        C2117a c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a == null) {
            C4448t.w("memberListAdapter");
            c2117a = null;
        }
        c2117a.q(it.Hn());
        C2117a c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a2 == null) {
            C4448t.w("memberListAdapter");
            c2117a2 = null;
        }
        c2117a2.notifyDataSetChanged();
        String string = experienceShareGroupMemberListFragment.getString(R$string.label_date_format_13);
        C4448t.e(string, "getString(...)");
        String strH = s.H(O.a(date, string), "May.", "May", false, 4, null);
        if (strH == null) {
            strH = "";
        }
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        AbstractC4946f5 abstractC4946f5 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        View viewO = abstractC4946f5.o();
        C4448t.e(viewO, "getRoot(...)");
        String string2 = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_registered_group, strH);
        C4448t.e(string2, "getString(...)");
        ShortMessage.Companion.e(companion, viewO, string2, -1, 0, 8, null).Q();
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().t(it), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        J jE = s0().R().e();
        if (jE == null) {
            jE = J.INVITE;
        }
        if (jE == J.DELETE) {
            d.c(o0(), new ActionCreate[]{q0().u(J.INVITE)}, null, null, 6, null);
        } else {
            i0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    private final void Z0(final List<? extends PartyGroupMember> deleteMembers) {
        boolean z10;
        final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment;
        final String string;
        final String string2;
        ArrayList<PartyGroupMember> arrayList = new ArrayList();
        for (Object obj : deleteMembers) {
            if (((PartyGroupMember) obj).Fn()) {
                arrayList.add(obj);
            }
        }
        if (deleteMembers != null && deleteMembers.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator<T> it = deleteMembers.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((PartyGroupMember) it.next()).Ln()) {
                    z10 = true;
                    if (deleteMembers.size() != 1) {
                        break;
                    } else {
                        break;
                    }
                }
            }
            z10 = false;
            break;
        }
        final String string3 = z10 ? getString(R$string.label_experience_share_group_member_list_leave_group_dialog_title_only_myself) : getString(R$string.label_experience_share_group_member_list_leave_group_dialog_title);
        C4448t.c(string3);
        if (arrayList.isEmpty() && z10) {
            string = getString(R$string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_not_exist_only_myself);
        } else {
            if (!arrayList.isEmpty()) {
                if (arrayList.isEmpty() || !z10) {
                    ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
                    for (PartyGroupMember partyGroupMember : arrayList) {
                        Context contextRequireContext = this.requireContext();
                        C4448t.e(contextRequireContext, "requireContext(...)");
                        ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment2 = this;
                        arrayList2.add(p010a9.a.C0175a.c(experienceShareGroupMemberListFragment2, contextRequireContext, partyGroupMember.Kn(), partyGroupMember.In(), true, false, 16, null));
                        this = experienceShareGroupMemberListFragment2;
                    }
                    experienceShareGroupMemberListFragment = this;
                    int i10 = R$string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_exist;
                    String string4 = experienceShareGroupMemberListFragment.getString(R$string.label_separator);
                    C4448t.e(string4, "getString(...)");
                    string = experienceShareGroupMemberListFragment.getString(i10, C4423q.v0(arrayList2, string4, null, null, 0, null, null, 62, null));
                } else {
                    string = getString(R$string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_exist_only_myself);
                }
                C4448t.c(string);
                if (z10) {
                    string2 = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_leave_group_dialog_button_only_myself);
                } else {
                    string2 = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_leave_group_dialog_button);
                }
                C4448t.c(string2);
                Z zB = Z.INSTANCE.b(new Ka.l() { // from class: Z8.n
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return ExperienceShareGroupMemberListFragment.a1(string3, string, string2, (Z.a) obj2);
                    }
                });
                zB.p(new Ka.l() { // from class: Z8.o
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return ExperienceShareGroupMemberListFragment.b1(this.f14191a, deleteMembers, (String) obj2);
                    }
                });
                zB.L(experienceShareGroupMemberListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
            string = getString(R$string.label_experience_share_group_member_list_leave_group_dialog_message_assigned_not_exist);
        }
        experienceShareGroupMemberListFragment = this;
        C4448t.c(string);
        if (z10) {
            string2 = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_leave_group_dialog_button_only_myself);
        } else {
            string2 = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_leave_group_dialog_button);
        }
        C4448t.c(string2);
        Z zB2 = Z.INSTANCE.b(new Ka.l() { // from class: Z8.n
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.a1(string3, string, string2, (Z.a) obj2);
            }
        });
        zB2.p(new Ka.l() { // from class: Z8.o
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.b1(this.f14191a, deleteMembers, (String) obj2);
            }
        });
        zB2.L(experienceShareGroupMemberListFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(String str, String str2, String str3, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(str);
        build.f(str2);
        build.c(true);
        build.a(str3, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, List list, String it) {
        String strGn;
        C4448t.f(it, "it");
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        U uQ0 = experienceShareGroupMemberListFragment.q0();
        PartyGroup partyGroupE = experienceShareGroupMemberListFragment.s0().S().e();
        if (partyGroupE == null || (strGn = partyGroupE.Gn()) == null) {
            strGn = "";
        }
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((PartyGroupMember) it2.next()).Nn());
        }
        d.c(dVarO0, new ActionCreate[]{uQ0.l(strGn, arrayList), U.q(experienceShareGroupMemberListFragment.q0(), experienceShareGroupMemberListFragment.n0().getKeySelectedDate(), false, 2, null)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    private final void c1(Exception exception, final Date date, N showType, Ka.a<G> onClose) {
        Ka.a aVar = new Ka.a() { // from class: Z8.A
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareGroupMemberListFragment.f1(this.f14146a, date);
            }
        };
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(contextRequireContext, exception, onClose, aVar, showType, string, false, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void d1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Exception exc, Date date, N n10, Ka.a aVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aVar = new Ka.a() { // from class: Z8.z
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareGroupMemberListFragment.e1();
                }
            };
        }
        experienceShareGroupMemberListFragment.c1(exc, date, n10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, Date date) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().h(date, true)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExperienceShareGroupMemberListFragmentArgs h0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        ExperienceShareGroupMemberListFragmentArgs.Companion companion = ExperienceShareGroupMemberListFragmentArgs.INSTANCE;
        Bundle arguments = experienceShareGroupMemberListFragment.getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        return companion.a(arguments);
    }

    private final void i0() {
        W8.a.f12775a.b(new u());
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.INVITE)}, null, null, 6, null);
        return G.f62060a;
    }

    private final String m0(String invitationCode) {
        C2117a c2117a = this.memberListAdapter;
        Object obj = null;
        if (c2117a == null) {
            C4448t.w("memberListAdapter");
            c2117a = null;
        }
        for (Object obj2 : c2117a.k()) {
            if (((PartyGroupMember) obj2).Ln()) {
                obj = obj2;
                break;
            }
        }
        PartyGroupMember partyGroupMember = (PartyGroupMember) obj;
        if (partyGroupMember == null) {
            partyGroupMember = new PartyGroupMember(null, null, null, null, null, null, null, false, false, 511, null);
        }
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R$string.label_experience_share_group_invite_message, p010a9.a.C0175a.c(this, contextRequireContext, partyGroupMember.Kn(), partyGroupMember.In(), false, false, 24, null));
        C4448t.e(string, "getString(...)");
        String string2 = getString(R$string.label_experience_share_group_invite_format, string, new Uri.Builder().scheme(getString(R$string.scheme)).authority(getString(R$string.host_name)).path(getString(R$string.app_link_path_prefix_group_invite)).build() + "?linkType%3Dgroup" + invitationCode);
        C4448t.e(string2, "getString(...)");
        return string2;
    }

    private final ExperienceShareGroupMemberListFragmentArgs n0() {
        return (ExperienceShareGroupMemberListFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment) {
        String strGn;
        J jE = experienceShareGroupMemberListFragment.s0().R().e();
        if (jE == null) {
            jE = J.INVITE;
        }
        if (jE == J.INVITE) {
            d dVarO0 = experienceShareGroupMemberListFragment.o0();
            U uQ0 = experienceShareGroupMemberListFragment.q0();
            PartyGroup partyGroupE = experienceShareGroupMemberListFragment.s0().S().e();
            if (partyGroupE == null || (strGn = partyGroupE.Gn()) == null) {
                strGn = "";
            }
            d.c(dVarO0, new ActionCreate[]{uQ0.k(strGn)}, v.FULL_SCREEN, null, 4, null);
        } else {
            C2117a c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a == null) {
                C4448t.w("memberListAdapter");
                c2117a = null;
            }
            experienceShareGroupMemberListFragment.Z0(c2117a.m());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, MenuItem menuItem) {
        final ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment2;
        final String string;
        C2117a c2117a = null;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i10 = R$id.delete;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            d.c(experienceShareGroupMemberListFragment.o0(), new ActionCreate[]{experienceShareGroupMemberListFragment.q0().u(J.DELETE)}, null, null, 6, null);
            return true;
        }
        int i11 = R$id.delete_group;
        if (numValueOf == null || numValueOf.intValue() != i11) {
            return false;
        }
        C2117a c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a2 == null) {
            C4448t.w("memberListAdapter");
        } else {
            c2117a = c2117a2;
        }
        List<PartyGroupMember> listK = c2117a.k();
        ArrayList<PartyGroupMember> arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((PartyGroupMember) obj).Fn()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            string = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_delete_group_dialog_message_assigned_not_exist);
            experienceShareGroupMemberListFragment2 = experienceShareGroupMemberListFragment;
        } else {
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            for (PartyGroupMember partyGroupMember : arrayList) {
                Context contextRequireContext = experienceShareGroupMemberListFragment.requireContext();
                C4448t.e(contextRequireContext, "requireContext(...)");
                ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment3 = experienceShareGroupMemberListFragment;
                arrayList2.add(p010a9.a.C0175a.c(experienceShareGroupMemberListFragment3, contextRequireContext, partyGroupMember.Kn(), partyGroupMember.In(), true, false, 16, null));
                experienceShareGroupMemberListFragment = experienceShareGroupMemberListFragment3;
            }
            experienceShareGroupMemberListFragment2 = experienceShareGroupMemberListFragment;
            int i12 = R$string.label_experience_share_group_member_list_delete_group_dialog_message_assigned_exist;
            String string2 = experienceShareGroupMemberListFragment2.getString(R$string.label_separator);
            C4448t.e(string2, "getString(...)");
            string = experienceShareGroupMemberListFragment2.getString(i12, C4423q.v0(arrayList2, string2, null, null, 0, null, null, 62, null));
        }
        C4448t.c(string);
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: Z8.k
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.x0(this.f14184a, string, (Z.a) obj2);
            }
        });
        zB.p(new Ka.l() { // from class: Z8.l
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return ExperienceShareGroupMemberListFragment.y0(this.f14186a, (String) obj2);
            }
        });
        zB.L(experienceShareGroupMemberListFragment2.getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_delete_group_dialog_title));
        build.f(str);
        build.c(true);
        String string = experienceShareGroupMemberListFragment.getString(R$string.label_experience_share_group_member_list_delete_group_dialog_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, String it) {
        String strGn;
        C4448t.f(it, "it");
        d dVarO0 = experienceShareGroupMemberListFragment.o0();
        U uQ0 = experienceShareGroupMemberListFragment.q0();
        PartyGroup partyGroupE = experienceShareGroupMemberListFragment.s0().S().e();
        if (partyGroupE == null || (strGn = partyGroupE.Gn()) == null) {
            strGn = "";
        }
        d.c(dVarO0, new ActionCreate[]{uQ0.j(strGn)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    public static final G z0(ExperienceShareGroupMemberListFragment experienceShareGroupMemberListFragment, final PartyGroupMember member) {
        C2117a c2117a;
        C4448t.f(member, "member");
        C2117a c2117a2 = experienceShareGroupMemberListFragment.memberListAdapter;
        C2117a c2117a3 = null;
        if (c2117a2 == null) {
            C4448t.w("memberListAdapter");
            c2117a2 = null;
        }
        List<PartyGroupMember> listM = c2117a2.m();
        if (listM == null || !listM.isEmpty()) {
            Iterator<T> it = listM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c2117a == null) {
                        C4448t.w("memberListAdapter");
                        c2117a = null;
                    }
                    c2117a.m().add(member);
                } else if (C4448t.a(((PartyGroupMember) it.next()).Nn(), member.Nn())) {
                    C2117a c2117a4 = experienceShareGroupMemberListFragment.memberListAdapter;
                    if (c2117a4 == null) {
                        C4448t.w("memberListAdapter");
                        c2117a4 = null;
                    }
                    List<PartyGroupMember> listM2 = c2117a4.m();
                    final Ka.l lVar = new Ka.l() { // from class: Z8.h
                        @Override // Ka.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ExperienceShareGroupMemberListFragment.A0(member, (PartyGroupMember) obj));
                        }
                    };
                    listM2.removeIf(new Predicate() { // from class: Z8.i
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ExperienceShareGroupMemberListFragment.B0(lVar, obj);
                        }
                    });
                }
            }
        } else {
            c2117a = experienceShareGroupMemberListFragment.memberListAdapter;
            if (c2117a == null) {
                C4448t.w("memberListAdapter");
                c2117a = null;
            }
            c2117a.m().add(member);
        }
        AbstractC4946f5 abstractC4946f5 = experienceShareGroupMemberListFragment.binding;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        AppCompatTextView appCompatTextView = abstractC4946f5.f53393x;
        C2117a c2117a5 = experienceShareGroupMemberListFragment.memberListAdapter;
        if (c2117a5 == null) {
            C4448t.w("memberListAdapter");
        } else {
            c2117a3 = c2117a5;
        }
        appCompatTextView.setEnabled(!c2117a3.m().isEmpty());
        return G.f62060a;
    }

    @Override // p010a9.a
    public String d(Context context, String str, String str2, boolean z10, boolean z11) {
        return p010a9.a.C0175a.b(this, context, str, str2, z10, z11);
    }

    public final d o0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        UserInfoRealmObject userInfo = t0().getUserStore().b().getUserInfo();
        C2117a c2117a = null;
        this.memberListAdapter = new C2117a(contextRequireContext, userInfo != null ? userInfo.Hn() : null, new Ka.l() { // from class: Z8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.z0(this.f14174a, (PartyGroupMember) obj);
            }
        });
        d.c(o0(), new ActionCreate[]{q0().h(n0().getKeySelectedDate(), true)}, v.FULL_SCREEN, null, 4, null);
        C2117a c2117a2 = this.memberListAdapter;
        if (c2117a2 == null) {
            C4448t.w("memberListAdapter");
        } else {
            c2117a = c2117a2;
        }
        J jE = s0().R().e();
        if (jE == null) {
            jE = J.INVITE;
        }
        c2117a.p(jE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4946f5 abstractC4946f5 = (AbstractC4946f5) f.e(inflater, R$layout.fragment_experience_share_group_member_list, container, false);
        this.binding = abstractC4946f5;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        return abstractC4946f5.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final Date keySelectedDate = n0().getKeySelectedDate();
        Serializable keyTransitionType = n0().getKeyTransitionType();
        C4448t.d(keyTransitionType, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.TransitionType");
        n nVar = (n) keyTransitionType;
        LiveData liveDataU = A0.u(s0().S(), s0().X());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataU, viewLifecycleOwner, new Ka.l() { // from class: Z8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.V0(this.f14150a, keySelectedDate, (p337za.q) obj);
            }
        });
        LiveData<PartyGroup> liveDataW = s0().W();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataW, viewLifecycleOwner2, new Ka.l() { // from class: Z8.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.X0(this.f14152a, keySelectedDate, (PartyGroup) obj);
            }
        });
        LiveData<Boolean> liveDataH0 = s0().h0();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataH0, viewLifecycleOwner3, new Ka.l() { // from class: Z8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.C0(this.f14154a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataJ0 = s0().j0();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ0, viewLifecycleOwner4, new Ka.l() { // from class: Z8.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.D0(this.f14155a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataF0 = s0().f0();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataF0, viewLifecycleOwner5, new Ka.l() { // from class: Z8.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.E0(this.f14156a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<String> liveDataU2 = s0().U();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataU2, viewLifecycleOwner6, new Ka.l() { // from class: Z8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.F0(this.f14175a, (String) obj);
            }
        });
        LiveData<J> liveDataR = s0().R();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataR, viewLifecycleOwner7, new Ka.l() { // from class: Z8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.G0(this.f14176a, (J) obj);
            }
        });
        A0.z(s0().a(), this, new Ka.l() { // from class: Z8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareGroupMemberListFragment.H0(this.f14177a, (A8.b) obj);
            }
        });
        AbstractC4946f5 abstractC4946f5 = this.binding;
        if (abstractC4946f5 == null) {
            C4448t.w("binding");
            abstractC4946f5 = null;
        }
        OlcToolbar olcToolbar = abstractC4946f5.f53391B;
        olcToolbar.setNavigationIcon(nVar.getNaviIconResId());
        olcToolbar.setTitle(getString(R$string.label_experience_share_group_member_list_title));
        olcToolbar.x(R$menu.toolbar_experience_share_group_member_list_toggle_delete_button);
        olcToolbar.setOnMenuItemClickListener(this.menuItemClickListener);
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new b());
        AbstractC4946f5 abstractC4946f6 = this.binding;
        if (abstractC4946f6 == null) {
            C4448t.w("binding");
            abstractC4946f6 = null;
        }
        AppCompatTextView inviteAndDeleteButton = abstractC4946f6.f53393x;
        C4448t.e(inviteAndDeleteButton, "inviteAndDeleteButton");
        inviteAndDeleteButton.setOnClickListener(new ViewOnClickListenerC4365c0(inviteAndDeleteButton, this.inviteAndDeleteButtonClickListener));
        AbstractC4946f5 abstractC4946f7 = this.binding;
        if (abstractC4946f7 == null) {
            C4448t.w("binding");
            abstractC4946f7 = null;
        }
        RecyclerView recyclerView = abstractC4946f7.f53394y;
        C2117a c2117a = this.memberListAdapter;
        if (c2117a == null) {
            C4448t.w("memberListAdapter");
            c2117a = null;
        }
        recyclerView.setAdapter(c2117a);
        AbstractC4946f5 abstractC4946f8 = this.binding;
        if (abstractC4946f8 == null) {
            C4448t.w("binding");
            abstractC4946f8 = null;
        }
        abstractC4946f8.f53395z.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: Z8.f
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                ExperienceShareGroupMemberListFragment.T0(this.f14178a, keySelectedDate);
            }
        });
        H.a(this, new Ka.a() { // from class: Z8.g
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareGroupMemberListFragment.U0(this.f14180a);
            }
        });
        p243s7.U.x1(p0(), "PartyGroup_MemberList", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PARTY_MEMBER_LIST);
    }

    public final p243s7.U p0() {
        p243s7.U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final U q0() {
        U u10 = this.sharedActionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore s0() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final UserStoreWrapper t0() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }
}
