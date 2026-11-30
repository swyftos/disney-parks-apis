package e10;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.HyperionCheckbox;
import com.disney.wdpro.support.views.c0;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import f10.UiDto;
import g10.Group;
import g10.Item;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v80.i;
import v80.m;
import w00.i6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB=\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0013¢\u0006\u0004\b3\u00104J/\u00105\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u00106J/\u0010;\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J7\u0010B\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\u00020\u00162\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010IR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010JR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010KR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010LR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010MR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010N¨\u0006P"}, d2 = {"Le10/c;", "Lcf0/a;", "Le10/e;", "Le10/f;", "", "Lg10/c;", "itemGroups", "Lf10/o;", "uiData", "", "defaultCheckedState", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableManager", "Le10/g;", "clickListener", "Ljs/x;", "glueTextRepository", "<init>", "(Ljava/util/List;Lf10/o;ZLcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;Le10/g;Ljs/x;)V", "", "groupPosition", "isExpanded", "", "X", "(IZ)V", "initialPosition", "finalPosition", "Lg10/d;", "O", "(II)Ljava/util/List;", "a", "()I", "b", "(I)I", "", "u", "(I)J", "childPosition", "p", "(II)J", "Landroid/view/ViewGroup;", "parent", "viewType", "U", "(Landroid/view/ViewGroup;I)Le10/e;", "T", "(Landroid/view/ViewGroup;I)Le10/f;", "holder", "Q", "(Le10/e;II)V", "flatGroupPosition", "Y", "(I)V", "P", "(Le10/f;III)V", "item", "action", "Lf10/f;", "ctaStyle", "V", "(Le10/f;Lg10/d;Le10/g;Lf10/f;)V", "p0", "p1", "p2", "p3", "p4", "S", "(Le10/e;IIIZ)Z", "", "", "groups", "N", "(Ljava/util/Set;)V", "Ljava/util/List;", "Lf10/o;", "Z", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Le10/g;", "Ljs/x;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistExpandableAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ChecklistExpandableAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1869#2:384\n1869#2,2:385\n1870#2:387\n1878#2,3:389\n1#3:388\n*S KotlinDebug\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ChecklistExpandableAdapter\n*L\n74#1:384\n79#1:385,2\n74#1:387\n293#1:389,3\n*E\n"})
public final class c extends cf0.a<e, f> {
    private final g clickListener;
    private final boolean defaultCheckedState;
    private final RecyclerViewExpandableItemManager expandableManager;
    private final x glueTextRepository;
    private final List<Group> itemGroups;
    private final UiDto uiData;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"e10/c$b", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ Item $currentItem;

