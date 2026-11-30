package com.disney.wdpro.hawkeye.ui.link.assignGuest.item;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import gu.i;
import gu.j;
import gu.q;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJz\u0010\u001e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000f0\u001bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000f`\u001d2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00140\u00122!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/b;", "Lcom/disney/wdpro/hawkeye/ui/link/assignGuest/item/a;", "Ltq/b;", "Ler/a;", "contentRepository", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "containerConfigFactory", "<init>", "(Ltq/b;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;)V", "content", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "b", "(Ler/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "c", "guestSelectionScreenContent", "", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "guestList", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "", "onSelectionChanged", "Lyq/a;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "destination", "onAddGuestClicked", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ler/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "Ler/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeDLRAssignGuestAdapterViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDLRAssignGuestAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/item/HawkeyeDLRAssignGuestAdapterViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1869#2,2:96\n*S KotlinDebug\n*F\n+ 1 HawkeyeDLRAssignGuestAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignGuest/item/HawkeyeDLRAssignGuestAdapterViewTypeFactory\n*L\n50#1:96,2\n*E\n"})
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @Nullable
    private final er.a content;

    @Inject
    public b(@NotNull tq.b<er.a> bVar, @NotNull MAContainerConfigFactory mAContainerConfigFactory) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        this.containerConfigFactory = mAContainerConfigFactory;
        this.content = (er.a) ResultKt.getData(bVar.getContent());
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType b(er.a content) {
        SpannableString spannableStringA = content.j().a();
        MADisplayMessageDelegateAdapter.MessageType messageType = MADisplayMessageDelegateAdapter.MessageType.SPANNABLE_STRING;
        int i = q.TWDCFont_Light_C2_HawkeyeCoolGray700;
        int i2 = i.margin_normal;
        ViewMargins viewMargins = new ViewMargins(i2, i.margin_large, i2, i2);
        MADisplayMessageDelegateAdapter.ClickableConfig clickableConfig = new MADisplayMessageDelegateAdapter.ClickableConfig(0);
        MAAccessibleViewType.Button button = MAAccessibleViewType.Button.INSTANCE;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType((String) null, Float.valueOf(12.0f), i, 2, viewMargins, messageType, (String) null, spannableStringA, clickableConfig, new MADimensionSpec.MADimensionInDp(3.0f), button, 65, (DefaultConstructorMarker) null);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType c(er.a content) {
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(content.h().getText(), Float.valueOf(14.0f), q.TWDCFont_Light_B3_HawkeyeSlate900, 0, (ViewMargins) null, (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionInDp(3.0f), (MAAccessibleViewType) null, 1528, (DefaultConstructorMarker) null);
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
        for (HawkeyeAssignableGuestsInfo.Guest guest : guestList) {
            MAAssetType.MAImageAsset mAImageAssetA = guest.a();
            if (mAImageAssetA == null) {
                mAImageAssetA = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(j.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
            MAImageConfig mAImageConfig = MAImageConfigKt.getMAImageConfig(mAImageAssetA, false);
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            arrayList.add(new MAImageWithMessageDelegateAdapter.Model(mAImageConfig, new MATextStyleConfig(companion.toAccessibilityText(guest.c(), guest.c()), Integer.valueOf(q.HawkeyeGuestNameFont), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), MAContainerConfigFactory.create$default(this.containerConfigFactory, companion.toAccessibilityText(guest.c(), guest.c()), (MAPadding) null, 0, false, (Drawable) null, 30, (Object) null)));
        }
        arrayList.add(c(this.content));
        arrayList.add(b(this.content));
        return new Result.Success(CollectionsKt.toList(arrayList));
    }
}
