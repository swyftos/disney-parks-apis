package com.disney.cruise.disneycruise.activities.mble.ui.state;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBlePageScreenState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "", "<init>", "()V", "Loading", "Success", "Completed", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Completed;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Error;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Loading;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Success;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MBlePageScreenState {
    public /* synthetic */ MBlePageScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MBlePageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Loading;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.SECTIONS, "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Loading extends MBlePageScreenState {
        private final List<Template> sections;

        /* JADX WARN: Multi-variable type inference failed */
        public Loading() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Loading(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Loading(List<? extends Template> list) {
            super(null);
            this.sections = list;
        }
    }

    private MBlePageScreenState() {
    }

    /* JADX INFO: compiled from: MBlePageScreenState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Success;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.SECTIONS, "header", "", "theme", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "dismissAnalytics", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success extends MBlePageScreenState {
        private final Template415 dismissAnalytics;
        private final Template header;
        private final List<Template> sections;
        private final Template415 stateAnalytics;
        private final String theme;

        public final List<Template> getSections() {
            return this.sections;
        }

        public final Template getHeader() {
            return this.header;
        }

        public final Template415 getStateAnalytics() {
            return this.stateAnalytics;
        }

        public final Template415 getDismissAnalytics() {
            return this.dismissAnalytics;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Success(List<? extends Template> sections, Template template, String str, Template415 template415, Template415 template416) {
            super(null);
            Intrinsics.checkNotNullParameter(sections, "sections");
            this.sections = sections;
            this.header = template;
            this.theme = str;
            this.stateAnalytics = template415;
            this.dismissAnalytics = template416;
        }
    }

    /* JADX INFO: compiled from: MBlePageScreenState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Completed;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.SECTIONS, "header", "", "theme", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "dismissAnalytics", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Completed extends MBlePageScreenState {
        private final Template415 dismissAnalytics;
        private final Template header;
        private final List<Template> sections;
        private final Template415 stateAnalytics;
        private final String theme;

        public final List<Template> getSections() {
            return this.sections;
        }

        public final Template getHeader() {
            return this.header;
        }

        public final Template415 getStateAnalytics() {
            return this.stateAnalytics;
        }

        public final Template415 getDismissAnalytics() {
            return this.dismissAnalytics;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Completed(List<? extends Template> sections, Template template, String str, Template415 template415, Template415 template416) {
            super(null);
            Intrinsics.checkNotNullParameter(sections, "sections");
            this.sections = sections;
            this.header = template;
            this.theme = str;
            this.stateAnalytics = template415;
            this.dismissAnalytics = template416;
        }
    }

    /* JADX INFO: compiled from: MBlePageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState$Error;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.SECTIONS, "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Error extends MBlePageScreenState {
        private final List<Template> sections;

        /* JADX WARN: Multi-variable type inference failed */
        public Error() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Error(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Error(List<? extends Template> list) {
            super(null);
            this.sections = list;
        }
    }
}
