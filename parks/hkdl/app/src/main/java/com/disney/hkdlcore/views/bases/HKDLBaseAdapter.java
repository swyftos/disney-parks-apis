package com.disney.hkdlcore.views.bases;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0010\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002BÌ\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012,\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\b\u000f\u00128\b\u0002\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\b\u0012A\u0010\u0017\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u00020\u0013*\u00020\u00032\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\u00132\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b\u0005\u0010*R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R=\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100RG\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b1\u00100RR\u0010\u0017\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Model", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", C4Constants.LogDomain.DEFAULT, "isWidthMatchParent", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "Lkotlin/Function2;", "Landroid/view/LayoutInflater;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", "viewType", "Ls9/a;", "Lkotlin/ExtensionFunctionType;", "binding", "position", "total", C4Constants.LogDomain.DEFAULT, "beforeBindViewHolder", "Lkotlin/Function3;", "model", "bind", "<init>", "(ZLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;I)V", "getItemCount", "()I", "onClickRoot", "(Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;Ljava/lang/Object;)V", C4Constants.LogDomain.DEFAULT, "list", "submit", "(Ljava/util/List;)V", "Z", "()Z", "Ljava/util/List;", "getData", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "getBinding", "()Lkotlin/jvm/functions/Function2;", "getBeforeBindViewHolder", "Lkotlin/jvm/functions/Function3;", "getBind", "()Lkotlin/jvm/functions/Function3;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class HKDLBaseAdapter<Model> extends RecyclerView.h<HKDLViewHolder> {
    public static final int $stable = 8;
    private final Function2<Integer, Integer, Unit> beforeBindViewHolder;
    private final Function3<HKDLViewHolder, Model, Integer, Unit> bind;
    private final Function2<LayoutInflater, Integer, s9.a> binding;
    private final List<Model> data;
    private final boolean isWidthMatchParent;

    /* JADX WARN: Multi-variable type inference failed */
    public HKDLBaseAdapter(boolean z, List<Model> list, Function2<? super LayoutInflater, ? super Integer, ? extends s9.a> function2, Function2<? super Integer, ? super Integer, Unit> function3, Function3<? super HKDLViewHolder, ? super Model, ? super Integer, Unit> function4) {
        Intrinsics.checkNotNullParameter(list, MethodChannelParams.DATA);
        Intrinsics.checkNotNullParameter(function2, "binding");
        Intrinsics.checkNotNullParameter(function3, "beforeBindViewHolder");
        Intrinsics.checkNotNullParameter(function4, "bind");
        this.isWidthMatchParent = z;
        this.data = list;
        this.binding = function2;
        this.beforeBindViewHolder = function3;
        this.bind = function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    public final Function2<Integer, Integer, Unit> getBeforeBindViewHolder() {
        return this.beforeBindViewHolder;
    }

    public final Function3<HKDLViewHolder, Model, Integer, Unit> getBind() {
        return this.bind;
    }

    public final Function2<LayoutInflater, Integer, s9.a> getBinding() {
        return this.binding;
    }

    public final List<Model> getData() {
        return this.data;
    }

    public int getItemCount() {
        return this.data.size();
    }

    /* JADX INFO: renamed from: isWidthMatchParent, reason: from getter */
    public final boolean getIsWidthMatchParent() {
        return this.isWidthMatchParent;
    }

    public void onClickRoot(HKDLViewHolder hKDLViewHolder, Model model) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
    }

    public final void submit(List<? extends Model> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Model> list2 = this.data;
        list2.clear();
        list2.addAll(list);
        notifyDataSetChanged();
    }

    @Override // 
    public void onBindViewHolder(final HKDLViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.beforeBindViewHolder.invoke(Integer.valueOf(position), Integer.valueOf(this.data.size()));
        final Model model = this.data.get(position);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.bases.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onClickRoot(holder, model);
            }
        });
        this.bind.invoke(holder, model, Integer.valueOf(position));
    }

    @Override // 
    public HKDLViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function2<LayoutInflater, Integer, s9.a> function2 = this.binding;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        s9.a aVar = (s9.a) function2.invoke(layoutInflaterFrom, Integer.valueOf(viewType));
        aVar.getRoot().setLayoutParams(new RecyclerView.r(this.isWidthMatchParent ? -1 : -2, -2));
        return new HKDLViewHolder(aVar);
    }

    public /* synthetic */ HKDLBaseAdapter(boolean z, List list, Function2 function2, Function2 function3, Function3 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? new ArrayList() : list, function2, (i & 8) != 0 ? new Function2() { // from class: com.disney.hkdlcore.views.bases.i
            public final Object invoke(Object obj, Object obj2) {
                return HKDLBaseAdapter._init_$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        } : function3, function4);
    }
}
