package m50;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Map;
import k60.e;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J=\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lm50/b;", "Lm60/a;", "Lk60/e;", "Lm50/b$a;", "Lm50/b$b;", "Lx40/e;", "recommenderThemer", "<init>", "(Lx40/e;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lm50/b$a;", "holder", "item", "", "d", "(Lm50/b$a;Lm50/b$b;)V", "type", "c", "", "text", "Lx40/d;", "contentDescriptionMerlinStringType", "", "", "replacements", "f", "(Lm50/b$a;Ljava/lang/String;Lx40/d;Ljava/util/Map;)V", "b", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends m60.a implements e<a, C0036b> {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lm50/b$a;", "Lm60/c;", "Lb50/b;", "binding", "<init>", "(Lb50/b;)V", "Lb50/b;", "f", "()Lb50/b;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends m60.c {
        private final b50.b binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(b50.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "binding");
            LinearLayout root = bVar.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = bVar;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final b50.b getBinding() {
            return this.binding;
        }
    }

    public b(x40.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "recommenderThemer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(b bVar, a aVar, String str, x40.d dVar, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitleText");
        }
        if ((i & 4) != 0) {
            dVar = x40.d.CommonAccessibilityHeading;
        }
        if ((i & 8) != 0) {
            map = MapsKt.mapOf(TuplesKt.to("text", str));
        }
        bVar.f(aVar, str, dVar, map);
    }

    @Override // k60.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(a holder, C0036b type) {
        if (holder == null || type == null) {
            return;
        }
        onBindViewHolder(holder, type);
        holder.getBinding().bottomShadow.setVisibility(0);
        holder.getBinding().subtitleText.setVisibility(8);
        holder.setAnimate(false);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, C0036b item) {
        a aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        b50.b binding = holder.getBinding();
        binding.titleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
        if (item.getHeaderStringType() != null) {
            throw null;
        }
        binding.subtitleText.setVisibility(8);
        Resources resources = binding.subtitleText.getResources();
        Integer subHeaderStringId = item.getSubHeaderStringId();
        if (subHeaderStringId != null) {
            binding.subtitleText.setText(resources.getString(subHeaderStringId.intValue()));
            binding.subtitleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
        }
        if (item.getSubHeaderStringType() != null) {
            throw null;
        }
        String headerString = item.getHeaderString();
        if (headerString != null) {
            aVar = holder;
            g(this, aVar, headerString, null, null, 12, null);
        } else {
            aVar = holder;
        }
        String subHeaderString = item.getSubHeaderString();
        if (subHeaderString != null) {
            binding.subtitleText.setText(subHeaderString);
            binding.subtitleText.setVisibility(item.getHideHeaderText() ? 8 : 0);
        }
        if (binding.subtitleText.getVisibility() == 0) {
            TextView textView = binding.subtitleText;
            textView.setContentDescription(textView.getText());
        }
        binding.bottomShadow.setVisibility(8);
        aVar.setAnimate(true);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        b50.b bVarC = b50.b.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(bVarC, "inflate(...)");
        return new a(bVarC);
    }

    public final void f(a holder, String text, x40.d contentDescriptionMerlinStringType, Map<String, ? extends Object> replacements) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescriptionMerlinStringType, "contentDescriptionMerlinStringType");
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        holder.getBinding().titleText.setText(text);
        TextView textView = holder.getBinding().titleText;
        throw null;
    }

    /* JADX INFO: renamed from: m50.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010*\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014¨\u0006-"}, d2 = {"Lm50/b$b;", "Lm60/b;", "", "viewType", "Lx40/d;", "headerStringType", "subHeaderStringId", "subHeaderStringType", "", "headerString", "subHeaderString", "<init>", "(ILx40/d;Ljava/lang/Integer;Lx40/d;Ljava/lang/String;Ljava/lang/String;)V", "getViewType", "()I", "I", "Lx40/d;", "b", "()Lx40/d;", "setHeaderStringType$recommender_lib_release", "(Lx40/d;)V", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setSubHeaderStringId$recommender_lib_release", "(Ljava/lang/Integer;)V", "f", "setSubHeaderStringType$recommender_lib_release", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setHeaderString$recommender_lib_release", "(Ljava/lang/String;)V", "d", "setSubHeaderString$recommender_lib_release", "", "hideHeaderText", "Z", "c", "()Z", "setHideHeaderText", "(Z)V", "accessibilityStringType", "getAccessibilityStringType", "g", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0036b extends m60.b {
        private x40.d accessibilityStringType;
        private String headerString;
        private x40.d headerStringType;
        private boolean hideHeaderText;
        private String subHeaderString;
        private Integer subHeaderStringId;
        private x40.d subHeaderStringType;
        private final int viewType;

        public C0036b(int i, x40.d dVar, Integer num, x40.d dVar2, String str, String str2) {
            this.viewType = i;
            this.headerStringType = dVar;
            this.subHeaderStringId = num;
            this.subHeaderStringType = dVar2;
            this.headerString = str;
            this.subHeaderString = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getHeaderString() {
            return this.headerString;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x40.d getHeaderStringType() {
            return this.headerStringType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getHideHeaderText() {
            return this.hideHeaderText;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSubHeaderString() {
            return this.subHeaderString;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getSubHeaderStringId() {
            return this.subHeaderStringId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final x40.d getSubHeaderStringType() {
            return this.subHeaderStringType;
        }

        public final void g(x40.d dVar) {
            this.accessibilityStringType = dVar;
        }

        public int getViewType() {
            return this.viewType;
        }

        public /* synthetic */ C0036b(int i, x40.d dVar, Integer num, x40.d dVar2, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : dVar, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : dVar2, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : str2);
        }
    }
}
