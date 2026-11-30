package com.disney.wdpro.hawkeye.ui.link.assignAdmission.item;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.hyperion.group.selection_rules.MADefaultRadioButtonSelectionRules;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 JC\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'JW\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010(\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00032\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107¨\u00068"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/e;", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/g;", "Lhr/b;", "Lrr/a;", "contentRepository", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lhr/b;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "currentlyAssignedAdmission", "assignableGuestsSelectionScreenContent", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "m", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Lrr/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "content", ParkReservationModuleDTO.GUEST_KEY, "", "selectedAssignableGuest", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "n", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lrr/a;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Z)Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;", "ticketType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "o", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;Lrr/a;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lkotlin/Function0;", "", "ctaEventHandler", "", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "assignableGuestsList", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "onCheckedChangeListener", "b", "(Ljava/util/List;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "d", "(Lrr/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isReassign", "temporalAdmissionsList", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", "screenContent", "primaryCtaEventHandler", "secondaryCtaEventHandler", "a", "(ZLjava/util/List;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Lrr/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "getCurrentlyAssignedAdmission", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "setCurrentlyAssignedAdmission", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;)V", "Lrr/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionAdapterViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/HawkeyeAssignAdmissionAdapterViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,266:1\n1563#2:267\n1634#2,3:268\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssignAdmissionAdapterViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/assignAdmission/item/HawkeyeAssignAdmissionAdapterViewTypeFactory\n*L\n116#1:267\n116#1:268,3\n*E\n"})
public final class e implements g {
    public static final int $stable = 8;

    @Nullable
    private final rr.a content;

