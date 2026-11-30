package com.disney.hkdlcore.views.bases;

import android.view.LayoutInflater;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.views.bases.MultiItemEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B¥\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00128\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b\u0012#\u0010\u0015\u001a\u001f\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00120\u0010¢\u0006\u0002\b\u0014\u0012#\u0010\u0018\u001a\u001f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\u0002\b\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR4\u0010\u0015\u001a\u001f\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00120\u0010¢\u0006\u0002\b\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/hkdlcore/views/bases/HKDLMultiBaseAdapter;", "Lcom/disney/hkdlcore/views/bases/MultiItemEntity;", "Model", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", C4Constants.LogDomain.DEFAULT, "isWidthMatchParent", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "Lkotlin/Function2;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", "position", "total", C4Constants.LogDomain.DEFAULT, "beforeBindViewHolder", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", C4Constants.LogDomain.DEFAULT, "Ls9/a;", "Lkotlin/ExtensionFunctionType;", "bindings", "Lkotlin/Function3;", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "bind", "<init>", "(ZLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "getItemViewType", "(I)I", "Lkotlin/jvm/functions/Function1;", "getBindings", "()Lkotlin/jvm/functions/Function1;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLMultiBaseAdapter<Model extends MultiItemEntity> extends HKDLBaseAdapter<Model> {
    public static final int $stable = 8;
    private final Function1<LayoutInflater, Map<Integer, s9.a>> bindings;

    public /* synthetic */ HKDLMultiBaseAdapter(boolean z, List list, Function2 function2, Function1 function1, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? new Function2() { // from class: com.disney.hkdlcore.views.bases.p
            public final Object invoke(Object obj, Object obj2) {
                return HKDLMultiBaseAdapter._init_$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        } : function2, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$1(Function1 function1, LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        Object obj = ((Map) function1.invoke(layoutInflater)).get(Integer.valueOf(i));
        Intrinsics.checkNotNull(obj);
        return (s9.a) obj;
    }

    public final Function1<LayoutInflater, Map<Integer, s9.a>> getBindings() {
        return this.bindings;
    }

    public int getItemViewType(int position) {
        return getData().get(position).getItemType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HKDLMultiBaseAdapter(boolean z, List<Model> list, Function2<? super Integer, ? super Integer, Unit> function2, final Function1<? super LayoutInflater, ? extends Map<Integer, ? extends s9.a>> function1, Function3<? super HKDLViewHolder, ? super Model, ? super Integer, Unit> function3) {
        super(z, list, new Function2() { // from class: com.disney.hkdlcore.views.bases.o
            public final Object invoke(Object obj, Object obj2) {
                return HKDLMultiBaseAdapter._init_$lambda$1(function1, (LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, function2, function3);
        Intrinsics.checkNotNullParameter(list, MethodChannelParams.DATA);
        Intrinsics.checkNotNullParameter(function2, "beforeBindViewHolder");
        Intrinsics.checkNotNullParameter(function1, "bindings");
        Intrinsics.checkNotNullParameter(function3, "bind");
        this.bindings = function1;
    }
}
