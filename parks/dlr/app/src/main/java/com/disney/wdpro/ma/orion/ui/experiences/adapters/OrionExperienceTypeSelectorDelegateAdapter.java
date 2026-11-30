package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.databinding.OrionExperienceTypeSelectorLayoutBinding;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0010\u0011\u0012\u0013\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;)V", "Companion", "ViewHolder", "ExperienceSelectorTypeData", "ExperienceTypeSelectorTabType", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceTypeSelectorDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 836;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceSelectorTypeData;", "", "name", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ServicesConstants.TYPE, "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;)V", "getName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExperienceSelectorTypeData {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility name;

        @NotNull
        private final ExperienceTypeSelectorTabType type;

        public ExperienceSelectorTypeData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull ExperienceTypeSelectorTabType experienceTypeSelectorTabType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "name");
            Intrinsics.checkNotNullParameter(experienceTypeSelectorTabType, ServicesConstants.TYPE);
            this.name = textWithAccessibility;
            this.type = experienceTypeSelectorTabType;
        }

        public static /* synthetic */ ExperienceSelectorTypeData copy$default(ExperienceSelectorTypeData experienceSelectorTypeData, TextWithAccessibility textWithAccessibility, ExperienceTypeSelectorTabType experienceTypeSelectorTabType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = experienceSelectorTypeData.name;
            }
            if ((i & 2) != 0) {
                experienceTypeSelectorTabType = experienceSelectorTypeData.type;
            }
            return experienceSelectorTypeData.copy(textWithAccessibility, experienceTypeSelectorTabType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ExperienceTypeSelectorTabType getType() {
            return this.type;
        }

        @NotNull
        public final ExperienceSelectorTypeData copy(@NotNull TextWithAccessibility name, @NotNull ExperienceTypeSelectorTabType type) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
            return new ExperienceSelectorTypeData(name, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceSelectorTypeData)) {
                return false;
            }
            ExperienceSelectorTypeData experienceSelectorTypeData = (ExperienceSelectorTypeData) other;
            return Intrinsics.areEqual(this.name, experienceSelectorTypeData.name) && this.type == experienceSelectorTypeData.type;
        }

        @NotNull
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        public final ExperienceTypeSelectorTabType getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExperienceSelectorTypeData(name=" + this.name + ", type=" + this.type + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "", "<init>", "(Ljava/lang/String;I)V", "EXPERIENCES", "DINING", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ExperienceTypeSelectorTabType {
        EXPERIENCES,
        DINING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ExperienceTypeSelectorTabType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BZ\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0001H\u0016J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0001H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J&\u0010*\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\rHÆ\u0003Jh\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2%\b\u0002\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\rHÆ\u0001J\u0013\u0010,\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020#HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR.\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/experiences/views/MADividerDecorationViewType;", "unselectedTextColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "selectedTextColor", "tabIndicatorColor", "initialTypeSelectorTabType", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "experienceTypeDatas", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceSelectorTypeData;", "onExperienceTabSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ServicesConstants.TYPE, "", "<init>", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getUnselectedTextColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getSelectedTextColor", "getTabIndicatorColor", "getInitialTypeSelectorTabType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ExperienceTypeSelectorTabType;", "getExperienceTypeDatas", "()Ljava/util/List;", "getOnExperienceTabSelected", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "getDividerDecorationHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MADividerDecorationViewType {
        public static final int $stable = 8;

        @NotNull
        private final List<ExperienceSelectorTypeData> experienceTypeDatas;

        @NotNull
        private final ExperienceTypeSelectorTabType initialTypeSelectorTabType;

        @NotNull
        private final Function1<ExperienceTypeSelectorTabType, Unit> onExperienceTabSelected;

        @NotNull
        private final MAColorType selectedTextColor;

        @NotNull
        private final MAColorType tabIndicatorColor;

        @NotNull
        private final MAColorType unselectedTextColor;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull MAColorType mAColorType, @NotNull MAColorType mAColorType2, @NotNull MAColorType mAColorType3, @NotNull ExperienceTypeSelectorTabType experienceTypeSelectorTabType, @NotNull List<ExperienceSelectorTypeData> list, @NotNull Function1<? super ExperienceTypeSelectorTabType, Unit> function1) {
            Intrinsics.checkNotNullParameter(mAColorType, "unselectedTextColor");
            Intrinsics.checkNotNullParameter(mAColorType2, "selectedTextColor");
            Intrinsics.checkNotNullParameter(mAColorType3, "tabIndicatorColor");
            Intrinsics.checkNotNullParameter(experienceTypeSelectorTabType, "initialTypeSelectorTabType");
            Intrinsics.checkNotNullParameter(list, "experienceTypeDatas");
            Intrinsics.checkNotNullParameter(function1, "onExperienceTabSelected");
            this.unselectedTextColor = mAColorType;
            this.selectedTextColor = mAColorType2;
            this.tabIndicatorColor = mAColorType3;
            this.initialTypeSelectorTabType = experienceTypeSelectorTabType;
            this.experienceTypeDatas = list;
            this.onExperienceTabSelected = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, MAColorType mAColorType, MAColorType mAColorType2, MAColorType mAColorType3, ExperienceTypeSelectorTabType experienceTypeSelectorTabType, List list, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                mAColorType = model.unselectedTextColor;
            }
            if ((i & 2) != 0) {
                mAColorType2 = model.selectedTextColor;
            }
            if ((i & 4) != 0) {
                mAColorType3 = model.tabIndicatorColor;
            }
            if ((i & 8) != 0) {
                experienceTypeSelectorTabType = model.initialTypeSelectorTabType;
            }
            if ((i & 16) != 0) {
                list = model.experienceTypeDatas;
            }
            if ((i & 32) != 0) {
                function1 = model.onExperienceTabSelected;
            }
            List list2 = list;
            Function1 function2 = function1;
            return model.copy(mAColorType, mAColorType2, mAColorType3, experienceTypeSelectorTabType, list2, function2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return this.initialTypeSelectorTabType == model.initialTypeSelectorTabType && Intrinsics.areEqual(this.unselectedTextColor, model.unselectedTextColor) && Intrinsics.areEqual(this.selectedTextColor, model.selectedTextColor) && Intrinsics.areEqual(this.tabIndicatorColor, model.tabIndicatorColor) && Intrinsics.areEqual(this.experienceTypeDatas, model.experienceTypeDatas);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAColorType getUnselectedTextColor() {
            return this.unselectedTextColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAColorType getSelectedTextColor() {
            return this.selectedTextColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAColorType getTabIndicatorColor() {
            return this.tabIndicatorColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ExperienceTypeSelectorTabType getInitialTypeSelectorTabType() {
            return this.initialTypeSelectorTabType;
        }

        @NotNull
        public final List<ExperienceSelectorTypeData> component5() {
            return this.experienceTypeDatas;
        }

        @NotNull
        public final Function1<ExperienceTypeSelectorTabType, Unit> component6() {
            return this.onExperienceTabSelected;
        }

        @NotNull
        public final Model copy(@NotNull MAColorType unselectedTextColor, @NotNull MAColorType selectedTextColor, @NotNull MAColorType tabIndicatorColor, @NotNull ExperienceTypeSelectorTabType initialTypeSelectorTabType, @NotNull List<ExperienceSelectorTypeData> experienceTypeDatas, @NotNull Function1<? super ExperienceTypeSelectorTabType, Unit> onExperienceTabSelected) {
            Intrinsics.checkNotNullParameter(unselectedTextColor, "unselectedTextColor");
            Intrinsics.checkNotNullParameter(selectedTextColor, "selectedTextColor");
            Intrinsics.checkNotNullParameter(tabIndicatorColor, "tabIndicatorColor");
            Intrinsics.checkNotNullParameter(initialTypeSelectorTabType, "initialTypeSelectorTabType");
            Intrinsics.checkNotNullParameter(experienceTypeDatas, "experienceTypeDatas");
            Intrinsics.checkNotNullParameter(onExperienceTabSelected, "onExperienceTabSelected");
            return new Model(unselectedTextColor, selectedTextColor, tabIndicatorColor, initialTypeSelectorTabType, experienceTypeDatas, onExperienceTabSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.unselectedTextColor, model.unselectedTextColor) && Intrinsics.areEqual(this.selectedTextColor, model.selectedTextColor) && Intrinsics.areEqual(this.tabIndicatorColor, model.tabIndicatorColor) && this.initialTypeSelectorTabType == model.initialTypeSelectorTabType && Intrinsics.areEqual(this.experienceTypeDatas, model.experienceTypeDatas) && Intrinsics.areEqual(this.onExperienceTabSelected, model.onExperienceTabSelected);
        }

        @Override // com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType
        public int getDividerDecorationHeight() {
            return 0;
        }

        @NotNull
        public final List<ExperienceSelectorTypeData> getExperienceTypeDatas() {
            return this.experienceTypeDatas;
        }

        @NotNull
        public final ExperienceTypeSelectorTabType getInitialTypeSelectorTabType() {
            return this.initialTypeSelectorTabType;
        }

        @NotNull
        public final Function1<ExperienceTypeSelectorTabType, Unit> getOnExperienceTabSelected() {
            return this.onExperienceTabSelected;
        }

        @NotNull
        public final MAColorType getSelectedTextColor() {
            return this.selectedTextColor;
        }

        @NotNull
        public final MAColorType getTabIndicatorColor() {
            return this.tabIndicatorColor;
        }

        @NotNull
        public final MAColorType getUnselectedTextColor() {
            return this.unselectedTextColor;
        }

        public int getViewType() {
            return 836;
        }

        public int hashCode() {
            return (((((((((this.unselectedTextColor.hashCode() * 31) + this.selectedTextColor.hashCode()) * 31) + this.tabIndicatorColor.hashCode()) * 31) + this.initialTypeSelectorTabType.hashCode()) * 31) + this.experienceTypeDatas.hashCode()) * 31) + this.onExperienceTabSelected.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return this.initialTypeSelectorTabType == model.initialTypeSelectorTabType && Intrinsics.areEqual(this.unselectedTextColor, model.unselectedTextColor) && Intrinsics.areEqual(this.selectedTextColor, model.selectedTextColor) && Intrinsics.areEqual(this.tabIndicatorColor, model.tabIndicatorColor) && Intrinsics.areEqual(this.experienceTypeDatas, model.experienceTypeDatas);
        }

        @NotNull
        public String toString() {
            return "Model(unselectedTextColor=" + this.unselectedTextColor + ", selectedTextColor=" + this.selectedTextColor + ", tabIndicatorColor=" + this.tabIndicatorColor + ", initialTypeSelectorTabType=" + this.initialTypeSelectorTabType + ", experienceTypeDatas=" + this.experienceTypeDatas + ", onExperienceTabSelected=" + this.onExperienceTabSelected + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00062\b\b\u0001\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperienceTypeSelectorLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperienceTypeSelectorLayoutBinding;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "", "isSelected", "", "updateFontForSelectedState", "(Lcom/google/android/material/tabs/TabLayout$f;Z)V", "", "fontResId", "updateFont", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;", "model", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperienceTypeSelectorLayoutBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperienceTypeSelectorLayoutBinding;", "Lcom/google/android/material/tabs/TabLayout;", "experienceTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionExperienceTypeSelectorDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceTypeSelectorDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1869#2,2:132\n1878#2,3:134\n*S KotlinDebug\n*F\n+ 1 OrionExperienceTypeSelectorDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceTypeSelectorDelegateAdapter$ViewHolder\n*L\n41#1:132,2\n63#1:134,3\n*E\n"})
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final OrionExperienceTypeSelectorLayoutBinding binding;

        @NotNull
        private final TabLayout experienceTabLayout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionExperienceTypeSelectorLayoutBinding orionExperienceTypeSelectorLayoutBinding) {
            super(orionExperienceTypeSelectorLayoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionExperienceTypeSelectorLayoutBinding, "binding");
            this.binding = orionExperienceTypeSelectorLayoutBinding;
            TabLayout tabLayout = orionExperienceTypeSelectorLayoutBinding.experienceTabLayout;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "experienceTabLayout");
            this.experienceTabLayout = tabLayout;
        }

        private final void updateFont(TabLayout.f fVar, int i) {
            ArrayList<View> arrayList = new ArrayList<>();
            fVar.i.findViewsWithText(arrayList, fVar.j(), 1);
            Iterator it = CollectionsKt.filterIsInstance(arrayList, TextView.class).iterator();
            while (it.hasNext()) {
                ((TextView) it.next()).setTypeface(h.h(((RecyclerView.g0) this).itemView.getContext(), i));
            }
        }

        private final void updateFontForSelectedState(TabLayout.f fVar, boolean z) {
            updateFont(fVar, z ? R.font.twdc_font_heavy : R.font.twdc_font_light);
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            int iIntValue = ((Number) ResultKt.successOr(model.getTabIndicatorColor().toColorInt(((RecyclerView.g0) this).itemView.getContext()), Integer.valueOf(((RecyclerView.g0) this).itemView.getContext().getColor(R.color.black)))).intValue();
            int iIntValue2 = ((Number) ResultKt.successOr(model.getSelectedTextColor().toColorInt(((RecyclerView.g0) this).itemView.getContext()), Integer.valueOf(((RecyclerView.g0) this).itemView.getContext().getColor(R.color.black)))).intValue();
            int iIntValue3 = ((Number) ResultKt.successOr(model.getUnselectedTextColor().toColorInt(((RecyclerView.g0) this).itemView.getContext()), Integer.valueOf(((RecyclerView.g0) this).itemView.getContext().getColor(R.color.hyperion_slate_600)))).intValue();
            this.experienceTabLayout.setSelectedTabIndicatorColor(iIntValue);
            this.experienceTabLayout.setTabTextColors(iIntValue3, iIntValue2);
            this.experienceTabLayout.removeAllTabs();
            this.experienceTabLayout.clearOnTabSelectedListeners();
            int i = 0;
            for (Object obj : model.getExperienceTypeDatas()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ExperienceSelectorTypeData experienceSelectorTypeData = (ExperienceSelectorTypeData) obj;
                boolean z = experienceSelectorTypeData.getType() == model.getInitialTypeSelectorTabType();
                TabLayout tabLayout = this.experienceTabLayout;
                TabLayout.f fVarNewTab = tabLayout.newTab();
                fVarNewTab.u(experienceSelectorTypeData.getName().getText());
                Intrinsics.checkNotNull(fVarNewTab);
                updateFontForSelectedState(fVarNewTab, z);
                tabLayout.addTab(fVarNewTab, z);
                i = i2;
            }
            this.experienceTabLayout.addOnTabSelectedListener(new TabLayout.d() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTypeSelectorDelegateAdapter$ViewHolder$bind$2
                public void onTabReselected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                }

                public void onTabSelected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                    Function1<OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType, Unit> onExperienceTabSelected = model.getOnExperienceTabSelected();
                    OrionExperienceTypeSelectorDelegateAdapter.ExperienceSelectorTypeData experienceSelectorTypeData2 = (OrionExperienceTypeSelectorDelegateAdapter.ExperienceSelectorTypeData) CollectionsKt.getOrNull(model.getExperienceTypeDatas(), tab.g());
                    onExperienceTabSelected.invoke(experienceSelectorTypeData2 != null ? experienceSelectorTypeData2.getType() : null);
                }

                public void onTabUnselected(TabLayout.f tab) {
                    Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                }
            });
        }

        @NotNull
        public final OrionExperienceTypeSelectorLayoutBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionExperienceTypeSelectorLayoutBinding orionExperienceTypeSelectorLayoutBindingInflate = OrionExperienceTypeSelectorLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionExperienceTypeSelectorLayoutBindingInflate, "inflate(...)");
        return new ViewHolder(orionExperienceTypeSelectorLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
