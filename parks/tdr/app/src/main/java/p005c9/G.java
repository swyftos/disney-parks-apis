package p005c9;

import Ka.l;
import L8.AbstractC0360a;
import U7.J;
import U7.q1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.f7;
import x7.h7;

/* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004)\u001c0 B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010$R6\u0010/\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R6\u00103\u001a\b\u0012\u0004\u0012\u00020\b0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R4\u0010;\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0&\u0012\u0004\u0012\u00020\u0015048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010,¨\u0006?"}, d2 = {"Lc9/G;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lb9/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "userUuId", "", "l", "(Ljava/lang/String;)Z", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "position", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "a", "Landroid/content/Context;", "m", "()Landroid/content/Context;", "b", "I", "getMaxAssignCount", "s", "(I)V", "maxAssignCount", "", "", "value", "c", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "r", "(Ljava/util/List;)V", "items", "d", "o", "u", "selectedUserUuIds", "Lkotlin/Function1;", "e", "LKa/l;", "n", "()LKa/l;", "t", "(LKa/l;)V", "onChangeCheckListener", "p", "userUuIds", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G extends RecyclerView.h<RecyclerView.F> implements p003b9.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int maxAssignCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends Object> items;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<String> selectedUserUuIds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private l<? super List<String>, p079za.G> onChangeCheckListener;

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lc9/G$a;", "LL8/a;", "Lx7/f7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lc9/G;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "member", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a extends AbstractC0360a<f7> {
        final /* synthetic */ G b;

        /* JADX INFO: renamed from: c9.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class ViewOnClickListenerC0074a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ boolean b;
            final /* synthetic */ OnlineCheckinAssignedMember c;
            final /* synthetic */ a d;

            /* JADX INFO: renamed from: c9.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0075a implements l<Long, p079za.G> {
                final /* synthetic */ View a;
                final /* synthetic */ ViewOnClickListenerC0074a b;

                public C0075a(View view, ViewOnClickListenerC0074a viewOnClickListenerC0074a) {
                    this.a = view;
                    this.b = viewOnClickListenerC0074a;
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

            public ViewOnClickListenerC0074a(View view, boolean z, OnlineCheckinAssignedMember onlineCheckinAssignedMember, a aVar) {
                this.a = view;
                this.b = z;
                this.c = onlineCheckinAssignedMember;
                this.d = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0075a(this.a, this)));
                if (!this.b || this.c.en()) {
                    return;
                }
                this.d.f().w.setChecked(!this.d.f().w.e());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(G g, ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_room_key_select);
            C1346t.f(parent, "parent");
            this.b = g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G i(G g, OnlineCheckinAssignedMember onlineCheckinAssignedMember, boolean z) {
            g.u(z ? C1321q.K0(g.o(), onlineCheckinAssignedMember.gn()) : C1321q.G0(g.o(), onlineCheckinAssignedMember.gn()));
            g.n().invoke(g.o());
            return p079za.G.a;
        }

        public final void h(final OnlineCheckinAssignedMember member) {
            C1346t.f(member, "member");
            boolean zL = this.b.l(member.gn());
            boolean z = !zL;
            float f = zL ? 0.3f : 1.0f;
            f().w.setAlpha(f);
            f().y.setAlpha(f);
            f().z.setAlpha(f);
            ConstraintLayout container = f().x;
            C1346t.e(container, "container");
            container.setOnClickListener(new ViewOnClickListenerC0074a(container, z, member, this));
            OlcCheckBox olcCheckBox = f().w;
            final G g = this.b;
            if (member.en()) {
                olcCheckBox.setChecked(false);
                olcCheckBox.setAvailable(false);
                olcCheckBox.setShowUnavailableCheck(true);
            } else {
                olcCheckBox.setChecked(g.o().contains(member.gn()));
                olcCheckBox.setShowUnavailableCheck(false);
                olcCheckBox.setAvailable(z);
            }
            olcCheckBox.setOnCheckedChanged(new l() { // from class: c9.F
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return G.a.i(g, member, ((Boolean) obj).booleanValue());
                }
            });
            ImageView imageAvatarIcon = f().y;
            C1346t.e(imageAvatarIcon, "imageAvatarIcon");
            J.l(imageAvatarIcon, member.an(), R.drawable.img_no_avatar_01, null, 4, null);
            TextView textView = f().z;
            G g2 = this.b;
            textView.setText(p003b9.a.C0071a.c(g2, g2.getContext(), member.dn(), member.cn(), false, false, 8, null));
        }
    }

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lc9/G$c;", "LL8/a;", "Lx7/h7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lc9/G;Landroid/view/ViewGroup;)V", "", "title", "Lza/G;", "g", "(Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends AbstractC0360a<h7> {
        final /* synthetic */ G b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(G g, ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_room_key_select_section_header);
            C1346t.f(parent, "parent");
            this.b = g;
        }

        public final void g(String title) {
            C1346t.f(title, "title");
            f().x.setText(title);
        }
    }

    /* JADX INFO: compiled from: ExperienceShareRoomKeyUserSelectListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lc9/G$d;", "LL8/a;", "Lx7/f7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lc9/G;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "member", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends AbstractC0360a<f7> {
        final /* synthetic */ G b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ boolean b;
            final /* synthetic */ d c;

            /* JADX INFO: renamed from: c9.G$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0076a implements l<Long, p079za.G> {
                final /* synthetic */ View a;
                final /* synthetic */ a b;

                public C0076a(View view, a aVar) {
                    this.a = view;
                    this.b = aVar;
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

            public a(View view, boolean z, d dVar) {
                this.a = view;
                this.b = z;
                this.c = dVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0076a(this.a, this)));
                if (this.b) {
                    this.c.f().w.setChecked(!this.c.f().w.e());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(G g, ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_room_key_select);
            C1346t.f(parent, "parent");
            this.b = g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G i(G g, PartyGroupMember partyGroupMember, boolean z) {
            g.u(z ? C1321q.K0(g.o(), partyGroupMember.hn()) : C1321q.G0(g.o(), partyGroupMember.hn()));
            g.n().invoke(g.o());
            return p079za.G.a;
        }

        public final void h(final PartyGroupMember member) {
            C1346t.f(member, "member");
            boolean zL = this.b.l(member.hn());
            boolean z = !zL;
            float f = zL ? 0.3f : 1.0f;
            f().w.setAlpha(f);
            f().y.setAlpha(f);
            f().z.setAlpha(f);
            ConstraintLayout container = f().x;
            C1346t.e(container, "container");
            container.setOnClickListener(new a(container, z, this));
            OlcCheckBox olcCheckBox = f().w;
            final G g = this.b;
            olcCheckBox.setShowUnavailableCheck(false);
            olcCheckBox.setAvailable(z);
            olcCheckBox.setOnCheckedChanged(new l() { // from class: c9.H
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return G.d.i(g, member, ((Boolean) obj).booleanValue());
                }
            });
            ImageView imageAvatarIcon = f().y;
            C1346t.e(imageAvatarIcon, "imageAvatarIcon");
            J.l(imageAvatarIcon, member.an(), R.drawable.img_no_avatar_01, null, 4, null);
            TextView textView = f().z;
            G g2 = this.b;
            textView.setText(p003b9.a.C0071a.c(g2, g2.getContext(), member.en(), member.cn(), false, false, 8, null));
        }
    }

    public G(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.items = C1321q.k();
        this.selectedUserUuIds = C1321q.k();
        this.onChangeCheckListener = new l() { // from class: c9.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return G.q((List) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(String userUuId) {
        if (this.maxAssignCount > this.selectedUserUuIds.size()) {
            return false;
        }
        List<String> list = this.selectedUserUuIds;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (C1346t.a((String) it.next(), userUuId)) {
                return false;
            }
        }
        return true;
    }

    private final List<String> p() {
        List<? extends Object> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof OnlineCheckinAssignedMember) {
                arrayList.add(obj);
            }
        }
        List<? extends Object> list2 = this.items;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof PartyGroupMember) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((OnlineCheckinAssignedMember) it.next()).gn());
        }
        ArrayList arrayList4 = new ArrayList(C1321q.v(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((PartyGroupMember) it2.next()).hn());
        }
        return C1321q.J0(arrayList3, arrayList4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G q(List it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return p003b9.a.C0071a.b(this, context, str, str2, z, z2);
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        Object obj = this.items.get(position);
        if (obj instanceof OnlineCheckinAssignedMember) {
            return 1;
        }
        return obj instanceof PartyGroupMember ? 2 : 0;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final l<List<String>, p079za.G> n() {
        return this.onChangeCheckListener;
    }

    public final List<String> o() {
        return this.selectedUserUuIds;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        Object obj = this.items.get(position);
        if (holder instanceof a) {
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember");
            ((a) holder).h((OnlineCheckinAssignedMember) obj);
        } else if (holder instanceof d) {
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember");
            ((d) holder).h((PartyGroupMember) obj);
        } else if (holder instanceof c) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlin.String");
            ((c) holder).g((String) obj);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType != 1) {
            return viewType != 2 ? new c(this, parent) : new d(this, parent);
        }
        return new a(this, parent);
    }

    public final void r(List<? extends Object> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.items, value)) {
            return;
        }
        this.items = value;
        notifyDataSetChanged();
    }

    public final void s(int i) {
        this.maxAssignCount = i;
    }

    public final void t(l<? super List<String>, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onChangeCheckListener = lVar;
    }

    public final void u(List<String> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.selectedUserUuIds, value)) {
            return;
        }
        if (value.size() >= this.maxAssignCount || (value.size() < this.selectedUserUuIds.size() && this.selectedUserUuIds.size() >= this.maxAssignCount)) {
            List<String> listP = p();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listP) {
                if (!value.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List<? extends Object> list = this.items;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof OnlineCheckinAssignedMember) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) obj3;
                if (!onlineCheckinAssignedMember.en() && arrayList.contains(onlineCheckinAssignedMember.gn())) {
                    arrayList3.add(obj3);
                }
            }
            List<? extends Object> list2 = this.items;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list2) {
                if (obj4 instanceof PartyGroupMember) {
                    arrayList4.add(obj4);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : arrayList4) {
                if (arrayList.contains(((PartyGroupMember) obj5).hn())) {
                    arrayList5.add(obj5);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                notifyItemChanged(this.items.indexOf((OnlineCheckinAssignedMember) it.next()));
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                notifyItemChanged(this.items.indexOf((PartyGroupMember) it2.next()));
            }
        }
        this.selectedUserUuIds = value;
    }
}