        b(Item item) {
            this.$currentItem = item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            c.this.clickListener.a(this.$currentItem);
        }
    }

    /* JADX INFO: renamed from: e10.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"e10/c$c", "Lcom/disney/wdpro/support/views/c0;", "", "checked", "", "a", "(Z)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0034c implements c0 {
        final /* synthetic */ Item $currentItem;

        C0034c(Item item) {
            this.$currentItem = item;
        }

        public void a(boolean checked) {
            c.this.clickListener.d(this.$currentItem, checked);
        }
    }

    public c(List<Group> list, UiDto uiDto, boolean z, RecyclerViewExpandableItemManager recyclerViewExpandableItemManager, g gVar, x xVar) {
        Intrinsics.checkNotNullParameter(list, "itemGroups");
        Intrinsics.checkNotNullParameter(uiDto, "uiData");
        Intrinsics.checkNotNullParameter(recyclerViewExpandableItemManager, "expandableManager");
        Intrinsics.checkNotNullParameter(gVar, "clickListener");
        Intrinsics.checkNotNullParameter(xVar, "glueTextRepository");
        this.itemGroups = list;
        this.uiData = uiDto;
        this.defaultCheckedState = z;
        this.expandableManager = recyclerViewExpandableItemManager;
        this.clickListener = gVar;
        this.glueTextRepository = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(c cVar, int i, boolean z) {
        cVar.X(i, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(g gVar, CTA cta, Item item, View view) {
        gVar.c(cta, item.getId());
    }

    private final void X(int groupPosition, boolean isExpanded) {
        this.clickListener.b(this.itemGroups.get(groupPosition), isExpanded);
        if (isExpanded) {
            this.expandableManager.b(groupPosition);
        } else {
            this.expandableManager.f(groupPosition);
        }
    }

    public final void N(Set<String> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        int i = 0;
        for (Object obj : this.itemGroups) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (CollectionsKt.contains(groups, ((Group) obj).getId())) {
                this.expandableManager.b(i);
            }
            i = i2;
        }
    }

    public final List<Item> O(int initialPosition, int finalPosition) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Group group : this.itemGroups) {
            int iJ = RecyclerViewExpandableItemManager.j(this.expandableManager.i(i));
            if (iJ != -1 && this.expandableManager.n(iJ)) {
                for (Item item : group.c()) {
                    i++;
                    if (initialPosition <= i && i <= finalPosition) {
                        arrayList.add(item);
                    }
                }
            }
            i++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void f(f holder, int groupPosition, int childPosition, int viewType) {
        ImageDefinition imageDefinition;
        ImageDefinition media;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Item item = this.itemGroups.get(groupPosition).c().get(childPosition);
        View view = ((RecyclerView.f0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        Context context = view.getContext();
        ImageDefinition media2 = item.getMedia();
        if (media2 == null || media2.getImageRef() == null || (media = item.getMedia()) == null) {
            this.uiData.f();
            imageDefinition = null;
        } else {
            imageDefinition = media;
        }
        CardItem.Module module = CardItem.Module.HUB_IMAGE;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        AnimatedImageCardItem animatedImageCardItem = new AnimatedImageCardItem(module, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, (String) null, (String) null, imageDefinition, Integer.valueOf((int) ResourcesExtensionsKt.getRawDimension(resources, i6.checklist_item_image_size)), 254, (DefaultConstructorMarker) null);
        holder.getChecklistItemImage().placeholderTextView().setTextSize(40.0f);
        holder.getChecklistItemImage().setClipToOutline(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(context.getResources().getDimension(i6.checklist_round_corners));
        holder.getChecklistItemImage().setBackground(gradientDrawable);
        holder.getChecklistItemImage().setImage(animatedImageCardItem, 0);
        this.uiData.f();
        holder.getChecklistItemCheckbox().setDefaults();
        holder.getChecklistItemCheckbox().setChecked(this.defaultCheckedState);
        HyperionCheckbox checklistItemCheckbox = holder.getChecklistItemCheckbox();
        Boolean isActive = item.getIsActive();
        checklistItemCheckbox.setEnable(isActive != null ? isActive.booleanValue() : true);
        TextView checkboxTitle = holder.getChecklistItemCheckbox().getCheckboxTitle();
        Text title = item.getTitle();
        this.uiData.f();
        d.a(checkboxTitle, title, null);
        TextView checklistItemSubtitle = holder.getChecklistItemSubtitle();
        Text subtitle = item.getSubtitle();
        this.uiData.f();
        d.a(checklistItemSubtitle, subtitle, null);
        TextView checklistItemDescription = holder.getChecklistItemDescription();
        Text body = item.getBody();
        this.uiData.f();
        d.a(checklistItemDescription, body, null);
        TextView checklistItemStatusLabel = holder.getChecklistItemStatusLabel();
        Text statusInfo = item.getStatusInfo();
        this.uiData.f();
        d.a(checklistItemStatusLabel, statusInfo, null);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        this.uiData.f();
        ColorUI colorUI = new ColorUI((String) null);
        Intrinsics.checkNotNull(context);
        gradientDrawable2.setColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        gradientDrawable2.setCornerRadius(context.getResources().getDimension(i6.checklist_round_corners));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6.checklist_item_border);
        this.uiData.f();
        gradientDrawable2.setStroke(dimensionPixelSize, ColorUI.getColor$default(new ColorUI((String) null), context, 0, 2, (Object) null));
        holder.getCardContainer().setBackground(gradientDrawable2);
        TextView checklistItemSubtitle2 = holder.getChecklistItemSubtitle();
        TextView checklistItemDescription2 = holder.getChecklistItemDescription();
        Text subtitle2 = item.getSubtitle();
        String text = subtitle2 != null ? subtitle2.getText() : null;
        holder.o(checklistItemSubtitle2, checklistItemDescription2, !(text == null || text.length() == 0));
        TextView checklistItemStatusLabel2 = holder.getChecklistItemStatusLabel();
        ConstraintLayout cardContainer = holder.getCardContainer();
        Text statusInfo2 = item.getStatusInfo();
        String text2 = statusInfo2 != null ? statusInfo2.getText() : null;
        holder.p(checklistItemStatusLabel2, cardContainer, !(text2 == null || text2.length() == 0));
        ViewExtensionsKt.setOnDebouncedClickListener(holder.getCardContainer(), new b(item));
        holder.getChecklistItemCheckbox().setCheckedCheckboxListener(new C0034c(item));
        g gVar = this.clickListener;
        this.uiData.f();
        V(holder, item, gVar, null);
    }

    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void c(e holder, final int groupPosition, int viewType) {
        Map checklist;
        Map checklist2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = ((RecyclerView.f0) holder).itemView.getContext();
        this.uiData.f();
        TextDTO name = this.itemGroups.get(groupPosition).getName();
        TextView title = holder.getTitle();
        final boolean zN = this.expandableManager.n(groupPosition);
        dp.g gVarB = this.glueTextRepository.b();
        Intrinsics.checkNotNullExpressionValue(gVarB, "getGlueTextData(...)");
        GlueTextModel glueTextModel = (GlueTextModel) CollectionsKt.firstOrNull(gVarB);
        String str = (glueTextModel == null || (checklist2 = glueTextModel.getChecklist()) == null) ? null : (String) checklist2.get("accessibilityChecklistHeaderRoleDescriptionCollapsed");
        String str2 = (glueTextModel == null || (checklist = glueTextModel.getChecklist()) == null) ? null : (String) checklist.get("accessibilityChecklistHeaderRoleDescriptionExpanded");
        if (zN) {
            holder.getArrowIcon().setText(m.c((String) null, (String) null, 1, (Object) null));
            ((RecyclerView.f0) holder).itemView.setContentDescription(name != null ? name.getAccessibility() : null);
            if (str != null) {
                MAAccessibleViewType.Button button = MAAccessibleViewType.Button.INSTANCE;
                View view = ((RecyclerView.f0) holder).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                button.setRoleDescription(view, str);
            }
        } else {
            ((RecyclerView.f0) holder).itemView.setContentDescription(name != null ? name.getAccessibility() : null);
            if (str2 != null) {
                MAAccessibleViewType.Button button2 = MAAccessibleViewType.Button.INSTANCE;
                View view2 = ((RecyclerView.f0) holder).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                button2.setRoleDescription(view2, str2);
            }
            holder.getArrowIcon().setText(m.c((String) null, (String) null, 1, (Object) null));
        }
        View view3 = ((RecyclerView.f0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        ViewExtensionsKt.setOnDebouncedClickListener$default(view3, 0, new Function0() { // from class: e10.a
            public final Object invoke() {
                return c.R(this.a, groupPosition, zN);
            }
        }, 1, null);
        d.b(title, i.s(name, (String) null, 1, (Object) null), null, 2, null);
        TextView arrowIcon = holder.getArrowIcon();
        ColorUI colorUI = new ColorUI((String) null);
        Intrinsics.checkNotNull(context);
        arrowIcon.setTextColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        title.setTextColor(ColorUI.getColor$default(new ColorUI((String) null), context, 0, 2, (Object) null));
        holder.getHeaderBackground().setBackgroundColor(ColorUI.getColor$default(new ColorUI((String) null), context, 0, 2, (Object) null));
    }

    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public boolean D(e p0, int p1, int p2, int p3, boolean p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public f t(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(m6.checklist_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new f(viewInflate);
    }

    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public e k(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(m6.checklist_item_header, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new e(viewInflate);
    }

    public final void V(f holder, final Item item, final g action, f10.f ctaStyle) {
        Map finderFilter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        if (item.getCta() == null) {
            holder.getChecklistItemSecondary().setVisibility(8);
            return;
        }
        holder.getChecklistItemSecondary().setVisibility(0);
        d.c(holder.getChecklistItemSecondaryText(), null, null);
        TextView checklistItemSecondaryIcon = holder.getChecklistItemSecondaryIcon();
        ColorUI colorUI = new ColorUI((String) null);
        Context context = holder.getChecklistItemSecondaryIcon().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        checklistItemSecondaryIcon.setTextColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        final CTA cta = item.getCta();
        holder.getChecklistItemSecondaryText().setText(cta.getText().getText());
        dp.g gVarB = this.glueTextRepository.b();
        Intrinsics.checkNotNullExpressionValue(gVarB, "getGlueTextData(...)");
        GlueTextModel glueTextModel = (GlueTextModel) CollectionsKt.firstOrNull(gVarB);
        String str = (glueTextModel == null || (finderFilter = glueTextModel.getFinderFilter()) == null) ? null : (String) finderFilter.get("accessibilityButtonSuffix");
        holder.getChecklistItemSecondaryText().setContentDescription(cta.getText().getAccessibilityText() + " " + str);
        holder.getChecklistItemSecondaryIcon().setText(m.c((String) null, (String) null, 1, (Object) null));
        ((RecyclerView.f0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: e10.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.W(action, cta, item, view);
            }
        });
    }

    public final void Y(int flatGroupPosition) {
        int iJ = RecyclerViewExpandableItemManager.j(this.expandableManager.i(flatGroupPosition));
        if (iJ != -1) {
            X(iJ, this.expandableManager.n(iJ));
        }
    }

    public int a() {
        return this.itemGroups.size();
    }

    public int b(int groupPosition) {
        return this.itemGroups.get(groupPosition).c().size();
    }

    public long p(int groupPosition, int childPosition) {
        return (groupPosition * 1000) + childPosition;
    }

    public long u(int groupPosition) {
        return groupPosition;
    }
}
