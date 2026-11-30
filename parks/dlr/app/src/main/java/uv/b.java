package uv;

import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import gu.l;
import gu.n;
import gu.p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Luv/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Luv/b$c;", "Luv/b$b;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Luv/b$c;", "holder", "item", "", "b", "(Luv/b$c;Luv/b$b;)V", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.commons.adapter.c<c, AbstractC0150b> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = l.hawkeye_bullet_item_delegate_adapter_view_type;

    /* JADX INFO: renamed from: uv.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Luv/b$a;", "", "<init>", "()V", "", "VIEW_TYPE", "I", "a", "()I", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return b.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: uv.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Luv/b$b;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "()V", "", "getViewType", "()I", "Lkotlin/Function0;", "", "a", "()Lkotlin/jvm/functions/Function0;", "onClickAction", "b", "Luv/b$b$a;", "Luv/b$b$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0150b implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: uv.b$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Luv/b$b$a;", "Luv/b$b;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "Lkotlin/Function0;", "", "onClickAction", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "b", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ConfigurableText extends AbstractC0150b {
            public static final int $stable = 8;

            @Nullable
            private final Function0<Unit> onClickAction;

            @NotNull
            private final MATextStyleConfig textConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConfigurableText(@NotNull MATextStyleConfig mATextStyleConfig, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(mATextStyleConfig, "textConfig");
                this.textConfig = mATextStyleConfig;
                this.onClickAction = function0;
            }

            @Override // uv.b.AbstractC0150b
            @Nullable
            public Function0<Unit> a() {
                return this.onClickAction;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MATextStyleConfig getTextConfig() {
                return this.textConfig;
            }

            public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return Intrinsics.areEqual(this, other);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConfigurableText)) {
                    return false;
                }
                ConfigurableText configurableText = (ConfigurableText) other;
                return Intrinsics.areEqual(this.textConfig, configurableText.textConfig) && Intrinsics.areEqual(this.onClickAction, configurableText.onClickAction);
            }

            public int hashCode() {
                int iHashCode = this.textConfig.hashCode() * 31;
                Function0<Unit> function0 = this.onClickAction;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return (other instanceof ConfigurableText) && Intrinsics.areEqual(this.textConfig.getTextWithAccessibility().getText(), ((ConfigurableText) other).textConfig.getTextWithAccessibility().getText());
            }

            @NotNull
            public String toString() {
                return "ConfigurableText(textConfig=" + this.textConfig + ", onClickAction=" + this.onClickAction + ")";
            }
        }

        public /* synthetic */ AbstractC0150b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public abstract Function0<Unit> a();

        public int getViewType() {
            return b.INSTANCE.a();
        }

        private AbstractC0150b() {
        }

        /* JADX INFO: renamed from: uv.b$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Luv/b$b$b;", "Luv/b$b;", "Landroid/text/SpannableString;", "text", "", "accessibilityText", "", "style", "Lkotlin/Function0;", "", "onClickAction", "<init>", "(Landroid/text/SpannableString;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/text/SpannableString;", "d", "()Landroid/text/SpannableString;", "Ljava/lang/String;", "b", "I", "c", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SpannableText extends AbstractC0150b {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;

            @Nullable
            private final Function0<Unit> onClickAction;
            private final int style;

            @NotNull
            private final SpannableString text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SpannableText(@NotNull SpannableString spannableString, @NotNull String str, int i, @Nullable Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(spannableString, "text");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.text = spannableString;
                this.accessibilityText = str;
                this.style = i;
                this.onClickAction = function0;
            }

            @Override // uv.b.AbstractC0150b
            @Nullable
            public Function0<Unit> a() {
                return this.onClickAction;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getStyle() {
                return this.style;
            }

            public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return Intrinsics.areEqual(this, other);
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final SpannableString getText() {
                return this.text;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SpannableText)) {
                    return false;
                }
                SpannableText spannableText = (SpannableText) other;
                return Intrinsics.areEqual(this.text, spannableText.text) && Intrinsics.areEqual(this.accessibilityText, spannableText.accessibilityText) && this.style == spannableText.style && Intrinsics.areEqual(this.onClickAction, spannableText.onClickAction);
            }

            public int hashCode() {
                int iHashCode = ((((this.text.hashCode() * 31) + this.accessibilityText.hashCode()) * 31) + Integer.hashCode(this.style)) * 31;
                Function0<Unit> function0 = this.onClickAction;
                return iHashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return (other instanceof SpannableText) && Intrinsics.areEqual(this.text, ((SpannableText) other).text);
            }

            @NotNull
            public String toString() {
                SpannableString spannableString = this.text;
                return "SpannableText(text=" + ((Object) spannableString) + ", accessibilityText=" + this.accessibilityText + ", style=" + this.style + ", onClickAction=" + this.onClickAction + ")";
            }

            public /* synthetic */ SpannableText(SpannableString spannableString, String str, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(spannableString, str, i, (i2 & 8) != 0 ? null : function0);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Luv/b$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Luv/b$b;", "model", "", "d", "(Luv/b$b;)V", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends RecyclerView.g0 implements MAViewAccessibilityExtensions {
        public static final int $stable = 8;

        @NotNull
        private final TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.textView = (TextView) view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void d(@NotNull AbstractC0150b model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            if (model instanceof AbstractC0150b.ConfigurableText) {
                MATextStyleConfigKt.applyTextConfig(this.textView, ((AbstractC0150b.ConfigurableText) model).getTextConfig());
                TextView textView = this.textView;
                String string = ((RecyclerView.g0) this).itemView.getResources().getString(p.ma_hawkeye_link_accessibility_role);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                setRoleDescription(textView, string);
            } else {
                if (!(model instanceof AbstractC0150b.SpannableText)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC0150b.SpannableText spannableText = (AbstractC0150b.SpannableText) model;
                i.n(this.textView, spannableText.getStyle());
                this.textView.setText(spannableText.getText());
                this.textView.setContentDescription(spannableText.getAccessibilityText());
            }
            final Function0<Unit> function0A = model.a();
            if (function0A != null) {
                ViewExtensionsKt.setOnDebouncedClickListener$default(this.textView, 0, new Function0() { // from class: uv.c
                    public final Object invoke() {
                        return b.c.e(function0A);
                    }
                }, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull c holder, @NotNull AbstractC0150b item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.d(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new c(com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt.inflate$default(parent, n.hawkeye_item_troubleshooting_step, false, 2, (Object) null));
    }
}
