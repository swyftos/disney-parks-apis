package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gu.l;
import gu.n;
import gu.p;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "model", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "containerWidth", "", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;Lcom/disney/wdpro/analytics/o;I)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/widget/TextView;", "colorThemeNameTextView", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "colorVariantsRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "themeWidgetsContainerCl", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyeThemeView extends ConstraintLayout {
    public static final int $stable = 8;

    @Nullable
    private TextView colorThemeNameTextView;

    @Nullable
    private RecyclerView colorVariantsRecyclerView;

    @Nullable
    private ConstraintLayout themeWidgetsContainerCl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HawkeyeThemeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String c(HawkeyeThemeUiModel model) {
        String str = model.getName().getAccessibilityText() + StringUtils.COMMA_SPACE_DELIMITER + model.getCurrent() + StringUtils.OF_WITH_SPACE + model.getTotal();
        if (!model.getSelected()) {
            return str;
        }
        return str + ", selected";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(@NotNull HawkeyeThemeUiModel model, @NotNull o crashHelper, int containerWidth) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        TextView textView = this.colorThemeNameTextView;
        if (textView != null) {
            textView.setText(model.getName().getText());
        }
        c cVar = new c(model.b(), containerWidth / model.b().size(), crashHelper);
        RecyclerView recyclerView = this.colorVariantsRecyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(cVar);
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        ConstraintLayout constraintLayout = this.themeWidgetsContainerCl;
        if (constraintLayout != null) {
            constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(containerWidth, -2));
        }
        ConstraintLayout constraintLayout2 = this.themeWidgetsContainerCl;
        if (constraintLayout2 != null) {
            constraintLayout2.setContentDescription(c(model));
        }
        ConstraintLayout constraintLayout3 = this.themeWidgetsContainerCl;
        if (constraintLayout3 != null) {
            String string = getContext().getString(p.accessibility_radiobutton);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ViewAccessibilityExtensionsKt.setRoleDescription(constraintLayout3, string);
        }
        cVar.notifyDataSetChanged();
    }

    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HawkeyeThemeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(n.hawkeye_color_theme, (ViewGroup) this);
        this.colorThemeNameTextView = (TextView) findViewById(l.colorThemeNameTextView);
        this.colorVariantsRecyclerView = findViewById(l.colorVariantsRecyclerView);
        this.themeWidgetsContainerCl = findViewById(l.themeWidgetsContainerCl);
        setClickable(true);
        setFocusable(true);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeThemeView$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010+R\"\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010(\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "", "", "id", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", f0.NAME_PROPERTY, "", "colors", "", "animationByteArray", "", "selected", "", "current", "total", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;[BZII)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "d", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "b", "()Ljava/util/List;", "[B", "a", "()[B", "Z", "f", "()Z", "i", "(Z)V", "I", "c", "h", "(I)V", "g", "j", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeThemeUiModel {
        public static final int $stable = 8;

        @NotNull
        private final byte[] animationByteArray;

        @NotNull
        private final List<String> colors;
        private int current;

        @NotNull
        private final String id;

        @NotNull
        private final TextWithAccessibility name;
        private boolean selected;
        private int total;

        public HawkeyeThemeUiModel(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<String> list, @NotNull byte[] bArr, boolean z, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(textWithAccessibility, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(list, "colors");
            Intrinsics.checkNotNullParameter(bArr, "animationByteArray");
            this.id = str;
            this.name = textWithAccessibility;
            this.colors = list;
            this.animationByteArray = bArr;
            this.selected = z;
            this.current = i;
            this.total = i2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final byte[] getAnimationByteArray() {
            return this.animationByteArray;
        }

        @NotNull
        public final List<String> b() {
            return this.colors;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getCurrent() {
            return this.current;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(HawkeyeThemeUiModel.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeThemeView.HawkeyeThemeUiModel");
            HawkeyeThemeUiModel hawkeyeThemeUiModel = (HawkeyeThemeUiModel) other;
            return Intrinsics.areEqual(this.name, hawkeyeThemeUiModel.name) && Intrinsics.areEqual(this.colors, hawkeyeThemeUiModel.colors) && Arrays.equals(this.animationByteArray, hawkeyeThemeUiModel.animationByteArray) && this.selected == hawkeyeThemeUiModel.selected && this.current == hawkeyeThemeUiModel.current && this.total == hawkeyeThemeUiModel.total;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final void h(int i) {
            this.current = i;
        }

        public int hashCode() {
            return (((((((((this.name.hashCode() * 31) + this.colors.hashCode()) * 31) + Arrays.hashCode(this.animationByteArray)) * 31) + Boolean.hashCode(this.selected)) * 31) + Integer.hashCode(this.current)) * 31) + Integer.hashCode(this.total);
        }

        public final void i(boolean z) {
            this.selected = z;
        }

        public final void j(int i) {
            this.total = i;
        }

        @NotNull
        public String toString() {
            return "HawkeyeThemeUiModel(id=" + this.id + ", name=" + this.name + ", colors=" + this.colors + ", animationByteArray=" + Arrays.toString(this.animationByteArray) + ", selected=" + this.selected + ", current=" + this.current + ", total=" + this.total + ")";
        }

        public /* synthetic */ HawkeyeThemeUiModel(String str, TextWithAccessibility textWithAccessibility, List list, byte[] bArr, boolean z, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, textWithAccessibility, list, bArr, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2);
        }
    }

    public /* synthetic */ HawkeyeThemeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
