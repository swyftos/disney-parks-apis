package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.components.QuestionnaireComponents;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "Ljava/io/Serializable;", "cmsEntityId", "", "partySizeVariationQuestionnaireMax", "", "partySizeVariationQuestionnaireMin", "gratuityLimit", "maxPartySizeLimit", "maxPartySizeLimitCheckIns", "components", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/QuestionnaireComponents;", "<init>", "(Ljava/lang/String;IIIIILcom/disney/wdpro/dinecheckin/services/checkin/model/components/QuestionnaireComponents;)V", "getCmsEntityId", "()Ljava/lang/String;", "getPartySizeVariationQuestionnaireMax", "()I", "getPartySizeVariationQuestionnaireMin", "getGratuityLimit", "getMaxPartySizeLimit", "getMaxPartySizeLimitCheckIns", "getComponents", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/QuestionnaireComponents;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireSettings implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String cmsEntityId;

    @NotNull
    private final QuestionnaireComponents components;
    private final int gratuityLimit;
    private final int maxPartySizeLimit;
    private final int maxPartySizeLimitCheckIns;
    private final int partySizeVariationQuestionnaireMax;
    private final int partySizeVariationQuestionnaireMin;

    public QuestionnaireSettings(@NotNull String str, int i, int i2, int i3, int i4, int i5, @NotNull QuestionnaireComponents questionnaireComponents) {
        Intrinsics.checkNotNullParameter(str, "cmsEntityId");
        Intrinsics.checkNotNullParameter(questionnaireComponents, "components");
        this.cmsEntityId = str;
        this.partySizeVariationQuestionnaireMax = i;
        this.partySizeVariationQuestionnaireMin = i2;
        this.gratuityLimit = i3;
        this.maxPartySizeLimit = i4;
        this.maxPartySizeLimitCheckIns = i5;
        this.components = questionnaireComponents;
    }

    @NotNull
    public final String getCmsEntityId() {
        return this.cmsEntityId;
    }

    @NotNull
    public final QuestionnaireComponents getComponents() {
        return this.components;
    }

    public final int getGratuityLimit() {
        return this.gratuityLimit;
    }

    public final int getMaxPartySizeLimit() {
        return this.maxPartySizeLimit;
    }

    public final int getMaxPartySizeLimitCheckIns() {
        return this.maxPartySizeLimitCheckIns;
    }

    public final int getPartySizeVariationQuestionnaireMax() {
        return this.partySizeVariationQuestionnaireMax;
    }

    public final int getPartySizeVariationQuestionnaireMin() {
        return this.partySizeVariationQuestionnaireMin;
    }
}
