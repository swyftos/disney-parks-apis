package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/EntitlementCode;", "", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface EntitlementCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String QUICK_SERVICE_MEALS_CODE = "QS";

    @NotNull
    public static final String REFILLABLE_DRINK_MUG_CODE = "RM";

    @NotNull
    public static final String SNACK_CODE = "SN";

    @NotNull
    public static final String TABLE_SERVICE_ADULT_CODE = "TA";

    @NotNull
    public static final String TABLE_SERVICE_CHILD_CODE = "TC";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/EntitlementCode$Companion;", "", "<init>", "()V", "QUICK_SERVICE_MEALS_CODE", "", "REFILLABLE_DRINK_MUG_CODE", "SNACK_CODE", "TABLE_SERVICE_ADULT_CODE", "TABLE_SERVICE_CHILD_CODE", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String QUICK_SERVICE_MEALS_CODE = "QS";

        @NotNull
        public static final String REFILLABLE_DRINK_MUG_CODE = "RM";

        @NotNull
        public static final String SNACK_CODE = "SN";

        @NotNull
        public static final String TABLE_SERVICE_ADULT_CODE = "TA";

        @NotNull
        public static final String TABLE_SERVICE_CHILD_CODE = "TC";

        private Companion() {
        }
    }
}
