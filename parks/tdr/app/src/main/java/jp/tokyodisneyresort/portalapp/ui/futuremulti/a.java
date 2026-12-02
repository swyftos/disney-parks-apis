package jp.tokyodisneyresort.portalapp.ui.futuremulti;

import Ka.l;
import L8.AbstractC0360a;
import Tb.c;
import U7.J;
import U7.q1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.a;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.n7;
import x7.p7;

/* JADX INFO: compiled from: FutureMultiAssignableMemberListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005 (/0\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR6\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010.\u001a\u0004\u0018\u00010'2\b\u0010\u001f\u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "value", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "items", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;", "c", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;", "k", "()Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;", "m", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;)V", "selectedMember", "d", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends Object> items;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private FutureMultiAssignableMemberData selectedMember;

    /* JADX INFO: compiled from: FutureMultiAssignableMemberListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$d;", "LL8/a;", "Lx7/p7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$b;", "data", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d extends AbstractC0360a<p7> {
        final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, ViewGroup parent) {
            super(parent, R.layout.list_item_future_multi_assignable_member_header);
            C1346t.f(parent, "parent");
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(FutureMultiAssignHeaderData futureMultiAssignHeaderData, p7 bind) {
            C1346t.f(bind, "$this$bind");
            bind.y.setText(futureMultiAssignHeaderData.getTitle());
            TextView informationText = bind.x;
            C1346t.e(informationText, "informationText");
            String information = futureMultiAssignHeaderData.getInformation();
            informationText.setVisibility(information == null || information.length() == 0 ? 8 : 0);
            bind.x.setText(futureMultiAssignHeaderData.getInformation());
            return G.a;
        }

        public final void h(final FutureMultiAssignHeaderData data) {
            C1346t.f(data, "data");
            e(new l() { // from class: j9.k
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return a.d.i(data, (p7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: FutureMultiAssignableMemberListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$e;", "LL8/a;", "Lx7/n7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;", "data", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;)V", "selectedData", "j", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class e extends AbstractC0360a<n7> {
        final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar, ViewGroup parent) {
            super(parent, R.layout.list_item_future_multi_assignable_member);
            C1346t.f(parent, "parent");
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(FutureMultiAssignableMemberData futureMultiAssignableMemberData, n7 bind) {
            C1346t.f(bind, "$this$bind");
            bind.x.setChecked(futureMultiAssignableMemberData.getIsChecked());
            ImageView avatarIconImage = bind.w;
            C1346t.e(avatarIconImage, "avatarIconImage");
            J.l(avatarIconImage, futureMultiAssignableMemberData.getAvatarUrl(), R.drawable.img_no_avatar_01, null, 4, null);
            bind.y.setText(futureMultiAssignableMemberData.getName());
            return G.a;
        }

        public final void h(final FutureMultiAssignableMemberData data) {
            C1346t.f(data, "data");
            e(new l() { // from class: j9.l
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return a.e.i(data, (n7) obj);
                }
            });
        }

        public final void j(FutureMultiAssignableMemberData data, FutureMultiAssignableMemberData selectedData) {
            C1346t.f(data, "data");
            f().x.setChecked(C1346t.a(data.getUserUuid(), selectedData != null ? selectedData.getUserUuid() : null) && data.getIsOperator() == selectedData.getIsOperator());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ a b;
        final /* synthetic */ e c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.futuremulti.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0116a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public C0116a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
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

        public f(View view, a aVar, e eVar) {
            this.a = view;
            this.b = aVar;
            this.c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0116a(this.a, this)));
            a aVar = this.b;
            Object obj = aVar.j().get(this.c.getAdapterPosition());
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignableMemberListAdapter.FutureMultiAssignableMemberData");
            aVar.m((FutureMultiAssignableMemberData) obj);
        }
    }

    public a(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.items = C1321q.k();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        Object obj = this.items.get(position);
        if (obj instanceof FutureMultiAssignHeaderData) {
            return 0;
        }
        if (obj instanceof FutureMultiAssignableMemberData) {
            return 1;
        }
        throw new AssertionError();
    }

    public final List<Object> j() {
        return this.items;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final FutureMultiAssignableMemberData getSelectedMember() {
        return this.selectedMember;
    }

    public final void l(List<? extends Object> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.items, value)) {
            return;
        }
        this.items = value;
        notifyDataSetChanged();
    }

    public final void m(FutureMultiAssignableMemberData futureMultiAssignableMemberData) {
        if (C1346t.a(this.selectedMember, futureMultiAssignableMemberData)) {
            return;
        }
        this.selectedMember = futureMultiAssignableMemberData;
        notifyItemRangeChanged(0, getItemCount(), "payload_change_selected_member");
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        Object obj = this.items.get(position);
        if (holder instanceof d) {
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignableMemberListAdapter.FutureMultiAssignHeaderData");
            ((d) holder).h((FutureMultiAssignHeaderData) obj);
        } else {
            if (!(holder instanceof e)) {
                throw new IllegalArgumentException();
            }
            C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignableMemberListAdapter.FutureMultiAssignableMemberData");
            ((e) holder).h((FutureMultiAssignableMemberData) obj);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 0) {
            return new d(this, parent);
        }
        if (viewType != 1) {
            throw new IllegalArgumentException();
        }
        e eVar = new e(this, parent);
        View itemView = ((RecyclerView.F) eVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new f(itemView, this, eVar));
        return eVar;
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.futuremulti.a$b, reason: from toString */
    /* JADX INFO: compiled from: FutureMultiAssignableMemberListAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$b;", "", "", "title", "information", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setTitle", "(Ljava/lang/String;)V", "setInformation", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FutureMultiAssignHeaderData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private String information;

        public FutureMultiAssignHeaderData(String title, String str) {
            C1346t.f(title, "title");
            this.title = title;
            this.information = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getInformation() {
            return this.information;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FutureMultiAssignHeaderData)) {
                return false;
            }
            FutureMultiAssignHeaderData futureMultiAssignHeaderData = (FutureMultiAssignHeaderData) other;
            return C1346t.a(this.title, futureMultiAssignHeaderData.title) && C1346t.a(this.information, futureMultiAssignHeaderData.information);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.information;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "FutureMultiAssignHeaderData(title=" + this.title + ", information=" + this.information + ")";
        }

        public /* synthetic */ FutureMultiAssignHeaderData(String str, String str2, int i, C1338k c1338k) {
            this(str, (i & 2) != 0 ? null : str2);
        }
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        C1346t.f(holder, "holder");
        C1346t.f(payloads, "payloads");
        if (C1321q.X(payloads)) {
            Iterator<T> it = payloads.iterator();
            while (it.hasNext()) {
                if (C1346t.a(it.next(), "payload_change_selected_member") && (holder instanceof e)) {
                    Object obj = this.items.get(position);
                    C1346t.d(obj, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignableMemberListAdapter.FutureMultiAssignableMemberData");
                    ((e) holder).j((FutureMultiAssignableMemberData) obj, this.selectedMember);
                }
            }
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.futuremulti.a$c, reason: from toString */
    /* JADX INFO: compiled from: FutureMultiAssignableMemberListAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a$c;", "", "", "userUuid", "avatarUrl", "name", "", "isChecked", "isOperator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "setUserUuid", "(Ljava/lang/String;)V", "b", "setAvatarUrl", "setName", "d", "Z", "()Z", "setChecked", "(Z)V", "e", "setOperator", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FutureMultiAssignableMemberData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private String userUuid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private String avatarUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private boolean isChecked;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private boolean isOperator;

        public FutureMultiAssignableMemberData(String userUuid, String str, String name, boolean z, boolean z2) {
            C1346t.f(userUuid, "userUuid");
            C1346t.f(name, "name");
            this.userUuid = userUuid;
            this.avatarUrl = str;
            this.name = name;
            this.isChecked = z;
            this.isOperator = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUserUuid() {
            return this.userUuid;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsOperator() {
            return this.isOperator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FutureMultiAssignableMemberData)) {
                return false;
            }
            FutureMultiAssignableMemberData futureMultiAssignableMemberData = (FutureMultiAssignableMemberData) other;
            return C1346t.a(this.userUuid, futureMultiAssignableMemberData.userUuid) && C1346t.a(this.avatarUrl, futureMultiAssignableMemberData.avatarUrl) && C1346t.a(this.name, futureMultiAssignableMemberData.name) && this.isChecked == futureMultiAssignableMemberData.isChecked && this.isOperator == futureMultiAssignableMemberData.isOperator;
        }

        public int hashCode() {
            int iHashCode = this.userUuid.hashCode() * 31;
            String str = this.avatarUrl;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isChecked)) * 31) + Boolean.hashCode(this.isOperator);
        }

        public String toString() {
            return "FutureMultiAssignableMemberData(userUuid=" + this.userUuid + ", avatarUrl=" + this.avatarUrl + ", name=" + this.name + ", isChecked=" + this.isChecked + ", isOperator=" + this.isOperator + ")";
        }

        public /* synthetic */ FutureMultiAssignableMemberData(String str, String str2, String str3, boolean z, boolean z2, int i, C1338k c1338k) {
            this(str, str2, str3, z, (i & 16) != 0 ? false : z2);
        }
    }
}