    @Nullable
    private HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeAssignableGuestsInfo.c.values().length];
            try {
                iArr[HawkeyeAssignableGuestsInfo.c.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeAssignableGuestsInfo.c.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeAssignableGuestsInfo.c.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeAssignableGuestsInfo.c.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public e(@NotNull hr.b<rr.a> bVar, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.content = (rr.a) ResultKt.getData(bVar.getContent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MADiffUtilAdapterItem m(HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission, rr.a assignableGuestsSelectionScreenContent) throws NoWhenBranchMatchedException {
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(currentlyAssignedAdmission.c(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeAssignToGuestHeader), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility(currentlyAssignedAdmission.e(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeAssignToGuestDescription), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        MAAssetType mAAssetTypeO = o(currentlyAssignedAdmission.f(), assignableGuestsSelectionScreenContent);
        return new j.Model(mATextStyleConfig, mATextStyleConfig2, new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null), new j.AccessibilityConfig(true), mAAssetTypeO, new MADimensionSpec.MADimensionInDp(40.0f));
    }

    private final MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig n(MAAssetTypeRendererFactory rendererFactory, rr.a content, HawkeyeAssignableGuestsInfo.Guest guest, boolean selectedAssignableGuest) {
        return new MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig(guest.d(), new MATextStyleConfig(new TextWithAccessibility(guest.c(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeAssignToAdmissionLineTitle), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility(guest.e(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeAssignToAdmissionLineDescription), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), o(guest.f(), content), new MAAssetView.MAAssetViewConfig(rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(37.0f), selectedAssignableGuest, new MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig.Padding(DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(20)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MAAssetType o(HawkeyeAssignableGuestsInfo.c ticketType, rr.a content) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[ticketType.ordinal()];
        if (i == 1) {
            return content.n();
        }
        if (i == 2) {
            return content.g();
        }
        if (i == 3 || i == 4) {
            return content.m();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g
    @NotNull
    public List<MADiffUtilAdapterItem> a(boolean isReassign, @NotNull List<HawkeyeAssignableGuestsInfo.Guest> temporalAdmissionsList, @NotNull HawkeyeAssignAdmissionActivity.b flowType, @NotNull rr.a screenContent, @NotNull final Function0<Unit> primaryCtaEventHandler, @NotNull final Function0<Unit> secondaryCtaEventHandler) {
        Intrinsics.checkNotNullParameter(temporalAdmissionsList, "temporalAdmissionsList");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(primaryCtaEventHandler, "primaryCtaEventHandler");
        Intrinsics.checkNotNullParameter(secondaryCtaEventHandler, "secondaryCtaEventHandler");
        TextWithAccessibility textWithAccessibilityB = isReassign ? screenContent.h().b() : screenContent.h().a();
        int i = tu.i.button_height;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.b
            public final Object invoke() {
                return e.i(primaryCtaEventHandler);
            }
        };
        HyperionButton.b bVar = HyperionButton.b.PRIMARY;
        int i2 = tu.i.margin_normal;
        int i3 = tu.i.hawkeye_assign_guest_continue_btn_padding_top;
        HawkeyeAssignAdmissionActivity.b bVar2 = HawkeyeAssignAdmissionActivity.b.LINKING;
        List<MADiffUtilAdapterItem> listMutableListOf = CollectionsKt.mutableListOf(new MAHyperionButtonDelegateAdapter.Model[]{new MAHyperionButtonDelegateAdapter.Model(textWithAccessibilityB, i, function0, bVar, new ViewMargins(i2, i3, i2, flowType == bVar2 ? tu.i.no_margin : tu.i.hawkeye_assign_guest_continue_btn_padding_bottom), !temporalAdmissionsList.isEmpty())});
        if (flowType == bVar2) {
            TextWithAccessibility textWithAccessibilityL = screenContent.l();
            int i4 = tu.i.button_height;
            Function0 function1 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.c
                public final Object invoke() {
                    return e.j(secondaryCtaEventHandler);
                }
            };
            HyperionButton.b bVar3 = HyperionButton.b.SECONDARY;
            int i5 = tu.i.margin_normal;
            listMutableListOf.add(new MAHyperionButtonDelegateAdapter.Model(textWithAccessibilityL, i4, function1, bVar3, new ViewMargins(i5, tu.i.hawkeye_assign_guest_continue_btn_padding_top, i5, tu.i.hawkeye_assign_guest_continue_btn_padding_bottom), false, 32, (DefaultConstructorMarker) null));
        }
        return listMutableListOf;
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g
    @NotNull
    public List<MADiffUtilAdapterItem> b(@NotNull List<HawkeyeAssignableGuestsInfo.Guest> assignableGuestsList, @Nullable HawkeyeAssignableGuestsInfo.Guest selectedAssignableGuest, @NotNull MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckedChangeListener, @NotNull final Function0<Unit> ctaEventHandler) {
        TextWithAccessibility textWithAccessibility;
        TextWithAccessibility textWithAccessibility2;
        List<HawkeyeAssignableGuestsInfo.Guest> listMinus;
        List<HawkeyeAssignableGuestsInfo.Guest> list = assignableGuestsList;
        Intrinsics.checkNotNullParameter(list, "assignableGuestsList");
        Intrinsics.checkNotNullParameter(onCheckedChangeListener, "onCheckedChangeListener");
        Intrinsics.checkNotNullParameter(ctaEventHandler, "ctaEventHandler");
        if (this.content == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        HawkeyeAssignableGuestsInfo.Guest guest = this.currentlyAssignedAdmission;
        if (guest != null && (listMinus = CollectionsKt.minus(list, guest)) != null) {
            list = listMinus;
        }
        List<HawkeyeAssignableGuestsInfo.Guest> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            HawkeyeAssignableGuestsInfo.Guest guest2 = (HawkeyeAssignableGuestsInfo.Guest) it.next();
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
            rr.a aVar = this.content;
            if (selectedAssignableGuest == null || !Intrinsics.areEqual(selectedAssignableGuest, guest2)) {
                z = false;
            }
            arrayList2.add(n(mAAssetTypeRendererFactory, aVar, guest2, z));
        }
        MADefaultRadioButtonSelectionRules.SelectFirstAvailable selectFirstAvailable = MADefaultRadioButtonSelectionRules.SelectFirstAvailable.INSTANCE;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(0), DpPxHelperExtensionsKt.getDp(16), DpPxHelperExtensionsKt.getDp(0));
        Unit unit = Unit.INSTANCE;
        MARadioButtonGroupDelegateAdapter.Model model = new MARadioButtonGroupDelegateAdapter.Model(new MAHyperionRadioGroup.MAHyperionRadioGroupConfig(arrayList2, selectFirstAvailable, (MAHyperionRadioGroupAccessibilityHelper) null, new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams), 4, (DefaultConstructorMarker) null), onCheckedChangeListener, true);
        if (this.currentlyAssignedAdmission == null) {
            textWithAccessibility = new TextWithAccessibility(this.content.a().getHeaderTitle().getText(), (String) null, 2, (DefaultConstructorMarker) null);
            textWithAccessibility2 = new TextWithAccessibility(this.content.a().a().getText(), (String) null, 2, (DefaultConstructorMarker) null);
        } else {
            textWithAccessibility = new TextWithAccessibility(this.content.i().getHeaderTitle().getText(), (String) null, 2, (DefaultConstructorMarker) null);
            textWithAccessibility2 = new TextWithAccessibility(this.content.i().a().getText(), (String) null, 2, (DefaultConstructorMarker) null);
        }
        MATitleWithMessageDelegateAdapter.Model model2 = new MATitleWithMessageDelegateAdapter.Model(new MATextStyleConfig(textWithAccessibility, Integer.valueOf(q.HawkeyeAssignToGuestHeader), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(textWithAccessibility2, Integer.valueOf(q.HawkeyeAssignToGuestDescription), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATitleWithMessageDelegateAdapter.AccessibilityConfig(false, false, 2, (DefaultConstructorMarker) null));
        MAAssetType mAAssetTypeC = this.content.e().b().c();
        TextWithAccessibility textWithAccessibilityD = this.content.e().b().d();
        int i = tu.i.margin_normal;
        int i2 = tu.i.margin_xlarge;
        MAAddAGuestDelegateAdapter.Model model3 = new MAAddAGuestDelegateAdapter.Model(mAAssetTypeC, textWithAccessibilityD, new ViewMargins(i, i2, i, i2), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.a
            public final Object invoke() {
                return e.k(ctaEventHandler);
            }
        });
        arrayList.add(model2);
        arrayList.add(model);
        int i3 = tu.i.margin_normal;
        int i4 = tu.i.no_margin;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i3, i4, i3, i4), Integer.valueOf(tu.h.linking_divider), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
        arrayList.add(model3);
        return arrayList;
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g
    @NotNull
    public List<MADiffUtilAdapterItem> c(@Nullable HawkeyeAssignableGuestsInfo.Guest currentlyAssignedAdmission, @NotNull final Function0<Unit> ctaEventHandler) {
        Intrinsics.checkNotNullParameter(ctaEventHandler, "ctaEventHandler");
        if (this.content == null || currentlyAssignedAdmission == null) {
            return CollectionsKt.emptyList();
        }
        this.currentlyAssignedAdmission = currentlyAssignedAdmission;
        ArrayList arrayList = new ArrayList();
        i.Model model = new i.Model(new MATextStyleConfig(new TextWithAccessibility(this.content.i().b().getText(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(q.HawkeyeAssignToGuestHeader), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new i.AccessibilityConfig(true));
        MAAssetType mAAssetTypeC = this.content.k().b().c();
        TextWithAccessibility textWithAccessibilityD = this.content.k().b().d();
        int i = tu.i.ma_16dp;
        MAAddAGuestDelegateAdapter.Model model2 = new MAAddAGuestDelegateAdapter.Model(mAAssetTypeC, textWithAccessibilityD, new ViewMargins(i, i, i, i), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.d
            public final Object invoke() {
                return e.l(ctaEventHandler);
            }
        });
        arrayList.add(model);
        arrayList.add(m(currentlyAssignedAdmission, this.content));
        arrayList.add(model2);
        int i2 = tu.i.no_margin;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i2, i2, i2, i2), Integer.valueOf(tu.h.linking_divider), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
        return arrayList;
    }

    @Override // com.disney.wdpro.hawkeye.ui.link.assignAdmission.item.g
    @NotNull
    public MADiffUtilAdapterItem d(@NotNull rr.a assignableGuestsSelectionScreenContent) {
        Intrinsics.checkNotNullParameter(assignableGuestsSelectionScreenContent, "assignableGuestsSelectionScreenContent");
        return new h.Model(new MATextStyleConfig(assignableGuestsSelectionScreenContent.c().b(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), assignableGuestsSelectionScreenContent.c().c());
    }
}
