package com.disney.wdpro.mmdp.changetheme.factory;

import com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.mmdp.changetheme.factory.MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2", f = "MmdpChangeDesignCategoryModelsFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
@SourceDebugExtension({"SMAP\nMmdpChangeDesignCategoryModelsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpChangeDesignCategoryModelsFactory.kt\ncom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1056#2:79\n1617#2,9:80\n1869#2:89\n1761#2,3:90\n774#2:93\n865#2,2:94\n1573#2:96\n1604#2,4:97\n1870#2:102\n1626#2:103\n1#3:101\n*S KotlinDebug\n*F\n+ 1 MmdpChangeDesignCategoryModelsFactory.kt\ncom/disney/wdpro/mmdp/changetheme/factory/MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2\n*L\n28#1:79\n29#1:80,9\n29#1:89\n32#1:90,3\n38#1:93\n38#1:94,2\n49#1:96\n49#1:97,4\n29#1:102\n29#1:103\n29#1:101\n*E\n"})
final class MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ThemeCategoryListDelegate.Model>>, Object> {
    final /* synthetic */ String $initialDesignId;
    final /* synthetic */ Function1<ThemeCardModel, Unit> $selectedDesignUpdateTask;
    final /* synthetic */ List<MmdpPassThemeCategory> $themeCategoryList;
    int label;
    final /* synthetic */ MmdpChangeDesignCategoryModelsFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2(List<MmdpPassThemeCategory> list, MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory, String str, Function1<? super ThemeCardModel, Unit> function1, Continuation<? super MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2> continuation) {
        super(2, continuation);
        this.$themeCategoryList = list;
        this.this$0 = mmdpChangeDesignCategoryModelsFactory;
        this.$initialDesignId = str;
        this.$selectedDesignUpdateTask = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2(this.$themeCategoryList, this.this$0, this.$initialDesignId, this.$selectedDesignUpdateTask, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z;
        List<MmdpPassTheme> themes;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<MmdpPassThemeCategory> listSortedWith = CollectionsKt.sortedWith(this.$themeCategoryList, new Comparator() { // from class: com.disney.wdpro.mmdp.changetheme.factory.MmdpChangeDesignCategoryModelsFactory$transformPassDesignCategories$2$invokeSuspend$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((MmdpPassThemeCategory) t).getRank()), Integer.valueOf(((MmdpPassThemeCategory) t2).getRank()));
            }
        });
        MmdpChangeDesignCategoryModelsFactory mmdpChangeDesignCategoryModelsFactory = this.this$0;
        String str = this.$initialDesignId;
        Function1<ThemeCardModel, Unit> function1 = this.$selectedDesignUpdateTask;
        ArrayList arrayList = new ArrayList();
        for (MmdpPassThemeCategory mmdpPassThemeCategory : listSortedWith) {
            int size = mmdpPassThemeCategory.getThemes().size();
            List<MmdpPassTheme> themes2 = mmdpPassThemeCategory.getThemes();
            if (!(themes2 instanceof Collection) || !themes2.isEmpty()) {
                Iterator<T> it = themes2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (Intrinsics.areEqual(str, ((MmdpPassTheme) it.next()).getThemeId())) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            ThemeCategoryListDelegate.Model model = null;
            if (z || mmdpPassThemeCategory.getIsActive() || mmdpChangeDesignCategoryModelsFactory.overrideIsActiveFlag) {
                if (mmdpChangeDesignCategoryModelsFactory.overrideIsActiveFlag) {
                    themes = mmdpPassThemeCategory.getThemes();
                } else {
                    List<MmdpPassTheme> themes3 = mmdpPassThemeCategory.getThemes();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : themes3) {
                        MmdpPassTheme mmdpPassTheme = (MmdpPassTheme) obj2;
                        if ((mmdpPassThemeCategory.getIsActive() || !z) ? mmdpPassTheme.isActive() || Intrinsics.areEqual(str, mmdpPassTheme.getThemeId()) : Intrinsics.areEqual(str, mmdpPassTheme.getThemeId())) {
                            arrayList2.add(obj2);
                        }
                    }
                    themes = arrayList2;
                }
                if (!themes.isEmpty()) {
                    MmdpAccessibilityText accessibilityText = mmdpPassThemeCategory.getAccessibilityText();
                    List<MmdpPassTheme> list = themes;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    int i = 0;
                    for (Object obj3 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        MmdpPassTheme mmdpPassTheme2 = (MmdpPassTheme) obj3;
                        ThemeCardModel themeCardModel = new ThemeCardModel(mmdpPassTheme2.getThemeId(), mmdpPassTheme2.getThemeAsset().getImageHolder(), mmdpChangeDesignCategoryModelsFactory.placeholderDrawable, Intrinsics.areEqual(str, mmdpPassTheme2.getThemeId()), mmdpChangeDesignCategoryModelsFactory.designContentDescriptionHandler(mmdpPassTheme2.getName().getAccessibilityText(), true, i2, size), mmdpChangeDesignCategoryModelsFactory.designContentDescriptionHandler(mmdpPassTheme2.getName().getAccessibilityText(), false, i2, size));
                        if (Intrinsics.areEqual(str, mmdpPassTheme2.getThemeId())) {
                            function1.invoke(themeCardModel);
                        }
                        arrayList3.add(themeCardModel);
                        i = i2;
                    }
                    model = new ThemeCategoryListDelegate.Model(accessibilityText, arrayList3);
                }
            }
            if (model != null) {
                arrayList.add(model);
            }
        }
        return arrayList;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<ThemeCategoryListDelegate.Model>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
