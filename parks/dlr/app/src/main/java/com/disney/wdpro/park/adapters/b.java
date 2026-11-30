package com.disney.wdpro.park.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.q;
import t30.DebugRemoteConfig;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/adapters/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/park/adapters/b$a;", "", "Lt30/b;", "configurations", "Lkotlin/Function1;", "", "", "onItemClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "J", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/adapters/b$a;", "holder", "position", "I", "(Lcom/disney/wdpro/park/adapters/b$a;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends RecyclerView.h<a> {
    public static final int $stable = 8;

    @NotNull
    private final List<DebugRemoteConfig> configurations;

    @NotNull
    private final Function1<Integer, Unit> onItemClick;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/adapters/b$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Ls30/q;", "binding", "<init>", "(Ls30/q;)V", "Lt30/b;", "configuration", "", "position", "Lkotlin/Function1;", "", "onItemClick", "d", "(Lt30/b;ILkotlin/jvm/functions/Function1;)V", "Ls30/q;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final q binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull q qVar) {
            super(qVar.getRoot());
            Intrinsics.checkNotNullParameter(qVar, "binding");
            this.binding = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, int i, View view) {
            function1.invoke(Integer.valueOf(i));
        }

        public final void d(@NotNull DebugRemoteConfig configuration, final int position, @NotNull final Function1<? super Integer, Unit> onItemClick) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            this.binding.keyTextView.setText(configuration.getKey());
            this.binding.valueTextView.setText(configuration.getValue());
            this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.adapters.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a.e(onItemClick, position, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<DebugRemoteConfig> list, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "configurations");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        this.configurations = list;
        this.onItemClick = function1;
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.d(this.configurations.get(position), position, this.onItemClick);
    }

    @NotNull
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        q qVarC = q.c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(qVarC, "inflate(...)");
        return new a(qVarC);
    }

    public int getItemCount() {
        return this.configurations.size();
    }
}
