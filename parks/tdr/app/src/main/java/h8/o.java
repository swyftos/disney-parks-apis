package H8;

import L8.AbstractC0360a;
import U7.J;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.L6;

/* JADX INFO: compiled from: AvatarSelectAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001b\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019R.\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"LH8/o;", "Landroidx/recyclerview/widget/q;", "LH8/o$b;", "LH8/o$c;", "<init>", "()V", "", "selectedAvatarId", "", "q", "(J)Ljava/util/List;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "(Landroid/view/ViewGroup;I)LH8/o$c;", "holder", "position", "Lza/G;", "s", "(LH8/o$c;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarList", "v", "(Ljava/util/List;J)V", "Lkotlin/Function1;", "c", "LKa/l;", "r", "()LKa/l;", "w", "(LKa/l;)V", "onClickAvatarListener", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class o extends q<AvatarListData, c> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.l<? super Long, G> onClickAvatarListener;

    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"H8/o$a", "Landroidx/recyclerview/widget/h$f;", "LH8/o$b;", "oldItem", "newItem", "", "e", "(LH8/o$b;LH8/o$b;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<AvatarListData> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(AvatarListData oldItem, AvatarListData newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return C1346t.a(oldItem, newItem);
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(AvatarListData oldItem, AvatarListData newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }
    }

    /* JADX INFO: renamed from: H8.o$b, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001b\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LH8/o$b;", "", "", "id", "", "name", "image", "", "isSelected", "<init>", "(JLjava/lang/String;Ljava/lang/String;Z)V", "a", "(JLjava/lang/String;Ljava/lang/String;Z)LH8/o$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "b", "Ljava/lang/String;", "e", "d", "Z", "f", "()Z", "g", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AvatarListData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String image;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private boolean isSelected;

        public AvatarListData(long j, String name, String image, boolean z) {
            C1346t.f(name, "name");
            C1346t.f(image, "image");
            this.id = j;
            this.name = name;
            this.image = image;
            this.isSelected = z;
        }

        public static /* synthetic */ AvatarListData b(AvatarListData avatarListData, long j, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = avatarListData.id;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = avatarListData.name;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = avatarListData.image;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                z = avatarListData.isSelected;
            }
            return avatarListData.a(j2, str3, str4, z);
        }

        public final AvatarListData a(long id, String name, String image, boolean isSelected) {
            C1346t.f(name, "name");
            C1346t.f(image, "image");
            return new AvatarListData(id, name, image, isSelected);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvatarListData)) {
                return false;
            }
            AvatarListData avatarListData = (AvatarListData) other;
            return this.id == avatarListData.id && C1346t.a(this.name, avatarListData.name) && C1346t.a(this.image, avatarListData.image) && this.isSelected == avatarListData.isSelected;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public final void g(boolean z) {
            this.isSelected = z;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
        }

        public String toString() {
            return "AvatarListData(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", isSelected=" + this.isSelected + ")";
        }
    }

    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LH8/o$c;", "LL8/a;", "Lx7/L6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(LH8/o;Landroid/view/ViewGroup;)V", "LH8/o$b;", "avatarListData", "Lza/G;", "h", "(LH8/o$b;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class c extends AbstractC0360a<L6> {
        final /* synthetic */ o b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ o a;
            final /* synthetic */ AvatarListData b;

            public a(o oVar, AvatarListData avatarListData) {
                this.a = oVar;
                this.b = avatarListData;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar = this.a;
                oVar.m(oVar.q(this.b.getId()));
                this.a.r().invoke(Long.valueOf(this.b.getId()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o oVar, ViewGroup parent) {
            super(parent, R.layout.list_item_avatar);
            C1346t.f(parent, "parent");
            this.b = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(AvatarListData avatarListData, c cVar, o oVar, L6 bind) {
            C1346t.f(bind, "$this$bind");
            ImageView avatarIconImage = bind.w;
            C1346t.e(avatarIconImage, "avatarIconImage");
            J.l(avatarIconImage, avatarListData.getImage(), R.drawable.img_no_avatar_01, null, 4, null);
            ImageView avatarSelectImage = bind.y;
            C1346t.e(avatarSelectImage, "avatarSelectImage");
            avatarSelectImage.setVisibility(!avatarListData.getIsSelected() ? 4 : 0);
            bind.x.setText(avatarListData.getName());
            View itemView = ((RecyclerView.F) cVar).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(oVar, avatarListData));
            return G.a;
        }

        public final void h(final AvatarListData avatarListData) {
            C1346t.f(avatarListData, "avatarListData");
            final o oVar = this.b;
            e(new Ka.l() { // from class: H8.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return o.c.i(avatarListData, this, oVar, (L6) obj);
                }
            });
        }
    }

    public o() {
        super(new a());
        this.onClickAvatarListener = new Ka.l() { // from class: H8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return o.t(((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AvatarListData> q(long selectedAvatarId) {
        List listJ = j();
        C1346t.e(listJ, "getCurrentList(...)");
        ArrayList<AvatarListData> arrayList = new ArrayList(C1321q.v(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(AvatarListData.b((AvatarListData) it.next(), 0L, null, null, false, 15, null));
        }
        for (AvatarListData avatarListData : arrayList) {
            avatarListData.g(avatarListData.getId() == selectedAvatarId);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(long j) {
        return G.a;
    }

    public final Ka.l<Long, G> r() {
        return this.onClickAvatarListener;
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C1346t.f(holder, "holder");
        Object objK = k(position);
        C1346t.e(objK, "getItem(...)");
        holder.h((AvatarListData) objK);
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        return new c(this, parent);
    }

    public final void v(List<? extends Avatar> avatarList, long selectedAvatarId) {
        C1346t.f(avatarList, "avatarList");
        ArrayList arrayList = new ArrayList(C1321q.v(avatarList, 10));
        for (Avatar avatar : avatarList) {
            arrayList.add(new AvatarListData(avatar.getId(), avatar.getName(), avatar.an(), avatar.getId() == selectedAvatarId));
        }
        m(arrayList);
    }

    public final void w(Ka.l<? super Long, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickAvatarListener = lVar;
    }
}
