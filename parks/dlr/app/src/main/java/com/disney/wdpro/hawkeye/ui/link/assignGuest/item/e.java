package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.hyperion.group.selection_rules.MADefaultRadioButtonSelectionRules;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import gu.i;
import gu.j;
import gu.q;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JB\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001c\u0012\b\b\u000f\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b \u0010!Jz\u0010*\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0#0(j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0#`)2\u0006\u0010\"\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\u001d0\u001b2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001c\u0012\b\b\u000f\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001d0\u001bH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "Ltq/b;", "Ler/a;", "contentRepository", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Ltq/b;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "content", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "f", "(Ler/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "", hy.c.GUEST_ID, f0.NAME_PROPERTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guestAvatar", "", "isChecked", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "e", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Z)Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "Lwq/e;", "ctaContent", "Lyq/a;", "destination", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "onAddGuestClicked", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "c", "(Lwq/e;Lyq/a;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "guestSelectionScreenContent", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "guestList", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "onSelectionChanged", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ler/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Ler/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeWDWAssignGuestAdapterViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeWDWAssignGuestAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/item/HawkeyeWDWAssignGuestAdapterViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n1563#2:156\n1634#2,3:157\n*S KotlinDebug\n*F\n+ 1 HawkeyeWDWAssignGuestAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/item/HawkeyeWDWAssignGuestAdapterViewTypeFactory\n*L\n61#1:156\n61#1:157,3\n*E\n"})
public final class e implements com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a {
    public static final int $stable = 8;

    @Nullable
    private final er.a content;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/link/assignGuest/item/e$a", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "radioIconData", "", "onCheckChanged", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements MAHyperionRadioGroup.MAOnCheckedChangeListener {
        final /* synthetic */ Function1<MAHyperionRadioIconButton.RadioIconData, Unit> $onSelectionChanged;

        a(Function1<? super MAHyperionRadioIconButton.RadioIconData, Unit> function1) {
            this.$onSelectionChanged = function1;
        }

        public void onCheckChanged(MAHyperionRadioIconButton.RadioIconData radioIconData) {
            this.$onSelectionChanged.invoke(radioIconData);
        }
    }

    @Inject
    public e(@NotNull tq.b<er.a> bVar, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.content = (er.a) ResultKt.getData(bVar.getContent());
    }

    private final MADiffUtilAdapterItem c(wq.e ctaContent, final yq.a destination, final Function1<? super yq.a, Unit> onAddGuestClicked) {
        MAAssetType mAAssetTypeC = ctaContent.c();
        TextWithAccessibility textWithAccessibilityD = ctaContent.d();
        int i = i.ma_16dp;
        int i2 = i.dimen_10;
        return new MAAddAGuestDelegateAdapter.Model(mAAssetTypeC, textWithAccessibilityD, new ViewMargins(i, i2, i, i2), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignGuest.item.d
            public final Object invoke() {
                return e.d(onAddGuestClicked, destination);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function1 function1, yq.a aVar) {
        function1.invoke(aVar);
        return Unit.INSTANCE;
    }

    private final MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig e(MAAssetTypeRendererFactory rendererFactory, String guestId, String name, MAAssetType guestAvatar, boolean isChecked) {
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeGuestNameFont), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        if (guestAvatar == null) {
            guestAvatar = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(j.logo_disney_account, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        return new MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig(guestId, mATextStyleConfig, (MATextStyleConfig) null, guestAvatar, new MAAssetView.MAAssetViewConfig(rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(60.0f), isChecked, new MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig.Padding(DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(4), DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(0)));
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType f(er.a content) {
        SpannableString spannableStringA = content.j().a();
        MADisplayMessageDelegateAdapter.MessageType messageType = MADisplayMessageDelegateAdapter.MessageType.SPANNABLE_STRING;
        int i = q.TWDCFont_Light_C2_HawkeyeCoolGray700;
        int i2 = i.margin_normal;
        ViewMargins viewMargins = new ViewMargins(i2, i.margin_large, i2, i2);
        MADisplayMessageDelegateAdapter.ClickableConfig clickableConfig = new MADisplayMessageDelegateAdapter.ClickableConfig(0);
        MAAccessibleViewType.Button button = MAAccessibleViewType.Button.INSTANCE;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType((String) null, Float.valueOf(12.0f), i, 2, viewMargins, messageType, (String) null, spannableStringA, clickableConfig, new MADimensionSpec.MADimensionInDp(3.0f), button, 65, (DefaultConstructorMarker) null);
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignGuest.item.a
    @NotNull
    public Result<List<MADiffUtilAdapterItem>> a(@NotNull er.a guestSelectionScreenContent, @NotNull List<HawkeyeAssignableGuestsInfo.Guest> guestList, @NotNull Function1<? super MAHyperionRadioIconButton.RadioIconData, Unit> onSelectionChanged, @NotNull Function1<? super yq.a, Unit> onAddGuestClicked) {
        Intrinsics.checkNotNullParameter(guestSelectionScreenContent, "guestSelectionScreenContent");
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(onAddGuestClicked, "onAddGuestClicked");
        if (this.content == null) {
            return new Result.Failure(new IllegalStateException("No CMS content was found"));
        }
        ArrayList arrayList = new ArrayList();
        List<HawkeyeAssignableGuestsInfo.Guest> list = guestList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HawkeyeAssignableGuestsInfo.Guest guest : list) {
            e eVar = this;
            arrayList2.add(eVar.e(this.rendererFactory, guest.d(), guest.c(), guest.a(), guest.g()));
            this = eVar;
        }
        e eVar2 = this;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(16));
        Unit unit = Unit.INSTANCE;
        arrayList.add(new MARadioButtonGroupDelegateAdapter.Model(new MAHyperionRadioGroup.MAHyperionRadioGroupConfig(arrayList2, (MADefaultRadioButtonSelectionRules) null, (MAHyperionRadioGroupAccessibilityHelper) null, new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams), 6, (DefaultConstructorMarker) null), new a(onSelectionChanged), true));
        yq.a aVarA = eVar2.content.a().a();
        if (aVarA != null) {
            arrayList.add(eVar2.c(eVar2.content.a().b(), aVarA, onAddGuestClicked));
        }
        arrayList.add(eVar2.f(eVar2.content));
        return new Result.Success(CollectionsKt.toList(arrayList));
    }
}
