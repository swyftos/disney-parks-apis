package com.disney.wdpro.ma.support.jam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.x0;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamResolutionType;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050\u0010J\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b*\u00020\tH\u0002¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "", "<init>", "()V", "insertResolutionButtons", "", "config", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilderConfig;", "resolutionButtonsContainer", "Landroid/widget/LinearLayout;", "resolutions", "", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "isAllSetSection", "", "onResolutionButtonClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "resolution", "getResolutionButtonTags", "Lcom/disney/wdpro/ma/support/jam/models/MAJamResolutionType;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAJamSectionResolutionsViewBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAJamSectionResolutionsViewBuilder.kt\ncom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,94:1\n1869#2,2:95\n1563#2:97\n1634#2,3:98\n774#2:101\n865#2,2:102\n1869#2,2:104\n1563#2:106\n1634#2,3:107\n477#3:110\n*S KotlinDebug\n*F\n+ 1 MAJamSectionResolutionsViewBuilder.kt\ncom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder\n*L\n33#1:95,2\n38#1:97\n38#1:98,3\n39#1:101\n39#1:102,2\n40#1:104,2\n44#1:106\n44#1:107,3\n91#1:110\n*E\n"})
public final class MAJamSectionResolutionsViewBuilder {
    @Inject
    public MAJamSectionResolutionsViewBuilder() {
    }

    private final List<MAJamResolutionType> getResolutionButtonTags(LinearLayout linearLayout) {
        Sequence sequenceFilter = SequencesKt.filter(SequencesKt.map(x0.a(linearLayout), new Function1() { // from class: com.disney.wdpro.ma.support.jam.d
            public final Object invoke(Object obj) {
                return MAJamSectionResolutionsViewBuilder.getResolutionButtonTags$lambda$0((View) obj);
            }
        }), new Function1<Object, Boolean>() { // from class: com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilder$getResolutionButtonTags$$inlined$filterIsInstance$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m19invoke(Object obj) {
                return Boolean.valueOf(obj instanceof MAJamResolutionType);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return SequencesKt.toList(sequenceFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getResolutionButtonTags$lambda$0(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        return view.getTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertResolutionButtons$lambda$4$1$0(Function1 function1, MAJamConflictResolution mAJamConflictResolution) {
        function1.invoke(mAJamConflictResolution);
        return Unit.INSTANCE;
    }

    public final void insertResolutionButtons(@NotNull MAJamSectionResolutionsViewBuilderConfig config, @NotNull LinearLayout resolutionButtonsContainer, @Nullable List<MAJamConflictResolution> resolutions, boolean isAllSetSection, @NotNull final Function1<? super MAJamConflictResolution, Unit> onResolutionButtonClick) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolutionButtonsContainer, "resolutionButtonsContainer");
        Intrinsics.checkNotNullParameter(onResolutionButtonClick, "onResolutionButtonClick");
        List<MAJamResolutionType> resolutionButtonTags = getResolutionButtonTags(resolutionButtonsContainer);
        if (isAllSetSection) {
            Iterator<T> it = resolutionButtonTags.iterator();
            while (it.hasNext()) {
                resolutionButtonsContainer.removeView(resolutionButtonsContainer.findViewWithTag((MAJamResolutionType) it.next()));
            }
        }
        if (resolutions != null) {
            List<MAJamConflictResolution> list = resolutions;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((MAJamConflictResolution) it2.next()).getType());
            }
        } else {
            arrayList = null;
        }
        List<MAJamResolutionType> list2 = resolutionButtonTags;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it3 = list2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (arrayList != null ? arrayList.contains((MAJamResolutionType) next) : false) {
                arrayList2.add(next);
            }
        }
        Iterator it4 = CollectionsKt.minus(list2, arrayList2).iterator();
        while (it4.hasNext()) {
            resolutionButtonsContainer.removeView(resolutionButtonsContainer.findViewWithTag((MAJamResolutionType) it4.next()));
        }
        if (resolutions != null) {
            List<MAJamConflictResolution> list3 = resolutions;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (final MAJamConflictResolution mAJamConflictResolution : list3) {
                Object type = mAJamConflictResolution.getType();
                View view = (MAHyperionButton) resolutionButtonsContainer.findViewWithTag(type);
                if (view == null) {
                    Context context = resolutionButtonsContainer.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View mAHyperionButton = new MAHyperionButton(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                    mAHyperionButton.setId(View.generateViewId());
                    mAHyperionButton.setTag(type);
                    resolutionButtonsContainer.addView(mAHyperionButton);
                    mAHyperionButton.configure(new MAHyperionButton.Config(mAJamConflictResolution.getCtaStyle(), new MATextStyleConfig(mAJamConflictResolution.getCtaCopy(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
                    mAHyperionButton.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) resolutionButtonsContainer.getResources().getDimension(R.dimen.ma_hyperion_button_height)));
                    ViewGroup.LayoutParams layoutParams = mAHyperionButton.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = config.getTopMargin();
                    marginLayoutParams.bottomMargin = config.getBottomMargin();
                    mAHyperionButton.setLayoutParams(marginLayoutParams);
                    view = mAHyperionButton;
                }
                ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.support.jam.c
                    public final Object invoke() {
                        return MAJamSectionResolutionsViewBuilder.insertResolutionButtons$lambda$4$1$0(onResolutionButtonClick, mAJamConflictResolution);
                    }
                }, 1, (Object) null);
                arrayList3.add(Unit.INSTANCE);
            }
        }
    }
}
