package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\n\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001'B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001cR\u0014\u0010&\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001c¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/content/Context;", "context", "", "viewType", "", "sectionText", "sectionIndex", "<init>", "(Landroid/content/Context;ILjava/lang/String;I)V", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryViewModel;", "item", "", "addHistoryDetail", "(Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryViewModel;)V", "", "getItems", "()Ljava/util/List;", "getViewType", "()I", "size", "", "contains", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "I", "Ljava/lang/String;", "getSectionText", "()Ljava/lang/String;", "Landroid/content/Context;", "", "items", "Ljava/util/List;", "isEmpty", "()Z", "getDateHeaderContentDescription", "dateHeaderContentDescription", "getAccessibilitySectionText", "accessibilitySectionText", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DinePlansHistorySection implements g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Context context;

    @NotNull
    private final List<DineHistoryViewModel> items;
    private final int sectionIndex;

    @NotNull
    private final String sectionText;
    private final int viewType;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection$Companion;", "", "<init>", "()V", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "sections", "Lcom/disney/wdpro/commons/adapter/g;", "item", "findSectionContaining", "(Ljava/util/List;Lcom/disney/wdpro/commons/adapter/g;)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "", "viewType", "findSectionByViewType", "(Ljava/util/List;I)Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDinePlansHistorySection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansHistorySection.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n295#2,2:96\n295#2,2:98\n*S KotlinDebug\n*F\n+ 1 DinePlansHistorySection.kt\ncom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DinePlansHistorySection$Companion\n*L\n80#1:96,2\n91#1:98,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final DinePlansHistorySection findSectionByViewType(@Nullable List<? extends DinePlansHistorySection> sections, int viewType) {
            Object obj = null;
            if (sections == null) {
                return null;
            }
            for (Object obj2 : sections) {
                if (((DinePlansHistorySection) obj2).getViewType() == viewType) {
                    obj = obj2;
                    break;
                }
            }
            return (DinePlansHistorySection) obj;
        }

        @JvmStatic
        @Nullable
        public final DinePlansHistorySection findSectionContaining(@Nullable List<? extends DinePlansHistorySection> sections, @Nullable g item) {
            Object obj = null;
            if (sections == null) {
                return null;
            }
            for (Object obj2 : sections) {
                if (((DinePlansHistorySection) obj2).contains(item)) {
                    obj = obj2;
                    break;
                }
            }
            return (DinePlansHistorySection) obj;
        }

        private Companion() {
        }
    }

    public DinePlansHistorySection(@NotNull Context context, int i, @NotNull String str, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sectionText");
        this.viewType = i;
        this.sectionText = str;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
        this.context = context;
        this.sectionIndex = i2;
    }

    @JvmStatic
    @Nullable
    public static final DinePlansHistorySection findSectionByViewType(@Nullable List<? extends DinePlansHistorySection> list, int i) {
        return INSTANCE.findSectionByViewType(list, i);
    }

    @JvmStatic
    @Nullable
    public static final DinePlansHistorySection findSectionContaining(@Nullable List<? extends DinePlansHistorySection> list, @Nullable g gVar) {
        return INSTANCE.findSectionContaining(list, gVar);
    }

    public void addHistoryDetail(@NotNull DineHistoryViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.items.add(item);
    }

    public boolean contains(@Nullable g item) {
        return CollectionsKt.contains(this.items, item);
    }

    @NotNull
    public String getAccessibilitySectionText() {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.date_header_accessibility, this.items.size()), new Object[]{getSectionText(), Integer.valueOf(this.items.size())});
    }

    @NotNull
    public String getDateHeaderContentDescription() {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.transaction_header_accessibility), new Object[]{Integer.valueOf(this.sectionIndex)});
    }

    @NotNull
    public List<DineHistoryViewModel> getItems() {
        List<DineHistoryViewModel> listUnmodifiableList = Collections.unmodifiableList(this.items);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    @NotNull
    public String getSectionText() {
        return this.sectionText;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isEmpty() {
        return ListUtils.isEmpty(this.items);
    }

    public int size() {
        return this.items.size();
    }
}
