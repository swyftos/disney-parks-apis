package U8;

import Ka.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: PrefecturesNameAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R.\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"LU8/e;", "Landroidx/recyclerview/widget/RecyclerView$h;", "LU8/e$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "p1", "o", "(Landroid/view/ViewGroup;I)LU8/e$a;", "holder", "position", "Lza/G;", "m", "(LU8/e$a;I)V", "getItemCount", "()I", "", "prefecturesName", "l", "(Ljava/lang/String;)Ljava/lang/Integer;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "", "LU8/e$b;", "c", "Ljava/util/List;", "prefectureDataList", "Lkotlin/Function1;", "d", "LKa/l;", "k", "()LKa/l;", "p", "(LKa/l;)V", "onClickListenerCallback", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<PrefectureItem> prefectureDataList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private l<? super String, G> onClickListenerCallback;

    /* JADX INFO: compiled from: PrefecturesNameAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"LU8/e$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/RadioButton;", "a", "Lza/k;", "e", "()Landroid/widget/RadioButton;", "prefecturesName", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final k prefecturesName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            C1346t.f(view, "view");
            this.prefecturesName = C1287j.f(this, R.id.prefectures_name);
        }

        public final RadioButton e() {
            return (RadioButton) this.prefecturesName.getValue();
        }
    }

    /* JADX INFO: renamed from: U8.e$b, reason: from toString */
    /* JADX INFO: compiled from: PrefecturesNameAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0010\u0010\t¨\u0006\u0017"}, d2 = {"LU8/e$b;", "", "", "isCheck", "", "name", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "c", "(Z)V", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PrefectureItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private boolean isCheck;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String name;

        public PrefectureItem(boolean z, String name) {
            C1346t.f(name, "name");
            this.isCheck = z;
            this.name = name;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsCheck() {
            return this.isCheck;
        }

        public final void c(boolean z) {
            this.isCheck = z;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrefectureItem)) {
                return false;
            }
            PrefectureItem prefectureItem = (PrefectureItem) other;
            return this.isCheck == prefectureItem.isCheck && C1346t.a(this.name, prefectureItem.name);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isCheck) * 31) + this.name.hashCode();
        }

        public String toString() {
            return "PrefectureItem(isCheck=" + this.isCheck + ", name=" + this.name + ")";
        }

        public /* synthetic */ PrefectureItem(boolean z, String str, int i, C1338k c1338k) {
            this((i & 1) != 0 ? false : z, str);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ a b;

        public c(a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.k().invoke(this.b.e().getText().toString());
        }
    }

    public e(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C1346t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.onClickListenerCallback = new l() { // from class: U8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.n((String) obj);
            }
        };
        String[] stringArray = context.getResources().getStringArray(R.array.list_prefecture);
        C1346t.e(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        boolean z = false;
        for (String str : stringArray) {
            C1346t.c(str);
            arrayList.add(new PrefectureItem(z, str, 1, null));
        }
        this.prefectureDataList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public int getItemCount() {
        return this.prefectureDataList.size();
    }

    public final l<String, G> k() {
        return this.onClickListenerCallback;
    }

    public final Integer l(String prefecturesName) {
        if (prefecturesName != null) {
            if ((prefecturesName.length() > 0 ? prefecturesName : null) != null) {
                int i = 0;
                for (Object obj : this.prefectureDataList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        C1321q.u();
                    }
                    PrefectureItem prefectureItem = (PrefectureItem) obj;
                    if (C1346t.a(prefectureItem.getName(), prefecturesName)) {
                        prefectureItem.c(true);
                        return Integer.valueOf(i);
                    }
                    i = i2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C1346t.f(holder, "holder");
        PrefectureItem prefectureItem = this.prefectureDataList.get(position);
        holder.e().setChecked(prefectureItem.getIsCheck());
        holder.e().setText(prefectureItem.getName());
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int p1) {
        C1346t.f(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(R.layout.list_item_prefectures_name, parent, false);
        C1346t.e(viewInflate, "inflate(...)");
        a aVar = new a(viewInflate);
        aVar.e().setOnClickListener(new c(aVar));
        return aVar;
    }

    public final void p(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListenerCallback = lVar;
    }
}
