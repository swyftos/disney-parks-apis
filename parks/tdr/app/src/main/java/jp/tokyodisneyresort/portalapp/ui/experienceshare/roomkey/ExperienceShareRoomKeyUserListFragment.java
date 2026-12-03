package jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey;

import B8.b;
import D8.User;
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
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.roomkey.ExperienceShareRoomKeyUserListFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p003b9.a;
import p005c9.C0641a;
import p029k9.x;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p049qa.h;
import p066w8.ActionCreate;
import p070x8.U;
import p079za.G;
import x7.j5;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/roomkey/ExperienceShareRoomKeyUserListFragment;", "Le7/b;", "Lb9/a;", "Lk9/x;", "<init>", "()V", "Lza/G;", "i0", "h0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/j5;", "b", "Lx7/j5;", "binding", "Lc9/a;", "c", "Lc9/a;", "experienceShareRoomKeyUserListAdapter", "Lqa/h;", "d", "Lqa/h;", "recyclerViewDecoration", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "P", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw8/d;", "f", "Lw8/d;", "K", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "O", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;)V", "sharedStore", "Lx8/U;", "h", "Lx8/U;", "N", "()Lx8/U;", "setSharedActionCreator", "(Lx8/U;)V", "sharedActionCreator", "Lw7/U;", "i", "Lw7/U;", "L", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "j", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ExperienceShareRoomKeyUserListFragment extends e7.b implements a, x {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private j5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private C0641a experienceShareRoomKeyUserListAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private h<?> recyclerViewDecoration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public ExperienceShareScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U sharedActionCreator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public w7.U gaTracker;

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserListFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExperienceShareRoomKeyUserListFragment.this.h0();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ ExperienceShareRoomKeyUserListFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
            this.a = view;
            this.b = experienceShareRoomKeyUserListFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            P1.d.a(this.b).L(R.id.action_experienceShareRoomKeyUserListFragment_to_experienceShareRoomKeyUserSelectFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, List it) {
        C1346t.f(it, "it");
        experienceShareRoomKeyUserListFragment.i0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, OnlineCheckinGroup onlineCheckinGroup) {
        j5 j5Var = experienceShareRoomKeyUserListFragment.binding;
        j5 j5Var2 = null;
        if (j5Var == null) {
            C1346t.w("binding");
            j5Var = null;
        }
        j5Var.y.setRefreshing(false);
        if (onlineCheckinGroup != null) {
            experienceShareRoomKeyUserListFragment.i0();
            C0641a c0641a = experienceShareRoomKeyUserListFragment.experienceShareRoomKeyUserListAdapter;
            if (c0641a == null) {
                C1346t.w("experienceShareRoomKeyUserListAdapter");
                c0641a = null;
            }
            UserInfoRealmObject userInfo = ((User) experienceShareRoomKeyUserListFragment.P().getUserStore().b()).getUserInfo();
            c0641a.u(userInfo != null ? userInfo.bn() : null, onlineCheckinGroup.Zm(), onlineCheckinGroup.cn(), onlineCheckinGroup.an());
            a.b bVarM = experienceShareRoomKeyUserListFragment.M(onlineCheckinGroup);
            int i = bVarM == null ? -1 : b.a[bVarM.ordinal()];
            if (i == 1) {
                j5 j5Var3 = experienceShareRoomKeyUserListFragment.binding;
                if (j5Var3 == null) {
                    C1346t.w("binding");
                } else {
                    j5Var2 = j5Var3;
                }
                j5Var2.w.setText(experienceShareRoomKeyUserListFragment.getString(R.string.label_experience_share_room_key_list_button_add_user));
            } else if (i != 2) {
                j5 j5Var4 = experienceShareRoomKeyUserListFragment.binding;
                if (j5Var4 == null) {
                    C1346t.w("binding");
                } else {
                    j5Var2 = j5Var4;
                }
                Button buttonEditOrAddUser = j5Var2.w;
                C1346t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
                buttonEditOrAddUser.setVisibility(8);
            } else {
                j5 j5Var5 = experienceShareRoomKeyUserListFragment.binding;
                if (j5Var5 == null) {
                    C1346t.w("binding");
                } else {
                    j5Var2 = j5Var5;
                }
                j5Var2.w.setText(experienceShareRoomKeyUserListFragment.getString(R.string.label_experience_share_room_key_list_button_edit_user));
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(final ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, final B8.b it) {
        C1346t.f(it, "it");
        Context contextRequireContext = experienceShareRoomKeyUserListFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        boolean zA = C1346t.a(it.getErrorTag(), "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group");
        j5 j5Var = experienceShareRoomKeyUserListFragment.binding;
        if (j5Var == null) {
            C1346t.w("binding");
            j5Var = null;
        }
        j5Var.y.setRefreshing(false);
        if (C1946s.h0(it.getError()) || C1946s.i0(it.getError()) || C1946s.g0(it.getError())) {
            K.E(C1946s.h(it.getError(), contextRequireContext, false, null, 6, null), null, 2, null);
        } else if (!C1946s.R(it.getError()) && !(it.getError() instanceof UnavailableException) && !(it.getError() instanceof OfflineException) && !(it.getError() instanceof SocketTimeoutException)) {
            Ka.a aVar = new Ka.a() { // from class: c9.f
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.a0(this.a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: c9.g
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.b0();
                }
            };
            L l = L.DIALOG;
            String string = experienceShareRoomKeyUserListFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(contextRequireContext, error, aVar2, aVar, l, string, false, 64, null);
        } else if (zA) {
            K.A(contextRequireContext, C1946s.h(it.getError(), contextRequireContext, false, null, 6, null), null, new Ka.a() { // from class: c9.o
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.X(this.a, it);
                }
            }, 4, null);
        } else {
            String string2 = experienceShareRoomKeyUserListFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.O(contextRequireContext, string2, C1946s.h(it.getError(), contextRequireContext, false, null, 6, null), new Ka.a() { // from class: c9.p
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.Y(this.a, it);
                }
            }, new Ka.a() { // from class: c9.e
                @Override // Ka.a
                public final Object invoke() {
                    return ExperienceShareRoomKeyUserListFragment.Z();
                }
            }, false, 32, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, B8.b bVar) {
        p066w8.d dVarK = experienceShareRoomKeyUserListFragment.K();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, B8.b bVar) {
        p066w8.d dVarK = experienceShareRoomKeyUserListFragment.K();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, B8.b bVar) {
        p066w8.d dVarK = experienceShareRoomKeyUserListFragment.K();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
        experienceShareRoomKeyUserListFragment.h0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment) {
        String str = (String) experienceShareRoomKeyUserListFragment.O().Y().e();
        if (str != null) {
            p066w8.d.c(experienceShareRoomKeyUserListFragment.K(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.N().i(str), experienceShareRoomKeyUserListFragment.N().n(), experienceShareRoomKeyUserListFragment.N().d()}, null, "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group", 2, null);
        } else {
            p066w8.d.c(experienceShareRoomKeyUserListFragment.K(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.N().n(), experienceShareRoomKeyUserListFragment.N().d()}, null, "tag_dispatch_fetch_online_check_in_group_or_fetch_experience_share_group", 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, String reservationNumber) {
        C1346t.f(reservationNumber, "reservationNumber");
        p066w8.d.c(experienceShareRoomKeyUserListFragment.K(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.N().f(reservationNumber)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, String smartKeyId) {
        C1346t.f(smartKeyId, "smartKeyId");
        p066w8.d.c(experienceShareRoomKeyUserListFragment.K(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.N().g(smartKeyId)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(ExperienceShareRoomKeyUserListFragment experienceShareRoomKeyUserListFragment, SmartKeyRealmObject smartKeyRealmObject) {
        p066w8.d.c(experienceShareRoomKeyUserListFragment.K(), new ActionCreate[]{experienceShareRoomKeyUserListFragment.N().e()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        requireActivity().finish();
    }

    private final void i0() {
        boolean z;
        SmartKeyRealmObject smartKeyRealmObject = (SmartKeyRealmObject) O().Z().e();
        if (smartKeyRealmObject == null) {
            smartKeyRealmObject = new SmartKeyRealmObject((String) null, (String) null, (String) null, (String) null, (String) null, false, false, (Date) null, (Long) null, false, false, (W) null, (W) null, (Integer) null, (String) null, (Date) null, (Date) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (W) null, 16777215, (C1338k) null);
        }
        List<? extends PartyGroup> listK = (List) O().T().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) O().V().e();
        if (onlineCheckinGroup == null) {
            onlineCheckinGroup = new OnlineCheckinGroup((String) null, 0, 0, (OnlineCheckinReserver) null, (W) null, 31, (C1338k) null);
        }
        List<PartyGroupMember> listR = r(listK, smartKeyRealmObject.cn(), smartKeyRealmObject.dn());
        if (listR != null && listR.isEmpty()) {
            z = true;
            break;
        }
        Iterator<T> it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = true;
                break;
            } else if (!((PartyGroupMember) it.next()).fn()) {
                z = false;
                break;
            }
        }
        j5 j5Var = null;
        if (Q(onlineCheckinGroup) || !z) {
            C0641a c0641a = this.experienceShareRoomKeyUserListAdapter;
            if (c0641a == null) {
                C1346t.w("experienceShareRoomKeyUserListAdapter");
                c0641a = null;
            }
            c0641a.v(false);
        } else if (!Q(onlineCheckinGroup) && z) {
            C0641a c0641a2 = this.experienceShareRoomKeyUserListAdapter;
            if (c0641a2 == null) {
                C1346t.w("experienceShareRoomKeyUserListAdapter");
                c0641a2 = null;
            }
            c0641a2.v(true);
        }
        h<?> hVar = this.recyclerViewDecoration;
        if (hVar == null) {
            C1346t.w("recyclerViewDecoration");
            hVar = null;
        }
        hVar.h();
        if (Q(onlineCheckinGroup) || z) {
            j5 j5Var2 = this.binding;
            if (j5Var2 == null) {
                C1346t.w("binding");
            } else {
                j5Var = j5Var2;
            }
            Button buttonEditOrAddUser = j5Var.w;
            C1346t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
            buttonEditOrAddUser.setVisibility(8);
            return;
        }
        if (z) {
            return;
        }
        j5 j5Var3 = this.binding;
        if (j5Var3 == null) {
            C1346t.w("binding");
        } else {
            j5Var = j5Var3;
        }
        Button buttonEditOrAddUser2 = j5Var.w;
        C1346t.e(buttonEditOrAddUser2, "buttonEditOrAddUser");
        buttonEditOrAddUser2.setVisibility(Q(onlineCheckinGroup) ? 8 : 0);
    }

    public final p066w8.d K() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final w7.U L() {
        w7.U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public a.b M(OnlineCheckinGroup onlineCheckinGroup) {
        return a.C0071a.d(this, onlineCheckinGroup);
    }

    public final U N() {
        U u = this.sharedActionCreator;
        if (u != null) {
            return u;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final ExperienceShareScreenStore O() {
        ExperienceShareScreenStore experienceShareScreenStore = this.sharedStore;
        if (experienceShareScreenStore != null) {
            return experienceShareScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final UserStoreWrapper P() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    public boolean Q(OnlineCheckinGroup onlineCheckinGroup) {
        return x.b.h(this, onlineCheckinGroup);
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return a.C0071a.b(this, context, str, str2, z, z2);
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        this.experienceShareRoomKeyUserListAdapter = new C0641a(contextRequireContext);
        C0641a c0641a = this.experienceShareRoomKeyUserListAdapter;
        if (c0641a == null) {
            C1346t.w("experienceShareRoomKeyUserListAdapter");
            c0641a = null;
        }
        this.recyclerViewDecoration = new h<>(c0641a, false, 2, null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBinding = (j5) f.e(inflater, R.layout.fragment_experience_share_room_key_user_list, container, false);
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
        j5 j5Var = this.binding;
        j5 j5Var2 = null;
        if (j5Var == null) {
            C1346t.w("binding");
            j5Var = null;
        }
        OlcToolbar toolbar = j5Var.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        j5 j5Var3 = this.binding;
        if (j5Var3 == null) {
            C1346t.w("binding");
            j5Var3 = null;
        }
        RecyclerView recyclerView = j5Var3.x;
        h<?> hVar = this.recyclerViewDecoration;
        if (hVar == null) {
            C1346t.w("recyclerViewDecoration");
            hVar = null;
        }
        recyclerView.n(hVar);
        RecyclerView.h hVar2 = this.experienceShareRoomKeyUserListAdapter;
        if (hVar2 == null) {
            C1346t.w("experienceShareRoomKeyUserListAdapter");
            hVar2 = null;
        }
        recyclerView.setAdapter(hVar2);
        j5 j5Var4 = this.binding;
        if (j5Var4 == null) {
            C1346t.w("binding");
            j5Var4 = null;
        }
        Button buttonEditOrAddUser = j5Var4.w;
        C1346t.e(buttonEditOrAddUser, "buttonEditOrAddUser");
        buttonEditOrAddUser.setOnClickListener(new d(buttonEditOrAddUser, this));
        j5 j5Var5 = this.binding;
        if (j5Var5 == null) {
            C1346t.w("binding");
        } else {
            j5Var2 = j5Var5;
        }
        j5Var2.y.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: c9.d
            public final void onRefresh() {
                ExperienceShareRoomKeyUserListFragment.d0(this.a);
            }
        });
        LiveData<String> liveDataY = O().Y();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: c9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.e0(this.a, (String) obj);
            }
        });
        LiveData<String> liveDataA0 = O().a0();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA0, viewLifecycleOwner2, new l() { // from class: c9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.f0(this.a, (String) obj);
            }
        });
        LiveData<SmartKeyRealmObject> liveDataZ = O().Z();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataZ, viewLifecycleOwner3, new l() { // from class: c9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.g0(this.a, (SmartKeyRealmObject) obj);
            }
        });
        LiveData<List<PartyGroup>> liveDataT = O().T();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT, viewLifecycleOwner4, new l() { // from class: c9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.R(this.a, (List) obj);
            }
        });
        LiveData<OnlineCheckinGroup> liveDataV = O().V();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataV, viewLifecycleOwner5, new l() { // from class: c9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.S(this.a, (OnlineCheckinGroup) obj);
            }
        });
        LiveData<B8.b> liveDataA = O().a();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner6, new l() { // from class: c9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareRoomKeyUserListFragment.V(this.a, (b) obj);
            }
        });
        U7.G.a(this, new Ka.a() { // from class: c9.n
            @Override // Ka.a
            public final Object invoke() {
                return ExperienceShareRoomKeyUserListFragment.c0(this.a);
            }
        });
        L().w1("PartyGroup_RoomkeyAssignList");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.C1);
    }

    @Override // p029k9.x
    public List<PartyGroupMember> r(List<? extends PartyGroup> list, Date date, Date date2) {
        return x.b.g(this, list, date, date2);
    }
}
