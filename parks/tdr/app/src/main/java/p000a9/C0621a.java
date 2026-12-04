package p000a9;

import Ka.l;
import L8.AbstractC0360a;
import U7.J;
import U7.q1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p003b9.a;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.b7;

/* JADX INFO: renamed from: a9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareGroupMemberListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R6\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u00103\u001a\b\u0012\u0004\u0012\u00020\t0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+\"\u0004\b2\u0010-R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"La9/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "La9/a$a;", "Lb9/a;", "Landroid/content/Context;", "context", "", "userAvatarUrl", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "Lza/G;", "onCheckListener", "<init>", "(Landroid/content/Context;Ljava/lang/String;LKa/l;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "o", "(Landroid/view/ViewGroup;I)La9/a$a;", "holder", "position", "n", "(La9/a$a;I)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getUserAvatarUrl", "()Ljava/lang/String;", "c", "LKa/l;", "l", "()LKa/l;", "", "value", "d", "Ljava/util/List;", "k", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "memberList", "", "e", "m", "setSelectDeleteMemberList", "selectDeleteMemberList", "La9/J;", "f", "La9/J;", "j", "()La9/J;", "p", "(La9/J;)V", "currentMode", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0621a extends RecyclerView.h<C0062a> implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String userAvatarUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final l<PartyGroupMember, G> onCheckListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends PartyGroupMember> memberList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<PartyGroupMember> selectDeleteMemberList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private J currentMode;

    /* JADX INFO: renamed from: a9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExperienceShareGroupMemberListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"La9/a$a;", "LL8/a;", "Lx7/b7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0062a extends AbstractC0360a<b7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0062a(ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_group_member);
            C1346t.f(parent, "parent");
        }
    }

    /* JADX INFO: renamed from: a9.a$b */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ C0621a b;
        final /* synthetic */ PartyGroupMember c;
        final /* synthetic */ C0062a d;

        /* JADX INFO: renamed from: a9.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0063a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public C0063a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, C0621a c0621a, PartyGroupMember partyGroupMember, C0062a c0062a) {
            this.a = view;
            this.b = c0621a;
            this.c = partyGroupMember;
            this.d = c0062a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0063a(this.a, this)));
            if (this.b.getCurrentMode() == J.DELETE) {
                this.b.l().invoke(this.c);
                CheckBox checkBox = this.d.f().w;
                List<PartyGroupMember> listM = this.b.m();
                boolean z = false;
                if (listM == null || !listM.isEmpty()) {
                    Iterator<T> it = listM.iterator();
                    while (it.hasNext()) {
                        if (C1346t.a(((PartyGroupMember) it.next()).hn(), this.c.hn())) {
                            z = true;
                            break;
                        }
                    }
                }
                checkBox.setChecked(z);
            }
        }
    }

    /* JADX INFO: renamed from: a9.a$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Boolean.valueOf(((PartyGroupMember) t2).fn()), Boolean.valueOf(((PartyGroupMember) t).fn()));
        }
    }

    /* JADX INFO: renamed from: a9.a$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        final /* synthetic */ Comparator a;

        public d(Comparator comparator) {
            this.a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : Ba.a.d(((PartyGroupMember) t).dn(), ((PartyGroupMember) t2).dn());
        }
    }

    public C0621a(Context context, String str, l<? super PartyGroupMember, G> onCheckListener) {
        C1346t.f(context, "context");
        C1346t.f(onCheckListener, "onCheckListener");
        this.context = context;
        this.userAvatarUrl = str;
        this.onCheckListener = onCheckListener;
        this.memberList = C1321q.k();
        this.selectDeleteMemberList = new ArrayList();
        this.currentMode = J.INVITE;
    }

    @Override // p003b9.a
    public String d(Context context, String str, String str2, boolean z, boolean z2) {
        return a.C0071a.b(this, context, str, str2, z, z2);
    }

    public int getItemCount() {
        return this.memberList.size();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final J getCurrentMode() {
        return this.currentMode;
    }

    public final List<PartyGroupMember> k() {
        return this.memberList;
    }

    public final l<PartyGroupMember, G> l() {
        return this.onCheckListener;
    }

    public final List<PartyGroupMember> m() {
        return this.selectDeleteMemberList;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0062a holder, int position) {
        C1346t.f(holder, "holder");
        PartyGroupMember partyGroupMember = this.memberList.get(position);
        ConstraintLayout container = holder.f().x;
        C1346t.e(container, "container");
        container.setOnClickListener(new b(container, this, partyGroupMember, holder));
        holder.f().A.setText(a.C0071a.c(this, this.context, partyGroupMember.en(), partyGroupMember.cn(), false, false, 24, null));
        CheckBox checkBox = holder.f().w;
        C1346t.c(checkBox);
        boolean z = true;
        checkBox.setVisibility(this.currentMode == J.DELETE ? 0 : 8);
        List<PartyGroupMember> list = this.selectDeleteMemberList;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                z = false;
                break;
            }
        } while (!C1346t.a(((PartyGroupMember) it.next()).hn(), partyGroupMember.hn()));
        checkBox.setChecked(z);
        TextView textKeyAssigned = holder.f().z;
        C1346t.e(textKeyAssigned, "textKeyAssigned");
        textKeyAssigned.setVisibility(partyGroupMember.Zm() ? 0 : 8);
        String strAn = partyGroupMember.fn() ? this.userAvatarUrl : partyGroupMember.an();
        ImageView imageAvatarIcon = holder.f().y;
        C1346t.e(imageAvatarIcon, "imageAvatarIcon");
        J.l(imageAvatarIcon, strAn, R.drawable.img_no_avatar_01, null, 4, null);
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0062a onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new C0062a(parent);
    }

    public final void p(J j) {
        C1346t.f(j, "<set-?>");
        this.currentMode = j;
    }

    public final void q(List<? extends PartyGroupMember> value) {
        C1346t.f(value, "value");
        this.memberList = C1321q.T0(value, new d(new c()));
    }
}
