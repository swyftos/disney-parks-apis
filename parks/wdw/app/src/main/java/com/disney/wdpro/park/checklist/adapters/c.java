package com.disney.wdpro.park.checklist.adapters;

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
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.park.checklist.dao.CheckboxIconDto;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.util.l;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.support.views.HyperionCheckbox;
import com.disney.wdpro.support.views.d0;
import com.disney.wdpro.support.views.f0;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import d40.CheckboxStatesDto;
import d40.CtaStyleDto;
import d40.ListItemStylesDto;
import d40.MediaOptions;
import d40.ModuleStyleDto;
import d40.SectionHeaderDto;
import d40.UiDto;
import d40.t;
import e40.Group;
import e40.Item;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001PB=\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0013¢\u0006\u0004\b3\u00104J/\u00105\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u00106J/\u0010;\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J7\u0010B\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\u00020\u00162\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010IR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010JR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010KR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010LR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010MR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010N¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/park/checklist/adapters/c;", "Lqf0/a;", "Lcom/disney/wdpro/park/checklist/adapters/e;", "Lcom/disney/wdpro/park/checklist/adapters/f;", "", "Le40/c;", "itemGroups", "Ld40/s;", "uiData", "", "defaultCheckedState", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableManager", "Lcom/disney/wdpro/park/checklist/adapters/g;", "clickListener", "Loo/x;", "glueTextRepository", "<init>", "(Ljava/util/List;Ld40/s;ZLcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;Lcom/disney/wdpro/park/checklist/adapters/g;Loo/x;)V", "", "groupPosition", "isExpanded", "", "q0", "(IZ)V", "initialPosition", "finalPosition", "Le40/d;", "h0", "(II)Ljava/util/List;", "getGroupCount", "()I", "c", "(I)I", "", "getGroupId", "(I)J", "childPosition", "getChildId", "(II)J", "Landroid/view/ViewGroup;", "parent", "viewType", "n0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/checklist/adapters/e;", "m0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/checklist/adapters/f;", "holder", "j0", "(Lcom/disney/wdpro/park/checklist/adapters/e;II)V", "flatGroupPosition", "r0", "(I)V", "i0", "(Lcom/disney/wdpro/park/checklist/adapters/f;III)V", "item", "action", "Ld40/g;", "ctaStyle", "o0", "(Lcom/disney/wdpro/park/checklist/adapters/f;Le40/d;Lcom/disney/wdpro/park/checklist/adapters/g;Ld40/g;)V", "p0", "p1", "p2", "p3", "p4", "l0", "(Lcom/disney/wdpro/park/checklist/adapters/e;IIIZ)Z", "", "", "groups", "g0", "(Ljava/util/Set;)V", "Ljava/util/List;", "Ld40/s;", "Z", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lcom/disney/wdpro/park/checklist/adapters/g;", "Loo/x;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistExpandableAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ChecklistExpandableAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1869#2:384\n1869#2,2:385\n1870#2:387\n1878#2,3:389\n1#3:388\n*S KotlinDebug\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ChecklistExpandableAdapter\n*L\n74#1:384\n79#1:385,2\n74#1:387\n293#1:389,3\n*E\n"})
public final class c extends qf0.a<e, f> {

    @NotNull
    public static final String ACCESSIBILITY_COLLAPSED = "accessibilityChecklistHeaderRoleDescriptionCollapsed";

    @NotNull
    public static final String ACCESSIBILITY_EXPANDED = "accessibilityChecklistHeaderRoleDescriptionExpanded";
    public static final int MAXIMUM_GROUP_AMOUNT = 1000;

    @NotNull
    private final g clickListener;
    private final boolean defaultCheckedState;

    @NotNull
    private final RecyclerViewExpandableItemManager expandableManager;

    @NotNull
    private final x glueTextRepository;

    @NotNull
    private final List<Group> itemGroups;

    @NotNull
    private final UiDto uiData;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/checklist/adapters/c$b", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ Item $currentItem;

