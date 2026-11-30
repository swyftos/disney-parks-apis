package com.disney.wdpro.tangram_ui.cold_knowledge;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.util.annimations.RotateProvider;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.AnimationType;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.CardData;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.ColdKnowledgeViewDate;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.KnowledgeCustomer;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.QuestionCustomer;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.ShowType;
import com.disney.wdpro.tangram_ui.databinding.ViewColdKnowledCardBinding;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.material.transition.MaterialFadeThrough;
import com.google.android.material.transition.ScaleProvider;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.Iterator;
import java.util.List;
import jp.wasabeef.glide.transformations.ColorFilterTransformation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/ColdKnowledgeHelper;", "", "<init>", "()V", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColdKnowledgeHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\nH\u0002J$\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007J\u0012\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\fH\u0007J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007J'\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0007J<\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.H\u0002¨\u0006/"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/ColdKnowledgeHelper$Companion;", "", "<init>", "()V", "refreshItems", "", "parent", "Landroid/view/ViewGroup;", "dataList", "", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/CardData;", "showType", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ShowType;", "getBitmapTransFormationList", "", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "cardData", "switchTypeWithTransition", "card", "currentShowType", "animationType", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/AnimationType;", "getChangeTransition", "Landroidx/transition/Transition;", "switchType", "judgeAnimationType", "chooseIndex", "", "optionIndex", "judgeShowType", "selectedIndex", "answerIndex", "(Ljava/lang/Integer;II)Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ShowType;", "segmentToViewData", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ColdKnowledgeViewDate;", "segmentBean", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getCommonList", "optionA", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "optionB", "firstIsRight", "", "isFirst", "knowledgeInfo", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/KnowledgeCustomer;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnimationType.values().length];
                try {
                    iArr[AnimationType.FLIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnimationType.FADE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<Transformation<Bitmap>> getBitmapTransFormationList(CardData cardData) {
            List<Transformation<Bitmap>> listMutableListOf = CollectionsKt.mutableListOf(new CenterCrop());
            if (cardData.getBlurred()) {
                listMutableListOf.add(new ColorFilterTransformation(Color.parseColor("#D9000000")));
            }
            if (cardData.getRoundingRadius() > 0) {
                listMutableListOf.add(new RoundedCorners((int) ViewExtensionKt.getToPx(Integer.valueOf(cardData.getRoundingRadius()))));
            }
            return listMutableListOf;
        }

        public static /* synthetic */ Transition getChangeTransition$default(Companion companion, AnimationType animationType, int i, Object obj) {
            if ((i & 1) != 0) {
                animationType = AnimationType.FLIP;
            }
            return companion.getChangeTransition(animationType);
        }

        private final List<CardData> getCommonList(BaseData optionA, BaseData optionB, boolean firstIsRight, boolean isFirst, KnowledgeCustomer knowledgeInfo) {
            BaseData baseData;
            String subTitle;
            BaseData baseData2;
            String title;
            BaseData baseData3;
            String subTitle2;
            BaseData baseData4;
            String title2;
            BaseData baseData5 = isFirst ? optionA : optionB;
            ShowType showType = ShowType.COVER;
            String image = baseData5.getImage();
            String title3 = baseData5.getTitle();
            String str = title3 == null ? "" : title3;
            String subTitle3 = baseData5.getSubTitle();
            CardData cardData = new CardData(showType, image, null, str, subTitle3 == null ? "" : subTitle3, 0, true, 36, null);
            CardData cardData2 = new CardData(ShowType.ORIGINAL, baseData5.getImage(), null, null, null, 0, false, 60, null);
            ShowType showType2 = !firstIsRight ? ShowType.MISTAKE_TIPS : ShowType.CORRECT_TIPS;
            List<BaseData> subItems = optionA.getSubItems();
            String str2 = (subItems == null || (baseData4 = (BaseData) CollectionsKt.getOrNull(subItems, 0)) == null || (title2 = baseData4.getTitle()) == null) ? "" : title2;
            String correctImage = null;
            String correctImage2 = (firstIsRight && knowledgeInfo != null) ? knowledgeInfo.getCorrectImage() : null;
            List<BaseData> subItems2 = optionA.getSubItems();
            CardData cardData3 = new CardData(showType2, correctImage2, null, str2, (subItems2 == null || (baseData3 = (BaseData) CollectionsKt.getOrNull(subItems2, 0)) == null || (subTitle2 = baseData3.getSubTitle()) == null) ? "" : subTitle2, 0, false, 36, null);
            ShowType showType3 = firstIsRight ? ShowType.MISTAKE_TIPS : ShowType.CORRECT_TIPS;
            List<BaseData> subItems3 = optionB.getSubItems();
            String str3 = (subItems3 == null || (baseData2 = (BaseData) CollectionsKt.getOrNull(subItems3, 0)) == null || (title = baseData2.getTitle()) == null) ? "" : title;
            if (!firstIsRight && knowledgeInfo != null) {
                correctImage = knowledgeInfo.getCorrectImage();
            }
            String str4 = correctImage;
            List<BaseData> subItems4 = optionB.getSubItems();
            return CollectionsKt.mutableListOf(cardData, cardData2, cardData3, new CardData(showType3, str4, null, str3, (subItems4 == null || (baseData = (BaseData) CollectionsKt.getOrNull(subItems4, 0)) == null || (subTitle = baseData.getSubTitle()) == null) ? "" : subTitle, 0, false, 36, null));
        }

        static /* synthetic */ List getCommonList$default(Companion companion, BaseData baseData, BaseData baseData2, boolean z, boolean z2, KnowledgeCustomer knowledgeCustomer, int i, Object obj) {
            if ((i & 8) != 0) {
                z2 = true;
            }
            boolean z3 = z2;
            if ((i & 16) != 0) {
                knowledgeCustomer = null;
            }
            return companion.getCommonList(baseData, baseData2, z, z3, knowledgeCustomer);
        }

        public static /* synthetic */ void switchTypeWithTransition$default(Companion companion, ViewGroup viewGroup, ShowType showType, AnimationType animationType, int i, Object obj) {
            if ((i & 2) != 0) {
                showType = ShowType.COVER;
            }
            if ((i & 4) != 0) {
                animationType = AnimationType.FLIP;
            }
            companion.switchTypeWithTransition(viewGroup, showType, animationType);
        }

        public final Transition getChangeTransition(AnimationType animationType) {
            Intrinsics.checkNotNullParameter(animationType, "animationType");
            int i = WhenMappings.$EnumSwitchMapping$0[animationType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                MaterialFadeThrough materialFadeThrough = new MaterialFadeThrough();
                VisibilityAnimatorProvider secondaryAnimatorProvider = materialFadeThrough.getSecondaryAnimatorProvider();
                ScaleProvider scaleProvider = secondaryAnimatorProvider instanceof ScaleProvider ? (ScaleProvider) secondaryAnimatorProvider : null;
                if (scaleProvider != null) {
                    scaleProvider.setOutgoingStartScale(1.0f);
                    scaleProvider.setOutgoingEndScale(0.8f);
                    scaleProvider.setIncomingStartScale(0.8f);
                    scaleProvider.setIncomingEndScale(1.0f);
                }
                materialFadeThrough.setDuration(1000L);
                return materialFadeThrough;
            }
            MaterialFadeThrough materialFadeThrough2 = new MaterialFadeThrough();
            RotateProvider rotateProvider = new RotateProvider(false, 1, null);
            rotateProvider.setVerticalRotate(true);
            materialFadeThrough2.setSecondaryAnimatorProvider(rotateProvider);
            ScaleProvider scaleProvider2 = new ScaleProvider();
            scaleProvider2.setOutgoingStartScale(1.0f);
            scaleProvider2.setOutgoingEndScale(0.5f);
            scaleProvider2.setIncomingStartScale(0.5f);
            scaleProvider2.setIncomingEndScale(1.0f);
            materialFadeThrough2.addAdditionalAnimatorProvider(scaleProvider2);
            materialFadeThrough2.setDuration(1000L);
            return materialFadeThrough2;
        }

        public final AnimationType judgeAnimationType(int chooseIndex, int optionIndex) {
            return chooseIndex == optionIndex ? AnimationType.FADE : AnimationType.FLIP;
        }

        public final ShowType judgeShowType(Integer selectedIndex, int answerIndex, int optionIndex) {
            if (selectedIndex == null) {
                return ShowType.COVER;
            }
            if (selectedIndex.intValue() == optionIndex) {
                return ShowType.ORIGINAL;
            }
            return selectedIndex.intValue() == answerIndex ? ShowType.CORRECT_TIPS : ShowType.MISTAKE_TIPS;
        }

        public final void refreshItems(ViewGroup parent, List<CardData> dataList, ShowType showType) {
            ViewColdKnowledCardBinding viewColdKnowledCardBinding;
            int i;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(showType, "showType");
            parent.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            int i2 = 0;
            for (Object obj : dataList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CardData cardData = (CardData) obj;
                ViewColdKnowledCardBinding viewColdKnowledCardBindingBind = i2 < parent.getChildCount() ? ViewColdKnowledCardBinding.bind(parent.getChildAt(i2)) : ViewColdKnowledCardBinding.inflate(layoutInflaterFrom);
                Intrinsics.checkNotNull(viewColdKnowledCardBindingBind);
                ConstraintLayout root = viewColdKnowledCardBindingBind.getRoot();
                Intrinsics.checkNotNull(root);
                root.setVisibility(showType != cardData.getType() ? 8 : 0);
                root.setTag(cardData.getType().toString());
                if (root.getVisibility() == 0) {
                    root.bringToFront();
                }
                RoundedConnerConstraintLayout roundedConnerConstraintLayout = viewColdKnowledCardBindingBind.roundedConstraintLayout;
                Style.Companion companion = Style.INSTANCE;
                roundedConnerConstraintLayout.setRound(companion.dp2px(12.0d));
                if (TextUtils.isEmpty(cardData.getUri())) {
                    String backgroundColor = cardData.getBackgroundColor();
                    ColorDrawable colorDrawable = backgroundColor != null ? new ColorDrawable(Color.parseColor(backgroundColor)) : null;
                    AppCompatImageView appCompatImageView = viewColdKnowledCardBindingBind.image;
                    Glide.with(appCompatImageView).load((Drawable) colorDrawable).transform(new MultiTransformation(ColdKnowledgeHelper.INSTANCE.getBitmapTransFormationList(cardData))).into(appCompatImageView);
                    Intrinsics.checkNotNull(appCompatImageView);
                } else {
                    AppCompatImageView image = viewColdKnowledCardBindingBind.image;
                    Intrinsics.checkNotNullExpressionValue(image, "image");
                    GlideUtilKt.loadUriWithDisneyStyle(image, cardData.getUri(), new MultiTransformation(ColdKnowledgeHelper.INSTANCE.getBitmapTransFormationList(cardData)));
                }
                MaterialTextView materialTextView = viewColdKnowledCardBindingBind.title;
                materialTextView.setText(cardData.getTitle());
                Intrinsics.checkNotNull(materialTextView);
                materialTextView.setVisibility(StringsKt.isBlank(cardData.getTitle()) ? 8 : 0);
                MaterialTextView materialTextView2 = viewColdKnowledCardBindingBind.desc;
                materialTextView2.setText(cardData.getSubTitle());
                if (cardData.getType() == ShowType.COVER) {
                    materialTextView2.setSingleLine(true);
                    materialTextView2.setGravity(17);
                    viewColdKnowledCardBinding = viewColdKnowledCardBindingBind;
                    i = 0;
                } else {
                    viewColdKnowledCardBinding = viewColdKnowledCardBindingBind;
                    if (materialTextView2.getPaint().measureText(cardData.getSubTitle() + "......") > TangramUtils.INSTANCE.getItemWidth(2, companion.dp2px(88.0d)) * ((double) 2)) {
                        i = 0;
                        materialTextView2.setGravity(0);
                    } else {
                        i = 0;
                        materialTextView2.setGravity(17);
                    }
                }
                Intrinsics.checkNotNull(materialTextView2);
                materialTextView2.setVisibility(StringsKt.isBlank(cardData.getSubTitle()) ? 8 : i);
                parent.addView(viewColdKnowledCardBinding.getRoot());
                i2 = i3;
            }
            int childCount = parent.getChildCount();
            for (int size = dataList.size(); size < childCount; size++) {
                parent.getChildAt(size).setTag(ShowType.UNKNOWN);
            }
        }

        public final ColdKnowledgeViewDate segmentToViewData(SegmentBean segmentBean) {
            BaseData baseData;
            List<BaseData> subItems;
            BaseData baseData2;
            List<BaseData> subItems2;
            BaseData baseData3;
            String string;
            Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
            JsonElement customDataJsonElement = segmentBean.getCustomDataJsonElement();
            KnowledgeCustomer knowledgeCustomer = (KnowledgeCustomer) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), KnowledgeCustomer.class));
            List<BaseData> items = segmentBean.getItems();
            if (items == null || (baseData = (BaseData) CollectionsKt.getOrNull(items, 0)) == null || (subItems = baseData.getSubItems()) == null || (baseData2 = (BaseData) CollectionsKt.getOrNull(subItems, 0)) == null || (subItems2 = baseData.getSubItems()) == null || (baseData3 = (BaseData) CollectionsKt.getOrNull(subItems2, 1)) == null) {
                return null;
            }
            Gson gson = TangramUtils.gson;
            JsonElement customDataJsonElement2 = baseData.getCustomDataJsonElement();
            if (customDataJsonElement2 == null || (string = customDataJsonElement2.toString()) == null) {
                string = "{}";
            }
            boolean zAreEqual = Intrinsics.areEqual(((QuestionCustomer) gson.fromJson(string, QuestionCustomer.class)).getAnswer(), baseData2.getId());
            List<CardData> commonList = getCommonList(baseData2, baseData3, zAreEqual, true, knowledgeCustomer);
            List<CardData> commonList2 = getCommonList(baseData2, baseData3, zAreEqual, false, knowledgeCustomer);
            String title = baseData.getTitle();
            if (title == null) {
                title = "";
            }
            return new ColdKnowledgeViewDate(title, !zAreEqual ? 1 : 0, null, segmentBean.getBackground(), CollectionsKt.listOf((Object[]) new List[]{commonList, commonList2}), 4, null);
        }

        public final void switchType(ViewGroup parent, ShowType currentShowType) {
            String string;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(currentShowType, "currentShowType");
            for (View view : ViewGroupKt.getChildren(parent)) {
                Object tag = view.getTag();
                if (tag == null || (string = tag.toString()) == null) {
                    string = ShowType.UNKNOWN.toString();
                }
                view.setVisibility(ShowType.valueOf(string) != currentShowType ? 8 : 0);
                if (view.getVisibility() == 0) {
                    view.bringToFront();
                }
            }
        }

        public final void switchTypeWithTransition(ViewGroup card, ShowType currentShowType, AnimationType animationType) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(currentShowType, "currentShowType");
            Intrinsics.checkNotNullParameter(animationType, "animationType");
            Transition changeTransition = getChangeTransition(animationType);
            Iterator it = ViewGroupKt.getChildren(card).iterator();
            while (it.hasNext()) {
                changeTransition.addTarget((View) it.next());
            }
            TransitionManager.beginDelayedTransition(card, changeTransition);
            switchType(card, currentShowType);
        }
    }

    public static final Transition getChangeTransition(AnimationType animationType) {
        return INSTANCE.getChangeTransition(animationType);
    }

    public static final AnimationType judgeAnimationType(int i, int i2) {
        return INSTANCE.judgeAnimationType(i, i2);
    }

    public static final ShowType judgeShowType(Integer num, int i, int i2) {
        return INSTANCE.judgeShowType(num, i, i2);
    }

    public static final void refreshItems(ViewGroup viewGroup, List<CardData> list, ShowType showType) {
        INSTANCE.refreshItems(viewGroup, list, showType);
    }

    public static final ColdKnowledgeViewDate segmentToViewData(SegmentBean segmentBean) {
        return INSTANCE.segmentToViewData(segmentBean);
    }

    public static final void switchType(ViewGroup viewGroup, ShowType showType) {
        INSTANCE.switchType(viewGroup, showType);
    }

    public static final void switchTypeWithTransition(ViewGroup viewGroup, ShowType showType, AnimationType animationType) {
        INSTANCE.switchTypeWithTransition(viewGroup, showType, animationType);
    }
}
