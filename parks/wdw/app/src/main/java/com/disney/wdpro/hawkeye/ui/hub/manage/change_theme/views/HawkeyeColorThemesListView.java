package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.i;
import tu.l;
import tu.n;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0004%&\u0014'B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$a;", "themeSelectionObserver", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "displayConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "h", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a;", "colorAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$a;", "categoryModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", "Landroid/widget/TextView;", "colorThemeHeadingTextView", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "colorThemesGridRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "a", "c", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeColorThemesListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeColorThemesListView.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n295#2,2:120\n*S KotlinDebug\n*F\n+ 1 HawkeyeColorThemesListView.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView\n*L\n99#1:120,2\n*E\n"})
public final class HawkeyeColorThemesListView extends ConstraintLayout implements com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a.c {
    public static final int $stable = 8;
    private HawkeyeThemesListDataModel categoryModel;
    private com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a colorAdapter;

    @Nullable
    private TextView colorThemeHeadingTextView;

    @Nullable
    private RecyclerView colorThemesGridRecyclerView;

    @Nullable
    private a themeSelectionObserver;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$a;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "newData", "", "H", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;)V", "v", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void H(@NotNull HawkeyeThemeSelectedData newData);

        void v(@NotNull HawkeyeThemeSelectedData newData);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "selectedTheme", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", "categoryModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/f;", "selectionUpdatesHandler", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", "getCategoryModel", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/f;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeThemeSelectedData {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeThemesListDataModel categoryModel;

        @NotNull
        private final HawkeyeThemeView.HawkeyeThemeUiModel selectedTheme;

        @Nullable
        private final f selectionUpdatesHandler;

        public HawkeyeThemeSelectedData(@NotNull HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel, @NotNull HawkeyeThemesListDataModel hawkeyeThemesListDataModel, @Nullable f fVar) {
            Intrinsics.checkNotNullParameter(hawkeyeThemeUiModel, "selectedTheme");
            Intrinsics.checkNotNullParameter(hawkeyeThemesListDataModel, "categoryModel");
            this.selectedTheme = hawkeyeThemeUiModel;
            this.categoryModel = hawkeyeThemesListDataModel;
            this.selectionUpdatesHandler = fVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeThemeView.HawkeyeThemeUiModel getSelectedTheme() {
            return this.selectedTheme;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final f getSelectionUpdatesHandler() {
            return this.selectionUpdatesHandler;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeThemeSelectedData)) {
                return false;
            }
            HawkeyeThemeSelectedData hawkeyeThemeSelectedData = (HawkeyeThemeSelectedData) other;
            return Intrinsics.areEqual(this.selectedTheme, hawkeyeThemeSelectedData.selectedTheme) && Intrinsics.areEqual(this.categoryModel, hawkeyeThemeSelectedData.categoryModel) && Intrinsics.areEqual(this.selectionUpdatesHandler, hawkeyeThemeSelectedData.selectionUpdatesHandler);
        }

        public int hashCode() {
            int iHashCode = ((this.selectedTheme.hashCode() * 31) + this.categoryModel.hashCode()) * 31;
            f fVar = this.selectionUpdatesHandler;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "HawkeyeThemeSelectedData(selectedTheme=" + this.selectedTheme + ", categoryModel=" + this.categoryModel + ", selectionUpdatesHandler=" + this.selectionUpdatesHandler + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView$c, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$c;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heading", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "colors", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeThemesListDataModel {
        public static final int $stable = 8;

        @NotNull
        private final List<HawkeyeThemeView.HawkeyeThemeUiModel> colors;

        @NotNull
        private final TextWithAccessibility heading;

        public HawkeyeThemesListDataModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<HawkeyeThemeView.HawkeyeThemeUiModel> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
            Intrinsics.checkNotNullParameter(list, "colors");
            this.heading = textWithAccessibility;
            this.colors = list;
        }

        @NotNull
        public final List<HawkeyeThemeView.HawkeyeThemeUiModel> a() {
            return this.colors;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeThemesListDataModel)) {
                return false;
            }
            HawkeyeThemesListDataModel hawkeyeThemesListDataModel = (HawkeyeThemesListDataModel) other;
            return Intrinsics.areEqual(this.heading, hawkeyeThemesListDataModel.heading) && Intrinsics.areEqual(this.colors, hawkeyeThemesListDataModel.colors);
        }

        public int hashCode() {
            return (this.heading.hashCode() * 31) + this.colors.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeThemesListDataModel(heading=" + this.heading + ", colors=" + this.colors + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView$d, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "", "", "columnSpan", "itemWidth", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ThemesGridViewDisplayConfiguration {
        public static final int $stable = 0;
        private final int columnSpan;
        private final int itemWidth;

        public ThemesGridViewDisplayConfiguration(int i, int i2) {
            this.columnSpan = i;
            this.itemWidth = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColumnSpan() {
            return this.columnSpan;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getItemWidth() {
            return this.itemWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThemesGridViewDisplayConfiguration)) {
                return false;
            }
            ThemesGridViewDisplayConfiguration themesGridViewDisplayConfiguration = (ThemesGridViewDisplayConfiguration) other;
            return this.columnSpan == themesGridViewDisplayConfiguration.columnSpan && this.itemWidth == themesGridViewDisplayConfiguration.itemWidth;
        }

        public int hashCode() {
            return (Integer.hashCode(this.columnSpan) * 31) + Integer.hashCode(this.itemWidth);
        }

        @NotNull
        public String toString() {
            return "ThemesGridViewDisplayConfiguration(columnSpan=" + this.columnSpan + ", itemWidth=" + this.itemWidth + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HawkeyeColorThemesListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NotNull HawkeyeThemesListDataModel model, @Nullable a themeSelectionObserver, @NotNull ThemesGridViewDisplayConfiguration displayConfiguration, @NotNull o crashHelper) {
        Object next;
        TextWithAccessibility name;
        String accessibilityText;
        TextWithAccessibility name2;
        String accessibilityText2;
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(displayConfiguration, "displayConfiguration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.themeSelectionObserver = themeSelectionObserver;
        this.categoryModel = model;
        String accessibilityText3 = model.getHeading().getAccessibilityText();
        HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel = (HawkeyeThemeView.HawkeyeThemeUiModel) CollectionsKt.firstOrNull(model.a());
        String strReplace$default = StringsKt.replace$default(accessibilityText3, "{firstColor}", (hawkeyeThemeUiModel == null || (name2 = hawkeyeThemeUiModel.getName()) == null || (accessibilityText2 = name2.getAccessibilityText()) == null) ? "" : accessibilityText2, false, 4, (Object) null);
        HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel2 = (HawkeyeThemeView.HawkeyeThemeUiModel) CollectionsKt.lastOrNull(model.a());
        String strReplace$default2 = StringsKt.replace$default(strReplace$default, "{lastColor}", (hawkeyeThemeUiModel2 == null || (name = hawkeyeThemeUiModel2.getName()) == null || (accessibilityText = name.getAccessibilityText()) == null) ? "" : accessibilityText, false, 4, (Object) null);
        TextView textView = this.colorThemeHeadingTextView;
        if (textView != null) {
            textView.setText(model.getHeading().getText());
        }
        TextView textView2 = this.colorThemeHeadingTextView;
        if (textView2 != null) {
            textView2.setContentDescription(strReplace$default2);
        }
        TextView textView3 = this.colorThemeHeadingTextView;
        if (textView3 != null) {
            MAAccessibleViewTypeKt.updateAccessibilityConfiguration(MAAccessibleViewType.Header.INSTANCE, textView3);
        }
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar = new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a(this, displayConfiguration.getItemWidth(), crashHelper);
        this.colorAdapter = aVar;
        aVar.h0(model.a());
        RecyclerView recyclerView = this.colorThemesGridRecyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar2 = null;
        if (recyclerView != null) {
            com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar3 = this.colorAdapter;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorAdapter");
                aVar3 = null;
            }
            recyclerView.setAdapter(aVar3);
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), displayConfiguration.getColumnSpan()));
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(i.hawkeye_theme_grid_item_spacing);
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new d(new Rect(0, 0, dimensionPixelSize, dimensionPixelSize)));
        }
        Iterator<T> it = model.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((HawkeyeThemeView.HawkeyeThemeUiModel) next).getSelected());
        HawkeyeThemeView.HawkeyeThemeUiModel hawkeyeThemeUiModel3 = (HawkeyeThemeView.HawkeyeThemeUiModel) next;
        if (hawkeyeThemeUiModel3 == null || themeSelectionObserver == null) {
            return;
        }
        HawkeyeThemesListDataModel hawkeyeThemesListDataModel = this.categoryModel;
        if (hawkeyeThemesListDataModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryModel");
            hawkeyeThemesListDataModel = null;
        }
        com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar4 = this.colorAdapter;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorAdapter");
        } else {
            aVar2 = aVar4;
        }
        themeSelectionObserver.H(new HawkeyeThemeSelectedData(hawkeyeThemeUiModel3, hawkeyeThemesListDataModel, aVar2));
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a.c
    public void h(@NotNull HawkeyeThemeView.HawkeyeThemeUiModel model) {
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        a aVar = this.themeSelectionObserver;
        if (aVar != null) {
            HawkeyeThemesListDataModel hawkeyeThemesListDataModel = this.categoryModel;
            com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar2 = null;
            if (hawkeyeThemesListDataModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryModel");
                hawkeyeThemesListDataModel = null;
            }
            com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.a aVar3 = this.colorAdapter;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("colorAdapter");
            } else {
                aVar2 = aVar3;
            }
            aVar.v(new HawkeyeThemeSelectedData(model, hawkeyeThemesListDataModel, aVar2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HawkeyeColorThemesListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(n.hawkeye_color_theme_list_view_layout, (ViewGroup) this);
        this.colorThemeHeadingTextView = (TextView) findViewById(l.colorThemeHeadingTextView);
        this.colorThemesGridRecyclerView = findViewById(l.colorThemesGridRecyclerView);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public /* synthetic */ HawkeyeColorThemesListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