        b(Item item) {
            this.$currentItem = item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            c.this.clickListener.c(this.$currentItem);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.checklist.adapters.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/checklist/adapters/c$c", "Lcom/disney/wdpro/support/views/d0;", "", "checked", "", "a", "(Z)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0004c implements d0 {
        final /* synthetic */ Item $currentItem;

        C0004c(Item item) {
            this.$currentItem = item;
        }

        public void a(boolean checked) {
            c.this.clickListener.a(this.$currentItem, checked);
        }
    }

    public c(@NotNull List<Group> list, @NotNull UiDto uiDto, boolean z, @NotNull RecyclerViewExpandableItemManager recyclerViewExpandableItemManager, @NotNull g gVar, @NotNull x xVar) {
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
    public static final Unit k0(c cVar, int i, boolean z) {
        cVar.q0(i, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(g gVar, CTA cta, Item item, View view) {
        gVar.b(cta, item.getId());
    }

    private final void q0(int groupPosition, boolean isExpanded) {
        this.clickListener.d(this.itemGroups.get(groupPosition), isExpanded);
        if (isExpanded) {
            this.expandableManager.b(groupPosition);
        } else {
            this.expandableManager.f(groupPosition);
        }
    }

    public int c(int groupPosition) {
        return this.itemGroups.get(groupPosition).c().size();
    }

    public final void g0(@NotNull Set<String> groups) {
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

    public long getChildId(int groupPosition, int childPosition) {
        return (groupPosition * MAXIMUM_GROUP_AMOUNT) + childPosition;
    }

    public int getGroupCount() {
        return this.itemGroups.size();
    }

    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @NotNull
    public final List<Item> h0(int initialPosition, int finalPosition) {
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

    /* JADX WARN: Code duplicated, block: B:44:0x0134  */
    /* JADX WARN: Code duplicated, block: B:46:0x0137  */
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void q(@NotNull f holder, int groupPosition, int childPosition, int viewType) {
        ImageDefinition imageDefinition;
        MediaOptions mediaOptions;
        ModuleStyleDto module;
        ModuleStyleDto module2;
        CheckboxStatesDto checkboxStates;
        Unit unit;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Item item = this.itemGroups.get(groupPosition).c().get(childPosition);
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        Context context = view.getContext();
        ImageDefinition media = item.getMedia();
        if (media == null || media.getImageRef() == null || (imageDefinitionC = item.getMedia()) == null) {
            ListItemStylesDto listItemStyles = this.uiData.getListItemStyles();
            if (listItemStyles == null || (mediaOptions = listItemStyles.getMediaOptions()) == null) {
                imageDefinition = null;
            } else {
                Intrinsics.checkNotNull(context);
                ImageDefinition imageDefinitionC = t.c(mediaOptions, context, 0, "E6F9FF", 2, null);
                imageDefinition = imageDefinitionC;
            }
        } else {
            imageDefinition = imageDefinitionC;
        }
        CardItem.Module module3 = CardItem.Module.HUB_IMAGE;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        AnimatedImageCardItem animatedImageCardItem = new AnimatedImageCardItem(module3, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, (String) null, (String) null, imageDefinition, Integer.valueOf((int) ResourcesExtensionsKt.getRawDimension(resources, t6.checklist_item_image_size)), 254, (DefaultConstructorMarker) null);
        holder.getChecklistItemImage().placeholderTextView().setTextSize(40.0f);
        holder.getChecklistItemImage().setClipToOutline(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(context.getResources().getDimension(t6.checklist_round_corners));
        holder.getChecklistItemImage().setBackground(gradientDrawable);
        holder.getChecklistItemImage().setImage(animatedImageCardItem, 0);
        ListItemStylesDto listItemStyles2 = this.uiData.getListItemStyles();
        if (listItemStyles2 == null || (checkboxStates = listItemStyles2.getCheckboxStates()) == null) {
            holder.getChecklistItemCheckbox().setDefaults();
        } else {
            Text title = item.getTitle();
            String accessibilityText = title != null ? title.getAccessibilityText() : null;
            CheckboxIconDto selected = checkboxStates.getSelected();
            if (selected != null) {
                Intrinsics.checkNotNull(context);
                f0 f0VarA = t.a(selected, context, accessibilityText);
                if (f0VarA != null) {
                    holder.getChecklistItemCheckbox().setSelectedIconStyle(f0VarA);
                }
            }
            CheckboxIconDto unselected = checkboxStates.getUnselected();
            if (unselected != null) {
                Intrinsics.checkNotNull(context);
                f0 f0VarA2 = t.a(unselected, context, accessibilityText);
                if (f0VarA2 != null) {
                    holder.getChecklistItemCheckbox().setUnselectedIconStyle(f0VarA2);
                }
            }
            CheckboxIconDto disabledSelected = checkboxStates.getDisabledSelected();
            if (disabledSelected != null) {
                Intrinsics.checkNotNull(context);
                f0 f0VarA3 = t.a(disabledSelected, context, accessibilityText);
                if (f0VarA3 != null) {
                    holder.getChecklistItemCheckbox().setDisableSelectedIconStyle(f0VarA3);
                }
            }
            CheckboxIconDto disabledUnselected = checkboxStates.getDisabledUnselected();
            if (disabledUnselected != null) {
                Intrinsics.checkNotNull(context);
                f0 f0VarA4 = t.a(disabledUnselected, context, accessibilityText);
                if (f0VarA4 != null) {
                    holder.getChecklistItemCheckbox().setDisableUnselectedIconStyle(f0VarA4);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                holder.getChecklistItemCheckbox().setDefaults();
            }
        }
        holder.getChecklistItemCheckbox().setChecked(this.defaultCheckedState);
        HyperionCheckbox checklistItemCheckbox = holder.getChecklistItemCheckbox();
        Boolean isActive = item.getIsActive();
        checklistItemCheckbox.setEnable(isActive != null ? isActive.booleanValue() : true);
        TextView checkboxTitle = holder.getChecklistItemCheckbox().getCheckboxTitle();
        Text title2 = item.getTitle();
        ListItemStylesDto listItemStyles3 = this.uiData.getListItemStyles();
        d.a(checkboxTitle, title2, listItemStyles3 != null ? listItemStyles3.getTitle() : null);
        TextView checklistItemSubtitle = holder.getChecklistItemSubtitle();
        Text subtitle = item.getSubtitle();
        ListItemStylesDto listItemStyles4 = this.uiData.getListItemStyles();
        d.a(checklistItemSubtitle, subtitle, listItemStyles4 != null ? listItemStyles4.getSubtitle() : null);
        TextView checklistItemDescription = holder.getChecklistItemDescription();
        Text body = item.getBody();
        ListItemStylesDto listItemStyles5 = this.uiData.getListItemStyles();
        d.a(checklistItemDescription, body, listItemStyles5 != null ? listItemStyles5.getBody() : null);
        TextView checklistItemStatusLabel = holder.getChecklistItemStatusLabel();
        Text statusInfo = item.getStatusInfo();
        ListItemStylesDto listItemStyles6 = this.uiData.getListItemStyles();
        d.a(checklistItemStatusLabel, statusInfo, listItemStyles6 != null ? listItemStyles6.getStatusInfo() : null);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        ListItemStylesDto listItemStyles7 = this.uiData.getListItemStyles();
        ColorUI colorUI = new ColorUI((listItemStyles7 == null || (module2 = listItemStyles7.getModule()) == null) ? null : module2.getBackgroundColor());
        Intrinsics.checkNotNull(context);
        gradientDrawable2.setColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        gradientDrawable2.setCornerRadius(context.getResources().getDimension(t6.checklist_round_corners));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(t6.checklist_item_border);
        ListItemStylesDto listItemStyles8 = this.uiData.getListItemStyles();
        gradientDrawable2.setStroke(dimensionPixelSize, ColorUI.getColor$default(new ColorUI((listItemStyles8 == null || (module = listItemStyles8.getModule()) == null) ? null : module.getBorderColor()), context, 0, 2, (Object) null));
        holder.getCardContainer().setBackground(gradientDrawable2);
        TextView checklistItemSubtitle2 = holder.getChecklistItemSubtitle();
        TextView checklistItemDescription2 = holder.getChecklistItemDescription();
        Text subtitle2 = item.getSubtitle();
        String text = subtitle2 != null ? subtitle2.getText() : null;
        holder.l(checklistItemSubtitle2, checklistItemDescription2, !(text == null || text.length() == 0));
        TextView checklistItemStatusLabel2 = holder.getChecklistItemStatusLabel();
        ConstraintLayout cardContainer = holder.getCardContainer();
        Text statusInfo2 = item.getStatusInfo();
        String text2 = statusInfo2 != null ? statusInfo2.getText() : null;
        holder.m(checklistItemStatusLabel2, cardContainer, true ^ (text2 == null || text2.length() == 0));
        ViewExtensionsKt.setOnDebouncedClickListener(holder.getCardContainer(), new b(item));
        holder.getChecklistItemCheckbox().setCheckedCheckboxListener(new C0004c(item));
        g gVar = this.clickListener;
        ListItemStylesDto listItemStyles9 = this.uiData.getListItemStyles();
        o0(holder, item, gVar, listItemStyles9 != null ? listItemStyles9.getCta() : null);
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void k(@NotNull e holder, final int groupPosition, int viewType) {
        Map checklist;
        Map checklist2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        ListItemStylesDto listItemStyles = this.uiData.getListItemStyles();
        SectionHeaderDto sectionHeader = listItemStyles != null ? listItemStyles.getSectionHeader() : null;
        TextDTO name = this.itemGroups.get(groupPosition).getName();
        TextView title = holder.getTitle();
        final boolean zN = this.expandableManager.n(groupPosition);
        com.disney.wdpro.dash.g gVarB = this.glueTextRepository.b();
        Intrinsics.checkNotNullExpressionValue(gVarB, "getGlueTextData(...)");
        GlueTextModel glueTextModel = (GlueTextModel) CollectionsKt.firstOrNull(gVarB);
        String str = (glueTextModel == null || (checklist2 = glueTextModel.getChecklist()) == null) ? null : (String) checklist2.get(ACCESSIBILITY_COLLAPSED);
        String str2 = (glueTextModel == null || (checklist = glueTextModel.getChecklist()) == null) ? null : (String) checklist.get(ACCESSIBILITY_EXPANDED);
        if (zN) {
            holder.getArrowIcon().setText(p.c(sectionHeader != null ? sectionHeader.getExpandIcon() : null, (String) null, 1, (Object) null));
            ((RecyclerView.g0) holder).itemView.setContentDescription(name != null ? name.getAccessibility() : null);
            if (str != null) {
                MAAccessibleViewType.Button button = MAAccessibleViewType.Button.INSTANCE;
                View view = ((RecyclerView.g0) holder).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                button.setRoleDescription(view, str);
            }
        } else {
            ((RecyclerView.g0) holder).itemView.setContentDescription(name != null ? name.getAccessibility() : null);
            if (str2 != null) {
                MAAccessibleViewType.Button button2 = MAAccessibleViewType.Button.INSTANCE;
                View view2 = ((RecyclerView.g0) holder).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                button2.setRoleDescription(view2, str2);
            }
            holder.getArrowIcon().setText(p.c(sectionHeader != null ? sectionHeader.getCollapseIcon() : null, (String) null, 1, (Object) null));
        }
        View view3 = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        ViewExtensionsKt.setOnDebouncedClickListener$default(view3, 0, new Function0() { // from class: com.disney.wdpro.park.checklist.adapters.a
            public final Object invoke() {
                return c.k0(this.a, groupPosition, zN);
            }
        }, 1, (Object) null);
        d.b(title, l.s(name, (String) null, 1, (Object) null), null, 2, null);
        TextView arrowIcon = holder.getArrowIcon();
        ColorUI colorUI = new ColorUI(sectionHeader != null ? sectionHeader.getTextColor() : null);
        Intrinsics.checkNotNull(context);
        arrowIcon.setTextColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        title.setTextColor(ColorUI.getColor$default(new ColorUI(sectionHeader != null ? sectionHeader.getTextColor() : null), context, 0, 2, (Object) null));
        holder.getHeaderBackground().setBackgroundColor(ColorUI.getColor$default(new ColorUI(sectionHeader != null ? sectionHeader.getBackgroundColor() : null), context, 0, 2, (Object) null));
    }

    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public boolean S(@NotNull e p0, int p1, int p2, int p3, boolean p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public f K(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(x6.checklist_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new f(viewInflate);
    }

    @NotNull
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public e w(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(x6.checklist_item_header, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new e(viewInflate);
    }

    public final void o0(@NotNull f holder, @NotNull final Item item, @NotNull final g action, @Nullable CtaStyleDto ctaStyle) {
        Map finderFilter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        if (item.getCta() == null) {
            holder.getChecklistItemSecondary().setVisibility(8);
            return;
        }
        holder.getChecklistItemSecondary().setVisibility(0);
        d.c(holder.getChecklistItemSecondaryText(), ctaStyle != null ? ctaStyle.getTextColor() : null, ctaStyle != null ? ctaStyle.getBackgroundColor() : null);
        TextView checklistItemSecondaryIcon = holder.getChecklistItemSecondaryIcon();
        ColorUI colorUI = new ColorUI(ctaStyle != null ? ctaStyle.getTextColor() : null);
        Context context = holder.getChecklistItemSecondaryIcon().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        checklistItemSecondaryIcon.setTextColor(ColorUI.getColor$default(colorUI, context, 0, 2, (Object) null));
        final CTA cta = item.getCta();
        holder.getChecklistItemSecondaryText().setText(cta.getText().getText());
        com.disney.wdpro.dash.g gVarB = this.glueTextRepository.b();
        Intrinsics.checkNotNullExpressionValue(gVarB, "getGlueTextData(...)");
        GlueTextModel glueTextModel = (GlueTextModel) CollectionsKt.firstOrNull(gVarB);
        String str = (glueTextModel == null || (finderFilter = glueTextModel.getFinderFilter()) == null) ? null : (String) finderFilter.get("accessibilityButtonSuffix");
        holder.getChecklistItemSecondaryText().setContentDescription(cta.getText().getAccessibilityText() + " " + str);
        holder.getChecklistItemSecondaryIcon().setText(p.c(ctaStyle != null ? ctaStyle.getAppendIcon() : null, (String) null, 1, (Object) null));
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.checklist.adapters.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.p0(action, cta, item, view);
            }
        });
    }

    public final void r0(int flatGroupPosition) {
        int iJ = RecyclerViewExpandableItemManager.j(this.expandableManager.i(flatGroupPosition));
        if (iJ != -1) {
            q0(iJ, this.expandableManager.n(iJ));
        }
    }
}
