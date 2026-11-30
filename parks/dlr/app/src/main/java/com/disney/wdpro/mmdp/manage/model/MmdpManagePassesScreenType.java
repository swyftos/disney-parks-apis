package com.disney.wdpro.mmdp.manage.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B4\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "", "managePassesScreenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "learnMoreClickAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "Lkotlin/ParameterName;", "name", "destination", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;Lkotlin/jvm/functions/Function1;)V", "getManagePassesScreenContent", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "getLearnMoreClickAction", "()Lkotlin/jvm/functions/Function1;", "WithPasses", "NoPasses", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType$NoPasses;", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType$WithPasses;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpManagePassesScreenType {

    @NotNull
    private final Function1<MmdpLearnMoreCard.LearnMoreCardDestination, Unit> learnMoreClickAction;

    @NotNull
    private final MmdpManagePassesScreenContent managePassesScreenContent;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType$NoPasses;", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "managePassesScreenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "learnMoreClickAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "Lkotlin/ParameterName;", "name", "destination", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;Lkotlin/jvm/functions/Function1;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class NoPasses extends MmdpManagePassesScreenType {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoPasses(@NotNull MmdpManagePassesScreenContent mmdpManagePassesScreenContent, @NotNull Function1<? super MmdpLearnMoreCard.LearnMoreCardDestination, Unit> function1) {
            super(mmdpManagePassesScreenContent, function1, null);
            Intrinsics.checkNotNullParameter(mmdpManagePassesScreenContent, "managePassesScreenContent");
            Intrinsics.checkNotNullParameter(function1, "learnMoreClickAction");
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001Bl\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType$WithPasses;", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "provisionedPasses", "", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "themeList", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "changeThemeListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "", "viewInGoogleWalletCtaConfig", "Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "managePassesScreenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "learnMoreClickAction", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "Lkotlin/ParameterName;", "name", "destination", "<init>", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;Lkotlin/jvm/functions/Function1;)V", "getProvisionedPasses", "()Ljava/util/List;", "getThemeList", "getChangeThemeListener", "()Lkotlin/jvm/functions/Function1;", "getViewInGoogleWalletCtaConfig", "()Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class WithPasses extends MmdpManagePassesScreenType {

        @NotNull
        private final Function1<GuestDigitalPassDelegateAdapter.Model, Unit> changeThemeListener;

        @NotNull
        private final List<MmdpDigitalPassInformation> provisionedPasses;

        @NotNull
        private final List<MmdpPassTheme> themeList;

        @Nullable
        private final MmdpViewGooglePassesConfig viewInGoogleWalletCtaConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public WithPasses(@NotNull List<MmdpDigitalPassInformation> list, @NotNull List<MmdpPassTheme> list2, @NotNull Function1<? super GuestDigitalPassDelegateAdapter.Model, Unit> function1, @Nullable MmdpViewGooglePassesConfig mmdpViewGooglePassesConfig, @NotNull MmdpManagePassesScreenContent mmdpManagePassesScreenContent, @NotNull Function1<? super MmdpLearnMoreCard.LearnMoreCardDestination, Unit> function2) {
            super(mmdpManagePassesScreenContent, function2, null);
            Intrinsics.checkNotNullParameter(list, "provisionedPasses");
            Intrinsics.checkNotNullParameter(list2, "themeList");
            Intrinsics.checkNotNullParameter(function1, "changeThemeListener");
            Intrinsics.checkNotNullParameter(mmdpManagePassesScreenContent, "managePassesScreenContent");
            Intrinsics.checkNotNullParameter(function2, "learnMoreClickAction");
            this.provisionedPasses = list;
            this.themeList = list2;
            this.changeThemeListener = function1;
            this.viewInGoogleWalletCtaConfig = mmdpViewGooglePassesConfig;
        }

        @NotNull
        public final Function1<GuestDigitalPassDelegateAdapter.Model, Unit> getChangeThemeListener() {
            return this.changeThemeListener;
        }

        @NotNull
        public final List<MmdpDigitalPassInformation> getProvisionedPasses() {
            return this.provisionedPasses;
        }

        @NotNull
        public final List<MmdpPassTheme> getThemeList() {
            return this.themeList;
        }

        @Nullable
        public final MmdpViewGooglePassesConfig getViewInGoogleWalletCtaConfig() {
            return this.viewInGoogleWalletCtaConfig;
        }
    }

    public /* synthetic */ MmdpManagePassesScreenType(MmdpManagePassesScreenContent mmdpManagePassesScreenContent, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(mmdpManagePassesScreenContent, function1);
    }

    @NotNull
    public final Function1<MmdpLearnMoreCard.LearnMoreCardDestination, Unit> getLearnMoreClickAction() {
        return this.learnMoreClickAction;
    }

    @NotNull
    public final MmdpManagePassesScreenContent getManagePassesScreenContent() {
        return this.managePassesScreenContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MmdpManagePassesScreenType(MmdpManagePassesScreenContent mmdpManagePassesScreenContent, Function1<? super MmdpLearnMoreCard.LearnMoreCardDestination, Unit> function1) {
        this.managePassesScreenContent = mmdpManagePassesScreenContent;
        this.learnMoreClickAction = function1;
    }
}
