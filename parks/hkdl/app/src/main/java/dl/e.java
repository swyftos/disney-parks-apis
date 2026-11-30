package dl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.extensions.GridMarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lgl/b;", C4Constants.LogDomain.DEFAULT, "Ldl/a;", "buttons", C4Constants.LogDomain.DEFAULT, "spanCount", C4Constants.LogDomain.DEFAULT, "isVertical", C4Constants.LogDomain.DEFAULT, "d", "(Lgl/b;Ljava/util/List;IZ)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class e {

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"dl/e$a", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Ldl/a;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends HKDLBaseAdapter<ButtonConfig> {
        a(Function2<? super LayoutInflater, ? super Integer, ? extends s9.a> function2, Function3<? super HKDLViewHolder, ? super ButtonConfig, ? super Integer, Unit> function3) {
            super(false, null, function2, null, function3, 11, null);
        }
    }

    public static final void d(gl.b bVar, List<ButtonConfig> list, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "buttons");
        LinearLayout root = bVar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewKt.visibleGone(root, !list.isEmpty());
        a aVar = new a(new Function2() { // from class: dl.b
            public final Object invoke(Object obj, Object obj2) {
                return e.f((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, new Function3() { // from class: dl.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.g((HKDLViewHolder) obj, (ButtonConfig) obj2, ((Integer) obj3).intValue());
            }
        });
        RecyclerView recyclerView = bVar.b;
        aVar.submit(list);
        recyclerView.setAdapter(aVar);
        if (i > list.size()) {
            i = 1;
        }
        LinearLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(i, 1);
        if (z) {
            staggeredGridLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        }
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        Intrinsics.checkNotNull(recyclerView);
        ViewKt.replaceItemDecorations(recyclerView, new GridMarginDecoration(recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal)));
    }

    public static /* synthetic */ void e(gl.b bVar, List list, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        d(bVar, list, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a f(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        gl.c cVarC = gl.c.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        return cVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(HKDLViewHolder hKDLViewHolder, final ButtonConfig buttonConfig, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(buttonConfig, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.hkdlfulfillment.databinding.CommerceButtonBinding");
        gl.c cVar = (gl.c) binding;
        HyperionButton hyperionButton = cVar.b;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "button");
        kl.g.s(hyperionButton, buttonConfig.getType() == HyperionButton.b.PRIMARY ? bl.a.DPA_BUTTON_PRIMARY : bl.a.DPA_BUTTON_SECONDARY, null, 2, null);
        cVar.b.setButtonType(buttonConfig.getType());
        HyperionButton hyperionButton2 = cVar.b;
        Context context = hyperionButton2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hyperionButton2.setText(ViewKt.localize(context, buttonConfig.getTitle()));
        cVar.b.setOnClickListener(new View.OnClickListener() { // from class: dl.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.h(buttonConfig, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ButtonConfig buttonConfig, View view) {
        Function1<View, Unit> function1A = buttonConfig.a();
        Intrinsics.checkNotNull(view);
        function1A.invoke(view);
    }
}
