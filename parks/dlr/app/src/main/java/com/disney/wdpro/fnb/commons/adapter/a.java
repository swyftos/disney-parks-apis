package com.disney.wdpro.fnb.commons.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.fnb.commons.f;
import com.disney.wdpro.fnb.commons.g;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/fnb/commons/adapter/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/fnb/commons/adapter/a$b;", "Lcom/disney/wdpro/fnb/commons/adapter/a$a;", "<init>", "()V", StringUtils.EMPTY, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/fnb/commons/adapter/a$b;", "holder", "item", StringUtils.EMPTY, "onBindViewHolder", "(Lcom/disney/wdpro/fnb/commons/adapter/a$b;Lcom/disney/wdpro/fnb/commons/adapter/a$a;)V", "b", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a implements c<b, AbstractC0007a> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.adapter.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/adapter/a$a;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", StringUtils.EMPTY, "height", "color", "<init>", "(II)V", "I", "getHeight", "()I", "getColor", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0007a extends com.disney.wdpro.fnb.commons.adapter.b {
        public static final int $stable = 8;
        private final int color;
        private final int height;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public AbstractC0007a() {
            int i = 0;
            this(i, i, 3, null);
        }

        public final int getColor() {
            return this.color;
        }

        public final int getHeight() {
            return this.height;
        }

        @JvmOverloads
        public AbstractC0007a(int i) {
            this(i, 0, 2, null);
        }

        @JvmOverloads
        public AbstractC0007a(int i, int i2) {
            super(false, 1, null);
            this.height = i;
            this.color = i2;
        }

        public /* synthetic */ AbstractC0007a(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/fnb/commons/adapter/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/fnb/commons/adapter/a;Landroid/view/View;)V", "Lcom/disney/wdpro/fnb/commons/adapter/a$a;", "item", StringUtils.EMPTY, "layoutProvided", StringUtils.EMPTY, "c", "(Lcom/disney/wdpro/fnb/commons/adapter/a$a;Z)V", "divider", "Landroid/view/View;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {

        @Nullable
        private final View divider;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a aVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = aVar;
            this.divider = view.findViewById(f.fnb_commons_blank_divider);
        }

        public final void c(@NotNull AbstractC0007a item, boolean layoutProvided) {
            View view;
            View view2;
            Intrinsics.checkNotNullParameter(item, "item");
            if (layoutProvided) {
                return;
            }
            if (item.getHeight() > 0 && (view2 = this.divider) != null) {
                ViewExtKt.m(view2, ((RecyclerView.g0) this).itemView.getResources().getDimension(item.getHeight()));
            }
            if (item.getColor() <= 0 || (view = this.divider) == null) {
                return;
            }
            view.setBackgroundColor(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), item.getColor()));
        }
    }

    public abstract int getLayoutId();

    public void onBindViewHolder(@NotNull b holder, @NotNull AbstractC0007a item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item, getLayoutId() != -1);
    }

    @NotNull
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, ViewExtKt.h(parent, getLayoutId() != -1 ? getLayoutId() : g.fnb_dine_commons_separator, false, 2, null));
    }
}
