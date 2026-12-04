package jp.tokyodisneyresort.portalapp.ui.main.my;

import L8.AbstractC0360a;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.d7;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareMemberAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/p;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/p$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "o", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/p$b;", "holder", "position", "Lza/G;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/p$b;I)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/q;", "value", "b", "Ljp/tokyodisneyresort/portalapp/ui/main/my/q;", "getExperienceShareMemberData", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/q;", "p", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/q;)V", "experienceShareMemberData", "Lkotlin/Function0;", "c", "LKa/a;", "getItemClickListener", "()LKa/a;", "q", "(LKa/a;)V", "itemClickListener", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1213p extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ExperienceShareMemberData experienceShareMemberData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.a<p079za.G> itemClickListener;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.p$b */
    /* JADX INFO: compiled from: ExperienceShareMemberAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/p$b;", "LL8/a;", "Lx7/d7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends AbstractC0360a<d7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup parent) {
            super(parent, R.layout.list_item_experience_share_member);
            C1346t.f(parent, "parent");
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.p$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Boolean.valueOf(((PartyGroupMember) t2).fn()), Boolean.valueOf(((PartyGroupMember) t).fn()));
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.p$d */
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

    public C1213p(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.experienceShareMemberData = new ExperienceShareMemberData(null, null, 3, null);
        this.itemClickListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.n
            @Override // Ka.a
            public final Object invoke() {
                return C1213p.l();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(C1213p c1213p, View view) {
        c1213p.itemClickListener.invoke();
    }

    public int getItemCount() {
        return Math.min(this.experienceShareMemberData.a().size(), 6) + 1;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, int position) {
        C1346t.f(holder, "holder");
        ((RecyclerView.F) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1213p.n(this.a, view);
            }
        });
        holder.f().x.setText("");
        holder.f().x.setBackground(null);
        if (position >= getItemCount() - 1) {
            holder.f().w.setImageResource(R.drawable.button_plus);
            return;
        }
        PartyGroupMember partyGroupMember = this.experienceShareMemberData.a().get(position);
        int size = this.experienceShareMemberData.a().size();
        String userAvatarUrl = partyGroupMember.fn() ? this.experienceShareMemberData.getUserAvatarUrl() : partyGroupMember.an();
        ImageView imageAvatar = holder.f().w;
        C1346t.e(imageAvatar, "imageAvatar");
        U7.J.l(imageAvatar, userAvatarUrl, R.drawable.img_no_avatar_01, null, 4, null);
        if (position < 5 || size <= 6) {
            return;
        }
        holder.f().x.setBackgroundResource(R.drawable.background_surplus_count);
        int i = size - 5;
        String string = i > 9 ? this.context.getString(R.string.label_member_surplus_over_limit_count, 9) : this.context.getString(R.string.label_member_surplus_under_limit_count, Integer.valueOf(i));
        C1346t.c(string);
        holder.f().x.setText(string);
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new b(parent);
    }

    public final void p(ExperienceShareMemberData value) {
        C1346t.f(value, "value");
        this.experienceShareMemberData = new ExperienceShareMemberData(value.getUserAvatarUrl(), C1321q.T0(value.a(), new d(new c())));
    }

    public final void q(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.itemClickListener = aVar;
    }
}
