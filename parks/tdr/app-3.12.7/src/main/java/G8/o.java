package G8;

import K8.AbstractC0970a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.J6;
import p311xa.K;
import p337za.G;

/* JADX INFO: compiled from: AvatarSelectAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001b\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019R.\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"LG8/o;", "Landroidx/recyclerview/widget/q;", "LG8/o$b;", "LG8/o$c;", "<init>", "()V", "", "selectedAvatarId", "", "q", "(J)Ljava/util/List;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "(Landroid/view/ViewGroup;I)LG8/o$c;", "holder", "position", "Lza/G;", "s", "(LG8/o$c;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarList", "v", "(Ljava/util/List;J)V", "Lkotlin/Function1;", "c", "LKa/l;", "r", "()LKa/l;", "w", "(LKa/l;)V", "onClickAvatarListener", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o extends q<AvatarListData, c> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Long, G> onClickAvatarListener;

    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"G8/o$a", "Landroidx/recyclerview/widget/h$f;", "LG8/o$b;", "oldItem", "newItem", "", "e", "(LG8/o$b;LG8/o$b;)Z", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<AvatarListData> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(AvatarListData oldItem, AvatarListData newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return C4448t.a(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(AvatarListData oldItem, AvatarListData newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }
    }

    /* JADX INFO: renamed from: G8.o$b, reason: from toString */
    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001b\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LG8/o$b;", "", "", "id", "", "name", "image", "", "isSelected", "<init>", "(JLjava/lang/String;Ljava/lang/String;Z)V", "a", "(JLjava/lang/String;Ljava/lang/String;Z)LG8/o$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "c", "()J", "b", "Ljava/lang/String;", "e", "d", "Z", "f", "()Z", "g", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AvatarListData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String name;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String image;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isSelected;

        public AvatarListData(long j10, String name, String image, boolean z10) {
            C4448t.f(name, "name");
            C4448t.f(image, "image");
            this.id = j10;
            this.name = name;
            this.image = image;
            this.isSelected = z10;
        }

        public static /* synthetic */ AvatarListData b(AvatarListData avatarListData, long j10, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = avatarListData.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = avatarListData.name;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = avatarListData.image;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                z10 = avatarListData.isSelected;
            }
            return avatarListData.a(j11, str3, str4, z10);
        }

        public final AvatarListData a(long id, String name, String image, boolean isSelected) {
            C4448t.f(name, "name");
            C4448t.f(image, "image");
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
            return this.id == avatarListData.id && C4448t.a(this.name, avatarListData.name) && C4448t.a(this.image, avatarListData.image) && this.isSelected == avatarListData.isSelected;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public final void g(boolean z10) {
            this.isSelected = z10;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
        }

        public String toString() {
            return "AvatarListData(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", isSelected=" + this.isSelected + ")";
        }
    }

    /* JADX INFO: compiled from: AvatarSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LG8/o$c;", "LK8/a;", "Lt7/J6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(LG8/o;Landroid/view/ViewGroup;)V", "LG8/o$b;", "avatarListData", "Lza/G;", "h", "(LG8/o$b;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c extends AbstractC0970a<J6> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f2365b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f2366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AvatarListData f2367b;

            public a(o oVar, AvatarListData avatarListData) {
                this.f2366a = oVar;
                this.f2367b = avatarListData;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar = this.f2366a;
                oVar.m(oVar.q(this.f2367b.getId()));
                this.f2366a.r().invoke(Long.valueOf(this.f2367b.getId()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o oVar, ViewGroup parent) {
            super(parent, R$layout.list_item_avatar);
            C4448t.f(parent, "parent");
            this.f2365b = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(AvatarListData avatarListData, c cVar, o oVar, J6 bind) {
            C4448t.f(bind, "$this$bind");
            ImageView avatarIconImage = bind.f52277w;
            C4448t.e(avatarIconImage, "avatarIconImage");
            K.l(avatarIconImage, avatarListData.getImage(), R$drawable.img_no_avatar_01, null, 4, null);
            ImageView avatarSelectImage = bind.f52279y;
            C4448t.e(avatarSelectImage, "avatarSelectImage");
            avatarSelectImage.setVisibility(!avatarListData.getIsSelected() ? 4 : 0);
            bind.f52278x.setText(avatarListData.getName());
            View itemView = cVar.itemView;
            C4448t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(oVar, avatarListData));
            return G.f62060a;
        }

        public final void h(final AvatarListData avatarListData) {
            C4448t.f(avatarListData, "avatarListData");
            final o oVar = this.f2365b;
            e(new Ka.l() { // from class: G8.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return o.c.i(avatarListData, this, oVar, (J6) obj);
                }
            });
        }
    }

    public o() {
        super(new a());
        this.onClickAvatarListener = new Ka.l() { // from class: G8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return o.t(((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AvatarListData> q(long selectedAvatarId) {
        List<AvatarListData> listJ = j();
        C4448t.e(listJ, "getCurrentList(...)");
        ArrayList<AvatarListData> arrayList = new ArrayList(C4423q.v(listJ, 10));
        Iterator<T> it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(AvatarListData.b((AvatarListData) it.next(), 0L, null, null, false, 15, null));
        }
        for (AvatarListData avatarListData : arrayList) {
            avatarListData.g(avatarListData.getId() == selectedAvatarId);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(long j10) {
        return G.f62060a;
    }

    public final Ka.l<Long, G> r() {
        return this.onClickAvatarListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c holder, int position) {
        C4448t.f(holder, "holder");
        AvatarListData avatarListDataK = k(position);
        C4448t.e(avatarListDataK, "getItem(...)");
        holder.h(avatarListDataK);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        return new c(this, parent);
    }

    public final void v(List<? extends Avatar> avatarList, long selectedAvatarId) {
        C4448t.f(avatarList, "avatarList");
        ArrayList arrayList = new ArrayList(C4423q.v(avatarList, 10));
        for (Avatar avatar : avatarList) {
            arrayList.add(new AvatarListData(avatar.getId(), avatar.getName(), avatar.Gn(), avatar.getId() == selectedAvatarId));
        }
        m(arrayList);
    }

    public final void w(Ka.l<? super Long, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickAvatarListener = lVar;
    }
}
