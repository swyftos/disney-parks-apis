package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\f\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "actions", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimePartySizeViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 1504;

    @NotNull
    private final WaitTimeStepperNumberPicker.Listener actions;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WaitTimePartySizeViewBinder(@NotNull WaitTimeStepperNumberPicker.Listener listener) {
        super(R.layout.dine_check_in_wait_time_party_mix);
        Intrinsics.checkNotNullParameter(listener, "actions");
        this.actions = listener;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        WaitTimeStepperNumberPicker waitTimeStepperNumberPicker = (WaitTimeStepperNumberPicker) viewHolder.findCachedViewById(R.id.waitTimePartySizeStepper);
        if (waitTimeStepperNumberPicker != null) {
            waitTimeStepperNumberPicker.setHeading(recyclerModel.getHeadingText());
            waitTimeStepperNumberPicker.setSubheading(recyclerModel.getSubHeadingText());
            waitTimeStepperNumberPicker.setMaxValueSupported(recyclerModel.getMaxValueSupported());
            waitTimeStepperNumberPicker.setWarningText(recyclerModel.getPartyMaxErrorText(), recyclerModel.getPartyMaxErrorTextAccessibility());
            waitTimeStepperNumberPicker.setInitialValue(recyclerModel.getInitialValue());
            waitTimeStepperNumberPicker.setListener(this.actions);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\rJL\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\rR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "headingText", "subHeadingText", "partyMaxErrorText", "partyMaxErrorTextAccessibility", "", "maxValueSupported", "initialValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeadingText", "getSubHeadingText", "getPartyMaxErrorText", "getPartyMaxErrorTextAccessibility", "I", "getMaxValueSupported", "getInitialValue", "setInitialValue", "(I)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 8;

        @NotNull
        private final String headingText;
        private int initialValue;
        private final int maxValueSupported;

        @NotNull
        private final String partyMaxErrorText;

        @NotNull
        private final String partyMaxErrorTextAccessibility;

        @NotNull
        private final String subHeadingText;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "headingText");
            Intrinsics.checkNotNullParameter(str2, "subHeadingText");
            Intrinsics.checkNotNullParameter(str3, "partyMaxErrorText");
            Intrinsics.checkNotNullParameter(str4, "partyMaxErrorTextAccessibility");
            this.headingText = str;
            this.subHeadingText = str2;
            this.partyMaxErrorText = str3;
            this.partyMaxErrorTextAccessibility = str4;
            this.maxValueSupported = i;
            this.initialValue = i2;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, String str4, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = model.headingText;
            }
            if ((i3 & 2) != 0) {
                str2 = model.subHeadingText;
            }
            if ((i3 & 4) != 0) {
                str3 = model.partyMaxErrorText;
            }
            if ((i3 & 8) != 0) {
                str4 = model.partyMaxErrorTextAccessibility;
            }
            if ((i3 & 16) != 0) {
                i = model.maxValueSupported;
            }
            if ((i3 & 32) != 0) {
                i2 = model.initialValue;
            }
            int i4 = i;
            int i5 = i2;
            return model.copy(str, str2, str3, str4, i4, i5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeadingText() {
            return this.headingText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubHeadingText() {
            return this.subHeadingText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPartyMaxErrorText() {
            return this.partyMaxErrorText;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPartyMaxErrorTextAccessibility() {
            return this.partyMaxErrorTextAccessibility;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMaxValueSupported() {
            return this.maxValueSupported;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getInitialValue() {
            return this.initialValue;
        }

        @NotNull
        public final Model copy(@NotNull String headingText, @NotNull String subHeadingText, @NotNull String partyMaxErrorText, @NotNull String partyMaxErrorTextAccessibility, int maxValueSupported, int initialValue) {
            Intrinsics.checkNotNullParameter(headingText, "headingText");
            Intrinsics.checkNotNullParameter(subHeadingText, "subHeadingText");
            Intrinsics.checkNotNullParameter(partyMaxErrorText, "partyMaxErrorText");
            Intrinsics.checkNotNullParameter(partyMaxErrorTextAccessibility, "partyMaxErrorTextAccessibility");
            return new Model(headingText, subHeadingText, partyMaxErrorText, partyMaxErrorTextAccessibility, maxValueSupported, initialValue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.headingText, model.headingText) && Intrinsics.areEqual(this.subHeadingText, model.subHeadingText) && Intrinsics.areEqual(this.partyMaxErrorText, model.partyMaxErrorText) && Intrinsics.areEqual(this.partyMaxErrorTextAccessibility, model.partyMaxErrorTextAccessibility) && this.maxValueSupported == model.maxValueSupported && this.initialValue == model.initialValue;
        }

        @NotNull
        public final String getHeadingText() {
            return this.headingText;
        }

        public final int getInitialValue() {
            return this.initialValue;
        }

        public final int getMaxValueSupported() {
            return this.maxValueSupported;
        }

        @NotNull
        public final String getPartyMaxErrorText() {
            return this.partyMaxErrorText;
        }

        @NotNull
        public final String getPartyMaxErrorTextAccessibility() {
            return this.partyMaxErrorTextAccessibility;
        }

        @NotNull
        public final String getSubHeadingText() {
            return this.subHeadingText;
        }

        public int getViewType() {
            return 1504;
        }

        public int hashCode() {
            return (((((((((this.headingText.hashCode() * 31) + this.subHeadingText.hashCode()) * 31) + this.partyMaxErrorText.hashCode()) * 31) + this.partyMaxErrorTextAccessibility.hashCode()) * 31) + Integer.hashCode(this.maxValueSupported)) * 31) + Integer.hashCode(this.initialValue);
        }

        public final void setInitialValue(int i) {
            this.initialValue = i;
        }

        @NotNull
        public String toString() {
            return "Model(headingText=" + this.headingText + ", subHeadingText=" + this.subHeadingText + ", partyMaxErrorText=" + this.partyMaxErrorText + ", partyMaxErrorTextAccessibility=" + this.partyMaxErrorTextAccessibility + ", maxValueSupported=" + this.maxValueSupported + ", initialValue=" + this.initialValue + ")";
        }

        public /* synthetic */ Model(String str, String str2, String str3, String str4, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i3 & 16) != 0 ? 10 : i, (i3 & 32) != 0 ? 4 : i2);
        }
    }
}
