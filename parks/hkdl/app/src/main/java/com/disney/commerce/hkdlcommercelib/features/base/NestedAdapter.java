package com.disney.commerce.hkdlcommercelib.features.base;

import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.m0;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceWrapHeightRecyclerViewBinding;
import com.disney.dpep_database.DpepDatabasePlugin;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0083\u0001\u0012\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0004¢\u0006\u0002\b\u0007\u0012#\u0010\f\u001a\u001f\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\n0\u0004¢\u0006\u0002\b\u0007\u0012\u001b\b\u0002\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R.\u0010\t\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R4\u0010\f\u001a\u001f\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\n0\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R*\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/base/NestedAdapter;", "Outer", "Inner", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lkotlin/Function1;", "Landroidx/recyclerview/widget/RecyclerView;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "modify", "nestedAdapterBuilder", "Landroidx/lifecycle/m0;", C4Constants.LogDomain.DEFAULT, "livedata", "Landroid/view/View;", DpepDatabasePlugin.HEADER_PROPERTY, "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "getModify", "()Lkotlin/jvm/functions/Function1;", "getNestedAdapterBuilder", "getLivedata", "getHeader", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNestedAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/base/NestedAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
public final class NestedAdapter<Outer, Inner> extends HKDLBaseAdapter<Outer> {
    public static final int $stable = HKDLBaseAdapter.$stable;
    private final Function1<Outer, View> header;
    private final Function1<Outer, m0<List<Inner>>> livedata;
    private final Function1<RecyclerView, Unit> modify;
    private final Function1<Outer, HKDLBaseAdapter<Inner>> nestedAdapterBuilder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NestedAdapter(final Function1<? super RecyclerView, Unit> function1, final Function1<? super Outer, ? extends HKDLBaseAdapter<Inner>> function2, Function1<? super Outer, ? extends m0<List<Inner>>> function3, final Function1<? super Outer, ? extends View> function4) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.base.f
            public final Object invoke(Object obj, Object obj2) {
                return NestedAdapter._init_$lambda$1((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.base.g
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return NestedAdapter._init_$lambda$2(function2, function1, function4, (HKDLViewHolder) obj, obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        Intrinsics.checkNotNullParameter(function1, "modify");
        Intrinsics.checkNotNullParameter(function2, "nestedAdapterBuilder");
        Intrinsics.checkNotNullParameter(function3, "livedata");
        Intrinsics.checkNotNullParameter(function4, DpepDatabasePlugin.HEADER_PROPERTY);
        this.modify = function1;
        this.nestedAdapterBuilder = function2;
        this.livedata = function3;
        this.header = function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$1(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceWrapHeightRecyclerViewBinding commerceWrapHeightRecyclerViewBindingInflate = CommerceWrapHeightRecyclerViewBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceWrapHeightRecyclerViewBindingInflate, "inflate(...)");
        return commerceWrapHeightRecyclerViewBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(Function1 function1, Function1 function2, Function1 function3, HKDLViewHolder hKDLViewHolder, Object obj, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceWrapHeightRecyclerViewBinding");
        CommerceWrapHeightRecyclerViewBinding commerceWrapHeightRecyclerViewBinding = (CommerceWrapHeightRecyclerViewBinding) binding;
        commerceWrapHeightRecyclerViewBinding.rvWrapHeight.setAdapter((HKDLBaseAdapter) function1.invoke(obj));
        RecyclerView recyclerView = commerceWrapHeightRecyclerViewBinding.rvWrapHeight;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvWrapHeight");
        function2.invoke(recyclerView);
        commerceWrapHeightRecyclerViewBinding.loHeader.removeAllViews();
        View view = (View) function3.invoke(obj);
        if (view != null) {
            commerceWrapHeightRecyclerViewBinding.loHeader.addView(view);
        }
        return Unit.INSTANCE;
    }

    public final Function1<Outer, View> getHeader() {
        return this.header;
    }

    public final Function1<Outer, m0<List<Inner>>> getLivedata() {
        return this.livedata;
    }

    public final Function1<RecyclerView, Unit> getModify() {
        return this.modify;
    }

    public final Function1<Outer, HKDLBaseAdapter<Inner>> getNestedAdapterBuilder() {
        return this.nestedAdapterBuilder;
    }

    public /* synthetic */ NestedAdapter(Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.base.e
            public final Object invoke(Object obj) {
                return NestedAdapter._init_$lambda$0((RecyclerView) obj);
            }
        } : function1, function2, function3, (i & 8) != 0 ? new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.base.NestedAdapter.2
            public final Void invoke(Outer outer) {
                return null;
            }
        } : function4);
    }
}
