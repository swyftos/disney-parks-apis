package jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey;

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
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserListFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p010a9.a;
import p024b9.C2445a;
import p128j9.x;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p207pa.h;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC4964h5;
import p283v8.ActionCreate;
import p296w8.U;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/roomkey/ExperienceShareRoomKeyUserListFragment;", "La7/b;", "La9/a;", "Lj9/x;", "<init>", "()V", "Lza/G;", "i0", "h0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/h5;", "b", "Lt7/h5;", "binding", "Lb9/a;", "c", "Lb9/a;", "experienceShareRoomKeyUserListAdapter", "Lpa/h;", "d", "Lpa/h;", "recyclerViewDecoration", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "N", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lv8/d;", "f", "Lv8/d;", "I", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "M", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lw8/U;", "h", "Lw8/U;", "L", "()Lw8/U;", "setSharedActionCreator", "(Lw8/U;)V", "sharedActionCreator", "Ls7/U;", "i", "Ls7/U;", "J", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "j", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareRoomKeyUserListFragment extends p008a7.b implements a, x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4964h5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C2445a experienceShareRoomKeyUserListAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private h<?> recyclerViewDecoration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p243s7.U gaTracker;

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44017a;

        static {
            int[] iArr = new int[a.b.values().length];
            try {
                iArr[a.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.b.EDIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44017a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExperienceShareRoomKeyUserListFragment.this.h0();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExperienceShareRoomKeyUserListFragment f44020b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44021a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f44022b;

            public a(View view, d dVar) {
                this.f44021a = view;
                this.f44022b = dVar;
            }

            public final void a(Long l10) {
                this.f44021a.setOnClickListener(this.f44022b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            this.f44019a = view;
            this.f44020b = experienceShareRoomKeyUserListFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44019a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44019a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44019a, this)));
            O1.d.a(this.f44020b).L(R$id.action_experienceShareRoomKeyUserListFragment_to_experienceShareRoomKeyUserSelectFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, List it) {
        C4448t.f(it, "it");
        experienceShareRoomKeyUserListFragment.i0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, OnlineCheckinGroup onlineCheckinGroup) {
        AbstractC4964h5 abstractC4964h5 = experienceShareRoomKeyUserListFragment.binding;
        AbstractC4964h5 abstractC4964h6 = null;
        if (abstractC4964h5 == null) {
            C4448t.w("binding");
            abstractC4964h5 = null;
        }
        abstractC4964h5.f53470y.setRefreshing(false);
        if (onlineCheckinGroup != null) {
            experienceShareRoomKeyUserListFragment.i0();
            C2445a c2445a = experienceShareRoomKeyUserListFragment.experienceShareRoomKeyUserListAdapter;
            if (c2445a == null) {
                C4448t.w("experienceShareRoomKeyUserListAdapter");
                c2445a = null;
            }
            UserInfoRealmObject userInfo = experienceShareRoomKeyUserListFragment.N().getUserStore().b().getUserInfo();
            c2445a.u(userInfo != null ? userInfo.Hn() : null, onlineCheckinGroup.Fn(), onlineCheckinGroup.In(), onlineCheckinGroup.Gn());
            a.b bVarK = experienceShareRoomKeyUserListFragment.K(onlineCheckinGroup);
            int i10 = bVarK == null ? -1 : b.f44017a[bVarK.ordinal()];
            if (i10 == 1) {
                AbstractC4964h5 abstractC4964h7 = experienceShareRoomKeyUserListFragment.binding;
                if (abstractC4964h7 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4964h6 = abstractC4964h7;
                }
                abstractC4964h6.f53468w.setText(experienceShareRoomKeyUserListFragment.getString(R$string.label_experience_share_room_key_list_button_add_user));
            } else if (i10 != 2) {
                AbstractC4964h5 abstractC4964h8 = experienceShareRoomKeyUserListFragment.binding;
                if (abstractC4964h8 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4964h6 = abstractC4964h8;
                }
                Button buttonEditOrAddUser = abstractC4964h6.f53468w;
                C4448t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
                buttonEditOrAddUser.setVisibility(8);
            } else {
                AbstractC4964h5 abstractC4964h9 = experienceShareRoomKeyUserListFragment.binding;
                if (abstractC4964h9 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC4964h6 = abstractC4964h9;
                }
                abstractC4964h6.f53468w.setText(experienceShareRoomKeyUserListFragment.getString(R$string.label_experience_share_room_key_list_button_edit_user));
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(final ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, final A8.b it) {
        C4448t.f(it, "it");
        Context contextRequireContext = experienceShareRoomKeyUserListFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        boolean zA = C4448t.a(it.getErrorTag(), "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group");
        AbstractC4964h5 abstractC4964h5 = experienceShareRoomKeyUserListFragment.binding;
        if (abstractC4964h5 == null) {
            C4448t.w("binding");
            abstractC4964h5 = null;
        }
        abstractC4964h5.f53470y.setRefreshing(false);
        if (C5742s.g0(it.getError()) || C5742s.h0(it.getError()) || C5742s.f0(it.getError())) {
            M.E(C5742s.h(it.getError(), contextRequireContext, false, null, 6, null), null, 2, null);
        } else if (!C5742s.Q(it.getError()) && !(it.getError() instanceof UnavailableException) && !(it.getError() instanceof OfflineException) && !(it.getError() instanceof SocketTimeoutException)) {
            Ka.a aVar = new Ka.a() { // from class: b9.f
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.Z(this.f22816a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: b9.g
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.b0();
                }
            };
            N n10 = N.DIALOG;
            String string = experienceShareRoomKeyUserListFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(contextRequireContext, error, aVar2, aVar, n10, string, false, 64, null);
        } else if (zA) {
            M.A(contextRequireContext, C5742s.h(it.getError(), contextRequireContext, false, null, 6, null), null, new Ka.a() { // from class: b9.o
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.V(this.f22825a, it);
                }
            }, 4, null);
        } else {
            String string2 = experienceShareRoomKeyUserListFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.O(contextRequireContext, string2, C5742s.h(it.getError(), contextRequireContext, false, null, 6, null), new Ka.a() { // from class: b9.p
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.W(this.f22827a, it);
                }
            }, new Ka.a() { // from class: b9.e
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.Y();
                }
            }, false, 32, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, A8.b bVar) {
        p283v8.d dVarI = experienceShareRoomKeyUserListFragment.I();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarI, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, A8.b bVar) {
        p283v8.d dVarI = experienceShareRoomKeyUserListFragment.I();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarI, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, A8.b bVar) {
        p283v8.d dVarI = experienceShareRoomKeyUserListFragment.I();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarI, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
        experienceShareRoomKeyUserListFragment.h0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
        String strE = experienceShareRoomKeyUserListFragment.M().Y().e();
        if (strE != null) {
            p283v8.d.c(experienceShareRoomKeyUserListFragment.I(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.L().i(strE), experienceShareRoomKeyUserListFragment.L().n(), experienceShareRoomKeyUserListFragment.L().d()}, null, "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group", 2, null);
        } else {
            p283v8.d.c(experienceShareRoomKeyUserListFragment.I(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.L().n(), experienceShareRoomKeyUserListFragment.L().d()}, null, "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group", 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, String reservationNumber) {
        C4448t.f(reservationNumber, "reservationNumber");
        p283v8.d.c(experienceShareRoomKeyUserListFragment.I(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.L().f(reservationNumber)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, String smartKeyId) {
        C4448t.f(smartKeyId, "smartKeyId");
        p283v8.d.c(experienceShareRoomKeyUserListFragment.I(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.L().g(smartKeyId)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, SmartKeyRealmObject smartKeyRealmObject) {
        p283v8.d.c(experienceShareRoomKeyUserListFragment.I(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.L().e()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        requireActivity().finish();
    }

    private final void i0() {
        boolean z10;
        SmartKeyRealmObject smartKeyRealmObjectE = M().Z().e();
        if (smartKeyRealmObjectE == null) {
            smartKeyRealmObjectE = new SmartKeyRealmObject(null, null, null, null, null, false, false, null, null, false, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, 16777215, null);
        }
        List<PartyGroup> listE = M().T().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        OnlineCheckinGroup onlineCheckinGroupE = M().V().e();
        if (onlineCheckinGroupE == null) {
            onlineCheckinGroupE = new OnlineCheckinGroup(null, 0, 0, null, null, 31, null);
        }
        List<PartyGroupMember> listR = r(listE, smartKeyRealmObjectE.In(), smartKeyRealmObjectE.Jn());
        if (listR != null && listR.isEmpty()) {
            z10 = true;
            break;
        }
        Iterator<T> it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = true;
                break;
            } else if (!((PartyGroupMember) it.next()).Ln()) {
                z10 = false;
                break;
            }
        }
        AbstractC4964h5 abstractC4964h5 = null;
        if (O(onlineCheckinGroupE) || !z10) {
            C2445a c2445a = this.experienceShareRoomKeyUserListAdapter;
            if (c2445a == null) {
                C4448t.w("experienceShareRoomKeyUserListAdapter");
                c2445a = null;
            }
            c2445a.v(false);
        } else if (!O(onlineCheckinGroupE) && z10) {
            C2445a c2445a2 = this.experienceShareRoomKeyUserListAdapter;
            if (c2445a2 == null) {
                C4448t.w("experienceShareRoomKeyUserListAdapter");
                c2445a2 = null;
            }
            c2445a2.v(true);
        }
        h<?> hVar = this.recyclerViewDecoration;
        if (hVar == null) {
            C4448t.w("recyclerViewDecoration");
            hVar = null;
        }
        hVar.h();
        if (O(onlineCheckinGroupE) || z10) {
            AbstractC4964h5 abstractC4964h6 = this.binding;
            if (abstractC4964h6 == null) {
                C4448t.w("binding");
            } else {
                abstractC4964h5 = abstractC4964h6;
            }
            Button buttonEditOrAddUser = abstractC4964h5.f53468w;
            C4448t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
            buttonEditOrAddUser.setVisibility(8);
            return;
        }
        if (z10) {
            return;
        }
        AbstractC4964h5 abstractC4964h7 = this.binding;
        if (abstractC4964h7 == null) {
            C4448t.w("binding");
        } else {
            abstractC4964h5 = abstractC4964h7;
        }
        Button buttonEditOrAddUser2 = abstractC4964h5.f53468w;
        C4448t.e(buttonEditOrAddUser2, "buttonEditOrAddUser");
        buttonEditOrAddUser2.setVisibility(O(onlineCheckinGroupE) ? 8 : 0);
    }

    public final p283v8.d I() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final p243s7.U J() {
        p243s7.U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public a.b K(OnlineCheckinGroup onlineCheckinGroup) {
        return a.C0175a.d(this, onlineCheckinGroup);
    }

    public final U L() {
        U u10 = this.sharedActionCreator;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore M() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final UserStoreWrapper N() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    public boolean O(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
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
        this.experienceShareRoomKeyUserListAdapter = new C2445a(contextRequireContext);
        C2445a c2445a = this.experienceShareRoomKeyUserListAdapter;
        if (c2445a == null) {
            C4448t.w("experienceShareRoomKeyUserListAdapter");
            c2445a = null;
        }
        this.recyclerViewDecoration = new h<>(c2445a, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4964h5 abstractC4964h5 = (AbstractC4964h5) f.e(inflater, R$layout.fragment_experience_share_room_key_user_list, container, false);
        this.binding = abstractC4964h5;
        if (abstractC4964h5 == null) {
            C4448t.w("binding");
            abstractC4964h5 = null;
        }
        return abstractC4964h5.o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4964h5 abstractC4964h5 = this.binding;
        if (abstractC4964h5 == null) {
            C4448t.w("binding");
            abstractC4964h5 = null;
        }
        OlcToolbar toolbar = abstractC4964h5.f53471z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        AbstractC4964h5 abstractC4964h6 = this.binding;
        if (abstractC4964h6 == null) {
            C4448t.w("binding");
            abstractC4964h6 = null;
        }
        RecyclerView recyclerView = abstractC4964h6.f53469x;
        h<?> hVar = this.recyclerViewDecoration;
        if (hVar == null) {
            C4448t.w("recyclerViewDecoration");
            hVar = null;
        }
        recyclerView.o(hVar);
        C2445a c2445a = this.experienceShareRoomKeyUserListAdapter;
        if (c2445a == null) {
            C4448t.w("experienceShareRoomKeyUserListAdapter");
            c2445a = null;
        }
        recyclerView.setAdapter(c2445a);
        AbstractC4964h5 abstractC4964h7 = this.binding;
        if (abstractC4964h7 == null) {
            C4448t.w("binding");
            abstractC4964h7 = null;
        }
        Button buttonEditOrAddUser = abstractC4964h7.f53468w;
        C4448t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
        buttonEditOrAddUser.setOnClickListener(new d(buttonEditOrAddUser, this));
        AbstractC4964h5 abstractC4964h8 = this.binding;
        if (abstractC4964h8 == null) {
            C4448t.w("binding");
            abstractC4964h8 = null;
        }
        abstractC4964h8.f53470y.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: b9.d
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                ExperienceShareRoomKeyUserListFragment.d0(this.f22815a);
            }
        });
        LiveData<String> liveDataY = M().Y();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: b9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.e0(this.f22818a, (String) obj);
            }
        });
        LiveData<String> liveDataA0 = M().a0();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataA0, viewLifecycleOwner2, new l() { // from class: b9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.f0(this.f22819a, (String) obj);
            }
        });
        LiveData<SmartKeyRealmObject> liveDataZ = M().Z();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.B(liveDataZ, viewLifecycleOwner3, new l() { // from class: b9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.g0(this.f22820a, (SmartKeyRealmObject) obj);
            }
        });
        LiveData<List<PartyGroup>> liveDataT = M().T();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataT, viewLifecycleOwner4, new l() { // from class: b9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.Q(this.f22821a, (List) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataV = M().V();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.B(liveDataV, viewLifecycleOwner5, new l() { // from class: b9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.R(this.f22822a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<A8.b> liveDataA = M().a();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner6, new l() { // from class: b9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.T(this.f22823a, (b) obj);
            }
        });
        H.a(this, new Ka.a() { // from class: b9.n
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareRoomKeyUserListFragment.c0(this.f22824a);
            }
        });
        p243s7.U.x1(J(), "PartyGroup_RoomkeyAssignList", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PARTY_ROOM_KEY_USER_LIST);
    }

    @Override // p128j9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
