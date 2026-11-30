package com.disney.wdpro.dinecheckin.walkup.wait.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.DineLineDividerViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.EstimatedWaitTimeViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeContinueCtaViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimePartySizeViewBinder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "headerModel", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "headingModel", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "subHeadingModel", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "partySizeStepperModel", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder$Model;", "dineDividerModel", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "estimatedWaiTime", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "continueCTAModel", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "getModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "getHeaderModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "getHeadingModel", "()Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "getSubHeadingModel", "()Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "getPartySizeStepperModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "setPartySizeStepperModel", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder$Model;", "getDineDividerModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "getEstimatedWaiTime", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "setEstimatedWaiTime", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "getContinueCTAModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeFragmentModelWrapper {
    public static final int $stable = 8;

    @NotNull
    private final WaitTimeContinueCtaViewBinder.Model continueCTAModel;

    @NotNull
    private final DineLineDividerViewBinder.Model dineDividerModel;

    @Nullable
    private EstimatedWaitTimeViewBinder.Model estimatedWaiTime;

    @NotNull
    private final WaitTimeHeaderViewBinder.Model headerModel;

    @NotNull
    private final BoldTextViewBinder.Model headingModel;

    @NotNull
    private WaitTimePartySizeViewBinder.Model partySizeStepperModel;

    @NotNull
    private final CheckInTextViewBinder.Model subHeadingModel;

    public WaitTimeFragmentModelWrapper(@NotNull WaitTimeHeaderViewBinder.Model model, @NotNull BoldTextViewBinder.Model model2, @NotNull CheckInTextViewBinder.Model model3, @NotNull WaitTimePartySizeViewBinder.Model model4, @NotNull DineLineDividerViewBinder.Model model5, @Nullable EstimatedWaitTimeViewBinder.Model model6, @NotNull WaitTimeContinueCtaViewBinder.Model model7) {
        Intrinsics.checkNotNullParameter(model, "headerModel");
        Intrinsics.checkNotNullParameter(model2, "headingModel");
        Intrinsics.checkNotNullParameter(model3, "subHeadingModel");
        Intrinsics.checkNotNullParameter(model4, "partySizeStepperModel");
        Intrinsics.checkNotNullParameter(model5, "dineDividerModel");
        Intrinsics.checkNotNullParameter(model7, "continueCTAModel");
        this.headerModel = model;
        this.headingModel = model2;
        this.subHeadingModel = model3;
        this.partySizeStepperModel = model4;
        this.dineDividerModel = model5;
        this.estimatedWaiTime = model6;
        this.continueCTAModel = model7;
    }

    @NotNull
    public final WaitTimeContinueCtaViewBinder.Model getContinueCTAModel() {
        return this.continueCTAModel;
    }

    @NotNull
    public final DineLineDividerViewBinder.Model getDineDividerModel() {
        return this.dineDividerModel;
    }

    @Nullable
    public final EstimatedWaitTimeViewBinder.Model getEstimatedWaiTime() {
        return this.estimatedWaiTime;
    }

    @NotNull
    public final WaitTimeHeaderViewBinder.Model getHeaderModel() {
        return this.headerModel;
    }

    @NotNull
    public final BoldTextViewBinder.Model getHeadingModel() {
        return this.headingModel;
    }

    @NotNull
    public final List<g> getModels() {
        return CollectionsKt.listOf(new g[]{this.headerModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(23)), this.headingModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(10)), this.subHeadingModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(20)), this.partySizeStepperModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(28)), this.dineDividerModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(28)), this.estimatedWaiTime, new EmptyViewBinder.Model(ViewExtKt.dpToPx(165))});
    }

    @NotNull
    public final WaitTimePartySizeViewBinder.Model getPartySizeStepperModel() {
        return this.partySizeStepperModel;
    }

    @NotNull
    public final CheckInTextViewBinder.Model getSubHeadingModel() {
        return this.subHeadingModel;
    }

    public final void setEstimatedWaiTime(@Nullable EstimatedWaitTimeViewBinder.Model model) {
        this.estimatedWaiTime = model;
    }

    public final void setPartySizeStepperModel(@NotNull WaitTimePartySizeViewBinder.Model model) {
        Intrinsics.checkNotNullParameter(model, "<set-?>");
        this.partySizeStepperModel = model;
    }
}
