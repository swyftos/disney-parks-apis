package com.disney.wdpro.mmdp.manage.factory;

import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.DividerDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ui.ViewMargins;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import com.disney.wdpro.mmdp.manage.adapter.ManagePassesLearnMoreDelegateAdapter;
import com.disney.wdpro.mmdp.manage.adapter.MmdpYourPassesSectionHeaderAdapter;
import com.disney.wdpro.mmdp.manage.adapter.NoPassesDelegateAdapter;
import com.disney.wdpro.mmdp.manage.model.MmdpManagePassesScreenType;
import com.disney.wdpro.mmdp.manage.model.MmdpViewGooglePassesConfig;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\bH\u0002J3\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b0\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactoryImpl;", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;", "passItemFactory", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpPassItemFactory;", "<init>", "(Lcom/disney/wdpro/mmdp/manage/factory/MmdpPassItemFactory;)V", "createManagePassesViews", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenType", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "createYourPassesHeader", "yourPassesHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "seePassesInWalletBtn", "Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "createEmptyView", "managePassesScreenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "createDividerViewType", "createLearnMoreViewType", "learnMoreClickAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "Lkotlin/ParameterName;", "name", "destination", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpManagePassesViewFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpManagePassesViewFactory.kt\ncom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactoryImpl\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,103:1\n29#2:104\n*S KotlinDebug\n*F\n+ 1 MmdpManagePassesViewFactory.kt\ncom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactoryImpl\n*L\n68#1:104\n*E\n"})
public final class MmdpManagePassesViewFactoryImpl implements MmdpManagePassesViewFactory {

    @NotNull
    private final MmdpPassItemFactory passItemFactory;

    @Inject
    public MmdpManagePassesViewFactoryImpl(@NotNull MmdpPassItemFactory mmdpPassItemFactory) {
        Intrinsics.checkNotNullParameter(mmdpPassItemFactory, "passItemFactory");
        this.passItemFactory = mmdpPassItemFactory;
    }

    private final MADiffUtilAdapterItem createDividerViewType() {
        int i = R.dimen.zero_dimen;
        return new DividerDelegateAdapter.Model(new ViewMargins(i, R.dimen.margin_small, i, i));
    }

    private final MADiffUtilAdapterItem createEmptyView(MmdpManagePassesScreenContent managePassesScreenContent) {
        return new NoPassesDelegateAdapter.Model(managePassesScreenContent.getNoPassesTitleText(), managePassesScreenContent.getNoPassesMessageText());
    }

    private final MADiffUtilAdapterItem createLearnMoreViewType(final MmdpManagePassesScreenContent managePassesScreenContent, final Function1<? super MmdpLearnMoreCard.LearnMoreCardDestination, Unit> learnMoreClickAction) {
        return new ManagePassesLearnMoreDelegateAdapter.Model(managePassesScreenContent.getLearnMoreCard().getTitle(), managePassesScreenContent.getLearnMoreCard().getMessage(), managePassesScreenContent.getLearnMoreCard().getAccessibility(), managePassesScreenContent.getLearnMoreCard().getIcon(), managePassesScreenContent.getLearnMoreCard().getCtaText(), new Function0() { // from class: com.disney.wdpro.mmdp.manage.factory.a
            public final Object invoke() {
                return MmdpManagePassesViewFactoryImpl.createLearnMoreViewType$lambda$0(learnMoreClickAction, managePassesScreenContent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLearnMoreViewType$lambda$0(Function1 function1, MmdpManagePassesScreenContent mmdpManagePassesScreenContent) {
        function1.invoke(mmdpManagePassesScreenContent.getLearnMoreCard().getDestination());
        return Unit.INSTANCE;
    }

    private final MADiffUtilAdapterItem createYourPassesHeader(TextWithAccessibility yourPassesHeader, final MmdpViewGooglePassesConfig seePassesInWalletBtn) {
        return new MmdpYourPassesSectionHeaderAdapter.Model(yourPassesHeader, seePassesInWalletBtn != null ? new MmdpYourPassesSectionHeaderAdapter.Model.SeePassesInWalletCtaConfig(seePassesInWalletBtn.getContent().getText(), new Function0() { // from class: com.disney.wdpro.mmdp.manage.factory.b
            public final Object invoke() {
                return MmdpManagePassesViewFactoryImpl.createYourPassesHeader$lambda$0$0(seePassesInWalletBtn);
            }
        }) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createYourPassesHeader$lambda$0$0(MmdpViewGooglePassesConfig mmdpViewGooglePassesConfig) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(mmdpViewGooglePassesConfig.getContent().getLinkUri()))).m();
        Function1<IntentNavigationEntry, Unit> navigationAction = mmdpViewGooglePassesConfig.getNavigationAction();
        Intrinsics.checkNotNull(intentNavigationEntryM);
        navigationAction.invoke(intentNavigationEntryM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactory
    @NotNull
    public List<MADiffUtilAdapterItem> createManagePassesViews(@NotNull MmdpManagePassesScreenType screenType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        ArrayList arrayList = new ArrayList();
        arrayList.add(createLearnMoreViewType(screenType.getManagePassesScreenContent(), screenType.getLearnMoreClickAction()));
        arrayList.add(createDividerViewType());
        if (screenType instanceof MmdpManagePassesScreenType.WithPasses) {
            MmdpManagePassesScreenType.WithPasses withPasses = (MmdpManagePassesScreenType.WithPasses) screenType;
            arrayList.add(createYourPassesHeader(screenType.getManagePassesScreenContent().getYourPassesHeader(), withPasses.getViewInGoogleWalletCtaConfig()));
            CollectionsKt.addAll(arrayList, this.passItemFactory.createPassesViews(withPasses.getProvisionedPasses(), withPasses.getThemeList(), screenType.getManagePassesScreenContent().getChangeDesignButtonText(), withPasses.getChangeThemeListener()));
        } else {
            if (!(screenType instanceof MmdpManagePassesScreenType.NoPasses)) {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(createEmptyView(screenType.getManagePassesScreenContent()));
        }
        return CollectionsKt.toList(arrayList);
    }
}
